import { computed, nextTick, onBeforeUnmount, onMounted, ref, shallowRef, triggerRef } from 'vue'
import type { CSSProperties } from 'vue'
import { GameGrid } from '@/services/gameLogic'
import { getAPIData } from '@/services/api'
import type { Gem, GameGridDTO, GemPosition } from '@/types/gameTypes'
import type { GemSkin } from '@/types/types'

type UseMatch3GameOptions = {
  rows: number
  columns: number
  gemSetId: number
}

export function useMatch3Game({ rows, columns, gemSetId }: UseMatch3GameOptions) {
  const gameGrid = shallowRef<GameGrid | null>(null)
  const gridRef = ref<HTMLElement | null>(null)
  const gridTick = ref(0)
  const gemSkins = ref<GemSkin[]>([])
  const selectedGem1 = ref<{ row: number; col: number } | null>(null)
  const selectedGem2 = ref<{ row: number; col: number } | null>(null)
  const isResolving = ref(false)
  const matchedPositions = ref<Set<string>>(new Set())

  const cellSize = ref(0)
  const cellGap = ref(0)
  const fallOffsets = ref<Map<number, number>>(new Map())
  const totalCells = rows * columns

  onMounted(async () => {
    const dto = await getAPIData<GameGridDTO>(`/game/grid/${gemSetId}?rows=${rows}&columns=${columns}`)
    const grid = new GameGrid(dto.rows, dto.columns, dto.seed)
    for (const gem of dto.gems) {
      grid.placeExistingGem(gem.score ?? 100, gem.row, gem.column, gem.gemSkinId)
    }
    gameGrid.value = grid
    gemSkins.value = await getAPIData<GemSkin[]>(`/gemskinsets/${gemSetId}/gemskins`)
    await nextTick()
    updateCellMetrics()
    window.addEventListener('resize', updateCellMetrics)
  })

  onBeforeUnmount(() => {
    window.removeEventListener('resize', updateCellMetrics)
  })

  const gemSkinMap = computed(() => {
    return new Map(gemSkins.value.map((skin) => [skin.gemSkinId, skin]))
  })

  const cells = computed(() => {
    gridTick.value
    const empty: Array<Gem | null> = Array.from({ length: totalCells }, () => null)
    forEachGem((gem, row, col) => {
      const index = row * columns + col
      if (index >= 0 && index < totalCells) {
        empty[index] = gem
      }
    })
    return empty
  })

  const flatGems = computed(() => {
    const list: Gem[] = []
    forEachGem((gem) => list.push(gem))
    return list
  })

  // Indique si une case fait partie de la selection courante (1re ou 2e gemme).
  function isSelected(row: number, col: number) {
    return (
      (selectedGem1.value?.row === row && selectedGem1.value?.col === col) ||
      (selectedGem2.value?.row === row && selectedGem2.value?.col === col)
    )
  }

  // Indique si une case est marquee comme match dans l'etape en cours.
  function isMatched(row: number, col: number) {
    return matchedPositions.value.has(`${row}-${col}`)
  }

  // Met a jour la liste des cases a surligner avant suppression.
  function setMatchedPositions(matches: GemPosition[]) {
    matchedPositions.value = new Set(matches.map((m) => `${m.row}-${m.column}`))
  }

  // Force la vue a se re-rendre apres mutation interne de GameGrid.
  function notifyGridChange() {
    if (gameGrid.value) {
      triggerRef(gameGrid)
    }
  }

  // Centralise le signal de rafraichissement pour limiter la duplication.
  function touchGrid() {
    notifyGridChange()
    gridTick.value++
  }

  // Recalcule la taille et l'ecart des cellules pour convertir les chutes en pixels.
  function updateCellMetrics() {
    const el = gridRef.value
    if (!el) return
    const styles = getComputedStyle(el)
    const gapValue = styles.columnGap || styles.gap || '0px'
    const gap = Number.parseFloat(gapValue) || 0
    const width = el.clientWidth
    const size = columns > 0 ? (width - gap * (columns - 1)) / columns : 0
    cellGap.value = gap
    cellSize.value = size > 0 ? size : 0
  }

  // Capture la position courante de chaque gemme (par id) pour calculer les deltas.
  function snapshotPositions(): Map<number, GemPosition> {
    const map = new Map<number, GemPosition>()
    forEachGem((gem, row, col) => {
      map.set(gem.id, { row, column: col })
    })
    return map
  }

  // Parcourt toutes les gemmes presentes dans la grille avec leur position.
  function forEachGem(visitor: (gem: Gem, row: number, col: number) => void) {
    if (!gameGrid.value) return
    const gridGems = gameGrid.value.getGems()
    for (let row = 0; row < gridGems.length; row++) {
      const rowArr = gridGems[row]
      if (!rowArr) continue
      for (let col = 0; col < rowArr.length; col++) {
        const gem = rowArr[col]
        if (gem) {
          visitor(gem, row, col)
        }
      }
    }
  }

  // Definit l'offset vertical initial de chaque gemme avant l'animation de chute.
  function setFallOffsets(
    before: Map<number, GemPosition>,
    after: Map<number, GemPosition>,
    includeNew: boolean,
  ) {
    const step = cellSize.value + cellGap.value
    const offsets = new Map<number, number>()
    if (step <= 0) {
      fallOffsets.value = offsets
      return
    }
    for (const [id, pos] of after) {
      const prev = before.get(id)
      if (prev) {
        const delta = pos.row - prev.row
        if (delta > 0) {
          offsets.set(id, -delta * step)
        }
      } else if (includeNew) {
        offsets.set(id, -(pos.row + 1) * step)
      }
    }
    fallOffsets.value = offsets
  }

  // Lance l'animation de chute en remettant progressivement les offsets a zero.
  async function playFallAnimation(durationMs: number) {
    await nextTick()
    requestAnimationFrame(() => {
      fallOffsets.value = new Map()
    })
    await wait(durationMs)
  }

  // Retourne le style inline applique a une gemme pour l'animer en translateY.
  function gemStyle(gem: Gem | null): CSSProperties {
    if (!gem) return {}
    const offset = fallOffsets.value.get(gem.id) ?? 0
    return {
      transform: `translateY(${offset}px)`,
    }
  }

  // Gere le cycle de selection de 2 gemmes et demarre la resolution si le swap est valide.
  async function onCellClick(row: number, col: number) {
    if (!gameGrid.value || isResolving.value) return

    if (!selectedGem1.value) {
      selectedGem1.value = { row, col }
      return
    }

    if (selectedGem2.value) return

    selectedGem2.value = { row, col }
    const { row: r1, col: c1 } = selectedGem1.value
    const { row: r2, col: c2 } = selectedGem2.value

    try {
      const ok = gameGrid.value.swapGemCheckIsValid(r1, c1, r2, c2)
      if (!ok) return

      isResolving.value = true
      touchGrid()
      await nextTick()
      await wait(150)
      const skinIds = gemSkins.value.map((s) => s.gemSkinId)
      await resolveCascadeAnimated(skinIds)
    } catch {
      // ignore invalid move errors
    } finally {
      isResolving.value = false
      matchedPositions.value = new Set()
      selectedGem1.value = null
      selectedGem2.value = null
    }
  }

  // Resout les cascades par etapes visibles: highlight, suppression, gravite, remplissage.
  async function resolveCascadeAnimated(skinIds: number[]) {
    while (true) {
      const matches = gameGrid.value?.validMatches() ?? []
      if (matches.length === 0) break

      setMatchedPositions(matches)
      touchGrid()
      await nextTick()
      await wait(180)

      gameGrid.value?.removeMatches()
      touchGrid()
      matchedPositions.value = new Set()
      await nextTick()
      await wait(100)

      const beforeGravity = snapshotPositions()
      gameGrid.value?.applyGravity()
      touchGrid()
      await nextTick()
      updateCellMetrics()
      const afterGravity = snapshotPositions()
      setFallOffsets(beforeGravity, afterGravity, false)
      await playFallAnimation(200)

      const beforeFill = snapshotPositions()
      gameGrid.value?.fillEmptyCells(skinIds)
      touchGrid()
      await nextTick()
      updateCellMetrics()
      const afterFill = snapshotPositions()
      setFallOffsets(beforeFill, afterFill, true)
      await playFallAnimation(200)
    }
  }

  return {
    columns,
    gemSkins,
    gemSkinMap,
    cells,
    flatGems,
    gridRef,
    isResolving,
    onCellClick,
    isSelected,
    isMatched,
    gemStyle,
  }
}

// Delai utilitaire utilise pour rythmer les etapes d'animation.
function wait(ms: number) {
  return new Promise((resolve) => setTimeout(resolve, ms))
}

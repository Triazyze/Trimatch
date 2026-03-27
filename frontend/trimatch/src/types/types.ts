export type Shape = {
  shapeId: number | null
  gemSkinId: number
  name: string
  color: string
  x: number
  y: number
  radius: number | null
  length: number | null
  width: number | null
  side: number | null
  localId?: number
}

export type GemSkin = {
  gemSkinId: number
  name: string
  shapeAmount: number
  totalArea: number,
  totalPerimeter: number,
  shapes: Shape[]
}

export type GemSkinSet = {
  gemSkinSetId: number
  name: string
}

export type Gem = {
  row: number
  column: number
  gemSkinId: number
}

export type GameGrid = {
  rows: number,
  columns: number,
  gems: Gem[]
}


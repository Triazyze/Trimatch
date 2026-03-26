export type Shape = {
  shapeId: number
  gemSkinId: number
  name: string
  color: string
  x: number
  y: number
  radius: number | null
  length: number | null
  width: number | null
  side: number | null
}

export type GemSkin = {
  gemSkinId: number
  name: string
  shapeAmount: number
  shapes: Shape[]
}

export type GemSkinSet = {
  gemSkinSetId: number
  name: string
}


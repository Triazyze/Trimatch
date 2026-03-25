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
}

export type GemSet = {
  gemSkinSetId: number
  name: string
}


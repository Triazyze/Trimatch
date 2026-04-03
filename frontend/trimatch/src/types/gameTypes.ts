export interface GemPosition {
    row: number;
    column: number;
}

export type GameGridDTO = {
    rows: number
    columns: number
    seed?: number
    gems: Array<{ row: number; column: number; gemSkinId: number; score?: number }>
}

export class Gem {
    constructor(
        public id: number,
        public scoreValue: number,
        public row: number,
        public column: number,
        public skinId: number
    ) { }

    setPosition(row: number, column: number): void {
        this.row = row;
        this.column = column;
    }

    clone(): Gem {
        return new Gem(this.id, this.scoreValue, this.row, this.column, this.skinId);
    }
}

export class SeededRandom {
    private state: number;

    constructor(seed?: number) {
        this.state = seed ?? Date.now();
    }

    next(): number {
        if (this.state === undefined || this.state === null) {
            return Math.random();
        }

        this.state = (1664525 * this.state + 1013904223) >>> 0;
        return this.state / 0x100000000;
    }

    nextInt(maxExclusive: number): number {
        if (maxExclusive <= 0) {
            throw new Error("maxExclusive doit être > 0");
        }
        return Math.floor(this.next() * maxExclusive);
    }
}
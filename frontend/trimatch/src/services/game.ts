import { Gem, SeededRandom } from "@/types/gameTypes";
import type { GemPosition } from '@/types/gameTypes'

export class GameGrid {
    private readonly rows: number;
    private readonly columns: number;
    private readonly gems: (Gem | null)[][];
    private nextGemId = 0;
    private readonly random: SeededRandom;

    constructor(rows: number, columns: number, seed?: number) {
        if (rows <= 0 || columns <= 0) {
            throw new Error("La grille doit avoir des dimensions positives");
        }

        this.rows = rows;
        this.columns = columns;
        this.gems = Array.from({ length: rows }, () =>
            Array.from({ length: columns }, () => null)
        );
        this.random = new SeededRandom(seed);
    }

    getRows(): number {
        return this.rows;
    }

    getColumns(): number {
        return this.columns;
    }

    getGems(): (Gem | null)[][] {
        return this.gems;
    }

    getSnapshot(): (Gem | null)[][] {
        return this.gems.map(row => row.map(gem => (gem ? gem.clone() : null)));
    }

    createRandomGem(scoreValue: number, row: number, col: number, skinIds: number[]): void {
        this.assertInBounds(row, col);

        if (skinIds.length === 0) {
            throw new Error("Il doit y avoir au moins un skin de disponible.");
        }

        const id = this.nextGemId++;
        const randomIndex = this.random.nextInt(skinIds.length);
        const skinId = this.getSkinId(skinIds, randomIndex);
        const rowArr = this.getRow(row);
        rowArr[col] = new Gem(id, scoreValue, row, col, skinId);
    }

    placeExistingGem(scoreValue: number, row: number, col: number, skinId: number): void {
        this.assertInBounds(row, col);
        const id = this.nextGemId++;
        const rowArr = this.getRow(row);
        rowArr[col] = new Gem(id, scoreValue, row, col, skinId);
    }

    initializeGrid(skinIds: number[]): void {
        this.nextGemId = 0;
        for (let i = 0; i < this.rows; i++) {
            for (let j = 0; j < this.columns; j++) {
                this.createRandomGem(100, i, j, skinIds);
            }
        }
    }

    checkPossibleMatch(): boolean {
        for (let row = 0; row < this.rows; row++) {
            for (let col = 0; col < this.columns; col++) {
                if (col + 1 < this.columns) {
                    this.swapGem(row, col, row, col + 1);
                    if (this.validMatches().length > 0) {
                        this.swapGem(row, col, row, col + 1);
                        return true;
                    }
                    this.swapGem(row, col, row, col + 1);
                }

                if (row + 1 < this.rows) {
                    this.swapGem(row, col, row + 1, col);
                    if (this.validMatches().length > 0) {
                        this.swapGem(row, col, row + 1, col);
                        return true;
                    }
                    this.swapGem(row, col, row + 1, col);
                }
            }
        }

        return false;
    }

    validMatches(): GemPosition[] {
        const matches = new Map<string, GemPosition>();

        // Vérification horizontale
        for (let row = 0; row < this.rows; row++) {
            let count = 1;

            for (let col = 1; col < this.columns; col++) {
                const current = this.getGem(row, col);
                const previous = this.getGem(row, col - 1);

                if (
                    current !== null &&
                    previous !== null &&
                    current.skinId === previous.skinId
                ) {
                    count++;
                } else {
                    if (count >= 3) {
                        for (let k = col - count; k < col; k++) {
                            const pos = { row, column: k };
                            matches.set(`${row}-${k}`, pos);
                        }
                    }
                    count = 1;
                }
            }

            if (count >= 3) {
                for (let k = this.columns - count; k < this.columns; k++) {
                    const pos = { row, column: k };
                    matches.set(`${row}-${k}`, pos);
                }
            }
        }

        // Vérification verticale
        for (let col = 0; col < this.columns; col++) {
            let count = 1;

            for (let row = 1; row < this.rows; row++) {
                const current = this.getGem(row, col);
                const previous = this.getGem(row - 1, col);

                if (
                    current !== null &&
                    previous !== null &&
                    current.skinId === previous.skinId
                ) {
                    count++;
                } else {
                    if (count >= 3) {
                        for (let k = row - count; k < row; k++) {
                            const pos = { row: k, column: col };
                            matches.set(`${k}-${col}`, pos);
                        }
                    }
                    count = 1;
                }
            }

            if (count >= 3) {
                for (let k = this.rows - count; k < this.rows; k++) {
                    const pos = { row: k, column: col };
                    matches.set(`${k}-${col}`, pos);
                }
            }
        }

        return Array.from(matches.values());
    }

    removeMatches(): void {
        const matchingGems = this.validMatches();
        for (const pos of matchingGems) {
            const rowArr = this.getRow(pos.row);
            rowArr[pos.column] = null;
        }
    }

    refillGrid(skinIds: number[]): void {
        for (let col = 0; col < this.columns; col++) {
            let writeRow = this.rows - 1;

            for (let row = this.rows - 1; row >= 0; row--) {
                const gem = this.getGem(row, col);

                if (gem) {
                    const writeArr = this.getRow(writeRow);
                    writeArr[col] = gem;

                    if (writeRow !== row) {
                        gem.setPosition(writeRow, col);
                        const rowArr = this.getRow(row);
                        rowArr[col] = null;
                    }

                    writeRow--;
                }
            }

            for (let row = writeRow; row >= 0; row--) {
                this.createRandomGem(100, row, col, skinIds);
            }
        }
    }

    swapGem(row1: number, col1: number, row2: number, col2: number): void {
        this.assertInBounds(row1, col1);
        this.assertInBounds(row2, col2);

        const rowDiff = Math.abs(row1 - row2);
        const colDiff = Math.abs(col1 - col2);

        if (rowDiff + colDiff !== 1) {
            throw new Error("Les gemmes doivent être adjacentes.");
        }

        const gemA = this.getGem(row1, col1);
        const gemB = this.getGem(row2, col2);

        if (!gemA || !gemB) {
            throw new Error("Impossible d'échanger une case vide.");
        }

        const rowArr1 = this.getRow(row1);
        const rowArr2 = this.getRow(row2);
        rowArr1[col1] = gemB;
        rowArr2[col2] = gemA;

        gemA.setPosition(row2, col2);
        gemB.setPosition(row1, col1);
    }

    swapGemCheckIsValid(row1: number, col1: number, row2: number, col2: number): boolean {
        this.swapGem(row1, col1, row2, col2);

        if (this.validMatches().length === 0) {
            this.swapGem(row1, col1, row2, col2);
            return false;
        }

        return true;
    }

    shuffleGrid(): void {
        const list: Gem[] = [];

        for (let row = 0; row < this.rows; row++) {
            for (let col = 0; col < this.columns; col++) {
                const gem = this.getGem(row, col);
                if (!gem) {
                    throw new Error("Impossible de mélanger une grille avec des cases vides.");
                }
                list.push(gem);
            }
        }

        let attempts = 0;

        do {
            this.shuffleArray(list);

            let index = 0;
            for (let row = 0; row < this.rows; row++) {
                for (let col = 0; col < this.columns; col++) {
                    const gem = list[index++];
                    if (!gem) {
                        throw new Error("Gem manquante lors du mélange.");
                    }
                    const rowArr = this.getRow(row);
                    rowArr[col] = gem;
                    gem.setPosition(row, col);
                }
            }

            attempts++;
        } while (!this.checkPossibleMatch() && attempts < 50);
    }

    resolveCascade(skinIds: number[]): GemPosition[][] {
        const cascades: GemPosition[][] = [];

        while (true) {
            const matches = this.validMatches();
            if (matches.length === 0) {
                break;
            }

            cascades.push(matches);
            this.removeMatches();
            this.refillGrid(skinIds);
        }

        return cascades;
    }

    initializeGridWithoutMatches(skinIds: number[]): void {
        do {
            this.initializeGrid(skinIds);
        } while (this.validMatches().length > 0 || !this.checkPossibleMatch());
    }

    private shuffleArray<T>(array: T[]): void {
        for (let i = array.length - 1; i > 0; i--) {
            const j = this.random.nextInt(i + 1);
            const ai = array[i] as T;
            const aj = array[j] as T;
            array[i] = aj;
            array[j] = ai;
        }
    }

    private getRow(row: number): (Gem | null)[] {
        const rowArr = this.gems[row];
        if (!rowArr) {
            throw new Error("Coordonnées hors de la grille.");
        }
        return rowArr;
    }

    private getSkinId(skinIds: number[], index: number): number {
        const skinId = skinIds[index];
        if (skinId === undefined) {
            throw new Error("SkinId invalide.");
        }
        return skinId;
    }

    private getGem(row: number, col: number): Gem | null {
        const rowArr = this.gems[row];
        if (!rowArr) return null;
        return rowArr[col] ?? null;
    }

    private assertInBounds(row: number, col: number): void {
        if (row < 0 || row >= this.rows || col < 0 || col >= this.columns) {
            throw new Error("Coordonnées hors de la grille.");
        }
    }
}

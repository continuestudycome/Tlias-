export type Result<T> = { code: number; msg: string; data: T }
export type PageResult<T> = { total: number; rows: T[] }


const API_URL = import.meta.env.VITE_API_URL

export async function getAPIData<T>(url: string): Promise<T> {
    const res = await fetch(`${API_URL}${url}`)
    if (!res.ok) {
        throw new Error(`HTTP ${res.status}`)
    }
    return res.json() as Promise<T>
}

export async function sendAPIData<T>(url: string, method: 'POST' | 'PUT', body: unknown): Promise<T> {
    const res = await fetch(`${API_URL}${url}`, {
        method,
        headers: { 'Content-Type': 'application/json; charset=utf-8' },
        body: JSON.stringify(body),
    })
    if (!res.ok) throw new Error(`HTTP ${res.status}`)
    return res.json() as Promise<T>
}

export async function deleteAPIData(url: string): Promise<void> {
    const res = await fetch(`${API_URL}${url}`, { method: 'DELETE' })
    if (!res.ok) throw new Error(`HTTP ${res.status}`)
}
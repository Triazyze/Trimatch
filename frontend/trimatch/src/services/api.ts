const API_URL = import.meta.env.VITE_API_URL

export async function fetchAPIData<T>(url: string): Promise<T> {
    const res = await fetch(`${API_URL}${url}`)
    if (!res.ok) {
        throw new Error(`HTTP ${res.status}`)
    }
    return res.json() as Promise<T>
}

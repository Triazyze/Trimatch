import { reactive } from 'vue'

export type ModalConfig = {
    title: string
    message?: string
    showInput?: boolean
    value?: string
    confirmText?: string
    cancelText?: string
    onConfirm: (value: string) => void | Promise<void>
}

export function useModal() {
    const modal = reactive({
        open: false,
        title: '',
        message: '',
        showInput: false,
        value: '',
        confirmText: 'Confirmer',
        cancelText: 'Annuler',
        onConfirm: (value: string) => { },
    })

    function openModal(config: ModalConfig) {
        modal.title = config.title
        modal.message = config.message ?? ''
        modal.showInput = config.showInput ?? false
        modal.value = config.value ?? ''
        modal.confirmText = config.confirmText ?? 'Confirmer'
        modal.cancelText = config.cancelText ?? 'Annuler'
        modal.onConfirm = config.onConfirm
        modal.open = true
    }

    function confirm() {
        modal.onConfirm(modal.value)
        modal.open = false
    }

    function cancel() {
        modal.open = false
    }

    return Object.assign(modal, { openModal, confirm, cancel })
}

<script lang="ts" setup>
import { ref, watch, nextTick } from 'vue'

const props = defineProps<{
  open: boolean
  title?: string
  message?: string
  showInput?: boolean
  modelValue?: string
  confirmText?: string
  cancelText?: string
}>()

const emit = defineEmits<{
  (e: 'update:open', value: boolean): void
  (e: 'update:modelValue', value: string): void
  (e: 'confirm', value: string): void
  (e: 'cancel'): void
}>()

function confirm() {
  emit('confirm', props.modelValue ?? '')
  emit('update:open', false)
}

function cancel() {
  emit('cancel')
  emit('update:open', false)
}

// Pour l'autofocus dans la modal
const inputRef = ref<HTMLInputElement | null>(null)

watch(
  () => props.open,
  async (isOpen) => {
    if (isOpen) {
      await nextTick()
      inputRef.value?.focus()
    }
  },
)
</script>

<template>
  <div v-if="open" class="fixed inset-0 z-[100] flex items-center justify-center">
    <div class="absolute inset-0 bg-black/70" @click="cancel"></div>

    <div
      class="relative w-full max-w-md rounded-2xl border border-white/20 bg-[#2e0303] p-6 shadow-2xl"
    >
      <h2 class="panel-title-lg">{{ title }}</h2>
      <p v-if="message" class="panel-text mt-2">{{ message }}</p>

      <input
        v-if="showInput"
        class="mt-4 w-full rounded-lg border border-white/10 bg-white/5 px-3 py-2 text-white"
        ref="inputRef"
        :value="modelValue ?? ''"
        @input="emit('update:modelValue', ($event.target as HTMLInputElement).value)"
      />

      <div class="mt-4 flex justify-end gap-2">
        <button class="btn-ghost" @click="cancel">{{ cancelText ?? 'Annuler' }}</button>
        <button class="btn-ghost" @click="confirm">{{ confirmText ?? 'Confirmer' }}</button>
      </div>
    </div>
  </div>
</template>

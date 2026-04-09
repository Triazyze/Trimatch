<script lang="ts" setup>
import Navbar from '../components/NavBar.vue';
</script>

<template>
  <div class="min-h-dvh flex flex-col">
    <Navbar />
    <main class="page flex flex-1 items-center">
      <section class="flex w-full flex-col items-center justify-center gap-5 md:flex-row">
        <RouterLink
          class="group flex min-h-[190px] w-full max-w-md flex-col justify-center rounded-2xl border border-cyan-300/55 bg-black/70 bg-gradient-to-br from-cyan-500/25 via-black/60 to-black/40 px-7 py-7 text-left shadow-lg shadow-black/30 backdrop-blur-sm transition hover:-translate-y-0.5 hover:border-cyan-200/80 hover:from-cyan-400/30 hover:bg-black/75"
          to="/edit"
        >
          <span class="text-3xl font-semibold text-cyan-100">Editer</span>
          <span class="mt-3 text-base text-white/80">Editer les gemmes que vous pouvez utiliser.</span>
        </RouterLink>
        <RouterLink
          class="group flex min-h-[190px] w-full max-w-md flex-col justify-center rounded-2xl border border-amber-300/55 bg-black/70 bg-gradient-to-br from-amber-500/25 via-black/60 to-black/40 px-7 py-7 text-left shadow-lg shadow-black/30 backdrop-blur-sm transition hover:-translate-y-0.5 hover:border-amber-200/80 hover:from-amber-400/30 hover:bg-black/75"
          to="/game"
        >
          <span class="text-3xl font-semibold text-amber-100">Jouer</span>
          <span class="mt-3 text-base text-white/80">Jouer avec vos gemmes customisée.</span>
        </RouterLink>
      </section>
    </main>
  </div>
</template>

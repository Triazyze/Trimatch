<template>
  <div class="min-h-screen bg-black text-white">
    <header class="border-b border-white/10">
      <div class="mx-auto flex max-w-6xl items-center justify-between px-6 py-6">
        <div>
          <p class="text-xs uppercase tracking-[0.4em] text-white/50">Prototype</p>
          <h1 class="text-3xl font-semibold tracking-wide">TriMatch</h1>
        </div>
        <div class="flex items-center gap-3 text-sm text-white/70">
          <span class="rounded-full border border-white/20 px-3 py-1">Vue + Tailwind</span>
          <span class="rounded-full border border-white/20 px-3 py-1">Gem Editor</span>
        </div>
      </div>
    </header>

    <main class="mx-auto grid max-w-6xl gap-6 px-6 py-10 lg:grid-cols-[1.2fr_0.8fr]">
      <section class="rounded-2xl border border-white/10 bg-white/5 p-6">
        <h2 class="text-xl font-semibold">Zone d'edition</h2>
        <p class="mt-2 text-sm text-white/70">
          Ici tu pourras dessiner, modifier et arranger les formes de gemmes.
        </p>
        <div class="mt-6 grid h-80 place-items-center rounded-xl border border-dashed border-white/20">
          <p class="text-sm text-white/40">Canvas / SVG a venir</p>
        </div>
      </section>

      <section class="grid gap-6">
        <div class="rounded-2xl border border-white/10 bg-white/5 p-6">
          <h2 class="text-lg font-semibold">Set actif</h2>
          <p class="mt-1 text-sm text-white/70">Base Set</p>
          <div class="mt-4 flex flex-wrap gap-2">
            <button class="rounded-lg border border-white/20 px-3 py-2 text-sm hover:border-white/40">
              Nouveau set
            </button>
            <button class="rounded-lg border border-white/20 px-3 py-2 text-sm hover:border-white/40">
              Importer
            </button>
            <button class="rounded-lg border border-white/20 px-3 py-2 text-sm hover:border-white/40">
              Sauvegarder
            </button>
          </div>
        </div>

        <div class="rounded-2xl border border-white/10 bg-white/5 p-6">
          <h2 class="text-lg font-semibold">Formes disponibles</h2>
          <ul class="mt-4 grid grid-cols-2 gap-3 text-sm text-white/70">
            <li class="rounded-lg border border-white/10 px-3 py-2">Rond</li>
            <li class="rounded-lg border border-white/10 px-3 py-2">Triangle</li>
            <li class="rounded-lg border border-white/10 px-3 py-2">Carre</li>
            <li class="rounded-lg border border-white/10 px-3 py-2">Pentagone</li>
            <li class="rounded-lg border border-white/10 px-3 py-2">Hexagone</li>
          </ul>
        </div>

        <div class="rounded-2xl border border-white/10 bg-white/5 p-6">
          <h2 class="text-lg font-semibold">Proprietes</h2>
          <div class="mt-4 grid gap-3 text-sm text-white/70">
            <div class="flex items-center justify-between rounded-lg border border-white/10 px-3 py-2">
              <span>Couleur</span>
              <span class="text-white/50">#00B3FF</span>
            </div>
            <div class="flex items-center justify-between rounded-lg border border-white/10 px-3 py-2">
              <span>Taille</span>
              <span class="text-white/50">64 px</span>
            </div>
            <div class="flex items-center justify-between rounded-lg border border-white/10 px-3 py-2">
              <span>Rotation</span>
              <span class="text-white/50">0 deg</span>
            </div>
          </div>
        </div>
      </section>
    </main>
  </div>
</template>

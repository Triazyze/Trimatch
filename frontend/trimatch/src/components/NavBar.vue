<script lang="ts" setup>

</script>

<template>
  <header class="navbar">
    <div class="navbar-inner">
      <RouterLink
        class="navbar-brand"
        to="/"
      >
        TriMatch
      </RouterLink>
      <nav class="flex items-center gap-2" aria-label="Navigation principale">
        <RouterLink
          class="nav-link"
          to="/"
        >
          Accueil
        </RouterLink>
        <RouterLink
          class="nav-link nav-link-cta"
          to="/"
        >
          Connexion / Inscription
        </RouterLink>
      </nav>
    </div>
  </header>
</template>

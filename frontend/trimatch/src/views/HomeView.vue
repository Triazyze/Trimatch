<script lang="ts" setup>
import Navbar from '../components/NavBar.vue';
</script>

<template>
  <div class="min-h-screen">
    <Navbar />
    <main class="page grid gap-4 sm:grid-cols-2">
        <RouterLink class="btn-ghost" to="/edit">Edition</RouterLink>
        <RouterLink class="btn-ghost" to="/game">Jouer</RouterLink>
    </main>
  </div>
</template>

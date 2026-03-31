// src/router/index.ts (ou ton fichier actuel)
import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import EditionView from '../views/EditorView.vue'
import GameView from '../views/GameView.vue'
import GameSettingsView from '../views/GameSettingsView.vue'
import GemmeFormView from '../views/GemSkinView.vue'
import GemmeSetView from '../views/GemSkinSetView.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', name:'menu', component: HomeView, meta: { title: 'Menu' } },
    { path: '/edit', name:'edition', component: EditionView, meta: { title: 'Édition' } },
    { path: '/game', name:'paramètres', component: GameSettingsView, meta: { title: 'Paramètres' } },
    { path: '/game/play/:id', name:'jouer', component: GameView, meta: { title: 'Jeu' } },
    { path: '/edit/gem/:id', name:'gemme-edition', component: GemmeFormView, meta: { title: 'Éditer Gemme' } },
    { path: '/edit/gemskinset/:id', name:'gemmeset-edition', component: GemmeSetView, meta: { title: 'Éditer Set de gemmes' } },
  ],
})

// Hook global
router.afterEach((to) => {
  const baseTitle = 'TriMatch'
  document.title = to.meta.title
    ? `${to.meta.title} | ${baseTitle}`
    : baseTitle
})

export default router

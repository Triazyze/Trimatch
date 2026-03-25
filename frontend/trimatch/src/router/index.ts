import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'
import EditionView from '../views/EditorView.vue'
import GameView from '../views/GameView.vue'
import GemmeFormView from '../views/GemSkinView.vue'
import GemmeSetView from '../views/GemSetView.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', name:'menu', component: HomeView },
    { path: '/edit', name:'edition', component: EditionView },
    { path: '/game', name:'jouer', component: GameView },
    { path: '/edit/gem/:id', name: 'gemme-edition', component: GemmeFormView },
    { path: '/edit/gemset/:id', name: 'gemmeset-edition', component: GemmeSetView },
  ],
})

export default router

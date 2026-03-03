/**
 * ============================================================================
 * FILE: vite.config.js
 * ============================================================================
 * File di configurazione di Vite, il build tool moderno per il frontend.
 * Definisce i plugin e le impostazioni di build.
 * 
 * Funzioni principali:
 * - Configura il plugin React per JSX
 * - Configura il plugin Tailwind CSS
 * - Imposta opzioni di build e dev server
 * 
 * @author Industriatech
 * @version 1.0
 */

import { defineConfig } from 'vite'
import react from '@vitejs/plugin-react'
import tailwindcss from '@tailwindcss/vite'

/**
 * defineConfig - Funzione helper di Vite per la configurazione
 * 
 * Fornisce type-checking e autocomplete nei file di configurazione.
 * 
 * Plugins utilizzati:
 * - react(): abilita il supporto JSX e React Refresh (HMR)
 * - tailwindcss(): abilita l'elaborazione delle classi Tailwind CSS
 * 
 * @returns {object} Configurazione Vite
 */
export default defineConfig({
  plugins: [
    react(),        // Plugin ufficiale React per Vite
    tailwindcss(),  // Plugin Tailwind CSS v4 per Vite
  ],
})

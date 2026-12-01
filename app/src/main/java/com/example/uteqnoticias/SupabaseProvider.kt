package com.example.uteqnoticias

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseProvider {
    private const val SUPABASE_URL = "https://jjfywzubunompkpnquzt.supabase.co"
    private const val SUPABASE_KEY = "sb_publishable_yXPKqNpfk9SUOq5TUbt6DA_CZ5pAdY2"

    val client = createSupabaseClient(
        supabaseUrl = SUPABASE_URL,
        supabaseKey = SUPABASE_KEY
    ) {
        install(Postgrest)
    }
}
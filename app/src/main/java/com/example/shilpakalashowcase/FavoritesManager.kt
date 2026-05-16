package com.example.shilpakalashowcase

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object FavoritesManager {

    private const val PREF = "fav_pref"
    private const val KEY = "fav_list"

    fun saveFavorites(context: Context, list: List<Sculpture>) {
        val json = Gson().toJson(list)

        context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY, json)
            .apply()
    }

    fun getFavorites(context: Context): MutableList<Sculpture> {

        val json = context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            .getString(KEY, null)

        return try {

            if (json != null) {

                val type =
                    object : TypeToken<MutableList<Sculpture>>() {}.type

                Gson().fromJson(json, type)

            } else {
                mutableListOf()
            }

        } catch (e: Exception) {

            mutableListOf()
        }
    }
}
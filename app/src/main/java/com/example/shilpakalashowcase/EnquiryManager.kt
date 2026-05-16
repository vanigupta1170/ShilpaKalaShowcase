package com.example.shilpakalashowcase

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object EnquiryManager {

    private const val PREF = "enquiry_pref"
    private const val KEY = "enquiry_list"

    // ✅ Save enquiry list
    fun saveEnquiry(context: Context, list: List<Sculpture>) {

        val json = Gson().toJson(list)

        context.getSharedPreferences(PREF, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY, json)
            .apply()
    }

    // ✅ Get enquiry list
    fun getEnquiry(context: Context): MutableList<Sculpture> {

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

            // ✅ Prevent crash if bad data exists
            mutableListOf()
        }
    }
}
package com.example.pitbixsolutions.utility

import android.util.Log
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class DateUtility {

    companion object{
        fun parseDateFormat(
            dateToFormat: String?
        ): String? {
            if (dateToFormat.isNullOrEmpty()) return null
            val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH)
            inputFormat.timeZone = TimeZone.getTimeZone("UTC")
            val outputFormat = SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH)
            outputFormat.timeZone = TimeZone.getDefault()
            var date: Date? = null
            var str: String? = null
            try {
                date = dateToFormat?.let { inputFormat.parse(it) }
                str = date?.let { outputFormat.format(it) }
            } catch (e: ParseException) {
                Log.e("ParseException", "" + e)
                e.printStackTrace()
            }
            return str
        }
    }
}
package Util

import android.content.Context
import android.content.Intent

class Util {
    companion object {
        fun openActivity(context: Context, objClass: Class<*>) {
            val objIntent = Intent(context, objClass)
            context.startActivity(objIntent)
        }
    }
}
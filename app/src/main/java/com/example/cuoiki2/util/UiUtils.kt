package com.example.cuoiki2.util

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.widget.ImageView
import coil.load
import com.example.cuoiki2.R

fun Context.dpToPx(dp: Int) = (dp * resources.displayMetrics.density).toInt()

fun ImageView.loadProductImage(imageUrl: String, colorHex: String = "#F0E8DC", cornerRadiusDp: Float = 12f) {
    val bgColor = try {
        Color.parseColor(colorHex.ifBlank { "#F0E8DC" })
    } catch (_: Exception) {
        Color.parseColor("#F0E8DC")
    }
    background = GradientDrawable().apply {
        shape = GradientDrawable.RECTANGLE
        cornerRadius = cornerRadiusDp * resources.displayMetrics.density
        setColor(bgColor)
    }
    clipToOutline = true

    if (imageUrl.isNotBlank()) {
        load(imageUrl.trim()) {
            crossfade(true)
            placeholder(R.drawable.bg_product_placeholder)
            error(R.drawable.bg_product_placeholder)
            fallback(R.drawable.bg_product_placeholder)
        }
    } else {
        setImageResource(R.drawable.bg_product_placeholder)
    }
}

fun orderStatusColors(status: String): Pair<String, String> = when (status) {
    "Chờ xác nhận" -> "#F59E0B" to "#FFF8E1"
    "Đã xác nhận"  -> "#1565C0" to "#E3F2FD"
    "Đang giao"    -> "#6A1B9A" to "#F3E5F5"
    "Đã giao"      -> "#2E7D32" to "#E8F5E9"
    "Đã hủy"       -> "#E53935" to "#FFEBEE"
    else           -> "#9E9E9E" to "#F5F5F5"
}

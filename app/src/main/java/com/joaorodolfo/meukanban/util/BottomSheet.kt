package com.joaorodolfo.meukanban.util

import android.content.Context
import android.view.LayoutInflater
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.joaorodolfo.meukanban.databinding.BottomSheetBinding

fun Context.showBottomSheet(
    titleButton: Int,
    titleDialog: Int,
    message: String,
    onClick: () -> Unit
) {
    val dialog = BottomSheetDialog(this)
    val binding = BottomSheetBinding.inflate(LayoutInflater.from(this))

    binding.textViewTitle.setText(titleDialog)
    binding.textViewMessage.text = message
    binding.buttonOk.setText(titleButton)

    binding.buttonOk.setOnClickListener {
        onClick()
        dialog.dismiss()
    }

    dialog.setContentView(binding.root)
    dialog.show()
}

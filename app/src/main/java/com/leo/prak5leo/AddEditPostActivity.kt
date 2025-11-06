package com.leo.prak5leo

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.leo.prak5leo.databinding.ActivityAddEditPostBinding

class AddEditPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditPostBinding
    private var imageUri: String? = null
    private var position = -1

    private val pickImage =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            uri?.let {
                imageUri = it.toString()
                binding.ivPreview.setImageURI(it)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val isEdit = intent.getBooleanExtra("isEdit", false)
        position = intent.getIntExtra("position", -1)

        if (isEdit) {
            binding.etCaption.setText(intent.getStringExtra("caption"))
            val img = intent.getStringExtra("imageUri")
            if (!img.isNullOrEmpty()) {
                imageUri = img
                binding.ivPreview.setImageURI(Uri.parse(img))
            }
        }

        binding.btnSelectImage.setOnClickListener {
            pickImage.launch("image/*")
        }

        binding.btnSave.setOnClickListener {
            val caption = binding.etCaption.text.toString().trim()

            if (caption.isEmpty() || imageUri == null) {
                binding.etCaption.error = "Lengkapi caption & foto!"
                return@setOnClickListener
            }

            val result = Intent().apply {
                putExtra("caption", caption)
                putExtra("imageUri", imageUri)
                putExtra("position", position)
            }

            setResult(Activity.RESULT_OK, result)
            finish()
        }
    }
}

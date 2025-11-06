package com.leo.prak5leo

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var rvPosts: RecyclerView
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var adapter: PostAdapter
    private val postList = mutableListOf<Post>()

    //  EDIT POST (Activity)
    private val editLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {

                val data = result.data!!
                val caption = data.getStringExtra("caption")!!
                val imageUri = data.getStringExtra("imageUri")!!
                val position = data.getIntExtra("position", -1)

                if (position >= 0) {
                    postList[position].caption = caption
                    postList[position].imageUri = imageUri
                    adapter.notifyItemChanged(position)
                }
            }
        }

    // OVERLAY FORM VARIABLE
    private var layoutAddPost: LinearLayout? = null
    private var ivPreviewOverlay: ImageView? = null
    private var etCaptionOverlay: EditText? = null
    private var btnSelectImageOverlay: Button? = null
    private var btnSaveOverlay: Button? = null
    private var btnCancelOverlay: Button? = null

    private var tempImageUri: String? = null

    private val pickImageOverlay = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let {
            tempImageUri = it.toString()
            ivPreviewOverlay?.setImageURI(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvPosts = findViewById(R.id.rvPosts)
        fabAdd = findViewById(R.id.fabAdd)

        //  Ambil overlay form dari XML
        layoutAddPost = findViewById(R.id.layoutAddPost)
        ivPreviewOverlay = findViewById(R.id.ivPreviewOverlay)
        etCaptionOverlay = findViewById(R.id.etCaptionOverlay)
        btnSelectImageOverlay = findViewById(R.id.btnSelectImageOverlay)
        btnSaveOverlay = findViewById(R.id.btnSaveOverlay)
        btnCancelOverlay = findViewById(R.id.btnCancelOverlay)

        loadProfileStories()

        adapter = PostAdapter(
            postList,
            onEditClick = { position ->
                val post = postList[position]
                val intent = Intent(this, AddEditPostActivity::class.java).apply {
                    putExtra("isEdit", true)
                    putExtra("position", position)
                    putExtra("caption", post.caption)
                    putExtra("imageUri", post.imageUri)
                }
                editLauncher.launch(intent)
            },
            onDeleteClick = { position ->
                postList.removeAt(position)
                adapter.notifyItemRemoved(position)
            }
        )

        rvPosts.layoutManager = LinearLayoutManager(this)
        rvPosts.adapter = adapter

        addSamplePosts()

        //  TOMBOL + → buka overlay (BUKAN bottomsheet)
        fabAdd.setOnClickListener {
            layoutAddPost?.visibility = View.VISIBLE
        }

        //  PILIH GAMBAR di overlay
        btnSelectImageOverlay?.setOnClickListener {
            pickImageOverlay.launch("image/*")
        }

        //  SIMPAN POST BARU dari overlay
        btnSaveOverlay?.setOnClickListener {

            val caption = etCaptionOverlay?.text.toString().trim()

            if (caption.isEmpty() || tempImageUri == null) {
                etCaptionOverlay?.error = "Isi caption dan pilih gambar!"
                return@setOnClickListener
            }

            val newPost = Post(
                caption = caption,
                imageUri = tempImageUri!!,
                username = "user_baru"
            )

            postList.add(0, newPost)
            adapter.notifyItemInserted(0)
            rvPosts.scrollToPosition(0)

            //  reset overlay
            etCaptionOverlay?.setText("")
            ivPreviewOverlay?.setImageURI(null)
            tempImageUri = null

            layoutAddPost?.visibility = View.GONE
        }

        //  BATAL overlay
        btnCancelOverlay?.setOnClickListener {
            layoutAddPost?.visibility = View.GONE
        }
    }

    //  STORY PROFIL BAGIAN ATAS
    private fun loadProfileStories() {
        val container = findViewById<LinearLayout>(R.id.llProfileContainer)

        val users = listOf(
            Pair(R.drawable.sample1, "Leo_"),
            Pair(R.drawable.sample2, "Bayu111"),
            Pair(R.drawable.sample3, "Filya12_"),
            Pair(R.drawable.sample4, "Ahmadddd"),
            Pair(R.drawable.sample5, "Vincent"),
            Pair(R.drawable.sample6, "Stevennnn_")
        )

        for ((img, username) in users) {

            val layout = LinearLayout(this)
            layout.orientation = LinearLayout.VERTICAL
            layout.gravity = Gravity.CENTER
            layout.setPadding(20, 0, 20, 0)

            val iv = ImageView(this)
            val size = LinearLayout.LayoutParams(150, 150)
            iv.layoutParams = size
            iv.setImageResource(img)
            iv.background = resources.getDrawable(R.drawable.circle_bg, null)
            iv.scaleType = ImageView.ScaleType.CENTER_CROP
            iv.clipToOutline = true

            val tv = TextView(this)
            tv.text = username
            tv.gravity = Gravity.CENTER
            tv.setTextColor(Color.BLACK)

            layout.addView(iv)
            layout.addView(tv)

            container.addView(layout)
        }
    }

    //  SAMPLE POST
    private fun addSamplePosts() {

        val samples = listOf(
            Post(
                caption = "Bugatti adalah mobil super cepat dengan desain mewah dan performa luar biasa.",
                imageUri = getUri(R.drawable.sample1),
                username = "Leo_"
            ),
            Post(
                caption = "Mustang dikenal sebagai mobil legendaris yang memadukan kekuatan dan gaya klasik Amerika.",
                imageUri = getUri(R.drawable.sample2),
                username = "Bayu111"
            ),
            Post(
                caption = "Sport car dirancang untuk kecepatan tinggi, akselerasi cepat, dan sensasi berkendara yang menantang.",
                imageUri = getUri(R.drawable.sample3),
                username = "Filya12_"
            ),
            Post(
                caption = "BMW terkenal dengan kenyamanan, teknologi canggih, dan performa mesin yang presisi.",
                imageUri = getUri(R.drawable.sample4),
                username = "Ahmadddd"
            ),
            Post(
                caption = "Aston Martin menghadirkan kemewahan elegan dengan gaya khas mobil sport Inggris.",
                imageUri = getUri(R.drawable.sample5),
                username = "Vincent"
            ),
            Post(
                caption = "Lamborghini identik dengan desain agresif dan tenaga luar biasa di jalanan.",
                imageUri = getUri(R.drawable.sample6),
                username = "Stevennnn_"
            )
        )

        postList.addAll(samples)
        adapter.notifyDataSetChanged()
    }

    private fun getUri(id: Int): String =
        Uri.parse("android.resource://$packageName/$id").toString()
}

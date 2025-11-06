package com.prak5.postes5_379

import android.app.Dialog
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity(), PostAdapter.OnPostActionListener {

    private lateinit var rvStories: RecyclerView
    private lateinit var rvPosts: RecyclerView
    private lateinit var storyAdapter: StoryAdapter
    private lateinit var postAdapter: PostAdapter
    private val storyList = mutableListOf<Story>()
    private val postList = mutableListOf<Post>()
    private lateinit var fabAddPost: FloatingActionButton
    private var selectedImage = R.drawable.ic_launcher_background
    private var postIdCounter = 4

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        rvStories = findViewById(R.id.rvStories)
        rvPosts = findViewById(R.id.rvPosts)
        fabAddPost = findViewById(R.id.fabAddPost)

        loadDummyStories()
        storyAdapter = StoryAdapter(storyList)
        rvStories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvStories.adapter = storyAdapter

        loadDummyPosts()
        postAdapter = PostAdapter(postList, this)
        rvPosts.layoutManager = LinearLayoutManager(this)
        rvPosts.adapter = postAdapter

        fabAddPost.setOnClickListener {
            showAddPostDialog(null, -1, false)
        }
    }

    private fun loadDummyStories() {
        storyList.add(Story(1, "Rami", R.drawable.s1))
        storyList.add(Story(2, "Ahyoen", R.drawable.s2))
        storyList.add(Story(3, "Ruka", R.drawable.s3))
        storyList.add(Story(4, "Rora", R.drawable.s4))
        storyList.add(Story(5, "Asa", R.drawable.s5))
    }

    private fun loadDummyPosts() {
        postList.add(Post(1, "Rami", "Liburan ke pantai ",
            R.drawable.s1, R.drawable.p1))
        postList.add(Post(2, "Ahyoen", "Hari yang menyenangkan!",
            R.drawable.s2, R.drawable.p2))
        postList.add(Post(3, "Ruka", "Edukasi belajar dance ",
            R.drawable.s3, R.drawable.p3))
        postList.add(Post(4, "Rora", "hmm ",
            R.drawable.s4, R.drawable.p4))
        postList.add(Post(5, "Asa", "Sedang Mekan.. yummy ",
            R.drawable.s5, R.drawable.p5))
    }

    private fun showAddPostDialog(editPost: Post?, position: Int, isEdit: Boolean) {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.dialog_add_post)
        dialog.window?.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)

        val etUsername = dialog.findViewById<EditText>(R.id.etUsername)
        val etCaption = dialog.findViewById<EditText>(R.id.etCaption)
        val btnAddImage = dialog.findViewById<Button>(R.id.btnAddImage)
        val cvPreview = dialog.findViewById<CardView>(R.id.cvPreview)
        val ivPreview = dialog.findViewById<ImageView>(R.id.ivPreview)
        val btnSave = dialog.findViewById<Button>(R.id.btnSave)

        if (isEdit && editPost != null) {
            etUsername.setText(editPost.username)
            etCaption.setText(editPost.caption)
            selectedImage = editPost.postImage
            ivPreview.setImageResource(selectedImage)
            cvPreview.visibility = View.VISIBLE
        } else {
            cvPreview.visibility = View.GONE
        }

        btnAddImage.setOnClickListener {
            selectedImage = R.drawable.ic_launcher_background
            ivPreview.setImageResource(selectedImage)
            cvPreview.visibility = View.VISIBLE
            Toast.makeText(this, "Gambar dipilih", Toast.LENGTH_SHORT).show()
        }

        btnSave.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val caption = etCaption.text.toString().trim()

            if (username.isEmpty()) {
                Toast.makeText(this, "Username tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (isEdit && editPost != null) {
                editPost.username = username
                editPost.caption = caption
                editPost.postImage = selectedImage
                postAdapter.notifyItemChanged(position)
                Toast.makeText(this, "Post diperbarui", Toast.LENGTH_SHORT).show()
            } else {
                val newPost = Post(postIdCounter++, username, caption,
                    R.drawable.ic_launcher_background, selectedImage)
                postList.add(0, newPost)
                postAdapter.notifyItemInserted(0)
                rvPosts.smoothScrollToPosition(0)
                Toast.makeText(this, "Post ditambahkan", Toast.LENGTH_SHORT).show()
            }

            dialog.dismiss()
            selectedImage = R.drawable.ic_launcher_background
        }

        dialog.show()
    }

    override fun onEdit(post: Post, position: Int) {
        showAddPostDialog(post, position, true)
    }

    override fun onDelete(position: Int) {
        if (position in postList.indices) {
            postList.removeAt(position)
            postAdapter.notifyItemRemoved(position)
            postAdapter.notifyItemRangeChanged(position, postList.size)
        }
    }
}
package com.prak5.postes5_379

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class PostAdapter(
    private val postList: MutableList<Post>,
    private val listener: OnPostActionListener
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    interface OnPostActionListener {
        fun onEdit(post: Post, position: Int)
        fun onDelete(position: Int)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = postList[position]
        holder.tvUsername.text = post.username
        holder.tvCaption.text = post.caption
        holder.ivProfile.setImageResource(post.profileImage)
        holder.ivPostImage.setImageResource(post.postImage)

        holder.ivMenu.setOnClickListener {
            showPostMenu(it, post, holder.adapterPosition)
        }
    }

    private fun showPostMenu(view: View, post: Post, position: Int) {
        val options = arrayOf("Edit Post", "Hapus ${post.username}")

        AlertDialog.Builder(view.context)
            .setItems(options) { _, which ->
                when (which) {
                    0 -> listener.onEdit(post, position)
                    1 -> {
                        AlertDialog.Builder(view.context)
                            .setTitle("Hapus Post?")
                            .setMessage("Apakah Anda yakin ingin menghapus postingan ini?")
                            .setPositiveButton("Hapus") { _, _ ->
                                listener.onDelete(position)
                                Toast.makeText(view.context, "Post dihapus", Toast.LENGTH_SHORT).show()
                            }
                            .setNegativeButton("Batal", null)
                            .show()
                    }
                }
            }
            .show()
    }

    override fun getItemCount(): Int = postList.size

    class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivProfile: ImageView = itemView.findViewById(R.id.ivPostProfile)
        val ivPostImage: ImageView = itemView.findViewById(R.id.ivPostImage)
        val ivMenu: ImageView = itemView.findViewById(R.id.ivPostMenu)
        val tvUsername: TextView = itemView.findViewById(R.id.tvPostUsername)
        val tvCaption: TextView = itemView.findViewById(R.id.tvPostCaption)
    }
}
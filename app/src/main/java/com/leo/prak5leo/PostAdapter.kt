package com.leo.prak5leo

import android.net.Uri
import android.view.LayoutInflater
import android.view.MenuInflater
import android.view.MenuItem
import android.view.ViewGroup
import android.widget.PopupMenu
import androidx.recyclerview.widget.RecyclerView
import com.leo.prak5leo.databinding.ItemPostBinding

class PostAdapter(
    private val posts: List<Post>,
    private val onEditClick: (Int) -> Unit,
    private val onDeleteClick: (Int) -> Unit
) : RecyclerView.Adapter<PostAdapter.PostViewHolder>() {

    inner class PostViewHolder(val binding: ItemPostBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val post = posts[position]

        with(holder.binding) {
            ivProfile.setImageResource(R.drawable.sample1)
            tvUsername.text = post.username
            tvCaption.text = post.caption
            ivPost.setImageURI(Uri.parse(post.imageUri))

            btnMore.setOnClickListener { view ->
                val popup = PopupMenu(view.context, view)
                popup.menuInflater.inflate(R.menu.menu_post_item, popup.menu)

                popup.setOnMenuItemClickListener { item: MenuItem ->
                    when (item.itemId) {
                        R.id.action_edit -> onEditClick(position)
                        R.id.action_delete -> onDeleteClick(position)
                    }
                    true
                }

                popup.show()
            }
        }
    }

    override fun getItemCount(): Int = posts.size
}

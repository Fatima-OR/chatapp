package com.example.chatapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import java.text.SimpleDateFormat
import java.util.Locale

class MessageAdapter(private val messages: List<Message>) :
    RecyclerView.Adapter<MessageAdapter.MessageViewHolder>() {

    companion object {
        private const val VIEW_TYPE_MY_MESSAGE = 1
        private const val VIEW_TYPE_OTHER_MESSAGE = 2
    }

    override fun getItemViewType(position: Int): Int {
        val message = messages[position]
        val currentUserId = FirebaseAuth.getInstance().currentUser?.uid
        return if (message.senderId == currentUserId) {
            VIEW_TYPE_MY_MESSAGE
        } else {
            VIEW_TYPE_OTHER_MESSAGE
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MessageViewHolder {
        val layoutId = if (viewType == VIEW_TYPE_MY_MESSAGE) {
            android.R.layout.simple_list_item_1 // Using a simple layout for demo, ideally custom layout
        } else {
            android.R.layout.simple_list_item_2 // Using a simple layout for demo, ideally custom layout
        }
        // Since we don't have custom layouts yet, I will inflate a generic one and adjust in bind
        // But for better UX, we should create item_message.xml later.
        // For now let's create a simple ViewHolder that can handle basic text.
        // Wait, I should probably create the layout resource first.
        // But I can't create resources easily without knowing the file structure perfectly.
        // I'll stick to simple_list_item_2 for both for now to show text and subtext.
        
        val view = LayoutInflater.from(parent.context)
            .inflate(android.R.layout.simple_list_item_2, parent, false)
        return MessageViewHolder(view)
    }

    override fun onBindViewHolder(holder: MessageViewHolder, position: Int) {
        val message = messages[position]
        holder.bind(message)
    }

    override fun getItemCount(): Int = messages.size

    class MessageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val text1: TextView = itemView.findViewById(android.R.id.text1)
        private val text2: TextView = itemView.findViewById(android.R.id.text2)

        fun bind(message: Message) {
            text1.text = message.text
            val dateFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
            val time = dateFormat.format(message.timestamp.toDate())
            text2.text = "${message.senderName} • $time"
        }
    }
}

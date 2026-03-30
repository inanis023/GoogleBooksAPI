package com.example.googlebooksapi

import androidx.recyclerview.widget.RecyclerView
import com.example.googlebooksapi.databinding.ListItemLayoutBinding

class BookViewHolder (val binding: ListItemLayoutBinding) :
    RecyclerView.ViewHolder(binding.root) {

        private lateinit var currentBook: Book

    fun bindBook(book: Book) {
        currentBook = book
        binding.titleTextview.text = currentBook.title
        binding.subtitleTextview.text = currentBook.subtitle

    }
}

package com.example.bookloop

import android.os.Bundle
import android.view.*
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.bookloop.databinding.FragmentMyBooksBinding

class MyBooksFragment : Fragment() {

 lateinit var binding: FragmentMyBooksBinding

    lateinit var adapter: ArrayAdapter<String>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentMyBooksBinding.inflate(inflater, container, false)

        adapter = ArrayAdapter(
            requireContext(), android.R.layout.simple_list_item_1, Category.books
        )
        binding.lvBooks.adapter = adapter
        registerForContextMenu(binding.lvBooks)

        return binding.root
    }

    override fun onCreateContextMenu(
        menu: ContextMenu, v: View, menuInfo: ContextMenu.ContextMenuInfo?
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        requireActivity().menuInflater.inflate(R.menu.context_menu, menu)
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        val info = item.menuInfo as AdapterView.AdapterContextMenuInfo

        return when (item.itemId) {
            R.id.delete_book -> {
                Category.books.removeAt(info.position)
                adapter.notifyDataSetChanged()
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }
}
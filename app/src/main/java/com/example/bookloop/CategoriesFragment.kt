package com.example.bookloop

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.example.bookloop.databinding.FragmentCategoriesBinding
import com.example.bookloop.databinding.ItemRowBinding

class CategoriesFragment : Fragment() {

   lateinit var binding: FragmentCategoriesBinding


    override fun onCreateView( inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentCategoriesBinding.inflate(inflater, container, false)

        val adapter = object : ArrayAdapter<Category>(requireContext(), 0, Category.items) {

            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val row = if (convertView == null)
                    ItemRowBinding.inflate(layoutInflater, parent, false)
                else ItemRowBinding.bind(convertView)

                val item = Category.items[position]
                row.ivImage.setImageResource(item.image)
                row.tvName.text = item.title
                row.tvInfo.text = "${item.category} • ${item.condition}\n${item.description}"

                return row.root
            }
        }

        binding.lvCategories.adapter = adapter

        return binding.root
    }


}
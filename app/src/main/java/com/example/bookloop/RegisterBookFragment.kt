package com.example.bookloop

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.PopupMenu
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import com.example.bookloop.databinding.FragmentRegisterBookBinding
import java.util.Calendar


class RegisterBookFragment : Fragment() {

    lateinit var binding: FragmentRegisterBookBinding
     var selectedImageUri: Uri? = null
     var selectedDate: String? = null
     val imagePicker =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->

            if (uri != null) {
                selectedImageUri = uri
                binding.ivBookCover.setImageURI(uri)
            }
        }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentRegisterBookBinding.inflate(inflater, container, false)
        setupCategorySpinner()
        setupImagePicker()
        setupOldImagePicker()
        setupDatePicker()
        restoreSavedData(savedInstanceState)
        binding.btnRegisterBook.setOnClickListener {
            registerBook()
        }
        binding.btnMore.setOnClickListener { showPopupMenu(it) }

        return binding.root
    }
    private fun setupCategorySpinner() {
        val categories = resources.getStringArray(R.array.reg_categories)
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, categories)

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        binding.spCategory.adapter = adapter
    }

    private fun setupImagePicker() {

        binding.btnChooseImage.setOnClickListener {
            imagePicker.launch("image/*")
        }
    }
    private fun setupOldImagePicker() {
        binding.btnChooseImageOld.setOnClickListener {
            val intent = Intent(Intent.ACTION_GET_CONTENT)
            intent.type = "image/*"
            startActivityForResult(intent, 100)
        }
    }
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == Activity.RESULT_OK) {

            val uri = data?.data

            if (uri != null && binding != null) {
                selectedImageUri = uri
                binding.ivBookCover.setImageURI(uri)
            }
        }
    }

    private fun setupDatePicker() {

        binding.btnSelectDate.setOnClickListener {

            val calendar = Calendar.getInstance()

            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(requireContext(),
                { _, selectedYear, selectedMonth, selectedDay ->

                    selectedDate = "$selectedDay/${selectedMonth + 1}/$selectedYear"

                    binding.btnSelectDate.text = selectedDate },
                year,
                month,
                day
            )

            datePicker.show()
        }
    }
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        selectedImageUri?.let {
            outState.putString("book_image_uri", it.toString())
        }
        selectedDate?.let {
            outState.putString("selected_date", it)
        }
    }
    private fun restoreSavedData(savedInstanceState: Bundle?) {

        if (savedInstanceState == null) return
        val savedImage = savedInstanceState.getString("book_image_uri")
        if (savedImage != null) {
            selectedImageUri = Uri.parse(savedImage)
            binding.ivBookCover.setImageURI(selectedImageUri)
        }
        selectedDate = savedInstanceState.getString("selected_date").toString()
        if (selectedDate != null) {
            binding.btnSelectDate.text = selectedDate
        }
    }
    private fun registerBook() {

        val title = binding.etBookTitle.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()
        val condition = if (binding.rbNew.isChecked) "New" else "Used"
        val category = binding.spCategory.selectedItem.toString()
        if (title.isEmpty()) {
            binding.etBookTitle.error = "Please enter book title"
            return
        }

        if (binding.spCategory.selectedItemPosition == 0) {
            Toast.makeText(requireContext(), "Please select a book category", Toast.LENGTH_SHORT).show()
            return
        }

        val conditionId = binding.rgCondition.checkedRadioButtonId

        if (conditionId == -1) {
            Toast.makeText(
                requireContext(),
                "Please select book condition",
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        if (selectedDate == null) {
            Toast.makeText(
                requireContext(),
                "Please select available date",
                Toast.LENGTH_SHORT
            ).show()
            return
        }
        Toast.makeText(
            requireContext(),
            "Book registered successfully!",
            Toast.LENGTH_LONG
        ).show()

        Category.books.add("$title\n$category - $condition\n$description")

        binding.progressBar.visibility = View.VISIBLE
        binding.btnRegisterBook.isEnabled = false
        binding.root.postDelayed({
            if (isAdded) {
                (requireActivity() as MainActivity)
                    .binding.bottomNavigation.selectedItemId = R.id.nav_my_book
            }
        }, 1500)
    }
    private fun showPopupMenu(button: View) {
        val popup = PopupMenu(requireContext(), button)
        popup.menuInflater.inflate(R.menu.popup_menu, popup.menu)

        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.clear_form -> {
                    binding.etBookTitle.text.clear()
                    binding.etDescription.text.clear()
                    binding.spCategory.setSelection(0)
                    binding.rgCondition.clearCheck()
                    binding.rgSharingType.clearCheck()
                    binding.cbAgreement.isChecked = false
                    binding.btnSelectDate.text = "Select Availability Date"
                    selectedDate = null
                    true
                }
                R.id.clear_image -> {
                    binding.ivBookCover.setImageResource(R.drawable.ic_launcher_foreground)
                    selectedImageUri = null
                    true
                }
                else -> false
            }
        }
        popup.show()
    }

}
package com.example.pract21

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.gson.Gson

class FragmentCurrency : Fragment() {

    private lateinit var spinner_currency: Spinner
    private lateinit var etRate: EditText
    private lateinit var btnSave: Button
    private lateinit var btnView: Button
    private lateinit var btnBack: Button
    private val gson = Gson()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_currency, container, false)

        spinner_currency = view.findViewById(R.id.spinner_currency)
        etRate = view.findViewById(R.id.et_rate)
        btnSave = view.findViewById(R.id.btn_save)
        btnView = view.findViewById(R.id.btn_view)
        btnBack = view.findViewById(R.id.btn_back)

        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        btnSave.setOnClickListener {
            saveCurrencyRecord()
        }

        btnView.setOnClickListener {
            (requireActivity() as MainActivity).navigateToFragment(FragmentView(), true)
        }
        val adapter = ArrayAdapter.createFromResource(requireContext(), R.array.shapes, android.R.layout.simple_spinner_item)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner_currency.adapter = adapter
        return view
    }

    private fun saveCurrencyRecord() {
        val currencyCode = spinner_currency.selectedItem.toString().trim().uppercase()
        val rateText = etRate.text.toString().trim()

        if (currencyCode.isEmpty() || rateText.isEmpty()) {
            Toast.makeText(requireContext(), R.string.toast_empty_fields, Toast.LENGTH_SHORT).show()
            return
        }

        val rate = try {
            rateText.toDouble()
        } catch (e: NumberFormatException) {
            Toast.makeText(requireContext(), R.string.toast_invalid_rate, Toast.LENGTH_SHORT).show()
            return
        }

        // Создаем новую запись
        val newRecord = CurrencyRecord(currencyCode = currencyCode, rate = rate)

        // Получаем текущие записи
        val records = getSavedRecords()

        // Добавляем новую запись
        records.add(newRecord)

        // Сохраняем обновленный список
        saveRecords(records)

        // Очищаем поля
        etRate.text.clear()

        Toast.makeText(requireContext(), R.string.toast_saved, Toast.LENGTH_SHORT).show()
    }

    private fun getSavedRecords(): MutableList<CurrencyRecord> {
        val sharedPref = requireActivity().getSharedPreferences("currency_diary", Context.MODE_PRIVATE)
        val recordsJson = sharedPref.getString("currency_records", "[]") ?: "[]"

        // Простое преобразование JSON в список без TypeToken
        val array = gson.fromJson(recordsJson, Array<CurrencyRecord>::class.java)
        return array?.toMutableList() ?: mutableListOf()
    }

    private fun saveRecords(records: List<CurrencyRecord>) {
        val sharedPref = requireActivity().getSharedPreferences("currency_diary", Context.MODE_PRIVATE)
        val editor = sharedPref.edit()

        // Простое преобразование списка в JSON
        val recordsJson = gson.toJson(records)
        editor.putString("currency_records", recordsJson)
        editor.apply()
    }
}
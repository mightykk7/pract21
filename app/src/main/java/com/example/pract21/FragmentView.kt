package com.example.pract21

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.gson.Gson
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class FragmentView : Fragment() {

    private lateinit var tvRecords: TextView
    private lateinit var btnBack: Button
    private val gson = Gson()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_view, container, false)

        tvRecords = view.findViewById(R.id.tv_records)
        btnBack = view.findViewById(R.id.btn_back)

        displayRecords()

        btnBack.setOnClickListener {
            requireActivity().supportFragmentManager.popBackStack()
        }

        return view
    }

    private fun displayRecords() {
        val records = getSavedRecords()

        if (records.isEmpty()) {
            tvRecords.text = getString(R.string.no_records)
            return
        }

        val dateFormat = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault())
        val stringBuilder = StringBuilder()

        // Сортируем по дате (новые сверху) и выводим
        records.sortedByDescending { it.date }.forEach { record ->
            val dateString = dateFormat.format(Date(record.date))
            stringBuilder.append("${record.currencyCode}: ${record.rate} RUB\n")
            stringBuilder.append("Дата: $dateString\n")
            stringBuilder.append("---\n")
        }

        tvRecords.text = stringBuilder.toString()
    }

    private fun getSavedRecords(): List<CurrencyRecord> {
        val sharedPref = requireActivity().getSharedPreferences("currency_diary", Context.MODE_PRIVATE)
        val recordsJson = sharedPref.getString("currency_records", "[]") ?: "[]"

        // Простое преобразование JSON в массив, затем в список
        val array = gson.fromJson(recordsJson, Array<CurrencyRecord>::class.java)
        return array?.toList() ?: emptyList()
    }
}
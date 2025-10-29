package com.example.pract21

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

class FragmentAuth : Fragment() {

    private lateinit var etUsername: EditText
    private lateinit var btnLogin: Button

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_auth, container, false)

        etUsername = view.findViewById(R.id.et_username)
        btnLogin = view.findViewById(R.id.btn_login)

        btnLogin.setOnClickListener {
            val username = etUsername.text.toString().trim()

            if (username.isEmpty()) {
                Toast.makeText(requireContext(), R.string.toast_empty_name, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Сохраняем пользователя в SharedPreferences
            saveUser(username)

            // Переходим к фрагменту ввода валют
            (requireActivity() as MainActivity).navigateToFragment(FragmentCurrency(), false)
        }

        return view
    }

    private fun saveUser(username: String) {
        val sharedPref = requireActivity().getSharedPreferences("currency_diary", Context.MODE_PRIVATE)
        val editor = sharedPref.edit()
        editor.putString("current_user", username)
        editor.apply()
    }
}
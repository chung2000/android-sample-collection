package com.github.jetbrains.rssreader.mynavigationdrawerapplication.ui.etc

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.github.jetbrains.rssreader.mynavigationdrawerapplication.databinding.FragmentEtcBinding

class EtcFragment : Fragment() {

    private var _binding : FragmentEtcBinding? = null

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val etcViewModel = ViewModelProvider(this).get(EtcViewModel::class.java)

        _binding = FragmentEtcBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val textView: TextView = binding.textEtc
        etcViewModel.text.observe(viewLifecycleOwner){
            textView.text = it
        }

        //return super.onCreateView(inflater, container, savedInstanceState)
        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
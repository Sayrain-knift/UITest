package com.example.uitest.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.uitest.databinding.UpFragmentBinding

class UpFragment : Fragment() {
    private var upBinding: UpFragmentBinding? = null
    private val binding get() = upBinding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        upBinding= UpFragmentBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onDestroy() {
        super.onDestroy()
        upBinding =null
    }
}
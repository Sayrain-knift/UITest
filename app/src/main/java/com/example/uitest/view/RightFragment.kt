package com.example.uitest.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.uitest.databinding.RightFragmentBinding

class RightFragment : Fragment(){
    private var rightBinding : RightFragmentBinding ?= null
    private val binding get() = rightBinding!!
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        rightBinding = RightFragmentBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onDestroy() {
        super.onDestroy()
        rightBinding =null
    }
}
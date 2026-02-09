package com.example.uitest.view

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.example.uitest.R
import com.example.uitest.databinding.LeftFragmentBinding
import com.example.uitest.ui.MainActivity
import com.example.uitest.widget.CameraDirectionView

class LeftFragment : Fragment() {
    private var leftBinding: LeftFragmentBinding? = null
    private val binding get() = leftBinding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        leftBinding = LeftFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.start.setOnClickListener {
            enterParkingMode()
            binding.start.isEnabled = false
            val rightFragment =
                parentFragmentManager.findFragmentById(R.id.rightScope) as? RightFragment
            rightFragment?.startRearCamera()
        }

        binding.callback.setOnClickListener {
            val intent = Intent(context, MainActivity::class.java)
            startActivity(intent)
        }

        // Default to center; handle direction change here if you need business logic later
        binding.cameraDirection.setDirection(CameraDirectionView.Direction.CENTER)
        binding.cameraDirection.onDirectionChanged = { _ ->
            // handle direction change if needed
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        leftBinding = null
    }

    private fun enterParkingMode() {
        binding.start.isVisible = true
        binding.textStart.isVisible = true
        binding.feedback2.isVisible = true
        binding.tutorial.isVisible = false
        binding.callback.isVisible = false
        binding.cameraDirection.isVisible = false
    }
}

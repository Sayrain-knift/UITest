package com.example.uitest.view

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.R
import androidx.fragment.app.Fragment
import com.example.uitest.databinding.LeftFragmentBinding
import com.example.uitest.ui.MainActivity

class LeftFragment : Fragment() {
    private var leftBinding : LeftFragmentBinding ?= null
    private val binding get() = leftBinding!!
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        leftBinding = LeftFragmentBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //返回主界面
        leftBinding?.callback?.setOnClickListener {
            val intent = Intent(context, MainActivity::class.java)
            startActivity(intent)
        }
        //默认选中居中
        setSelected(left = false, center = true,right = false)

        val selectLeft = View.OnClickListener{setSelected(true,false,false)}
        val selectCenter = View.OnClickListener{setSelected(false,true,false)}
        val selectRight = View.OnClickListener{setSelected(false,false,true)}

        binding.left.setOnClickListener(selectLeft)
        binding.imgLeft.setOnClickListener(selectLeft)
        binding.textLeft.setOnClickListener(selectLeft)

        binding.center.setOnClickListener(selectCenter)
        binding.imgCenter.setOnClickListener(selectCenter)
        binding.textCenter.setOnClickListener(selectCenter)

        binding.right.setOnClickListener(selectRight)
        binding.imgRight.setOnClickListener(selectRight)
        binding.textRight.setOnClickListener(selectRight)


        /*        //居中选中与否
                leftBinding?.center?.setOnClickListener {
                    val selected = !binding.center.isSelected
                    binding.center.isSelected = selected
                    binding.imgCenter.isSelected = selected
                    binding.textCenter.isSelected = selected
                }

                //靠左选中与否
                leftBinding?.left?.setOnClickListener {
                    val selected = !binding.left.isSelected
                    binding.left.isSelected = selected
                    binding.imgLeft.isSelected = selected
                    binding.textLeft.isSelected = selected
                }
                //靠右选中与否
                leftBinding?.right?.setOnClickListener {
                    val selected = !binding.right.isSelected
                    binding.right.isSelected = selected
                    binding.imgRight.isSelected = selected
                    binding.textRight.isSelected = selected
                }*/
    }

    override fun onDestroy() {
        super.onDestroy()
        leftBinding = null
    }

    private fun setSelected(left: Boolean,center: Boolean,right: Boolean){
        binding.left.isSelected=left
        binding.imgLeft.isSelected=left
        binding.textLeft.isSelected=left

        binding.center.isSelected=center
        binding.imgCenter.isSelected=center
        binding.textCenter.isSelected=center

        binding.right.isSelected=right
        binding.imgRight.isSelected=right
        binding.textRight.isSelected=right
    }
}
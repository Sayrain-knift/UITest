package com.example.uitest.view


import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.uitest.R
import com.example.uitest.databinding.DownFragmentBinding
import com.example.uitest.ui.SecondActivity

class DownFragment: Fragment() {
    private var downBinding : DownFragmentBinding ?= null
    private val binding get() = downBinding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        downBinding = DownFragmentBinding.inflate(inflater,container,false)
        return binding.root
    }
    private var feedbackDialog: Dialog?=null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 处理“泊车辅助”点击
        //初始化自定义控件
        binding.btnParking.apply {
            //设置点击跳转
            setOnClickListener {
                val intent = Intent(context, SecondActivity::class.java)
                context.startActivity(intent)
            }
        }

        // 处理“反馈”点击
        binding.btnFeedback.setOnClickListener {
            // 如果对话框正在显示，则关闭它（实现 Toggle 效果）
            if (feedbackDialog?.isShowing == true) {
                feedbackDialog?.dismiss()
                return@setOnClickListener
            }

            //创建对话框
            val dialog = Dialog(requireContext(), android.R.style.Theme_Translucent_NoTitleBar)
            dialog.setContentView(com.example.uitest.R.layout.dialog_feedback)
            dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

            val window = dialog.window
            if(window != null){
                val lp = window.attributes
                lp.gravity = Gravity.TOP or Gravity.START
                lp.width = android.view.WindowManager.LayoutParams.WRAP_CONTENT
                lp.height = android.view.WindowManager.LayoutParams.WRAP_CONTENT

                lp.x = 100
                lp.y=152
                
                // 1. 去除背景变暗 (Dim) 效果
                window.clearFlags(android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND)

                // 2. 允许点击对话框外部的区域时，事件能穿透到底层
                window.addFlags(android.view.WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE)

                // 3. 确保窗口完全透明
                window.attributes = lp
            }

            dialog.show()
            // 保存全局引用
            feedbackDialog = dialog
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        feedbackDialog?.dismiss()
        feedbackDialog =null
        downBinding = null
    }
}
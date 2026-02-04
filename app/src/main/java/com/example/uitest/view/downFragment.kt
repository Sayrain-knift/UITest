package com.example.uitest.view

import android.R
import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.fragment.app.Fragment
import com.example.uitest.databinding.DownFragmentBinding

class downFragment: Fragment() {
    private var downBinding: DownFragmentBinding?=null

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
        binding.toSecond.setOnClickListener {
            val intent = Intent(context,com.example.uitest.ui.SecondActivity::class.java)
            startActivity(intent)
        }

        // 处理“反馈”点击
        binding.feedback1.setOnClickListener {
            //再次点击关闭卡片的逻辑
            val current = feedbackDialog
            if(current?.isShowing ==true){
                current.dismiss()
                feedbackDialog =null
                return@setOnClickListener
            }

            //创建对话框
            val dialog = Dialog(requireContext())
            dialog.setContentView(com.example.uitest.R.layout.dialog_feedback)
            dialog.window?.setBackgroundDrawableResource(R.color.transparent)

            val window = dialog.window
            if(window != null){
                val lp = window.attributes
                lp.gravity = Gravity.TOP or Gravity.START

                lp.x = 100
                lp.y=152

                window.attributes = lp
            }
            //穿透模式
            //1.去除背景变暗效果
            window?.clearFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND)
            //2.允许点击对话框外部的区域时，事件能穿透到底层
            window?.addFlags(WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE)

            //任何原因清空关闭都取消引用
            dialog.setOnDismissListener { feedbackDialog =null}

            feedbackDialog =dialog
            dialog.show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        feedbackDialog?.dismiss()
        feedbackDialog =null
        downBinding = null
    }
}
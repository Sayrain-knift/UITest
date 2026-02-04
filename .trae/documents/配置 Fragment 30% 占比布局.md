# 针对平板设备配置 30/70 比例布局

## 1. 屏幕方向配置 (AndroidManifest.xml)
- 将 `MainActivity` 的 `android:screenOrientation` 设置为 `landscape`（横屏），以适应平板常见的显示方式。

## 2. 修改主布局 (activity_main.xml)
- 在 [activity_main.xml](file:///d:/Android_project/UITest/app/src/main/res/layout/activity_main.xml) 中：
  - 移除 `Hello World`。
  - 添加 `FragmentContainerView` (ID: `fc_up`)：设置 `app:layout_constraintHeight_percent="0.3"`，宽度 `match_parent`，置于顶部。
  - 添加 `FragmentContainerView` (ID: `fc_down`)：设置 `app:layout_constraintHeight_percent="0.7"`，宽度 `match_parent`，置于 `fc_up` 下方。

## 3. 创建并加载 Fragment (Kotlin)
- 创建 `UpFragment.kt` 和 `DownFragment.kt`。
- 在 `UpFragment` 中加载 [up_fragment.xml](file:///d:/Android_project/UITest/app/src/main/res/layout/up_fragment.xml)。
- 在 `MainActivity.kt` 中使用 `FragmentTransaction` 将两个 Fragment 填入对应的容器。

## 4. 布局微调 (up_fragment.xml)
- 考虑到平板分辨率通常较高（如 1920x1200 或更高），目前的 `px` 坐标（x 在 900-1400 之间，y 为 152）在横屏模式下能够很好地居中偏右显示。
- 我将保留 `px` 单位以确保符合您的设计稿要求。
- 确认背景是否需要透明或特定颜色以适应整体 UI。

您是否同意按照平板横屏模式及 30%/70% 比例进行配置？确认后我将开始实施。
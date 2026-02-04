## 优化 SecondActivity 左侧界面 (LeftFragment) UI

### 1. 修复文本显示不全
- 在 `left_fragment.xml` 中，将描述文字（“车尾泊入，踩住刹车点击开始”）的 `android:layout_height` 从 `36px` 修改为 `wrap_content`。
- 同时添加 `android:includeFontPadding="false"` 以确保字体度量不会导致裁剪，与之前修复速度显示的方案一致。

### 2. 优化底部按钮布局
- 调整底部 `cl_bottom` 容器中三个主要控件的间距：
    - 将底部按钮区域设置为 `spread` 链样式（Horizontal Chain），让控件在水平方向上均匀分布。
    - 增加控件之间的 `horizontalBias` 或显式设置更大的 `layout_marginStart` 和 `layout_marginEnd`（例如增加到 `100px` 或更多），使它们不再显得紧凑。
    - 确保中间的“位置选择栏”与两侧的“行车辅助”和“反馈”按钮之间有明显的呼吸感。

### 3. 验证与调整
- 检查修改后的布局在实机或模拟器上的显示效果，确保文本完全显示且底部按钮排列疏密得当。

请确认以上优化方案，我将立即开始修改代码。

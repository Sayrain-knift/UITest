## 响应导师要求：UI 扁平化与背景调整

### 1. 移除按钮阴影与 3D 效果
- **扁平化资源**：
    - 创建 `bg_white_rounded_flat_selector.xml`：纯白色圆角背景，按下时变灰，无 3D 偏移和投影。
    - 创建 `bg_blue_rounded_flat_selector.xml`：纯蓝色圆角背景，按下时变深蓝，无 3D 偏移和投影。
- **布局更新**：
    - 修改 [left_fragment.xml](file:///d:/Android_project/UITest/app/src/main/res/layout/left_fragment.xml)：
        - 将所有按钮（行车辅助、位置选择栏中的三个按钮、反馈）的背景替换为扁平化 Selector。
        - 移除所有按钮的 `android:elevation` 属性。
        - 将“开始泊入”按钮的背景替换为蓝色扁平化 Selector，并移除其 `android:elevation`。
    - 修改 [down_fragment.xml](file:///d:/Android_project/UITest/app/src/main/res/layout/down_fragment.xml)：
        - 将“泊车辅助”和“反馈”按钮的背景替换为扁平化 Selector。
        - 移除其 `android:elevation` 属性。

### 2. 调整 SecondActivity 左侧背景
- 修改 [left_fragment.xml](file:///d:/Android_project/UITest/app/src/main/res/layout/left_fragment.xml)：
    - 将根布局的 `android:background` 从 `@color/white` 修改为 `@color/light_green`。
    - 这将使白色按钮在绿色背景下形成更强烈的视觉对比。

### 3. 验证
- 确认全应用按钮变为纯扁平化风格，无阴影。
- 确认 `SecondActivity` 左侧呈现绿色背景，且按钮显示清晰。

请确认该方案，我将开始执行第一步。

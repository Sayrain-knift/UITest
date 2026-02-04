## 使用 ConstraintLayout Chains 优化选择栏布局

### 1. 布局重构思路
- **容器升级**：将原本作为“位置选择栏”容器的 `LinearLayout` (`ll_selection_bar`) 升级为 `androidx.constraintlayout.widget.ConstraintLayout`。
- **引入 Chains (链)**：在新的容器内，通过约束将“靠左”、“居中”、“靠右”三个按钮串联成一个**水平链 (Horizontal Chain)**。

### 2. 执行步骤
- 修改 [left_fragment.xml](file:///d:/Android_project/UITest/app/src/main/res/layout/left_fragment.xml)：
    - 将 `ll_selection_bar` 的标签改为 `androidx.constraintlayout.widget.ConstraintLayout`。
    - 为 `tv_lean_left` 设置 `app:layout_constraintHorizontal_chainStyle="spread"`，并建立与容器左侧及 `tv_center` 的双向约束。
    - 为 `tv_center` 建立与 `tv_lean_left` 和 `tv_lean_right` 的双向约束。
    - 为 `tv_lean_right` 建立与 `tv_center` 及容器右侧的双向约束。
    - 确保所有按钮都在垂直方向上与父容器居中对齐。

### 3. 预期效果
- **布局灵活性**：利用 `Chains` 标签，我们可以更优雅地控制这三个按钮在选择栏内部的分布方式（如均匀分布、首尾对齐等）。
- **维持功能**：原有的 3D 点击效果、独立 ID 以及相机控制逻辑将保持不变。

确认方案后，我将立即为您重构这部分代码。

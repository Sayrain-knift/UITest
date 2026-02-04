## 在选择栏中演示 Flow (流式虚拟布局) 效果

### 1. 概念引入
- **Flow** 是 `ConstraintLayout` 的一种虚拟布局辅助工具。它不作为视图层级中的容器，而是作为一个“引用者”，统一管理一组控件的排列，类似于一个极其强大的、不需要嵌套的 `LinearLayout`。

### 2. 执行方案
- **重构选择栏容器**：在 `left_fragment.xml` 的 `ll_selection_bar` (现在的 `ConstraintLayout`) 中引入 `androidx.constraintlayout.helper.widget.Flow`。
- **配置流式逻辑**：
    - 通过 `app:constraint_referenced_ids` 标签一次性引用“靠左”、“居中”、“靠右”三个按钮的 ID。
    - 使用 `app:flow_wrapMode="aligned"` 或 `none` 来控制排列。
    - 使用 `app:flow_horizontalGap="16px"` 统一控制按钮之间的间距，而不再需要为每个按钮单独写 `margin`。
- **简化按钮代码**：移除按钮上复杂的互相约束（Chains），只需保留基本的大小和背景定义，将布局职责完全交给 `Flow`。

### 3. 演示重点
- **间距控制**：演示如何通过 `Flow` 的一个属性同时改变三个按钮的间距。
- **代码整洁**：展示 `Flow` 如何减少视图层级嵌套和复杂的约束连线。

### 4. 验证
- 确认按钮在 `Flow` 的管理下依然保持 3D 效果和点击联动，且布局更加优雅。

确认方案后，我将为您演示这种高效的布局方式。

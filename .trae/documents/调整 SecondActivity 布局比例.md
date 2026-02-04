## 调整 SecondActivity 左右比例为 40%/60%

### 1. 修改目标
- 将左侧 `LeftFragment` 的宽度占比从 30% 提高到 **40%**。
- 将右侧 `RightFragment` 的宽度占比从 70% 降低到 **60%**。

### 2. 执行步骤
- 修改 [activity_second.xml](file:///d:/Android_project/UITest/app/src/main/res/layout/activity_second.xml)：
    - `fc_left` 的 `app:layout_constraintWidth_percent` 改为 `0.4`。
    - `fc_right` 的 `app:layout_constraintWidth_percent` 改为 `0.6`。

### 3. 预期效果
- 左侧界面将获得更多空间，底部按钮和顶部文字将排列得更加自然。

确认无误后我将立即执行修改。

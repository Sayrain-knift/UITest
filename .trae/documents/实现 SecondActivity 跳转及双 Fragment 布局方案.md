# 实现点击左下角按钮跳转至 SecondActivity

## 1. 创建 SecondActivity 及其布局
- **Activity**: 创建 `SecondActivity.kt`。
- **布局**: 创建 `activity_second.xml`。
    - 使用 `ConstraintLayout`。
    - 水平分割为两个容器：`FragmentContainerView` (ID: `fc_left`) 和 `FragmentContainerView` (ID: `fc_right`)。
    - 比例建议为 **3:7** 或 **4:6**（参考模板图左侧控制面板与右侧视图的比例）。

## 2. 创建 LeftFragment 和 RightFragment
- **LeftFragment**:
    - 类: `LeftFragment.kt`。
    - 布局: `left_fragment.xml`，背景设为**白色** (`@color/white`)。
- **RightFragment**:
    - 类: `RightFragment.kt`。
    - 布局: `right_fragment.xml`，背景设为**黑色** (`@color/black`)。

## 3. 注册与配置
- **AndroidManifest.xml**: 注册 `SecondActivity`，并同样设置为 `android:screenOrientation="landscape"`（横屏）。
- **SecondActivity.kt**: 在 `onCreate` 中加载布局，布局会自动通过 `name` 属性加载对应的 Fragment。

## 4. 实现跳转逻辑
- **DownFragment.kt**: 为左下角的“泊车辅助”按钮 (`fl_parking_assist`) 设置点击监听器。
- 使用 `Intent` 跳转到 `SecondActivity`。

您是否同意该方案？确认后我将开始实施。
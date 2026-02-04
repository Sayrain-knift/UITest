# 编写 up_fragment.xml 布局文件

## 1. 资源准备 (Resource Preparation)
由于 Android 资源名称不支持中文且通常存放在 `drawable` 目录，我将对 `res/picture` 目录下的图片进行重命名并移动：
- `当前限速.png` -> `ic_current_speed.png`
- `最大速度设定.png` -> `ic_max_speed_setting.png`
- `领航提示.png` -> `ic_pilot_hint.png`
- 将上述图片从 `app/src/main/res/picture/` 移动到 `app/src/main/res/drawable/`。

## 2. 编写布局文件 (Layout Implementation)
修改 [up_fragment.xml](file:///d:/Android_project/UITest/app/src/main/res/layout/up_fragment.xml) 内容：
- 使用 `ConstraintLayout` 作为根布局。
- **水平排列**：依次放置“当前限速”、“最大速度设定”、速度数值组合（包含两个 TextView）、“领航提示”。
- **速度数值组合**：使用一个垂直方向的 `LinearLayout` 将两个 `TextView` 组合在一起，确保 "km/h" 在 "120" 的正下方。
- **控件属性**：严格按照用户提供的参数（如 `222px`、`130px` 等）设置 `TextView`。
- **约束设置**：通过 `ConstraintLayout` 的约束实现从左到右的顺序排列，并垂直居中。

## 3. 验证 (Verification)
- 检查 XML 语法是否正确。
- 确认资源引用路径无误。

您是否同意该方案？确认后我将开始执行。
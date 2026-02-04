## 实现 RightFragment 相机预览功能

### 1. 配置权限与依赖
- **权限声明**：在 `AndroidManifest.xml` 中添加 `android.permission.CAMERA` 权限，并声明 `android.hardware.camera` 特性。
- **添加依赖**：在 `gradle/libs.versions.toml` 中添加 CameraX 相关的版本和库（core, camera2, lifecycle, view），并在 `app/build.gradle.kts` 中引用它们。

### 2. 布局调整 (`right_fragment.xml`)
- 将原本的 `ConstraintLayout` 背景保持为黑色。
- 添加 `androidx.camera.view.PreviewView` 控件，使其填满整个 Fragment 容器，用于显示实时的相机画面。

### 3. 逻辑实现 (`RightFragment.kt`)
- **权限检查**：在 Fragment 启动时检查相机权限，如果未授权则请求权限。
- **启动相机**：
    - 使用 `ProcessCameraProvider` 获取相机实例。
    - 构建 `Preview` 用例，并将其连接到布局中的 `PreviewView`。
    - 将相机生命周期与 Fragment 的生命周期绑定，确保 Fragment 销毁时相机自动释放。

### 4. 验证
- 启动 `SecondActivity`，确认右侧黑色区域现在能正常显示相机的实时预览画面。

确认方案后，我将分步骤开始配置依赖并编写代码。

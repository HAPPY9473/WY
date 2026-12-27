# TaCZ Cosmetic Addon 1.0.2（客户端视觉效果）

## 本版内容
- 跑步时轻微镜头横滚摆动
- 起跳、落地时短暂镜头反馈
- 客户端配置：总开关、跑步效果开关、跳跃/落地效果开关、强度 0–2
- 只改变相机 roll（横滚），不改 yaw/pitch，不改玩家朝向、瞄准方向、射击、弹道或武器行为

## 目标环境
- Minecraft 1.20.1
- Forge 47.4.23 起步
- Java 17
- TaCZ 1.2.0+

## 构建
需要可联网的电脑、JDK 17 和 Gradle 8.x。项目使用 ForgeGradle 6。
在本目录执行：
```bash
gradle build
```
输出通常在 `build/libs/tacz-cosmetic-addon-1.0.2.jar`。

## 当前状态
这是 1.0.2 源码工程，不是已编译成品 JAR。当前运行环境没有 Gradle，且无法连接 Forge Maven，因此无法在这里下载 Forge 开发依赖并编译。不要把 ZIP 放进游戏 mods 文件夹；只有 build/libs 里的 JAR 才是安装文件。

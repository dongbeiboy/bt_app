# 蓝牙调试器

> ⚠️ 本项目由 AI 辅助开发，**请勿用于生产环境**。

## 原作者与来源

本项目基于 Gitee 用户 [xie-rongji](https://gitee.com/xie-rongji) 的开源项目 [bt_mcu](https://gitee.com/xie-rongji/bt_mcu) 修改而来，版权归原作者所有。

- 原作者：Gitee @xie-rongji
- 原仓库：[https://gitee.com/xie-rongji/bt_mcu](https://gitee.com/xie-rongji/bt_mcu)
- 开源协议：木兰宽松许可证，第 2 版（MulanPSL-2.0），详见 [LICENSE](LICENSE)

## 介绍

安卓 App 蓝牙调试器的项目源代码。原项目因作者精力有限，不再更新和维护，随取随用。

## 软件架构

纯原生的安卓应用。

## 本仓库的改动

本仓库是原项目的 fork，并非原创，主要改动如下：

- 包名迁移为 `com.xz.bt.mcu.android`、`com.xz.bt.mcu.core`
- 升级 Android Gradle Plugin、Gradle、compileSdk、targetSdk，迁移到 AndroidX 与 Material 组件
- 适配 Android 12+ 蓝牙权限
- 移除广告相关代码与使用统计上报
- 新增崩溃日志记录
- 使用 AI 辅助完成部分修改

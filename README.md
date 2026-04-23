# Dragon-Quest-Kotlin

![Kotlin](https://img.shields.io/badge/Kotlin-0095D5?logo=kotlin&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?logo=gradle&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-green.svg)

一个使用Kotlin和gradle构建的命令行勇者斗恶龙游戏。

## 安装

### 从源码构建

1. 确保已安装`Java 25+`和`Gradle`
2. 克隆仓库：

```bash
git clone https://github.com/hnchengzong/Dragon-Quest-Kotlin.git
cd ./Dragon-Quest-Kotlin
gradle run

# 构建程序，输出文件在app/build/distributions/目录下。
./gradlew clean assembleDist
```

## 项目结构

```bash
Dragon-Quest-Kotlin/
├── battle/          # 战斗系统
├── config/          # 游戏常量
├── core/            # 协调者模式
├── equip/           # 装备系统（武器、防具、商店等）
├── fishing/         # 钓鱼系统
├── model/           # 游戏模型（玩家、敌人、BOSS、NPC等）
├── save/            # 存档系统
├── ui/              # 交互界面
├── util/            # 输入工具
├── world/           # 世界系统（探索、事件、敌人生成器）
└── App.kt          # 程序入口
```

## 注意

未经过充分测试，可能会有奇怪的bug。

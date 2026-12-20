# Binwalk v3

这是固件分析工具 Binwalk 的更新版本，为了速度和准确性而使用 Rust 重新编写。

![binwalk v3](images/binwalk_animated.svg)

## 它能做什么？

Binwalk 能够识别（并可选地提取）嵌入在其他文件中的文件和数据。

虽然它的主要用途是固件分析，但它支持[种类繁多](https://github.com/ReFirmLabs/binwalk/wiki/Supported-Signatures)的文件和数据类型。

通过[熵分析](https://github.com/ReFirmLabs/binwalk/wiki/Generating-Entropy-Graphs)，它甚至能帮助识别未知的压缩或加密方式！

Binwalk 可以被定制并[集成](https://github.com/ReFirmLabs/binwalk/wiki/Using-the-Rust-Library)到您自己的 Rust 项目中。

## 如何获取它？

安装 Binwalk 及其所有依赖项最简单的方法是[构建 Docker 镜像](https://github.com/ReFirmLabs/binwalk/wiki/Building-A-Binwalk-Docker-Image)。

也可以通过 Rust 包管理器[安装](https://github.com/ReFirmLabs/binwalk/wiki/Cargo-Installation) Binwalk。

或者，您也可以[从源码编译](https://github.com/ReFirmLabs/binwalk/wiki/Compile-From-Source)！

## 如何使用它？

用法_**简单**_，分析_**快速**_，结果_**详尽**_：

```
binwalk DIR-890L_AxFW110b07.bin
```
![example output](images/output.png)

使用 `--help`，或查看 [Wiki](https://github.com/ReFirmLabs/binwalk/wiki#usage) 了解更多高级选项！

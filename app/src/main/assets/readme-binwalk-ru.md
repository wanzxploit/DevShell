# Binwalk v3

Это обновлённая версия инструмента анализа прошивок Binwalk, переписанная на Rust ради скорости и точности.

![binwalk v3](images/binwalk_animated.svg)

## Что он делает?

Binwalk умеет находить и, по желанию, извлекать файлы и данные, встроенные в другие файлы.

Хотя его основное предназначение — анализ прошивок, он поддерживает [широкий спектр](https://github.com/ReFirmLabs/binwalk/wiki/Supported-Signatures) типов файлов и данных.

С помощью [анализа энтропии](https://github.com/ReFirmLabs/binwalk/wiki/Generating-Entropy-Graphs) он может даже помочь выявить неизвестное сжатие или шифрование!

Binwalk можно настраивать и [интегрировать](https://github.com/ReFirmLabs/binwalk/wiki/Using-the-Rust-Library) в ваши собственные Rust-проекты.

## Где его взять?

Самый простой способ установить Binwalk со всеми зависимостями — [собрать Docker-образ](https://github.com/ReFirmLabs/binwalk/wiki/Building-A-Binwalk-Docker-Image).

Binwalk также можно [установить](https://github.com/ReFirmLabs/binwalk/wiki/Cargo-Installation) через менеджер пакетов Rust.

Либо вы можете [скопилировать из исходников](https://github.com/ReFirmLabs/binwalk/wiki/Compile-From-Source)!

## Как им пользоваться?

Использование _**простое**_, анализ _**быстрый**_, а результаты _**подробные**_:

```
binwalk DIR-890L_AxFW110b07.bin
```
![example output](images/output.png)

Используйте `--help` или загляните в [Wiki](https://github.com/ReFirmLabs/binwalk/wiki#usage) для более сложных опций!
# Mini Paint App

Java Swingを使用して作成した簡単な描画アプリです。

ボタンで図形の種類を選択し、マウス操作で線、四角形、楕円を描画できます。

## 機能

* 線の描画
* 四角形の描画
* 楕円の描画
* 描画内容のクリア

## 使用技術

* Java
* Swing
* JFrame
* JPanel
* JButton
* Graphics
* MouseListener
* ArrayList

## ファイル構成

* MiniPaintApp.java
* DrawingPanel.java

## 実行方法

以下のコマンドでコンパイルします。

javac -encoding UTF-8 MiniPaintApp.java DrawingPanel.java

以下のコマンドで実行します。

java MiniPaintApp

## 使い方

1. `Line`、`Rectangle`、`Oval` の中から描画したい図形を選択します。
2. 白い描画エリアでマウスを押します。
3. マウスを離すと、選択した図形が描画されます。
4. `Clear` ボタンを押すと、描画内容を消去できます。

## プログラムの概要

`MiniPaintApp.java` では、ウィンドウ、ボタン、描画エリアを作成しています。

`DrawingPanel.java` では、マウスで指定した開始位置と終了位置を使って図形を描画しています。

描画した図形の情報は `ArrayList` に保存し、`paintComponent()` メソッドで画面に再描画しています。

# Stone Board Swing

Java Swingを使用して作成した、8×8のボードに黒と白の石を配置するプログラムです。

マウスでマスをクリックすると、黒石と白石を交互に配置できます。

## 機能

* 8×8ボードの表示
* マウスクリックによる石の配置
* 黒石と白石の交互配置
* 黒石と白石の数の表示
* ボードのリセット

## 使用技術

* Java
* Swing
* JFrame
* JPanel
* Graphics
* MouseListener
* 2次元配列

## ファイル構成

* ReversiBoardApp.java
* BoardPanel.java

## 実行方法

以下のコマンドでコンパイルします。

javac -encoding UTF-8 ReversiBoardApp.java BoardPanel.java

以下のコマンドで実行します。

java ReversiBoardApp

## 使い方

1. ボード上の空いているマスをクリックします。
2. 黒石と白石が交互に配置されます。
3. すでに石が置かれているマスには配置できません。
4. `Reset` ボタンを押すと、ボードが初期状態に戻ります。

## プログラムの概要

ボードの状態は `int[][]` の2次元配列で管理しています。

`0` は空のマス、`1` は黒石、`2` は白石を表しています。

マウスでクリックされた位置から行と列を計算し、対応するマスに現在の手番の石を配置します。

画面の描画は `paintComponent()` で行い、石を配置した後に `repaint()` を使って再描画しています。

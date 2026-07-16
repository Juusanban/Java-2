# Stone Board Swing

8×8のボードに黒石と白石を配置するSwingアプリです。

マウスでマスをクリックすると、黒石と白石を交互に配置できます。

## 主な機能

* 8×8ボードの表示
* マウスクリックによる石の配置
* 黒石と白石の交互配置
* 黒石と白石の数の表示
* 配置済みマスの判定
* ボードのリセット

## 使用技術

* Java
* Swing
* JFrame
* JPanel
* Graphics
* MouseListener
* 2次元配列

## 使い方

1. アプリを起動する
2. ボード上の空いているマスをクリックする
3. 黒石と白石が交互に配置される
4. 石の数を確認する
5. Resetボタンでボードを初期状態に戻す

## 実行方法

`javac -encoding UTF-8 ReversiBoardApp.java BoardPanel.java`

`java ReversiBoardApp`

## 実装内容

このアプリでは、ボードの状態をint型の2次元配列で管理しています。

マウスでクリックされた位置から行と列を計算し、対応するマスに現在の手番の石を配置します。

画面の描画はpaintComponentで行い、石を配置した後にrepaintで再描画しています。

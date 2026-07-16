# Mini Paint App

マウス操作で図形を描画できるSwingアプリです。

ボタンで図形の種類を選択し、線、四角形、楕円を描画できます。

## 主な機能

* 線の描画
* 四角形の描画
* 楕円の描画
* 描画内容のクリア
* マウス操作による描画
* 描画内容の再表示

## 使用技術

* Java
* Swing
* JFrame
* JPanel
* JButton
* Graphics
* MouseListener
* ArrayList

## 使い方

1. アプリを起動する
2. Line、Rectangle、Ovalの中から図形を選択する
3. 描画エリアでマウスを押す
4. マウスを離して図形を描画する
5. Clearボタンで描画内容を消去する

## 実行方法

`javac -encoding UTF-8 MiniPaintApp.java DrawingPanel.java`

`java MiniPaintApp`

## 実装内容

このアプリでは、JFrameにボタンと描画エリアを配置しています。

DrawingPanelでは、マウスで指定した開始位置と終了位置を使って図形を描画します。

描画した図形の情報はArrayListに保存し、paintComponentで画面に再描画しています。


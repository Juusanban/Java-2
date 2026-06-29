# Java 2 Practice Projects

Javaの基本機能、オブジェクト指向、Swing、データ構造を使って作成したプロジェクト集です。

コンソールプログラムとSwing GUIプログラムを中心に、クラス、継承、配列、イベント処理、描画処理、再帰処理などを実装しています。

## プロジェクト一覧

### restaurant-staff-manager

飲食店のスタッフ情報を管理するコンソールプログラムです。

スタッフの種類によって異なる給与計算や作業内容を表示します。

使用内容:

* クラス
* 継承
* 抽象クラス
* インタフェース
* ポリモーフィズム
* Scanner

### job-hunting-memo-editor

Java Swingで作成した、就職活動用のメモエディタです。

企業情報や面接予定をメモとして入力し、テキストファイルとして保存・読み込みできます。

使用内容:

* JFrame
* JTextArea
* JButton
* JFileChooser
* FileReader
* FileWriter
* 例外処理

### mini-paint-app

Java Swingで作成した簡単な描画プログラムです。

線、四角形、楕円をマウス操作で描画できます。

使用内容:

* JFrame
* JPanel
* JButton
* Graphics
* MouseListener
* ArrayList
* repaint

### stone-board-swing

8×8のボードに黒石と白石を配置するSwingプログラムです。

マウスでマスをクリックすると、黒石と白石を交互に配置できます。

使用内容:

* JFrame
* JPanel
* Graphics
* MouseListener
* 2次元配列
* repaint

### binary-tree-console

二分探索木の基本操作を実装したコンソールプログラムです。

数値の追加、検索、Inorder、Preorder、Postorderでの表示ができます。

使用内容:

* クラス
* 二分探索木
* ノード
* 再帰処理
* Scanner

### bracket-checker

入力された文字列の括弧が正しく対応しているかを確認するコンソールプログラムです。

`()`、`{}`、`[]` の対応をStackを使ってチェックします。

使用内容:

* Stack
* Scanner
* String
* 条件分岐
* 繰り返し処理

## 使用技術

* Java
* Console Application
* Swing
* Object-Oriented Programming
* Data Structure
* Graphics
* Event Handling

## 実行方法

各プロジェクトのフォルダに移動し、それぞれのREADME.mdに記載されているコマンドでコンパイル・実行します。

基本的な実行手順は以下の通りです。

javac -encoding UTF-8 ファイル名.java

java メインクラス名

## フォルダ構成

* restaurant-staff-manager
* job-hunting-memo-editor
* mini-paint-app
* stone-board-swing
* binary-tree-console
* bracket-checker

# Binary Tree Console

Javaで二分探索木の基本操作を実装したコンソールプログラムです。

数値を追加し、木の中から数値を検索できます。また、Inorder、Preorder、Postorderの3種類の方法で木の内容を表示できます。

## 機能

* 数値の追加
* 数値の検索
* Inorderでの表示
* Preorderでの表示
* Postorderでの表示

## 使用技術

* Java
* Class
* Recursion
* Binary Search Tree
* Console Input
* Scanner

## ファイル構成

* Main.java
* TreeNode.java
* BinarySearchTree.java

## 実行方法

以下のコマンドでコンパイルします。

javac -encoding UTF-8 TreeNode.java BinarySearchTree.java Main.java

以下のコマンドで実行します。

java Main

## 使い方

プログラムを起動すると、メニューが表示されます。

1. 数値を追加
2. 数値を検索
3. Inorderで表示
4. Preorderで表示
5. Postorderで表示
6. 終了

番号を入力して、実行したい処理を選択します。

## プログラムの概要

`TreeNode.java` では、木の1つのノードを表しています。

`BinarySearchTree.java` では、数値の追加、検索、3種類の表示処理を実装しています。

`Main.java` では、メニュー表示とユーザー入力の処理を行っています。

二分探索木では、小さい値を左側、大きい値を右側に配置します。

Inorderで表示すると、数値が小さい順に出力されます。

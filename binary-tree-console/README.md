# Binary Tree Console

二分探索木の基本操作を行うコンソールアプリです。

数値の追加、検索、Inorder、Preorder、Postorderでの表示ができます。

## 主な機能

* 数値の追加
* 数値の検索
* Inorderでの表示
* Preorderでの表示
* Postorderでの表示
* メニューによる操作選択

## 使用技術

* Java
* Console Application
* Class
* Binary Search Tree
* Recursion
* Scanner

## 使い方

1. プログラムを起動する
2. メニューから操作を選択する
3. 数値を追加する
4. 数値を検索する
5. 表示方法を選択して木の内容を確認する
6. 終了メニューを選択して終了する

## 実行方法

`javac -encoding UTF-8 TreeNode.java BinarySearchTree.java Main.java`

`java Main`

## 実装内容

このアプリでは、TreeNodeクラスで木のノードを表しています。

BinarySearchTreeクラスでは、数値の追加、検索、3種類の表示処理を実装しています。

二分探索木では、小さい値を左側、大きい値を右側に配置します。Inorderで表示すると、数値が小さい順に出力されます。

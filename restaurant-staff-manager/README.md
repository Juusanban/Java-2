# Restaurant Staff Manager

Javaのオブジェクト指向プログラミングを学習するために作成したコンソールアプリです。

飲食店のスタッフ情報を管理し、スタッフの種類によって異なる給与計算や作業内容を表示します。

## 機能

* スタッフ一覧の表示
* IDによるスタッフ検索
* スタッフごとの給与表示
* 給与合計と平均給与の計算
* スタッフごとの作業内容の表示

## スタッフの種類

このアプリでは、以下のスタッフクラスを使用しています。

* KitchenStaff
* HallStaff
* ManagerStaff
* PartTimeStaff

それぞれのスタッフは共通の親クラス `Staff` を継承し、給与計算や役職名、作業内容を個別に実装しています。

## 使用技術

* Java
* Console Application
* Object-Oriented Programming

## 学習した内容

このプロジェクトでは、以下のJavaの基本機能を使用しています。

* クラスとインスタンス
* カプセル化
* コンストラクタ
* 継承
* 抽象クラス
* インタフェース
* オーバーライド
* ポリモーフィズム
* 配列
* Scannerによる入力処理

## ファイル構成

* Main.java
* Staff.java
* KitchenStaff.java
* HallStaff.java
* ManagerStaff.java
* PartTimeStaff.java

## 実行方法

コマンドラインで以下のコマンドを実行します。

javac -encoding UTF-8 *.java

java Main

## 概要

`Staff` クラスを抽象クラスとして作成し、共通する情報や処理をまとめています。

`KitchenStaff`、`HallStaff`、`ManagerStaff`、`PartTimeStaff` は `Staff` クラスを継承し、それぞれ異なる給与計算を行います。

また、`WorkReportable` インタフェースを使用し、スタッフごとの作業内容を表示できるようにしています。

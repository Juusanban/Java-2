# Restaurant Staff Manager

飲食店のスタッフ情報を管理するコンソールアプリです。

スタッフの種類によって、給与計算や作業内容を分けて表示します。

## 主な機能

* スタッフ一覧の表示
* IDによるスタッフ検索
* スタッフごとの給与表示
* 給与合計の計算
* 平均給与の計算
* スタッフごとの作業内容の表示

## 使用技術

* Java
* Console Application
* Object-Oriented Programming
* 継承
* 抽象クラス
* インタフェース
* Scanner
* 配列

## 使い方

1. プログラムを起動する
2. メニューから操作を選択する
3. スタッフ一覧や給与情報を確認する
4. IDを入力してスタッフを検索する
5. 終了メニューを選択して終了する

## 実行方法

`javac -encoding UTF-8 *.java`

`java Main`

## 実装内容

このアプリでは、Staffクラスを親クラスとして使用しています。

KitchenStaff、HallStaff、ManagerStaff、PartTimeStaffはStaffクラスを継承し、それぞれ異なる給与計算を行います。

WorkReportableインタフェースを使って、スタッフごとの作業内容を表示しています。


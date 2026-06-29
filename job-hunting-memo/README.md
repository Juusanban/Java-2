# Job Hunting Memo Editor

Java Swingを使用して作成した、就職活動用の簡単なメモエディタです。

企業情報、面接予定、給与、勤務地、使用技術などをメモとして記録し、テキストファイルとして保存・読み込みできるようにしました。

## 機能

* メモの入力
* テキストファイルの読み込み
* テキストファイルへの保存
* 就職活動用テンプレートの挿入
* メモ内容のクリア
* 操作状況の表示

## テンプレート内容

Templateボタンを押すと、以下のような就職活動用のメモテンプレートが入力されます。

会社名:
職種:
面接日:
給与:
勤務地:
使用技術:
選考状況:
メモ:

## 使用技術

* Java
* Swing
* JFrame
* JTextArea
* JButton
* JLabel
* JFileChooser
* FileReader
* FileWriter
* BufferedReader
* PrintWriter

## 学習した内容

このプロジェクトでは、Java Swingを使ったGUIアプリケーションの基本を学習しました。

主に以下の内容を使用しています。

* ウィンドウの作成
* ボタンの配置
* テキストエリアの使用
* イベント処理
* ファイルの読み込み
* ファイルへの保存
* 例外処理

## ファイル構成

* JobHuntingMemoEditor.java

## 実行方法

コマンドラインで以下のコマンドを実行します。

javac -encoding UTF-8 JobHuntingMemoEditor.java

java JobHuntingMemoEditor

## 概要

このアプリでは、`JTextArea` に入力したメモをファイルとして保存できます。

`Open` ボタンで既存のテキストファイルを読み込み、`Save` ボタンで現在の内容を保存します。

`Template` ボタンでは、就職活動で使いやすいメモ項目を自動で入力します。

`Clear` ボタンでは、入力内容を消去します。


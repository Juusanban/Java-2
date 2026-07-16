# Job Hunting Memo Editor

就職活動用のメモを管理するSwingアプリです。

企業情報、面接予定、給与、勤務地、使用技術などをメモとして入力し、テキストファイルとして保存・読み込みできます。

## 主な機能

* メモの入力
* テキストファイルの読み込み
* テキストファイルへの保存
* 就職活動用テンプレートの挿入
* メモ内容のクリア
* 操作状況の表示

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

## 使い方

1. アプリを起動する
2. メモ欄に内容を入力する
3. Templateボタンで就職活動用の項目を挿入する
4. Saveボタンでメモを保存する
5. Openボタンで保存したメモを読み込む
6. Clearボタンで入力内容を消去する

## 実行方法

`javac -encoding UTF-8 JobHuntingMemoEditor.java`

`java JobHuntingMemoEditor`

## 実装内容

このアプリでは、JTextAreaに入力した内容をテキストファイルとして保存します。

OpenボタンではJFileChooserを使ってファイルを選択し、Saveボタンでは現在のメモ内容を書き込みます。

Templateボタンでは、就職活動で使う項目をメモ欄に自動で入力します。

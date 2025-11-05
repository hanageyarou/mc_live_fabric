# Live Status Mod

Minecraft Modで配信ステータスを表示するMod（Fabric版）

## 機能

- `/live` コマンドでライブ配信中のステータスを切り替え
- プレイヤー名の横に配信状態を表示

## 環境

- Minecraft: 1.21.10
- Fabric Loader: 0.17.3以上
- Fabric API: 0.136.0+1.21.10以上
- Java: 21

## ビルド方法

```bash
./gradlew build
```

ビルドされたJARファイルは `build/libs/` フォルダに生成されます。

## 使い方

### 1. インストール

1. [Fabric Loader](https://fabricmc.net/use/)をインストール
2. [Fabric API](https://modrinth.com/mod/fabric-api)をダウンロード
3. Fabric APIとビルドしたJARファイルをMinecraftの `mods` フォルダに配置
4. Minecraftを起動

### 2. 初期設定（サーバー管理者が実施）

サーバー起動後、以下のコマンドを実行してチームを設定します：

```
/team add stream
/team modify stream prefix "[配信中]"
/team modify stream color red
```

この設定により、配信中のプレイヤーは「[配信中]」というプレフィックスが付き、プレイヤー名全体が赤色で表示されます。

### 3. 配信ステータスの切り替え

プレイヤーは `/live` コマンドを実行することで配信ステータスを切り替えられます：

```
/live
```

- 配信OFFの状態で実行 → 配信ONになり、名前の前に「[配信中]」が表示されます
- 配信ONの状態で実行 → 配信OFFになり、表示が消えます

## ライセンス

WTFPL (Do What The Fuck You Want To Public License)

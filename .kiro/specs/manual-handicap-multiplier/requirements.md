# Requirements Document

## はじめに
このプラグインは、Ultimate Chicken Horseに触発されたカスタマイズ可能なハンディキャップシステムをMinecraft PvPに実装します。データパックを自動生成することで、プラグインを削除してもハンディキャップ機能が継続して動作します。`handicap`スコアボードとパラメーターシステムにより、サーバー管理者は細かい調整が可能で、データパックを編集することでさらなるカスタマイズも実現できます。

## 要件

### 要件1: 単一スコアボードによるハンディキャップ管理
**ユーザーストーリー:** 管理者として、単一の`handicap`スコアボードでプレイヤーのバランスを管理したい。これにより、シンプルで直感的な操作が可能になる。

#### 受入基準
1. WHEN プラグインが起動する THEN システムは `handicap` スコアボードオブジェクトを作成する
2. WHEN 管理者が `/scoreboard players set <player> handicap <value>` を実行する THEN システムはハンディキャップ値を設定する
3. IF スコアが設定されていないプレイヤーの場合 THEN システムはデフォルト値100として扱う
4. WHEN プレイヤーがサーバーに参加する AND スコアが未設定の場合 THEN システムは自動的に100を設定する
5. WHERE ハンディキャップ値の範囲は THE SYSTEM SHALL 0から200までを有効範囲とする

### 要件2: データパック生成によるハンディキャップシステム
**ユーザーストーリー:** サーバー管理者として、プラグインを削除してもハンディキャップ機能が動作し続けるようにしたい。また、データパックを編集することで細かいカスタマイズができるようにしたい。

#### 受入基準
1. WHEN プラグインが起動する THEN システムは2つのデータパックを生成する：
   - `world/datapacks/pvphandi/` - システムパラメーター用
   - `world/datapacks/pvphandi_players/` - プレイヤー設定用
2. WHEN `pvphandi` データパックが生成される THEN システムは以下の構造を作成する：
   - `pack.mcmeta` - データパックのメタ情報
   - `data/pvphandi/functions/param.mcfunction` - パラメーター初期化用
   - `data/pvphandi/functions/tick.mcfunction` - 毎tick実行される処理
   - `data/pvphandi/functions/buffs/` - バフ・デバフ適用用の関数群
3. WHEN `pvphandi_players` データパックが生成される THEN システムは以下の構造を作成する：
   - `pack.mcmeta` - データパックのメタ情報  
   - `data/pvphandi_players/functions/init.mcfunction` - プレイヤー初期値設定用
4. WHEN `param.mcfunction` が生成される THEN システムはハンディキャップシステムの初期化コマンドを含める：
   - `scoreboard objectives add handicap dummy` - ハンディキャップ値用オブジェクト
   - `scoreboard objectives add handi_params dummy` - パラメーター管理用オブジェクト
5. WHEN データパック内に `commands/` ディレクトリが生成される THEN システムはパラメーター実行コマンド用のmcfunctionファイルを配置する
6. WHERE データパックが有効な状態 THE SYSTEM SHALL プラグインなしでもハンディキャップ機能が動作する

### 要件3: ハンディキャップ管理コマンド
**ユーザーストーリー:** 管理者として、プレイヤーのハンディキャップ値とシステムパラメーターを簡単に管理したい。データパックへの永続化により、別ワールドでも設定を再利用できるようにしたい。

#### 受入基準
1. WHEN 管理者が `/handi player <プレイヤー名> <値>` を実行する THEN システムは：
   - 指定プレイヤーの `handicap` スコアボード値を更新する
   - `pvphandi_players/functions/init.mcfunction` に設定を追記する
2. WHEN 管理者が `/handi param add <パラメーター名>` を実行する THEN システムは新しいパラメーターを作成する
3. WHEN 管理者が `/handi param remove <パラメーター名>` を実行する THEN システムは指定パラメーターを削除する
4. WHEN 管理者が `/handi param list` を実行する THEN システムは全パラメーターと現在値を表示する
5. WHEN 管理者が `/handi param set <パラメーター名> <値>` を実行する THEN システムはパラメーター値を設定する
6. WHEN 管理者が `/handi param_cmd <パラメーター名>` を実行する THEN システムはパラメーターの実行コマンドを表示する
7. WHEN 管理者が `/handi param_cmd <パラメーター名> <コマンド>` を実行する THEN システムはパラメーターの実行コマンドを設定する
8. WHEN 管理者が `/handi reload` を実行する THEN システムはデータパックを再読み込みする
9. IF プレイヤーが `pvphandi.admin` 権限を持っていない THEN システムは管理コマンドの実行を拒否する

### 要件4: プレイヤー向け情報表示
**ユーザーストーリー:** プレイヤーとして、自分のハンディキャップ状態を確認したい。これにより、現在の戦闘能力を把握できる。

#### 受入基準
1. WHEN プレイヤーが `/handi info` を引数なしで実行する THEN システムは自分のハンディキャップ値と適用中の効果を表示する
2. WHEN プレイヤーが `/handi info <プレイヤー名>` を実行する THEN システムは指定プレイヤーのハンディキャップ値を表示する
3. WHERE `/handi info` コマンドは THE SYSTEM SHALL 権限に関係なく誰でも使用可能とする
4. IF プレイヤーのハンディキャップ値が100以外の場合 THEN システムはタブリストのプレイヤー名に値を表示する（例：[75] PlayerName）
5. WHEN プレイヤーがダメージを与える/受ける THEN システムは適用された倍率をアクションバーに一時表示する
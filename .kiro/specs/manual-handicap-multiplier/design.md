# 技術設計ドキュメント

## 概要
PvP Handicap Balancerプラグインは、Minecraftのスコアボードシステムとデータパック自動生成機能を活用した手動ハンディキャップシステムです。プラグインが削除されてもハンディキャップ機能が継続動作し、管理者が簡単にプレイヤーバランスを調整できる設計を採用しています。

## 要件マッピング

### 設計コンポーネントのトレーサビリティ
各設計コンポーネントは特定の要件に対応します：
- **DataPackGenerator** → 要件2.1-2.5: データパック生成とファイル構造作成
- **HandicapManager** → 要件1.1-1.5: スコアボード管理とハンディキャップ値制御
- **CommandHandler** → 要件3.1-3.5: コマンド処理と権限管理
- **PlayerInfoService** → 要件4.1-4.3: プレイヤー向け情報表示

### ユーザーストーリーカバレッジ
- **管理者のスコアボード管理**: HandicapManager + CommandHandlerで実現
- **データパックによる永続化**: DataPackGeneratorで実現  
- **プレイヤー情報表示**: PlayerInfoServiceで実現

## アーキテクチャ

```mermaid
graph TB
    A[PvPHandicapBalancer] --> B[HandicapManager]
    A --> C[CommandHandler]
    A --> D[DataPackGenerator]
    A --> E[PlayerInfoService]
    
    B --> F[ScoreboardManager]
    B --> G[PlayerDataStorage]
    
    C --> H[HandiCommand]
    C --> I[HandiInfoCommand]
    
    D --> J[SystemDataPack]
    D --> K[PlayerDataPack]
    
    E --> L[TabListUpdater]
    E --> M[ActionBarDisplayer]
    
    subgraph "データパック"
        J --> N[param.mcfunction]
        J --> O[tick.mcfunction]
        K --> P[init.mcfunction]
    end
```

### 技術スタック
Paper API 1.21を基盤とした既存アーキテクチャに準拠：

- **Core Framework**: Paper API 1.21 + Bukkit Event System
- **Language**: Java 21 (records, pattern matching活用)
- **Build Tool**: Apache Maven 3.x
- **Testing**: JUnit 5 + MockBukkit v1.21
- **Data Persistence**: Minecraft DataPacks + YAML構成

### アーキテクチャ決定の根拠
- **Paper API選択**: 高パフォーマンスと既存プロジェクト構造との整合性
- **データパック活用**: プラグイン削除後の機能継続とカスタマイズ性
- **スコアボード統合**: Minecraftネイティブシステムとの互換性
- **Java 21機能**: records使用による不変データ構造とパフォーマンス向上

## データフロー

### 主要ユーザーフロー
ハンディキャップ設定の最重要フローのシーケンス図：

```mermaid
sequenceDiagram
    participant Admin as 管理者
    participant Plugin as プラグイン
    participant Scoreboard as スコアボード
    participant DataPack as データパック
    participant Player as プレイヤー
    
    Admin->>Plugin: /handi player PlayerA 75
    Plugin->>Scoreboard: scoreboard players set PlayerA handicap 75
    Plugin->>DataPack: init.mcfunctionに追記
    Plugin-->>Admin: 設定完了メッセージ
    
    Note over DataPack: プラグイン削除後も設定保持
    
    Player->>Plugin: /handi info
    Plugin->>Scoreboard: PlayerAのスコア取得
    Plugin-->>Player: ハンディキャップ75%表示
```

## コンポーネントとインターフェース

### バックエンドサービスとメソッドシグネチャ

```java
// ハンディキャップ管理の中核サービス
public class HandicapManager {
    public void setPlayerHandicap(Player player, int value);     // プレイヤーハンディキャップ設定
    public int getPlayerHandicap(Player player);                 // プレイヤーハンディキャップ取得
    public void resetAllHandicaps();                            // 全プレイヤーリセット
    public boolean isValidHandicapValue(int value);             // 値の妥当性検証(0-200)
}

// データパック生成・管理サービス  
public class DataPackGenerator {
    public void generateSystemDataPack();                       // システム用データパック生成
    public void generatePlayerDataPack();                       // プレイヤー用データパック生成
    public void updatePlayerInitFile(String playerName, int handicap); // init.mcfunction更新
    public void reloadDataPacks();                              // データパック再読み込み
}

// コマンド処理サービス
public class CommandHandler implements CommandExecutor, TabExecutor {
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args);
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args);
    
    // サブコマンド処理
    public boolean handlePlayerCommand(CommandSender sender, String[] args);     // player サブコマンド
    public boolean handleParamCommand(CommandSender sender, String[] args);      // param サブコマンド
    public boolean handleParamCmdCommand(CommandSender sender, String[] args);   // param_cmd サブコマンド
    public boolean handleInfoCommand(CommandSender sender, String[] args);       // info サブコマンド
    public boolean handleReloadCommand(CommandSender sender);                    // reload サブコマンド
}

// パラメーター管理サービス
public class ParameterManager {
    public void addParameter(String name);                                       // パラメーター追加
    public void removeParameter(String name);                                    // パラメーター削除
    public void setParameterValue(String name, int value);                       // パラメーター値設定
    public void setParameterCommand(String name, String command);                // パラメーター実行コマンド設定
    public String getParameterCommand(String name);                              // パラメーター実行コマンド取得
    public Map<String, Integer> getAllParameters();                              // 全パラメーター取得
    public boolean parameterExists(String name);                                 // パラメーター存在確認
}

// プレイヤー情報表示サービス
public class PlayerInfoService {
    public void updateTabListDisplay(Player player);            // タブリスト表示更新
    public void showActionBarInfo(Player player, String message); // アクションバー表示
    public String formatHandicapInfo(Player player);            // 情報フォーマット
}
```

### API エンドポイント
プラグインコマンドによるAPI：

| コマンド | 目的 | 権限 | 戻り値 |
|---------|------|------|--------|
| /handi player <player> <value> | プレイヤーハンディキャップ設定 | pvphandi.admin | 成功/エラーメッセージ |
| /handi param add <name> | 新パラメーター作成 | pvphandi.admin | 作成完了メッセージ |
| /handi param remove <name> | パラメーター削除 | pvphandi.admin | 削除完了メッセージ |
| /handi param list | パラメーター一覧表示 | pvphandi.admin | パラメーター名と値のリスト |
| /handi param set <name> <value> | パラメーター値設定 | pvphandi.admin | 設定完了メッセージ |
| /handi param_cmd <name> | パラメーター実行コマンド表示 | pvphandi.admin | 現在のコマンド |
| /handi param_cmd <name> <command> | パラメーター実行コマンド設定 | pvphandi.admin | コマンド設定完了 |
| /handi reload | データパック再読み込み | pvphandi.admin | 再読み込み完了 |
| /handi info [player] | 情報表示 | なし | ハンディキャップ情報 |

## データモデル

### ドメインエンティティ
1. **HandicapData**: プレイヤーのハンディキャップ情報
2. **ParameterData**: システムパラメーター情報
3. **DataPackStructure**: データパックファイル構造
4. **PlayerSession**: プレイヤーセッション情報

### エンティティ関係
```mermaid
erDiagram
    PLAYER ||--o| HANDICAP_DATA : "has"
    SYSTEM ||--o{ PARAMETER_DATA : "contains"
    HANDICAP_DATA ||--|| DATAPACK_ENTRY : "persisted_in"
    PARAMETER_DATA ||--|| DATAPACK_ENTRY : "persisted_in"
    PLAYER ||--o{ DISPLAY_INFO : "shows"
```

### データモデル定義

```java
// Java Records for immutable data structures
public record HandicapData(
    String playerName,
    int handicapValue,
    Instant lastUpdated,
    String updatedBy
) {
    public static final int DEFAULT_HANDICAP = 100;
    public static final int MIN_HANDICAP = 0;
    public static final int MAX_HANDICAP = 200;
    
    public boolean isDefaultValue() {
        return handicapValue == DEFAULT_HANDICAP;
    }
}

public record DataPackFile(
    String fileName,
    String content,
    DataPackType type
) {}

public enum DataPackType {
    SYSTEM_PARAM,
    PLAYER_INIT,
    TICK_FUNCTION
}

public record ParameterData(
    String name,
    int value,
    String command,
    Instant createdAt,
    Instant lastUpdated
) {
    public static final int DEFAULT_VALUE = 100;
    public static final String DEFAULT_COMMAND = "";
}

public record PlayerDisplayInfo(
    String playerName,
    int handicapValue,
    String formattedDisplay,
    boolean shouldShowInTabList
) {}
```

### データベーススキーマ
Minecraftスコアボードシステムを活用：

```mcfunction
# スコアボードオブジェクト
scoreboard objectives add handicap dummy
scoreboard objectives add handi_params dummy

# プレイヤーデータの例
scoreboard players set PlayerA handicap 75
scoreboard players set PlayerB handicap 125

# パラメーターデータの例
scoreboard players set speed handi_params 150
scoreboard players set damage handi_params 80
scoreboard players set defense handi_params 120
```

### データパック構造
```
world/datapacks/
├── pvphandi/
│   ├── pack.mcmeta
│   └── data/pvphandi/functions/
│       ├── param.mcfunction      # スコアボード初期化
│       ├── tick.mcfunction       # 毎tickの処理
│       ├── commands/            # パラメーター実行コマンド群
│       │   ├── speed.mcfunction
│       │   └── damage.mcfunction
│       └── buffs/               # バフ・デバフ処理（将来拡張）
└── pvphandi_players/
    ├── pack.mcmeta
    └── data/pvphandi_players/functions/
        └── init.mcfunction       # プレイヤー設定復元
```

## エラーハンドリング

### エラー処理戦略
```java
public class HandicapException extends Exception {
    public enum ErrorType {
        INVALID_HANDICAP_VALUE,
        PLAYER_NOT_FOUND,
        PERMISSION_DENIED,
        DATAPACK_GENERATION_FAILED,
        SCOREBOARD_ACCESS_ERROR
    }
}

// エラーハンドリングの例
public void setPlayerHandicap(Player player, int value) throws HandicapException {
    if (!isValidHandicapValue(value)) {
        throw new HandicapException(ErrorType.INVALID_HANDICAP_VALUE, 
            "ハンディキャップ値は0-200の範囲で指定してください");
    }
    
    try {
        // スコアボード操作
        scoreboardManager.setScore(player, value);
        // データパック更新
        dataPackGenerator.updatePlayerInitFile(player.getName(), value);
    } catch (Exception e) {
        logger.severe("ハンディキャップ設定に失敗: " + e.getMessage());
        throw new HandicapException(ErrorType.SCOREBOARD_ACCESS_ERROR, e);
    }
}
```

## セキュリティ考慮事項

### 認証・認可
- **権限システム**: Bukkitの権限システム活用
  - `pvphandi.admin`: 管理コマンド実行権限
  - `pvphandi.view`: 他プレイヤー情報閲覧権限（将来実装）

### データ保護
- **入力検証**: ハンディキャップ値の範囲制限(0-200)
- **ファイルアクセス**: データパック書き込み時の権限チェック
- **コマンド実行**: 権限のないプレイヤーからのアクセス拒否

### セキュリティベストプラクティス
- **入力サニタイゼーション**: プレイヤー名とハンディキャップ値の検証
- **権限の最小化**: 必要最小限の権限のみ付与
- **ログ記録**: 管理操作の監査ログ

## パフォーマンス・スケーラビリティ

### パフォーマンス目標
| メトリック | 目標値 | 測定方法 |
|-----------|--------|----------|
| コマンド応答時間 (p95) | < 50ms | コマンド実行測定 |
| スコアボード更新時間 | < 10ms | 内部API測定 |
| データパック生成時間 | < 100ms | ファイル書き込み測定 |
| メモリ使用量 | < 10MB | JVMヒープモニタリング |

### キャッシュ戦略
- **プレイヤーハンディキャップ**: メモリ内キャッシュ（プレイヤー接続中）
- **データパックファイル**: 必要時のみ再生成
- **スコアボード参照**: Bukkitキャッシュ活用

### スケーラビリティアプローチ
- **同期処理**: スコアボード操作は同期実行（Bukkit API要件）
- **非同期処理**: ファイルI/O操作は非同期実行
- **プレイヤー数制限**: 制限なし（スコアボードシステム依存）

## テスト戦略

### テストカバレッジ要件
- **単体テスト**: ≥80% コードカバレッジ
- **統合テスト**: 全API endpointとコマンド
- **機能テスト**: 主要ユーザーフロー
- **パフォーマンステスト**: 負荷テスト

### テストアプローチ
1. **単体テスト**
   - HandicapManager: ハンディキャップ値の設定・取得・検証
   - DataPackGenerator: データパック生成・更新ロジック
   - CommandHandler: コマンド解析・実行ロジック
   - MockBukkit使用でMinecraft環境をモック

2. **統合テスト**
   - コマンド実行テスト
   - スコアボード統合テスト
   - データパック生成テスト
   - 権限システム統合テスト

3. **機能テスト**
   - プレイヤーハンディキャップ設定フロー
   - データパック永続化フロー
   - 情報表示フロー

4. **パフォーマンステスト**
   - 大量プレイヤー環境でのテスト
   - 連続コマンド実行テスト
   - メモリリーク検証

### CI/CDパイプライン
```mermaid
graph LR
    A[コードプッシュ] --> B[コンパイル]
    B --> C[単体テスト]
    C --> D[統合テスト]
    D --> E[JAR生成]
    E --> F[機能テスト]
    F --> G[パフォーマンステスト]
    G --> H[リリース]
```

## 実装計画

### Phase 1: コアシステム
1. **HandicapManager**: スコアボード操作とハンディキャップ管理
2. **ParameterManager**: パラメーター管理システム
3. **基本コマンド**: `/handi player` と `/handi info` の実装
4. **DataPackGenerator**: システム用データパック生成

### Phase 2: パラメーター機能
1. **パラメーターコマンド**: `/handi param` サブコマンド群の実装
2. **パラメーターデータパック**: パラメーター設定の永続化
3. **管理コマンド**: reset, reload機能

### Phase 3: ユーザーエクスペリエンス
1. **表示システム**: タブリスト、アクションバー表示
2. **権限システム**: 細かい権限制御
3. **エラーハンドリング**: 包括的エラー処理

### Phase 4: 最適化・拡張
1. **パフォーマンス最適化**: キャッシュ、非同期処理
2. **テストカバレッジ**: 包括的テストスイート
3. **ドキュメント**: API ドキュメント、ユーザーガイド
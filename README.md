# CourseSelect 課不容緩：政大選課小助手

用 Java 寫的命令列小工具：貼上從政大選課系統複製的課程文字，自動解析課程、檢查衝堂、估算選上機率，並依「選上機率 + 個人興趣」排出建議的志願順序。

## 功能

- **解析課程**：把選課系統複製下來的文字（一門課兩行、欄位以 Tab 分隔）轉成課程資料（[courseParser.java](courseParser.java)）。
- **衝堂檢查**：比對上課時段（例如 `一D56`、`一678`），列出所有衝堂的課程組合（[courseConflict.java](courseConflict.java)）。
- **選上機率**：`機率 = min(1, 名額 / 登記人數)`；無人登記視為 100%。課程狀態不是「正常」時會產生警告（[ProbabilityCalculator.java](ProbabilityCalculator.java)）。
- **綜合分數**：`分數 = (w × 機率 + (1 − w) × 興趣/10) × 100`，興趣分數為 1–10，預設權重 `w = 0.4`（[ScoreCalculator.java](ScoreCalculator.java)）。
- **志願排序**：依分數由高到低排序，分數相同時以機率高者優先（[CourseSorter.java](CourseSorter.java)）。
- **表格輸出**：以表格顯示課程、機率與分數（[courseList.java](courseList.java)）。

## 專案結構

| 檔案 | 說明 |
|---|---|
| `Course.java` | 課程資料類別（科目代號相同視為同一門課） |
| `courseParser.java` | 文字解析 |
| `courseConflict.java` | 衝堂檢查 |
| `ProbabilityCalculator.java` | 選上機率計算 |
| `ScoreCalculator.java` | 綜合分數計算 |
| `CourseSorter.java` | 排序 |
| `courseList.java` | 表格輸出 |
| `main.java` | 命令列入口 |
| `testData.txt` | 範例課程資料 |
| `範例html檔案/` | 選課系統頁面範例 |

## 輸入格式

每門課兩行，欄位以 Tab 分隔：

- 第一行（6 欄）：序號、科目代號、課名、學分、教師、（時段前綴，不使用）
- 第二行（至少 5 欄）：`時段 / 時間 / 地點`、狀態、名額、登記人數、身分別

可直接參考 [testData.txt](data/testData.txt)。

## 執行

需要 JDK 11 以上。

```bash
javac *.java
java main
```

依提示貼上課程內容（以空行結束），再依序輸入每門課的興趣分數（1–10），即可得到建議的志願排序。

## 範例輸出

以下以 [testData.txt](testData.txt) 中的 4 門課為例（僅為示意，實際排版以終端機為準；`main.java` 目前使用權重 `w = 0.5`）。

```text
請先輸入一行「取消」（若要中止請依提示操作）：
取消
請直接貼上所有選課內容（提示：請從「最後一堂課」開始複製貼上，輸入空行結束輸入）：
（貼上課程文字後輸入空行）

==================== 選課分析表格 ====================
序號   | 科目代號       | 科目名稱                         | 學分    | 教師       | 上課時間/地點            | 機率       | 分數
--------------------------------------------------------------------------------------------------------
8    | 405898001  | 資料結構與演算法Data Structures and… | 3.0   | 許志堅      | mon13-16 / 大智190101 | -        | -
5    | 302795001  | 計算機程式設計Computer Programming | 3.0   | 蔡銘峰      | mon13-16 / 商館260311 | -        | -
12   | 701011001  | 離散數學Discrete Mathematics       | 3.0   | 張宜武      | tue08-10,thu08-09…   | -        | -
7    | 405897001  | 進階程式設計Advanced Computer Pro…  | 3.0   | 張景堯      | fri09-12 / 大勇210315 | -        | -

=== 衝堂課程檢查 ===
共 1 組衝堂：
1. 資料結構與演算法Data Structures and Algorithms（mon13-16） 與 計算機程式設計Computer Programming（mon13-16） 衝堂

請依序輸入每堂課的興趣分數（最低 1 分，最高 10 分，可用空白或換行分隔）：
「資料結構與演算法Data Structures and Algorithms」興趣分數 (1-10)：9
「計算機程式設計Computer Programming」興趣分數 (1-10)：7
「離散數學Discrete Mathematics」興趣分數 (1-10)：6
「進階程式設計Advanced Computer Programming」興趣分數 (1-10)：8

=== 推薦志願排序結果 ===

==================== 選課分析表格 ====================
序號   | 科目代號       | 科目名稱                         | 學分    | 教師       | 上課時間/地點            | 機率       | 分數
--------------------------------------------------------------------------------------------------------
1    | 405897001  | 進階程式設計Advanced Computer Pro…  | 3.0   | 張景堯      | fri09-12 / 大勇210315 | 100.0%   | 90.00
2    | 701011001  | 離散數學Discrete Mathematics       | 3.0   | 張宜武      | tue08-10,thu08-09…   | 100.0%   | 80.00
3    | 405898001  | 資料結構與演算法Data Structures and… | 3.0   | 許志堅      | mon13-16 / 大智190101 | 66.2%    | 78.11
4    | 302795001  | 計算機程式設計Computer Programming | 3.0   | 蔡銘峰      | mon13-16 / 商館260311 | 41.1%    | 55.55
```

計算方式（`w = 0.5`）：資料結構與演算法的機率為 100 / 151 ≈ 66.2%，分數為 (0.5 × 0.662 + 0.5 × 0.9) × 100 ≈ 78.11。

> 注意：目前 `main.java` 呼叫的類別／方法名稱（如 `probabilityCalculator`、`setInterest`）與其他模組尚未完全對齊，整合完成前可能無法直接編譯。

## 授權

見 [LICENSE](LICENSE)。

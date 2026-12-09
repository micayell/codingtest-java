# 코딩 테스트 합격자 되기 (자바 편) — 문제 풀이 아카이브

`코딩 테스트 합격자 되기 (자바 편)` 수록 97문제(챕터별 82문제 + 실전 모의고사 5회분 15문제)를 단원별 Java 패키지와 `PXX_문제명` 클래스명으로 분류·정리한 저장소입니다.

---

## 패키지 구조

```text
solution/
├── ch05_array/          # Ch.05 배열 (P01 ~ P07)
├── ch06_stack/          # Ch.06 스택 (P08 ~ P14)
├── ch07_queue/          # Ch.07 큐 (P15 ~ P17)
├── ch08_hash/           # Ch.08 해시 (P18 ~ P24)
├── ch09_tree/           # Ch.09 트리 (P25 ~ P29)
├── ch10_set/            # Ch.10 집합 (P30 ~ P33)
├── ch11_graph/          # Ch.11 그래프 (P34 ~ P42)
├── ch12_backtracking/   # Ch.12 백트래킹 (P43 ~ P49)
├── ch13_sort/           # Ch.13 정렬 (P50 ~ P58)
├── ch14_simulation/     # Ch.14 시뮬레이션 (P59 ~ P66)
├── ch15_dp/             # Ch.15 동적 계획법 (P67 ~ P76)
├── ch16_greedy/         # Ch.16 그리디 (P77 ~ P82)
├── mock01/              # 실전 모의고사 1회 (P83 ~ P85)
├── mock02/              # 실전 모의고사 2회 (P86 ~ P88)
├── mock03/              # 실전 모의고사 3회 (P89 ~ P91)
├── mock04/              # 실전 모의고사 4회 (P92 ~ P94)
└── mock05/              # 실전 모의고사 5회 (P95 ~ P97)
```

| 단원 | 패키지 | 문제 범위 | 문제 수 |
| :--- | :--- | :---: | :---: |
| [Ch.05 배열](#ch05-배열-ch05_array) | `ch05_array` | P01 ~ P07 | 7 |
| [Ch.06 스택](#ch06-스택-ch06_stack) | `ch06_stack` | P08 ~ P14 | 7 |
| [Ch.07 큐](#ch07-큐-ch07_queue) | `ch07_queue` | P15 ~ P17 | 3 |
| [Ch.08 해시](#ch08-해시-ch08_hash) | `ch08_hash` | P18 ~ P24 | 7 |
| [Ch.09 트리](#ch09-트리-ch09_tree) | `ch09_tree` | P25 ~ P29 | 5 |
| [Ch.10 집합](#ch10-집합-ch10_set) | `ch10_set` | P30 ~ P33 | 4 |
| [Ch.11 그래프](#ch11-그래프-ch11_graph) | `ch11_graph` | P34 ~ P42 | 9 |
| [Ch.12 백트래킹](#ch12-백트래킹-ch12_backtracking) | `ch12_backtracking` | P43 ~ P49 | 7 |
| [Ch.13 정렬](#ch13-정렬-ch13_sort) | `ch13_sort` | P50 ~ P58 | 9 |
| [Ch.14 시뮬레이션](#ch14-시뮬레이션-ch14_simulation) | `ch14_simulation` | P59 ~ P66 | 8 |
| [Ch.15 동적 계획법](#ch15-동적-계획법-ch15_dp) | `ch15_dp` | P67 ~ P76 | 10 |
| [Ch.16 그리디](#ch16-그리디-ch16_greedy) | `ch16_greedy` | P77 ~ P82 | 6 |
| [실전 모의고사 1~5회](#실전-모의고사-15회-mock01--mock05) | `mock01` ~ `mock05` | P83 ~ P97 | 15 |
| **합계** | **17개 패키지** | **P01 ~ P97** | **97** |

---

## 문제 목차

### Ch.05 배열 (`ch05_array`)

| 번호 | 문제명 | 파일 / 클래스 | 구분 | `main` |
| :---: | :--- | :--- | :---: | :---: |
| 01 | 배열 정렬하기 | [P01_SortArray.java](solution/ch05_array/P01_SortArray.java) | 책 예제 | O |
| 02 | 배열 제어하기 | [P02_ControlArray.java](solution/ch05_array/P02_ControlArray.java) | 책 예제 | O |
| 03 | 두 개 뽑아서 더하기 | [P03_PickTwoAndAdd.java](solution/ch05_array/P03_PickTwoAndAdd.java) | 기출/연습 | X |
| 04 | 모의고사 | [P04_MockExam.java](solution/ch05_array/P04_MockExam.java) | 기출/연습 | X |
| 05 | 행렬의 곱셈 | [P05_MatrixMultiplication.java](solution/ch05_array/P05_MatrixMultiplication.java) | 기출/연습 | X |
| 06 | 실패율 | [P06_FailureRate.java](solution/ch05_array/P06_FailureRate.java) | 기출/연습 | X |
| 07 | 방문 길이 | [P07_VisitLength.java](solution/ch05_array/P07_VisitLength.java) | 기출/연습 | X |

### Ch.06 스택 (`ch06_stack`)

| 번호 | 문제명 | 파일 / 클래스 | 구분 | `main` |
| :---: | :--- | :--- | :---: | :---: |
| 08 | 올바른 괄호 | [P08_ValidParentheses.java](solution/ch06_stack/P08_ValidParentheses.java) | 기출/연습 | X |
| 09 | 10진수를 2진수로 변환하기 | [P09_DecimalToBinary.java](solution/ch06_stack/P09_DecimalToBinary.java) | 책 예제 | O |
| 10 | 괄호 회전하기 | [P10_RotateParentheses.java](solution/ch06_stack/P10_RotateParentheses.java) | 기출/연습 | X |
| 11 | 짝지어 제거하기 | [P11_RemovePairs.java](solution/ch06_stack/P11_RemovePairs.java) | 기출/연습 | X |
| 12 | 주식 가격 | [P12_StockPrice.java](solution/ch06_stack/P12_StockPrice.java) | 기출/연습 | X |
| 13 | 크레인 인형 뽑기 게임 | [P13_CraneClawMachine.java](solution/ch06_stack/P13_CraneClawMachine.java) | 기출/연습 | X |
| 14 | 표 편집 | [P14_EditTable.java](solution/ch06_stack/P14_EditTable.java) | 기출/연습 | X |

### Ch.07 큐 (`ch07_queue`)

| 번호 | 문제명 | 파일 / 클래스 | 구분 | `main` |
| :---: | :--- | :--- | :---: | :---: |
| 15 | 요세푸스 문제 | [P15_JosephusProblem.java](solution/ch07_queue/P15_JosephusProblem.java) | 책 예제 | O |
| 16 | 기능 개발 | [P16_FeatureDevelopment.java](solution/ch07_queue/P16_FeatureDevelopment.java) | 기출/연습 | X |
| 17 | 카드 뭉치 | [P17_CardDeck.java](solution/ch07_queue/P17_CardDeck.java) | 기출/연습 | X |

### Ch.08 해시 (`ch08_hash`)

| 번호 | 문제명 | 파일 / 클래스 | 구분 | `main` |
| :---: | :--- | :--- | :---: | :---: |
| 18 | 두 개의 수로 특정 값 만들기 | [P18_TwoSumTarget.java](solution/ch08_hash/P18_TwoSumTarget.java) | 책 예제 | O |
| 19 | 완주하지 못한 선수 | [P19_IncompleteRunner.java](solution/ch08_hash/P19_IncompleteRunner.java) | 기출/연습 | X |
| 20 | 할인 행사 | [P20_DiscountEvent.java](solution/ch08_hash/P20_DiscountEvent.java) | 기출/연습 | X |
| 21 | 오픈 채팅방 | [P21_OpenChatRoom.java](solution/ch08_hash/P21_OpenChatRoom.java) | 기출/연습 | X |
| 22 | 베스트 앨범 | [P22_BestAlbum.java](solution/ch08_hash/P22_BestAlbum.java) | 기출/연습 | X |
| 23 | 신고 결과 받기 | [P23_ReportResult.java](solution/ch08_hash/P23_ReportResult.java) | 기출/연습 | X |
| 24 | 메뉴 리뉴얼 | [P24_MenuRenewal.java](solution/ch08_hash/P24_MenuRenewal.java) | 기출/연습 | X |

### Ch.09 트리 (`ch09_tree`)

| 번호 | 문제명 | 파일 / 클래스 | 구분 | `main` |
| :---: | :--- | :--- | :---: | :---: |
| 25 | 트리 순회 | [P25_TreeTraversal.java](solution/ch09_tree/P25_TreeTraversal.java) | 책 예제 | O |
| 26 | 예상 대진표 | [P26_ExpectedBracket.java](solution/ch09_tree/P26_ExpectedBracket.java) | 기출/연습 | X |
| 27 | 다단계 칫솔 판매 | [P27_MultilevelToothbrushSales.java](solution/ch09_tree/P27_MultilevelToothbrushSales.java) | 기출/연습 | X |
| 28 | 양과 늑대 | [P28_SheepAndWolf.java](solution/ch09_tree/P28_SheepAndWolf.java) | 기출/연습 | X |
| 29 | 길 찾기 게임 | [P29_FindPathGame.java](solution/ch09_tree/P29_FindPathGame.java) | 기출/연습 | X |

### Ch.10 집합 (`ch10_set`)

| 번호 | 문제명 | 파일 / 클래스 | 구분 | `main` |
| :---: | :--- | :--- | :---: | :---: |
| 30 | 간단한 유니온-파인드 구현 | [P30_UnionFind.java](solution/ch10_set/P30_UnionFind.java) | 책 예제 | O |
| 31 | 폰켓몬 | [P31_Ponketmon.java](solution/ch10_set/P31_Ponketmon.java) | 기출/연습 | X |
| 32 | 영어 끝말잇기 | [P32_EnglishWordChain.java](solution/ch10_set/P32_EnglishWordChain.java) | 기출/연습 | X |
| 33 | 섬 연결하기 | [P33_ConnectIslands.java](solution/ch10_set/P33_ConnectIslands.java) | 기출/연습 | X |

### Ch.11 그래프 (`ch11_graph`)

| 번호 | 문제명 | 파일 / 클래스 | 구분 | `main` |
| :---: | :--- | :--- | :---: | :---: |
| 34 | 깊이 우선 탐색 순회 | [P34_DfsTraversal.java](solution/ch11_graph/P34_DfsTraversal.java) | 책 예제 | O |
| 35 | 너비 우선 탐색 순회 | [P35_BfsTraversal.java](solution/ch11_graph/P35_BfsTraversal.java) | 책 예제 | O |
| 36 | 다익스트라 알고리즘 | [P36_DijkstraAlgorithm.java](solution/ch11_graph/P36_DijkstraAlgorithm.java) | 책 예제 | O |
| 37 | 게임 맵 최단 거리 | [P37_GameMapShortestPath.java](solution/ch11_graph/P37_GameMapShortestPath.java) | 기출/연습 | X |
| 38 | 네트워크 | [P38_Network.java](solution/ch11_graph/P38_Network.java) | 기출/연습 | X |
| 39 | 미로 탈출 | [P39_MazeEscape.java](solution/ch11_graph/P39_MazeEscape.java) | 기출/연습 | X |
| 40 | 배달 | [P40_Delivery.java](solution/ch11_graph/P40_Delivery.java) | 기출/연습 | X |
| 41 | 경주로 건설 | [P41_RaceTrackConstruction.java](solution/ch11_graph/P41_RaceTrackConstruction.java) | 기출/연습 | X |
| 42 | 전력망을 둘로 나누기 | [P42_SplitPowerGrid.java](solution/ch11_graph/P42_SplitPowerGrid.java) | 기출/연습 | X |

### Ch.12 백트래킹 (`ch12_backtracking`)

| 번호 | 문제명 | 파일 / 클래스 | 구분 | `main` |
| :---: | :--- | :--- | :---: | :---: |
| 43 | 1부터 N까지 합이 10이 되는 조합 | [P43_CombinationSumTen.java](solution/ch12_backtracking/P43_CombinationSumTen.java) | 책 예제 | O |
| 44 | 스도쿠 퍼즐 | [P44_SudokuPuzzle.java](solution/ch12_backtracking/P44_SudokuPuzzle.java) | 책 예제 | O |
| 45 | 피로도 | [P45_Fatigue.java](solution/ch12_backtracking/P45_Fatigue.java) | 기출/연습 | X |
| 46 | N-퀸 | [P46_NQueens.java](solution/ch12_backtracking/P46_NQueens.java) | 기출/연습 | X |
| 47 | 양궁대회 | [P47_ArcheryCompetition.java](solution/ch12_backtracking/P47_ArcheryCompetition.java) | 기출/연습 | X |
| 48 | 외벽 점검 | [P48_OuterWallInspection.java](solution/ch12_backtracking/P48_OuterWallInspection.java) | 기출/연습 | X |
| 49 | 사라지는 발판 | [P49_DisappearingFoothold.java](solution/ch12_backtracking/P49_DisappearingFoothold.java) | 기출/연습 | X |

### Ch.13 정렬 (`ch13_sort`)

| 번호 | 문제명 | 파일 / 클래스 | 구분 | `main` |
| :---: | :--- | :--- | :---: | :---: |
| 50 | 계수 정렬 구현하기 | [P50_CountingSort.java](solution/ch13_sort/P50_CountingSort.java) | 책 예제 | O |
| 51 | 정렬이 완료된 두 배열 합치기 | [P51_MergeSortedArrays.java](solution/ch13_sort/P51_MergeSortedArrays.java) | 책 예제 | O |
| 52 | 문자열 내 마음대로 정렬하기 | [P52_SortStringsCustom.java](solution/ch13_sort/P52_SortStringsCustom.java) | 기출/연습 | X |
| 53 | 정수 내림차순으로 배치하기 | [P53_SortIntegerDescending.java](solution/ch13_sort/P53_SortIntegerDescending.java) | 기출/연습 | X |
| 54 | K번째 수 | [P54_KthNumber.java](solution/ch13_sort/P54_KthNumber.java) | 기출/연습 | X |
| 55 | 가장 큰 수 | [P55_LargestNumber.java](solution/ch13_sort/P55_LargestNumber.java) | 기출/연습 | X |
| 56 | 튜플 | [P56_Tuple.java](solution/ch13_sort/P56_Tuple.java) | 기출/연습 | X |
| 57 | 지형 이동 | [P57_TerrainMovement.java](solution/ch13_sort/P57_TerrainMovement.java) | 기출/연습 | X |
| 58 | 전화번호 목록 | [P58_PhoneBook.java](solution/ch13_sort/P58_PhoneBook.java) | 기출/연습 | X |

### Ch.14 시뮬레이션 (`ch14_simulation`)

| 번호 | 문제명 | 파일 / 클래스 | 구분 | `main` |
| :---: | :--- | :--- | :---: | :---: |
| 59 | 배열 회전하기 | [P59_RotateMatrix.java](solution/ch14_simulation/P59_RotateMatrix.java) | 책 예제 | O |
| 60 | 두 행렬을 곱한 후 전치 행렬 만들기 | [P60_MatrixMultiplyAndTranspose.java](solution/ch14_simulation/P60_MatrixMultiplyAndTranspose.java) | 책 예제 | O |
| 61 | 달팽이 수열 만들기 | [P61_SnailMatrix.java](solution/ch14_simulation/P61_SnailMatrix.java) | 책 예제 | O |
| 62 | 이진 변환 반복하기 | [P62_RepeatBinaryTransformation.java](solution/ch14_simulation/P62_RepeatBinaryTransformation.java) | 기출/연습 | X |
| 63 | 롤케이크 자르기 | [P63_CutRollCake.java](solution/ch14_simulation/P63_CutRollCake.java) | 기출/연습 | X |
| 64 | 카펫 | [P64_Carpet.java](solution/ch14_simulation/P64_Carpet.java) | 기출/연습 | X |
| 65 | 점프와 순간 이동 | [P65_JumpAndTeleport.java](solution/ch14_simulation/P65_JumpAndTeleport.java) | 기출/연습 | X |
| 66 | 캐릭터의 좌표 | [P66_CharacterCoordinates.java](solution/ch14_simulation/P66_CharacterCoordinates.java) | 기출/연습 | X |

### Ch.15 동적 계획법 (`ch15_dp`)

| 번호 | 문제명 | 파일 / 클래스 | 구분 | `main` |
| :---: | :--- | :--- | :---: | :---: |
| 67 | LCS 길이 계산하기 | [P67_LcsLength.java](solution/ch15_dp/P67_LcsLength.java) | 책 예제 | O |
| 68 | LIS 길이 계산하기 | [P68_LisLength.java](solution/ch15_dp/P68_LisLength.java) | 책 예제 | O |
| 69 | 조약돌 문제 | [P69_PebblePlacement.java](solution/ch15_dp/P69_PebblePlacement.java) | 책 예제 | O |
| 70 | 피보나치 수 | [P70_FibonacciNumber.java](solution/ch15_dp/P70_FibonacciNumber.java) | 기출/연습 | X |
| 71 | 2 x n 타일링 | [P71_TwoByNTiling.java](solution/ch15_dp/P71_TwoByNTiling.java) | 기출/연습 | X |
| 72 | 정수 삼각형 | [P72_IntegerTriangle.java](solution/ch15_dp/P72_IntegerTriangle.java) | 기출/연습 | X |
| 73 | 땅따먹기 | [P73_Hopscotch.java](solution/ch15_dp/P73_Hopscotch.java) | 기출/연습 | X |
| 74 | 도둑질 | [P74_Thievery.java](solution/ch15_dp/P74_Thievery.java) | 기출/연습 | X |
| 75 | 가장 큰 정사각형 찾기 | [P75_LargestSquare.java](solution/ch15_dp/P75_LargestSquare.java) | 기출/연습 | X |
| 76 | 단어 퍼즐 | [P76_WordPuzzle.java](solution/ch15_dp/P76_WordPuzzle.java) | 기출/연습 | X |

### Ch.16 그리디 (`ch16_greedy`)

| 번호 | 문제명 | 파일 / 클래스 | 구분 | `main` |
| :---: | :--- | :--- | :---: | :---: |
| 77 | 거스름돈 주기 | [P77_CoinChange.java](solution/ch16_greedy/P77_CoinChange.java) | 책 예제 | O |
| 78 | 부분 배낭 문제 | [P78_FractionalKnapsack.java](solution/ch16_greedy/P78_FractionalKnapsack.java) | 책 예제 | O |
| 79 | 예산 | [P79_Budget.java](solution/ch16_greedy/P79_Budget.java) | 기출/연습 | X |
| 80 | 구명보트 | [P80_Lifeboat.java](solution/ch16_greedy/P80_Lifeboat.java) | 기출/연습 | X |
| 81 | 귤 고르기 | [P81_PickTangerines.java](solution/ch16_greedy/P81_PickTangerines.java) | 기출/연습 | X |
| 82 | 기지국 설치 | [P82_InstallBaseStations.java](solution/ch16_greedy/P82_InstallBaseStations.java) | 기출/연습 | X |

### 실전 모의고사 1~5회 (`mock01` ~ `mock05`)

| 번호 | 회차 | 문제명 | 파일 / 클래스 | `main` |
| :---: | :---: | :--- | :--- | :---: |
| 83 | 1회 | 미로 탈출 명령어 | [P83_MazeEscapeCommand.java](solution/mock01/P83_MazeEscapeCommand.java) | O |
| 84 | 1회 | 택배 배달과 수거하기 | [P84_DeliveryAndPickup.java](solution/mock01/P84_DeliveryAndPickup.java) | O |
| 85 | 1회 | 개인정보 수집 유효기간 | [P85_PrivacyExpiration.java](solution/mock01/P85_PrivacyExpiration.java) | X |
| 86 | 2회 | 110 옮기기 | [P86_Move110.java](solution/mock02/P86_Move110.java) | O |
| 87 | 2회 | 쿼드압축 후 개수 세기 | [P87_QuadCompression.java](solution/mock02/P87_QuadCompression.java) | O |
| 88 | 2회 | 없는 숫자 더하기 | [P88_AddMissingNumbers.java](solution/mock02/P88_AddMissingNumbers.java) | X |
| 89 | 3회 | 불량 사용자 | [P89_BannedUsers.java](solution/mock03/P89_BannedUsers.java) | O |
| 90 | 3회 | k진수에서 소수 개수 구하기 | [P90_CountPrimesInBaseK.java](solution/mock03/P90_CountPrimesInBaseK.java) | O |
| 91 | 3회 | 거리두기 확인하기 | [P91_CheckSocialDistancing.java](solution/mock03/P91_CheckSocialDistancing.java) | X |
| 92 | 4회 | 코딩 테스트 공부 | [P92_CodingTestStudy.java](solution/mock04/P92_CodingTestStudy.java) | O |
| 93 | 4회 | 두 큐 합 같게 만들기 | [P93_EqualizeTwoQueues.java](solution/mock04/P93_EqualizeTwoQueues.java) | X |
| 94 | 4회 | 숫자 게임 | [P94_NumberGame.java](solution/mock04/P94_NumberGame.java) | X |
| 95 | 5회 | 보석 쇼핑 | [P95_GemShopping.java](solution/mock05/P95_GemShopping.java) | X |
| 96 | 5회 | 파괴되지 않은 건물 | [P96_UndestroyedBuilding.java](solution/mock05/P96_UndestroyedBuilding.java) | O |
| 97 | 5회 | 로또의 최고 순위와 최저 순위 | [P97_LottoRankings.java](solution/mock05/P97_LottoRankings.java) | X |

##  가장 먼 노드 – 문제 설명 & 접근 방식 & 해결 과정 

### 문제
프로그래머스 49189 – 가장 먼 노드 

- 총 n개의 노드(1~n) 가 존재한다.
- 노드 간 연결 정보는 양방향(edge) 로 주어진다.
- 1번 노드에서 시작해 가장 멀리 떨어진 노드가 몇 개인지 찾아야 한다.

즉, 1번 노드 기준 최단 거리 배열을 만들고, 그 중 가장 큰 거리값을 가진 노드의 개수를 세는 문제다.

https://school.programmers.co.kr/learn/courses/30/lessons/49189?gad_source=1&gad_campaignid=22199869887&gbraid=0AAAAAC_c4nATPcVzL3FGlLpg5MM_hGTDM&gclid=CjwKCAiA0eTJBhBaEiwA-Pa-hX6ldiUXAEI-eT_A7LGBwAzKUGgcpbbon-J6J9vKE48kE_HpbfSf8RoCldEQAvD_BwE

---

### 접근 방식 
- 최단 거리 문제이니까 BFS 사용 

    1번 노드에서 모든 노드까지의 최단 거리를 구하는 형태 -> 가중치가 없는 그래프의 최단 거리이기에 BFS로 접근

- 양방향 간선 → 인접 리스트로 그래프 구성

    edge 배열을 그대로 쓰는 대신, BFS가 빠르게 탐색하도록
neighbors[] 라는 인접 리스트(Adjacency List) 로 전처리했다.

- 중복 방문을 막기 위한 visited 배열 필요

    양방향 그래프에서는 방문 체크가 없으면 무한 루프가 발생한다. 그래서 visited[] 를 두어 BFS 안정성을 확보했다. 

- 거리 저장 배열을 둬야 한다

    각 노드까지의 최단 거리를 알려면 distances[] 배열에 레벨(거리)를 기록해야 한다.

- 결과는 distances 배열에서 max 값의 개수

    거리 계산이 끝나면 최댓값을 찾고, 그 값을 가진 노드 수 계산  문제 설계 자체가 BFS와 거의 1:1로 매칭되므로
해결 과정 전체가 자연스럽게 BFS 중심으로 구성되어 있다.
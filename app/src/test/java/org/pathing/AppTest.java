package org.pathing;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.pathing.App;

@TestMethodOrder(OrderAnnotation.class)
public class AppTest {

  @Test
  @Order(1)
  void appHasDijkstra() {
    App classUnderTest = new App();
    assertNotNull(
      classUnderTest.dijkstra(null, 0, 1),
      "app should have Dijkstra"
    );
  }

  @Test
  @Order(2)
  void appDijkstraWorksUnweighted() {
    App classUnderTest = new App();
    Graph graph = new Graph();
    int[][] edges = {
      { 1, 2 },
      { 1, 3 },
      { 1, 5 },
      { 2, 4 },
      { 4, 3 },
      { 3, 5 },
    };
    graph.addEdges(edges);
    int[][] expectations = {
      { 1, 2, 1 },
      { 1, 5, 1 },
      { 1, 3, 1 },
      { 2, 5, 3 },
      { 4, 1, -1 },
      { 3, 5, 1 },
    };
    for (int[] expectation : expectations) {
      assertEquals(
        expectation[2],
        classUnderTest.dijkstra(graph, expectation[0], expectation[1]),
        "app dijkstra isn't working with an unweighted graph"
      );
    }
  }

  @Test
  @Order(3)
  void appDijkstraWorksWeighted() {
    App classUnderTest = new App();
    Graph graph = new Graph();
    int[][] edges = {
      { 1, 2, 4 },
      { 1, 3, 2 },
      { 1, 5 },
      { 2, 4, 8 },
      { 4, 3 },
      { 3, 5 },
    };
    graph.addEdges(edges);
    int[][] expectations = {
      { 1, 2, 4 },
      { 1, 5, 1 },
      { 1, 3, 2 },
      { 2, 5, 10 },
      { 4, 1, -1 },
      { 3, 5, 1 },
    };
    for (int[] expectation : expectations) {
      assertEquals(
        expectation[2],
        classUnderTest.dijkstra(graph, expectation[0], expectation[1]),
        "app dijkstra isn't working with an weighted graph"
      );
    }
  }
}

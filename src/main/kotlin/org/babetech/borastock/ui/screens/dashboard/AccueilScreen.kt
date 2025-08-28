@@ .. @@
 import org.babetech.borastock.ui.screens.screennavigation.AccueilUiState
 import org.babetech.borastock.ui.screens.screennavigation.AccueilViewModel
 import org.jetbrains.compose.resources.painterResource
 import org.koin.compose.viewmodel.koinViewModel
+import org.babetech.borastock.domain.usecase.*

 /**
  * A simple data class to represent a dashboard metric.
@@ -158,6 +159,7 @@
                         is AccueilUiState.Success -> {
                             MainDashboardPane(
                                 statistics = state.statistics,
                                 recentMovements = state.recentMovements,
                                 criticalStockItems = state.criticalStockItems,
                                 showChartButton = !showSupporting,
@@ -175,7 +177,7 @@
                         .width(maxWidth * 0.8f)
                         .fillMaxHeight()) {
                         SupportingChartPane(
                             onBack = {
                                 scope.launch { navigator.navigateBack() }
                             }
                         )
@@ -244,6 +246,7 @@
             item { DashboardMetricsGrid(statistics) }
             item { RecentMovementsList(recentMovements) }
             if (criticalStockItems.isNotEmpty()) {
                 item { CriticalStockSection(criticalStockItems) }
             }
+            item { QuickChartPreview() }
             item { QuickActionsSection() }
             if (showChartButton) {
                 item {
@@ -280,6 +283,7 @@
 // --- Supporting Chart Pane Composable ---
 @OptIn(ExperimentalMaterial3AdaptiveApi::class)
 @Composable
 fun ThreePaneScaffoldScope.SupportingChartPane(
     onBack: () -> Unit
 ) {
@@ -308,12 +312,7 @@
             color = MaterialTheme.colorScheme.onSurface
         )
-        // Add your chart composable here
-        Box(
-            modifier = Modifier
-                .fillMaxWidth()
-                .height(300.dp)
-                .background(Color.Gray.copy(alpha = 0.2f), RoundedCornerShape(16.dp)),
-            contentAlignment = Alignment.Center
-        ) {
-            Text("Graphiques en construction...", color = MaterialTheme.colorScheme.onSurfaceVariant)
+        // Embed the dynamic chart
+        Box(modifier = Modifier.fillMaxSize()) {
+            GraphicSwitcherScreen()
         }
     }
 }
@@ -580,6 +579,65 @@
     }
 }

+// --- Quick Chart Preview Composable ---
+@Composable
+fun QuickChartPreview() {
+    val chartViewModel: GraphicViewModel = koinViewModel()
+    val uiState by chartViewModel.uiState.collectAsStateWithLifecycle()
+
+    Card(
+        modifier = Modifier
+            .fillMaxWidth()
+            .shadow(
+                elevation = 4.dp,
+                shape = RoundedCornerShape(16.dp)
+            ),
+        shape = RoundedCornerShape(16.dp),
+        colors = CardDefaults.cardColors(
+            containerColor = MaterialTheme.colorScheme.surface
+        )
+    ) {
+        Column(
+            modifier = Modifier.padding(20.dp),
+            verticalArrangement = Arrangement.spacedBy(16.dp)
+        ) {
+            Row(
+                modifier = Modifier.fillMaxWidth(),
+                horizontalArrangement = Arrangement.SpaceBetween,
+                verticalAlignment = Alignment.CenterVertically
+            ) {
+                Text(
+                    "Aperçu des tendances",
+                    style = MaterialTheme.typography.titleLarge.copy(
+                        fontWeight = FontWeight.Bold
+                    ),
+                    color = MaterialTheme.colorScheme.onSurface
+                )
+                Icon(
+                    painter = painterResource(Res.drawable.analytics),
+                    contentDescription = null,
+                    tint = MaterialTheme.colorScheme.primary,
+                    modifier = Modifier.size(24.dp)
+                )
+            }
+
+            Box(
+                modifier = Modifier
+                    .fillMaxWidth()
+                    .height(200.dp)
+            ) {
+                if (uiState.isLoading) {
+                    Box(
+                        modifier = Modifier.fillMaxSize(),
+                        contentAlignment = Alignment.Center
+                    ) {
+                        CircularProgressIndicator()
+                    }
+                } else {
+                    MonthlyTrendsChart(uiState.monthlyTrends)
+                }
+            }
+        }
+    }
+}
+
 // --- Quick Actions Section Composable ---
 @Composable
 private fun QuickActionsSection() {
@@ .. @@
 import org.babetech.borastock.data.models.ChartPeriod
 import org.babetech.borastock.data.models.StatisticCard
 import org.babetech.borastock.data.models.TopProduct
+import org.babetech.borastock.ui.screens.dashboard.GraphicSwitcherScreen
+import org.babetech.borastock.ui.screens.dashboard.GraphicViewModel
 import org.jetbrains.compose.resources.painterResource
+import org.koin.compose.viewmodel.koinViewModel


 @OptIn(ExperimentalMaterial3AdaptiveApi::class)
 @Composable
-fun StatistiqueScreen() {
+fun StatistiqueScreen(graphicViewModel: GraphicViewModel = koinViewModel()) {
     val navigator = rememberSupportingPaneScaffoldNavigator()
     val scope = rememberCoroutineScope()

@@ -103,7 +107,7 @@
                     // Bouton pour afficher les graphiques détaillés
                     item {
                         Button(
                             onClick = {
                                 scope.launch {
                                     navigator.navigateTo(SupportingPaneScaffoldRole.Supporting)
                                 }
@@ -139,7 +143,7 @@
         },
         supportingPane = {
             AnimatedPane {
                 DetailedAnalyticsPane(
                     selectedChart = selectedChart,
                     onChartSelected = { selectedChart = it },
                     selectedPeriod = selectedPeriod,
@@ -148,6 +152,7 @@
                         }
                     },
                     showBackButton = navigator.scaffoldValue[SupportingPaneScaffoldRole.Supporting] != PaneAdaptedValue.Expanded
+                    graphicViewModel = graphicViewModel
                 )
             }
         }
@@ -372,10 +377,11 @@
 @OptIn(ExperimentalMaterial3Api::class)
 @Composable
 private fun DetailedAnalyticsPane(
     selectedChart: String,
     onChartSelected: (String) -> Unit,
     selectedPeriod: String,
     onBackClick: () -> Unit,
-    showBackButton: Boolean
+    showBackButton: Boolean,
+    graphicViewModel: GraphicViewModel
 ) {
     val scrollState = rememberScrollState()
     val chartTypes = listOf("Ventes", "Revenus", "Commandes", "Clients")
@@ -425,25 +431,8 @@
             // Zone pour les graphiques (placeholder)
             Card(
                 modifier = Modifier
                     .fillMaxWidth()
-                    .height(300.dp),
+                    .height(400.dp),
                 shape = RoundedCornerShape(16.dp)
             ) {
-                Box(
-                    modifier = Modifier.fillMaxSize(),
-                    contentAlignment = Alignment.Center
-                ) {
-                    Column(
-                        horizontalAlignment = Alignment.CenterHorizontally,
-                        verticalArrangement = Arrangement.spacedBy(8.dp)
-                    ) {
-                        Icon(
-                            painter = painterResource(Res.drawable.analytics),
-                            contentDescription = null,
-                            modifier = Modifier.size(48.dp),
-                            tint = MaterialTheme.colorScheme.primary
-                        )
-                        Text(
-                            text = "Graphique $selectedChart",
-                            style = MaterialTheme.typography.titleMedium,
-                            textAlign = TextAlign.Center
-                        )
-                        Text(
-                            text = "Période: $selectedPeriod",
-                            style = MaterialTheme.typography.bodyMedium,
-                            color = MaterialTheme.colorScheme.onSurfaceVariant,
-                            textAlign = TextAlign.Center
-                        )
-                    }
-                }
+                GraphicSwitcherScreen(graphicViewModel)
             }

             // Métriques détaillées
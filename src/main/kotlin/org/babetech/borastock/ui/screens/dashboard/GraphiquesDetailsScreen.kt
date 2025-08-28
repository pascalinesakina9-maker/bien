package org.babetech.borastock.ui.screens.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import borastock.composeapp.generated.resources.*
import org.babetech.borastock.domain.usecase.*
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

data class ChartCard(
    val title: String,
    val description: String,
    val icon: org.jetbrains.compose.resources.DrawableResource,
    val color: Color,
    val chartType: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GraphiquesDetailsScreen(
    onBackClick: () -> Unit,
    viewModel: GraphicViewModel = koinViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var selectedChart by remember { mutableStateOf<String?>(null) }

    val chartCards = listOf(
        ChartCard(
            title = "Évolution du Stock",
            description = "Suivi des entrées et sorties dans le temps",
            icon = Res.drawable.analytics,
            color = Color(0xFF3b82f6),
            chartType = "Evolution"
        ),
        ChartCard(
            title = "Répartition par Catégorie",
            description = "Distribution des produits par catégorie",
            icon = Res.drawable.piechart,
            color = Color(0xFF22c55e),
            chartType = "Categories"
        ),
        ChartCard(
            title = "Performance Fournisseurs",
            description = "Analyse des performances par fournisseur",
            icon = Res.drawable.barchart,
            color = Color(0xFFf59e0b),
            chartType = "Suppliers"
        ),
        ChartCard(
            title = "Alertes Stock Critique",
            description = "Produits en rupture ou stock faible",
            icon = Res.drawable.donutlarge,
            color = Color(0xFFef4444),
            chartType = "Alerts"
        ),
        ChartCard(
            title = "Tendances Mensuelles",
            description = "Évolution des tendances mois par mois",
            icon = Res.drawable.analytics,
            color = Color(0xFF8b5cf6),
            chartType = "Trends"
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "Analyses Détaillées",
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontWeight = FontWeight.Bold
                        )
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Retour")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.surface,
                            MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.3f)
                        )
                    )
                ),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header avec statistiques rapides
            item {
                QuickStatsHeader(uiState)
            }

            // Grille des cartes de graphiques
            item {
                Text(
                    text = "Analyses Disponibles",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            item {
                LazyVerticalGrid(
                    columns = GridCells.Adaptive(300.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.height(400.dp)
                ) {
                    items(chartCards) { card ->
                        ChartCardItem(
                            card = card,
                            isSelected = selectedChart == card.chartType,
                            onClick = { 
                                selectedChart = if (selectedChart == card.chartType) null else card.chartType
                            }
                        )
                    }
                }
            }

            // Affichage du graphique sélectionné
            selectedChart?.let { chartType ->
                item {
                    SelectedChartDisplay(
                        chartType = chartType,
                        uiState = uiState,
                        onClose = { selectedChart = null }
                    )
                }
            }
        }
    }
}

@Composable
private fun QuickStatsHeader(uiState: GraphicUiState) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 4.dp,
                shape = RoundedCornerShape(16.dp)
            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    painter = painterResource(Res.drawable.analytics),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(32.dp)
                )
                Text(
                    text = "Tableau de Bord Analytique",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                QuickStatItem(
                    label = "Catégories",
                    value = uiState.categoryDistribution.size.toString(),
                    color = Color(0xFF22c55e)
                )
                QuickStatItem(
                    label = "Fournisseurs",
                    value = uiState.supplierPerformance.size.toString(),
                    color = Color(0xFF3b82f6)
                )
                QuickStatItem(
                    label = "Alertes",
                    value = uiState.lowStockAlerts.size.toString(),
                    color = Color(0xFFef4444)
                )
                QuickStatItem(
                    label = "Tendances",
                    value = uiState.monthlyTrends.size.toString(),
                    color = Color(0xFF8b5cf6)
                )
            }
        }
    }
}

@Composable
private fun QuickStatItem(
    label: String,
    value: String,
    color: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineMedium.copy(
                fontWeight = FontWeight.Bold
            ),
            color = color
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun ChartCardItem(
    card: ChartCard,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = if (isSelected) 8.dp else 4.dp,
                shape = RoundedCornerShape(16.dp),
                spotColor = card.color.copy(alpha = 0.3f)
            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) 
                card.color.copy(alpha = 0.1f) 
            else 
                MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            color = card.color.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(card.icon),
                        contentDescription = null,
                        tint = card.color,
                        modifier = Modifier.size(24.dp)
                    )
                }
                
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = card.title,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = card.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            if (isSelected) {
                Divider(
                    color = card.color.copy(alpha = 0.3f),
                    thickness = 2.dp
                )
                Text(
                    text = "Graphique sélectionné",
                    style = MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Medium
                    ),
                    color = card.color
                )
            }
        }
    }
}

@Composable
private fun SelectedChartDisplay(
    chartType: String,
    uiState: GraphicUiState,
    onClose: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(16.dp)
            ),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Graphique Détaillé",
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )
                IconButton(onClick = onClose) {
                    Icon(
                        painter = painterResource(Res.drawable.ic_close),
                        contentDescription = "Fermer",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(400.dp)
            ) {
                if (uiState.isLoading) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                } else {
                    when (chartType) {
                        "Evolution" -> StockEvolutionChart(uiState.stockEvolution)
                        "Categories" -> CategoryDistributionChart(uiState.categoryDistribution)
                        "Suppliers" -> SupplierPerformanceChart(uiState.supplierPerformance)
                        "Alerts" -> LowStockAlertsChart(uiState.lowStockAlerts)
                        "Trends" -> MonthlyTrendsChart(uiState.monthlyTrends)
                    }
                }
            }
        }
    }
}
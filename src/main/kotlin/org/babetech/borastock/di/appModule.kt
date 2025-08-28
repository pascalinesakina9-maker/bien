@@ .. @@
 import org.babetech.borastock.ui.screens.screennavigation.exits.ExitsViewModel
 import org.babetech.borastock.ui.screens.screennavigation.suppliers.SuppliersViewModel
 import org.babetech.borastock.ui.screens.setup.viewmodel.CompanySetupViewModel
+import org.babetech.borastock.ui.screens.dashboard.GraphicViewModel
 import org.koin.core.module.dsl.viewModelOf
 import org.koin.dsl.module

@@ .. @@
     factory { GetStockMovementsUseCase(get()) }
     factory { GetStockStatisticsUseCase(get()) }
     factory { GetSuppliersDistributionUseCase(get()) }
+    
+    // Chart Use Cases
+    factory { GetStockEvolutionUseCase(get()) }
+    factory { GetCategoryDistributionUseCase(get()) }
+    factory { GetSupplierPerformanceUseCase(get()) }
+    factory { GetLowStockAlertsUseCase(get()) }
+    factory { GetMonthlyTrendsUseCase(get()) }

+    // Chart ViewModel
+    viewModelOf(::GraphicViewModel)

 }
package com.shilpakala.showcase.ui.screens.artist;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u000fR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0013"}, d2 = {"Lcom/shilpakala/showcase/ui/screens/artist/ArtisanDashboardViewModel;", "Landroidx/lifecycle/ViewModel;", "authRepository", "Lcom/shilpakala/showcase/domain/repository/AuthRepository;", "galleryRepository", "Lcom/shilpakala/showcase/domain/repository/GalleryRepository;", "(Lcom/shilpakala/showcase/domain/repository/AuthRepository;Lcom/shilpakala/showcase/domain/repository/GalleryRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/shilpakala/showcase/ui/screens/artist/ArtisanDashboardUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "deleteSculpture", "", "sculpture", "Lcom/shilpakala/showcase/domain/model/Sculpture;", "loadDashboardData", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ArtisanDashboardViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.shilpakala.showcase.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.shilpakala.showcase.domain.repository.GalleryRepository galleryRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.shilpakala.showcase.ui.screens.artist.ArtisanDashboardUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.shilpakala.showcase.ui.screens.artist.ArtisanDashboardUiState> uiState = null;
    
    @javax.inject.Inject()
    public ArtisanDashboardViewModel(@org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.domain.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.domain.repository.GalleryRepository galleryRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.shilpakala.showcase.ui.screens.artist.ArtisanDashboardUiState> getUiState() {
        return null;
    }
    
    public final void loadDashboardData() {
    }
    
    public final void deleteSculpture(@org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.domain.model.Sculpture sculpture) {
    }
}
package com.shilpakala.showcase.ui.screens.artist;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0013"}, d2 = {"Lcom/shilpakala/showcase/ui/screens/artist/ArtistViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/shilpakala/showcase/domain/repository/GalleryRepository;", "authRepository", "Lcom/shilpakala/showcase/domain/repository/AuthRepository;", "(Lcom/shilpakala/showcase/domain/repository/GalleryRepository;Lcom/shilpakala/showcase/domain/repository/AuthRepository;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/shilpakala/showcase/ui/screens/artist/ArtistUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "deleteArtist", "", "loadArtist", "id", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ArtistViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.shilpakala.showcase.domain.repository.GalleryRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.shilpakala.showcase.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.shilpakala.showcase.ui.screens.artist.ArtistUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.shilpakala.showcase.ui.screens.artist.ArtistUiState> uiState = null;
    
    @javax.inject.Inject()
    public ArtistViewModel(@org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.domain.repository.GalleryRepository repository, @org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.domain.repository.AuthRepository authRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.shilpakala.showcase.ui.screens.artist.ArtistUiState> getUiState() {
        return null;
    }
    
    public final void loadArtist(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
    }
    
    public final void deleteArtist() {
    }
}
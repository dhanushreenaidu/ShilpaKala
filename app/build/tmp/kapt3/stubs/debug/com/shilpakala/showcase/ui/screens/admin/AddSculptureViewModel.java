package com.shilpakala.showcase.ui.screens.admin;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\u0012\u001a\u0004\u0018\u00010\rJ\u0082\u0001\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\r0\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001f2\b\b\u0002\u0010$\u001a\u00020\rR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006%"}, d2 = {"Lcom/shilpakala/showcase/ui/screens/admin/AddSculptureViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/shilpakala/showcase/domain/repository/GalleryRepository;", "authRepository", "Lcom/shilpakala/showcase/domain/repository/AuthRepository;", "context", "Landroid/content/Context;", "(Lcom/shilpakala/showcase/domain/repository/GalleryRepository;Lcom/shilpakala/showcase/domain/repository/AuthRepository;Landroid/content/Context;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/shilpakala/showcase/ui/screens/admin/AddSculptureUiState;", "currentArtistId", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "getCurrentArtistId", "submitSculpture", "", "title", "description", "material", "dimensions", "weight", "priceText", "passedArtistId", "category", "heritageStyle", "tags", "", "imageUris", "Landroid/net/Uri;", "timelineStages", "Lcom/shilpakala/showcase/domain/model/TimelineStage;", "story", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class AddSculptureViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.shilpakala.showcase.domain.repository.GalleryRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.shilpakala.showcase.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.shilpakala.showcase.ui.screens.admin.AddSculptureUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.shilpakala.showcase.ui.screens.admin.AddSculptureUiState> uiState = null;
    @org.jetbrains.annotations.Nullable()
    private java.lang.String currentArtistId;
    
    @javax.inject.Inject()
    public AddSculptureViewModel(@org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.domain.repository.GalleryRepository repository, @org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.domain.repository.AuthRepository authRepository, @dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.shilpakala.showcase.ui.screens.admin.AddSculptureUiState> getUiState() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getCurrentArtistId() {
        return null;
    }
    
    public final void submitSculpture(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String description, @org.jetbrains.annotations.NotNull()
    java.lang.String material, @org.jetbrains.annotations.NotNull()
    java.lang.String dimensions, @org.jetbrains.annotations.NotNull()
    java.lang.String weight, @org.jetbrains.annotations.NotNull()
    java.lang.String priceText, @org.jetbrains.annotations.NotNull()
    java.lang.String passedArtistId, @org.jetbrains.annotations.NotNull()
    java.lang.String category, @org.jetbrains.annotations.NotNull()
    java.lang.String heritageStyle, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> tags, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends android.net.Uri> imageUris, @org.jetbrains.annotations.NotNull()
    java.util.List<com.shilpakala.showcase.domain.model.TimelineStage> timelineStages, @org.jetbrains.annotations.NotNull()
    java.lang.String story) {
    }
}
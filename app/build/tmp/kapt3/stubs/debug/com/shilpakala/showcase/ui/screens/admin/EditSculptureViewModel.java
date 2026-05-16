package com.shilpakala.showcase.ui.screens.admin;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0006\u0010\u0014\u001a\u00020\u0015J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\u000e\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000fJ\u0086\u0001\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010!\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020\u000f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\'0$2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0$R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006*"}, d2 = {"Lcom/shilpakala/showcase/ui/screens/admin/EditSculptureViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "repository", "Lcom/shilpakala/showcase/domain/repository/GalleryRepository;", "authRepository", "Lcom/shilpakala/showcase/domain/repository/AuthRepository;", "context", "Landroid/content/Context;", "(Landroidx/lifecycle/SavedStateHandle;Lcom/shilpakala/showcase/domain/repository/GalleryRepository;Lcom/shilpakala/showcase/domain/repository/AuthRepository;Landroid/content/Context;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/shilpakala/showcase/ui/screens/admin/EditSculptureUiState;", "sculptureId", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "clearError", "", "loadSculpture", "removeExistingImage", "url", "saveSculpture", "title", "description", "material", "dimensions", "weight", "priceText", "category", "heritageStyle", "story", "tags", "", "existingImages", "newImageUris", "Landroid/net/Uri;", "timelineStages", "Lcom/shilpakala/showcase/domain/model/TimelineStage;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class EditSculptureViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.shilpakala.showcase.domain.repository.GalleryRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.shilpakala.showcase.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String sculptureId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.shilpakala.showcase.ui.screens.admin.EditSculptureUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.shilpakala.showcase.ui.screens.admin.EditSculptureUiState> uiState = null;
    
    @javax.inject.Inject()
    public EditSculptureViewModel(@org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle, @org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.domain.repository.GalleryRepository repository, @org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.domain.repository.AuthRepository authRepository, @dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.shilpakala.showcase.ui.screens.admin.EditSculptureUiState> getUiState() {
        return null;
    }
    
    private final void loadSculpture() {
    }
    
    public final void saveSculpture(@org.jetbrains.annotations.NotNull()
    java.lang.String title, @org.jetbrains.annotations.NotNull()
    java.lang.String description, @org.jetbrains.annotations.NotNull()
    java.lang.String material, @org.jetbrains.annotations.NotNull()
    java.lang.String dimensions, @org.jetbrains.annotations.NotNull()
    java.lang.String weight, @org.jetbrains.annotations.NotNull()
    java.lang.String priceText, @org.jetbrains.annotations.NotNull()
    java.lang.String category, @org.jetbrains.annotations.NotNull()
    java.lang.String heritageStyle, @org.jetbrains.annotations.NotNull()
    java.lang.String story, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> tags, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> existingImages, @org.jetbrains.annotations.NotNull()
    java.util.List<? extends android.net.Uri> newImageUris, @org.jetbrains.annotations.NotNull()
    java.util.List<com.shilpakala.showcase.domain.model.TimelineStage> timelineStages) {
    }
    
    public final void removeExistingImage(@org.jetbrains.annotations.NotNull()
    java.lang.String url) {
    }
    
    public final void clearError() {
    }
}
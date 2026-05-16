package com.shilpakala.showcase.ui.screens.detail;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003Jy\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u00c6\u0001J\u0013\u0010+\u001a\u00020\u00032\b\u0010,\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010-\u001a\u00020.H\u00d6\u0001J\t\u0010/\u001a\u00020\u000fH\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001c\u00a8\u00060"}, d2 = {"Lcom/shilpakala/showcase/ui/screens/detail/DetailUiState;", "", "isLoading", "", "sculpture", "Lcom/shilpakala/showcase/domain/model/Sculpture;", "artist", "Lcom/shilpakala/showcase/domain/model/Artist;", "currentUser", "Lcom/shilpakala/showcase/domain/model/User;", "currentUserArtist", "isFavorite", "isDeleting", "deleteSuccess", "error", "", "snackbarMessage", "(ZLcom/shilpakala/showcase/domain/model/Sculpture;Lcom/shilpakala/showcase/domain/model/Artist;Lcom/shilpakala/showcase/domain/model/User;Lcom/shilpakala/showcase/domain/model/Artist;ZZZLjava/lang/String;Ljava/lang/String;)V", "getArtist", "()Lcom/shilpakala/showcase/domain/model/Artist;", "canEdit", "getCanEdit", "()Z", "getCurrentUser", "()Lcom/shilpakala/showcase/domain/model/User;", "getCurrentUserArtist", "getDeleteSuccess", "getError", "()Ljava/lang/String;", "getSculpture", "()Lcom/shilpakala/showcase/domain/model/Sculpture;", "getSnackbarMessage", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class DetailUiState {
    private final boolean isLoading = false;
    @org.jetbrains.annotations.Nullable()
    private final com.shilpakala.showcase.domain.model.Sculpture sculpture = null;
    @org.jetbrains.annotations.Nullable()
    private final com.shilpakala.showcase.domain.model.Artist artist = null;
    @org.jetbrains.annotations.Nullable()
    private final com.shilpakala.showcase.domain.model.User currentUser = null;
    @org.jetbrains.annotations.Nullable()
    private final com.shilpakala.showcase.domain.model.Artist currentUserArtist = null;
    private final boolean isFavorite = false;
    private final boolean isDeleting = false;
    private final boolean deleteSuccess = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String snackbarMessage = null;
    
    public DetailUiState(boolean isLoading, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.Sculpture sculpture, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.Artist artist, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.User currentUser, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.Artist currentUserArtist, boolean isFavorite, boolean isDeleting, boolean deleteSuccess, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.Nullable()
    java.lang.String snackbarMessage) {
        super();
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.Sculpture getSculpture() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.Artist getArtist() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.User getCurrentUser() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.Artist getCurrentUserArtist() {
        return null;
    }
    
    public final boolean isFavorite() {
        return false;
    }
    
    public final boolean isDeleting() {
        return false;
    }
    
    public final boolean getDeleteSuccess() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getSnackbarMessage() {
        return null;
    }
    
    public final boolean getCanEdit() {
        return false;
    }
    
    public DetailUiState() {
        super();
    }
    
    public final boolean component1() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.Sculpture component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.Artist component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.User component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.Artist component5() {
        return null;
    }
    
    public final boolean component6() {
        return false;
    }
    
    public final boolean component7() {
        return false;
    }
    
    public final boolean component8() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.shilpakala.showcase.ui.screens.detail.DetailUiState copy(boolean isLoading, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.Sculpture sculpture, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.Artist artist, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.User currentUser, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.Artist currentUserArtist, boolean isFavorite, boolean isDeleting, boolean deleteSuccess, @org.jetbrains.annotations.Nullable()
    java.lang.String error, @org.jetbrains.annotations.Nullable()
    java.lang.String snackbarMessage) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}
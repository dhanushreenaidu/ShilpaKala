package com.shilpakala.showcase.ui.screens.home;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0002\u0010\u0012J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\t0\u0005H\u00c6\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005H\u00c6\u0003J\t\u0010\'\u001a\u00020\u000bH\u00c6\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\u0091\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00052\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\b\b\u0002\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000bH\u00c6\u0001J\u0013\u0010,\u001a\u00020\u00032\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010.\u001a\u00020/H\u00d6\u0001J\t\u00100\u001a\u00020\u000bH\u00d6\u0001R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u001eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\f\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001a\u00a8\u00061"}, d2 = {"Lcom/shilpakala/showcase/ui/screens/home/HomeUiState;", "", "isLoading", "", "featuredSculptures", "", "Lcom/shilpakala/showcase/domain/model/Sculpture;", "recentSculptures", "featuredArtists", "Lcom/shilpakala/showcase/domain/model/Artist;", "categories", "", "selectedCategory", "filteredSculptures", "currentUser", "Lcom/shilpakala/showcase/domain/model/User;", "artistProfile", "error", "(ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Lcom/shilpakala/showcase/domain/model/User;Lcom/shilpakala/showcase/domain/model/Artist;Ljava/lang/String;)V", "getArtistProfile", "()Lcom/shilpakala/showcase/domain/model/Artist;", "getCategories", "()Ljava/util/List;", "getCurrentUser", "()Lcom/shilpakala/showcase/domain/model/User;", "getError", "()Ljava/lang/String;", "getFeaturedArtists", "getFeaturedSculptures", "getFilteredSculptures", "()Z", "getRecentSculptures", "getSelectedCategory", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"})
public final class HomeUiState {
    private final boolean isLoading = false;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.shilpakala.showcase.domain.model.Sculpture> featuredSculptures = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.shilpakala.showcase.domain.model.Sculpture> recentSculptures = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.shilpakala.showcase.domain.model.Artist> featuredArtists = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<java.lang.String> categories = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String selectedCategory = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.shilpakala.showcase.domain.model.Sculpture> filteredSculptures = null;
    @org.jetbrains.annotations.Nullable()
    private final com.shilpakala.showcase.domain.model.User currentUser = null;
    @org.jetbrains.annotations.Nullable()
    private final com.shilpakala.showcase.domain.model.Artist artistProfile = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    
    public HomeUiState(boolean isLoading, @org.jetbrains.annotations.NotNull()
    java.util.List<com.shilpakala.showcase.domain.model.Sculpture> featuredSculptures, @org.jetbrains.annotations.NotNull()
    java.util.List<com.shilpakala.showcase.domain.model.Sculpture> recentSculptures, @org.jetbrains.annotations.NotNull()
    java.util.List<com.shilpakala.showcase.domain.model.Artist> featuredArtists, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> categories, @org.jetbrains.annotations.NotNull()
    java.lang.String selectedCategory, @org.jetbrains.annotations.NotNull()
    java.util.List<com.shilpakala.showcase.domain.model.Sculpture> filteredSculptures, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.User currentUser, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.Artist artistProfile, @org.jetbrains.annotations.Nullable()
    java.lang.String error) {
        super();
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.shilpakala.showcase.domain.model.Sculpture> getFeaturedSculptures() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.shilpakala.showcase.domain.model.Sculpture> getRecentSculptures() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.shilpakala.showcase.domain.model.Artist> getFeaturedArtists() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> getCategories() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getSelectedCategory() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.shilpakala.showcase.domain.model.Sculpture> getFilteredSculptures() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.User getCurrentUser() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.Artist getArtistProfile() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    public HomeUiState() {
        super();
    }
    
    public final boolean component1() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component10() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.shilpakala.showcase.domain.model.Sculpture> component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.shilpakala.showcase.domain.model.Sculpture> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.shilpakala.showcase.domain.model.Artist> component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<java.lang.String> component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.shilpakala.showcase.domain.model.Sculpture> component7() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.User component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.Artist component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.shilpakala.showcase.ui.screens.home.HomeUiState copy(boolean isLoading, @org.jetbrains.annotations.NotNull()
    java.util.List<com.shilpakala.showcase.domain.model.Sculpture> featuredSculptures, @org.jetbrains.annotations.NotNull()
    java.util.List<com.shilpakala.showcase.domain.model.Sculpture> recentSculptures, @org.jetbrains.annotations.NotNull()
    java.util.List<com.shilpakala.showcase.domain.model.Artist> featuredArtists, @org.jetbrains.annotations.NotNull()
    java.util.List<java.lang.String> categories, @org.jetbrains.annotations.NotNull()
    java.lang.String selectedCategory, @org.jetbrains.annotations.NotNull()
    java.util.List<com.shilpakala.showcase.domain.model.Sculpture> filteredSculptures, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.User currentUser, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.Artist artistProfile, @org.jetbrains.annotations.Nullable()
    java.lang.String error) {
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
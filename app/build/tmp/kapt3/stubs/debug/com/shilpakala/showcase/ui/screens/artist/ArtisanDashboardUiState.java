package com.shilpakala.showcase.ui.screens.artist;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0002\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u0007H\u00c6\u0003J\t\u0010#\u001a\u00020\fH\u00c6\u0003J\t\u0010$\u001a\u00020\fH\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003Jk\u0010\'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00c6\u0001J\u0013\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010*\u001a\u00020\fH\u00d6\u0001J\t\u0010+\u001a\u00020\u0010H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\r\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001d\u00a8\u0006,"}, d2 = {"Lcom/shilpakala/showcase/ui/screens/artist/ArtisanDashboardUiState;", "", "isLoading", "", "artistProfile", "Lcom/shilpakala/showcase/domain/model/Artist;", "mySculptures", "", "Lcom/shilpakala/showcase/domain/model/Sculpture;", "recentInquiries", "Lcom/shilpakala/showcase/domain/model/Inquiry;", "totalViews", "", "totalInquiries", "mostViewedSculpture", "error", "", "(ZLcom/shilpakala/showcase/domain/model/Artist;Ljava/util/List;Ljava/util/List;IILcom/shilpakala/showcase/domain/model/Sculpture;Ljava/lang/String;)V", "getArtistProfile", "()Lcom/shilpakala/showcase/domain/model/Artist;", "getError", "()Ljava/lang/String;", "()Z", "getMostViewedSculpture", "()Lcom/shilpakala/showcase/domain/model/Sculpture;", "getMySculptures", "()Ljava/util/List;", "getRecentInquiries", "getTotalInquiries", "()I", "getTotalViews", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
public final class ArtisanDashboardUiState {
    private final boolean isLoading = false;
    @org.jetbrains.annotations.Nullable()
    private final com.shilpakala.showcase.domain.model.Artist artistProfile = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.shilpakala.showcase.domain.model.Sculpture> mySculptures = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.shilpakala.showcase.domain.model.Inquiry> recentInquiries = null;
    private final int totalViews = 0;
    private final int totalInquiries = 0;
    @org.jetbrains.annotations.Nullable()
    private final com.shilpakala.showcase.domain.model.Sculpture mostViewedSculpture = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    
    public ArtisanDashboardUiState(boolean isLoading, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.Artist artistProfile, @org.jetbrains.annotations.NotNull()
    java.util.List<com.shilpakala.showcase.domain.model.Sculpture> mySculptures, @org.jetbrains.annotations.NotNull()
    java.util.List<com.shilpakala.showcase.domain.model.Inquiry> recentInquiries, int totalViews, int totalInquiries, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.Sculpture mostViewedSculpture, @org.jetbrains.annotations.Nullable()
    java.lang.String error) {
        super();
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.Artist getArtistProfile() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.shilpakala.showcase.domain.model.Sculpture> getMySculptures() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.shilpakala.showcase.domain.model.Inquiry> getRecentInquiries() {
        return null;
    }
    
    public final int getTotalViews() {
        return 0;
    }
    
    public final int getTotalInquiries() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.Sculpture getMostViewedSculpture() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    public ArtisanDashboardUiState() {
        super();
    }
    
    public final boolean component1() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.Artist component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.shilpakala.showcase.domain.model.Sculpture> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.shilpakala.showcase.domain.model.Inquiry> component4() {
        return null;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final int component6() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.shilpakala.showcase.domain.model.Sculpture component7() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.shilpakala.showcase.ui.screens.artist.ArtisanDashboardUiState copy(boolean isLoading, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.Artist artistProfile, @org.jetbrains.annotations.NotNull()
    java.util.List<com.shilpakala.showcase.domain.model.Sculpture> mySculptures, @org.jetbrains.annotations.NotNull()
    java.util.List<com.shilpakala.showcase.domain.model.Inquiry> recentInquiries, int totalViews, int totalInquiries, @org.jetbrains.annotations.Nullable()
    com.shilpakala.showcase.domain.model.Sculpture mostViewedSculpture, @org.jetbrains.annotations.Nullable()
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
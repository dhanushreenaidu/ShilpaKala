package com.shilpakala.showcase.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0014\u0010\u0015J,\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001a\u0010\u001bJ$\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001d\u001a\u00020\nH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001e\u0010\u001fJ$\u0010 \u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010!\u001a\u00020\u0007H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\"\u0010#J\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b%\u0010&J$\u0010\'\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010(\u001a\u00020\u0018H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b)\u0010*J$\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010,\u001a\u00020\u0018H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b-\u0010*J$\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010(\u001a\u00020\u0018H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b/\u0010*J2\u00100\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010(\u001a\u00020\u00182\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00180\tH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b2\u00103J\u0014\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t05H\u0016J\u0014\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\t05H\u0016J\u0014\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t05H\u0016J\u0018\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0005052\u0006\u0010(\u001a\u00020\u0018H\u0016J\u0018\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0005052\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001c\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\t052\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0014\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\t05H\u0016J\u0014\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t05H\u0016J\u0014\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t05H\u0016J\u001c\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\t052\u0006\u0010@\u001a\u00020\u0018H\u0016J\u001c\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\t052\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0007052\u0006\u0010(\u001a\u00020\u0018H\u0016J\u001c\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t052\u0006\u0010@\u001a\u00020\u0018H\u0016J\u001c\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t052\u0006\u0010E\u001a\u00020\u0018H\u0016J\u0014\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\t05H\u0016J\u001e\u0010G\u001a\b\u0012\u0004\u0012\u00020H052\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J$\u0010I\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bJ\u0010*J,\u0010K\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bL\u0010\u001bJ\u001c\u0010M\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\t052\u0006\u0010N\u001a\u00020\u0018H\u0016J,\u0010O\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010P\u001a\u00020HH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bQ\u0010RJ4\u0010S\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010@\u001a\u00020\u00182\u0006\u0010T\u001a\u00020\u0018H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bU\u0010VJ$\u0010W\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bX\u0010\u0010J$\u0010Y\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010!\u001a\u00020\u0007H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bZ\u0010#J,\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00180\f2\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020\u0018H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b_\u0010`J,\u0010a\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010@\u001a\u00020\u00182\u0006\u0010b\u001a\u00020HH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bc\u0010RR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006d"}, d2 = {"Lcom/shilpakala/showcase/data/repository/FakeGalleryRepositoryImpl;", "Lcom/shilpakala/showcase/domain/repository/GalleryRepository;", "()V", "dummyArtists", "", "Lcom/shilpakala/showcase/domain/model/Artist;", "dummySculptures", "Lcom/shilpakala/showcase/domain/model/Sculpture;", "dummyStories", "", "Lcom/shilpakala/showcase/domain/model/HeritageStory;", "addArtist", "Lkotlin/Result;", "", "artist", "addArtist-gIAlu-s", "(Lcom/shilpakala/showcase/domain/model/Artist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addCollection", "collection", "Lcom/shilpakala/showcase/domain/model/HeritageCollection;", "addCollection-gIAlu-s", "(Lcom/shilpakala/showcase/domain/model/HeritageCollection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addFavorite", "userId", "", "sculptureId", "addFavorite-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addHeritageStory", "story", "addHeritageStory-gIAlu-s", "(Lcom/shilpakala/showcase/domain/model/HeritageStory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addSculpture", "sculpture", "addSculpture-gIAlu-s", "(Lcom/shilpakala/showcase/domain/model/Sculpture;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAllData", "clearAllData-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteArtist", "id", "deleteArtist-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteImage", "imageUrl", "deleteImage-gIAlu-s", "deleteSculpture", "deleteSculpture-gIAlu-s", "deleteSculptureWithImages", "imageUrls", "deleteSculptureWithImages-0E7RQCE", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllArtists", "Lkotlinx/coroutines/flow/Flow;", "getAllCollections", "getAllSculptures", "getArtistById", "getArtistByUserId", "getFavoriteSculptureIds", "getFeaturedArtists", "getFeaturedSculptures", "getHeritageStories", "getInquiriesForArtist", "Lcom/shilpakala/showcase/domain/model/Inquiry;", "artistId", "getInquiriesForUser", "getSculptureById", "getSculpturesByArtist", "getSculpturesByCategory", "category", "getTrendingCollections", "isFavorite", "", "recordView", "recordView-gIAlu-s", "removeFavorite", "removeFavorite-0E7RQCE", "searchSculptures", "query", "toggleFeatureSculpture", "isFeatured", "toggleFeatureSculpture-0E7RQCE", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackInquiry", "buyerId", "trackInquiry-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateArtist", "updateArtist-gIAlu-s", "updateSculpture", "updateSculpture-gIAlu-s", "uploadImage", "imageBytes", "", "fileName", "uploadImage-0E7RQCE", "([BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyArtist", "verified", "verifyArtist-0E7RQCE", "app_debug"})
public final class FakeGalleryRepositoryImpl implements com.shilpakala.showcase.domain.repository.GalleryRepository {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.shilpakala.showcase.domain.model.Artist> dummyArtists = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.shilpakala.showcase.domain.model.Sculpture> dummySculptures = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.shilpakala.showcase.domain.model.HeritageStory> dummyStories = null;
    
    @javax.inject.Inject()
    public FakeGalleryRepositoryImpl() {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Sculpture>> getFeaturedSculptures() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Sculpture>> getAllSculptures() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.shilpakala.showcase.domain.model.Sculpture> getSculptureById(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Artist>> getFeaturedArtists() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.shilpakala.showcase.domain.model.Artist> getArtistById(@org.jetbrains.annotations.NotNull()
    java.lang.String id) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.HeritageStory>> getHeritageStories() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Sculpture>> searchSculptures(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Sculpture>> getSculpturesByCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String category) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Sculpture>> getSculpturesByArtist(@org.jetbrains.annotations.NotNull()
    java.lang.String artistId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Artist>> getAllArtists() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.shilpakala.showcase.domain.model.Artist> getArtistByUserId(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.lang.Boolean> isFavorite(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String sculptureId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<java.lang.String>> getFavoriteSculptureIds(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Inquiry>> getInquiriesForArtist(@org.jetbrains.annotations.NotNull()
    java.lang.String artistId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.HeritageCollection>> getAllCollections() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.HeritageCollection>> getTrendingCollections() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Inquiry>> getInquiriesForUser(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
}
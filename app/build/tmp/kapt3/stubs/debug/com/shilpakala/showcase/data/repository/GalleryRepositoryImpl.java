package com.shilpakala.showcase.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0010\u0010\u0011J$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001b\u0010\u001cJ$\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b \u0010!J$\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010#\u001a\u00020$H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b%\u0010&J\u001c\u0010\'\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b(\u0010)J$\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010+\u001a\u00020\u0019H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b,\u0010-J$\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010/\u001a\u00020\u0019H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b0\u0010-J$\u00101\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010+\u001a\u00020\u0019H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b2\u0010-J2\u00103\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010+\u001a\u00020\u00192\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u001905H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b6\u00107J\u0014\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0509H\u0016J\u0014\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140509H\u0016J\u0014\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0509H\u0016J\u0018\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f092\u0006\u0010+\u001a\u00020\u0019H\u0016J\u0018\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f092\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001c\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001905092\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0014\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0509H\u0016J\u0014\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0509H\u0016J\u0014\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0509H\u0016J\u001c\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C05092\u0006\u0010D\u001a\u00020\u0019H\u0016J\u001c\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C05092\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$092\u0006\u0010+\u001a\u00020\u0019H\u0016J\u001c\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$05092\u0006\u0010D\u001a\u00020\u0019H\u0016J\u001c\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$05092\u0006\u0010I\u001a\u00020\u0019H\u0016J\u0014\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140509H\u0016J\u001e\u0010K\u001a\b\u0012\u0004\u0012\u00020L092\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J$\u0010M\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bN\u0010-J,\u0010O\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bP\u0010\u001cJ\u001c\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$05092\u0006\u0010R\u001a\u00020\u0019H\u0016J,\u0010S\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010T\u001a\u00020LH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bU\u0010VJ4\u0010W\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010D\u001a\u00020\u00192\u0006\u0010X\u001a\u00020\u0019H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bY\u0010ZJ$\u0010[\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\\\u0010\u0011J$\u0010]\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010#\u001a\u00020$H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b^\u0010&J,\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00190\f2\u0006\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020\u0019H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bc\u0010dJ,\u0010e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010D\u001a\u00020\u00192\u0006\u0010f\u001a\u00020LH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bg\u0010VR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006h"}, d2 = {"Lcom/shilpakala/showcase/data/repository/GalleryRepositoryImpl;", "Lcom/shilpakala/showcase/domain/repository/GalleryRepository;", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "storage", "Lcom/google/firebase/storage/FirebaseStorage;", "sculptureDao", "Lcom/shilpakala/showcase/data/local/dao/SculptureDao;", "artistDao", "Lcom/shilpakala/showcase/data/local/dao/ArtistDao;", "(Lcom/google/firebase/firestore/FirebaseFirestore;Lcom/google/firebase/storage/FirebaseStorage;Lcom/shilpakala/showcase/data/local/dao/SculptureDao;Lcom/shilpakala/showcase/data/local/dao/ArtistDao;)V", "addArtist", "Lkotlin/Result;", "", "artist", "Lcom/shilpakala/showcase/domain/model/Artist;", "addArtist-gIAlu-s", "(Lcom/shilpakala/showcase/domain/model/Artist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addCollection", "collection", "Lcom/shilpakala/showcase/domain/model/HeritageCollection;", "addCollection-gIAlu-s", "(Lcom/shilpakala/showcase/domain/model/HeritageCollection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addFavorite", "userId", "", "sculptureId", "addFavorite-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addHeritageStory", "story", "Lcom/shilpakala/showcase/domain/model/HeritageStory;", "addHeritageStory-gIAlu-s", "(Lcom/shilpakala/showcase/domain/model/HeritageStory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addSculpture", "sculpture", "Lcom/shilpakala/showcase/domain/model/Sculpture;", "addSculpture-gIAlu-s", "(Lcom/shilpakala/showcase/domain/model/Sculpture;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAllData", "clearAllData-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteArtist", "id", "deleteArtist-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteImage", "imageUrl", "deleteImage-gIAlu-s", "deleteSculpture", "deleteSculpture-gIAlu-s", "deleteSculptureWithImages", "imageUrls", "", "deleteSculptureWithImages-0E7RQCE", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllArtists", "Lkotlinx/coroutines/flow/Flow;", "getAllCollections", "getAllSculptures", "getArtistById", "getArtistByUserId", "getFavoriteSculptureIds", "getFeaturedArtists", "getFeaturedSculptures", "getHeritageStories", "getInquiriesForArtist", "Lcom/shilpakala/showcase/domain/model/Inquiry;", "artistId", "getInquiriesForUser", "getSculptureById", "getSculpturesByArtist", "getSculpturesByCategory", "category", "getTrendingCollections", "isFavorite", "", "recordView", "recordView-gIAlu-s", "removeFavorite", "removeFavorite-0E7RQCE", "searchSculptures", "query", "toggleFeatureSculpture", "isFeatured", "toggleFeatureSculpture-0E7RQCE", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackInquiry", "buyerId", "trackInquiry-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateArtist", "updateArtist-gIAlu-s", "updateSculpture", "updateSculpture-gIAlu-s", "uploadImage", "imageBytes", "", "fileName", "uploadImage-0E7RQCE", "([BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyArtist", "verified", "verifyArtist-0E7RQCE", "app_debug"})
public final class GalleryRepositoryImpl implements com.shilpakala.showcase.domain.repository.GalleryRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.firestore.FirebaseFirestore firestore = null;
    @org.jetbrains.annotations.NotNull()
    private final com.google.firebase.storage.FirebaseStorage storage = null;
    @org.jetbrains.annotations.NotNull()
    private final com.shilpakala.showcase.data.local.dao.SculptureDao sculptureDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.shilpakala.showcase.data.local.dao.ArtistDao artistDao = null;
    
    @javax.inject.Inject()
    public GalleryRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.google.firebase.firestore.FirebaseFirestore firestore, @org.jetbrains.annotations.NotNull()
    com.google.firebase.storage.FirebaseStorage storage, @org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.data.local.dao.SculptureDao sculptureDao, @org.jetbrains.annotations.NotNull()
    com.shilpakala.showcase.data.local.dao.ArtistDao artistDao) {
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
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Sculpture>> getSculpturesByArtist(@org.jetbrains.annotations.NotNull()
    java.lang.String artistId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Artist>> getFeaturedArtists() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Artist>> getAllArtists() {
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
    public kotlinx.coroutines.flow.Flow<com.shilpakala.showcase.domain.model.Artist> getArtistByUserId(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.HeritageStory>> getHeritageStories() {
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
    public kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Inquiry>> getInquiriesForUser(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
}
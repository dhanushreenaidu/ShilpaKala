package com.shilpakala.showcase.domain.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0012\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0007\u0010\bJ$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\n\u001a\u00020\u000bH\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\f\u0010\rJ,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0012\u0010\u0013J$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0015\u001a\u00020\u0016H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u001a\u001a\u00020\u001bH\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001c\u0010\u001dJ\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001f\u0010 J$\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\"\u001a\u00020\u0010H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b#\u0010$J$\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010&\u001a\u00020\u0010H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\'\u0010$J$\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\"\u001a\u00020\u0010H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b)\u0010$J2\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\"\u001a\u00020\u00102\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00100,H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b-\u0010.J\u0014\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060,00H&J\u0014\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0,00H&J\u0014\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0,00H&J\u0018\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006002\u0006\u0010\"\u001a\u00020\u0010H&J\u0018\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006002\u0006\u0010\u000f\u001a\u00020\u0010H&J\u001c\u00105\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100,002\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0014\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060,00H&J\u0014\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0,00H&J\u0014\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160,00H&J\u001c\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0,002\u0006\u0010;\u001a\u00020\u0010H&J\u001c\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020:0,002\u0006\u0010\u000f\u001a\u00020\u0010H&J\u0018\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b002\u0006\u0010\"\u001a\u00020\u0010H&J\u001c\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0,002\u0006\u0010;\u001a\u00020\u0010H&J\u001c\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0,002\u0006\u0010@\u001a\u00020\u0010H&J\u0014\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0,00H&J\u001e\u0010B\u001a\b\u0012\u0004\u0012\u00020C002\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H&J$\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bE\u0010$J,\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bG\u0010\u0013J\u001c\u0010H\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0,002\u0006\u0010I\u001a\u00020\u0010H&J,\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010K\u001a\u00020CH\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bL\u0010MJ4\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010;\u001a\u00020\u00102\u0006\u0010O\u001a\u00020\u0010H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bP\u0010QJ$\u0010R\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bS\u0010\bJ$\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u001a\u001a\u00020\u001bH\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bU\u0010\u001dJ,\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020\u0010H\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bZ\u0010[J,\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010;\u001a\u00020\u00102\u0006\u0010]\u001a\u00020CH\u00a6@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b^\u0010M\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006_"}, d2 = {"Lcom/shilpakala/showcase/domain/repository/GalleryRepository;", "", "addArtist", "Lkotlin/Result;", "", "artist", "Lcom/shilpakala/showcase/domain/model/Artist;", "addArtist-gIAlu-s", "(Lcom/shilpakala/showcase/domain/model/Artist;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addCollection", "collection", "Lcom/shilpakala/showcase/domain/model/HeritageCollection;", "addCollection-gIAlu-s", "(Lcom/shilpakala/showcase/domain/model/HeritageCollection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addFavorite", "userId", "", "sculptureId", "addFavorite-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addHeritageStory", "story", "Lcom/shilpakala/showcase/domain/model/HeritageStory;", "addHeritageStory-gIAlu-s", "(Lcom/shilpakala/showcase/domain/model/HeritageStory;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addSculpture", "sculpture", "Lcom/shilpakala/showcase/domain/model/Sculpture;", "addSculpture-gIAlu-s", "(Lcom/shilpakala/showcase/domain/model/Sculpture;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAllData", "clearAllData-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteArtist", "id", "deleteArtist-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteImage", "imageUrl", "deleteImage-gIAlu-s", "deleteSculpture", "deleteSculpture-gIAlu-s", "deleteSculptureWithImages", "imageUrls", "", "deleteSculptureWithImages-0E7RQCE", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllArtists", "Lkotlinx/coroutines/flow/Flow;", "getAllCollections", "getAllSculptures", "getArtistById", "getArtistByUserId", "getFavoriteSculptureIds", "getFeaturedArtists", "getFeaturedSculptures", "getHeritageStories", "getInquiriesForArtist", "Lcom/shilpakala/showcase/domain/model/Inquiry;", "artistId", "getInquiriesForUser", "getSculptureById", "getSculpturesByArtist", "getSculpturesByCategory", "category", "getTrendingCollections", "isFavorite", "", "recordView", "recordView-gIAlu-s", "removeFavorite", "removeFavorite-0E7RQCE", "searchSculptures", "query", "toggleFeatureSculpture", "isFeatured", "toggleFeatureSculpture-0E7RQCE", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackInquiry", "buyerId", "trackInquiry-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateArtist", "updateArtist-gIAlu-s", "updateSculpture", "updateSculpture-gIAlu-s", "uploadImage", "imageBytes", "", "fileName", "uploadImage-0E7RQCE", "([BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyArtist", "verified", "verifyArtist-0E7RQCE", "app_debug"})
public abstract interface GalleryRepository {
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Sculpture>> getFeaturedSculptures();
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Sculpture>> getAllSculptures();
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.shilpakala.showcase.domain.model.Sculpture> getSculptureById(@org.jetbrains.annotations.NotNull()
    java.lang.String id);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Sculpture>> getSculpturesByArtist(@org.jetbrains.annotations.NotNull()
    java.lang.String artistId);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Artist>> getFeaturedArtists();
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Artist>> getAllArtists();
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.shilpakala.showcase.domain.model.Artist> getArtistById(@org.jetbrains.annotations.NotNull()
    java.lang.String id);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<com.shilpakala.showcase.domain.model.Artist> getArtistByUserId(@org.jetbrains.annotations.NotNull()
    java.lang.String userId);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.HeritageStory>> getHeritageStories();
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.HeritageCollection>> getAllCollections();
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.HeritageCollection>> getTrendingCollections();
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Sculpture>> searchSculptures(@org.jetbrains.annotations.NotNull()
    java.lang.String query);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Sculpture>> getSculpturesByCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String category);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Boolean> isFavorite(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String sculptureId);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<java.lang.String>> getFavoriteSculptureIds(@org.jetbrains.annotations.NotNull()
    java.lang.String userId);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Inquiry>> getInquiriesForArtist(@org.jetbrains.annotations.NotNull()
    java.lang.String artistId);
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.shilpakala.showcase.domain.model.Inquiry>> getInquiriesForUser(@org.jetbrains.annotations.NotNull()
    java.lang.String userId);
}
package com.shilpakala.showcase.data.local;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&\u00a8\u0006\b"}, d2 = {"Lcom/shilpakala/showcase/data/local/ShilpaKalaDatabase;", "Landroidx/room/RoomDatabase;", "()V", "artistDao", "Lcom/shilpakala/showcase/data/local/dao/ArtistDao;", "sculptureDao", "Lcom/shilpakala/showcase/data/local/dao/SculptureDao;", "Companion", "app_debug"})
@androidx.room.Database(entities = {com.shilpakala.showcase.data.local.entity.SculptureEntity.class, com.shilpakala.showcase.data.local.entity.ArtistEntity.class}, version = 2, exportSchema = false)
@androidx.room.TypeConverters(value = {com.shilpakala.showcase.data.local.converter.Converters.class})
public abstract class ShilpaKalaDatabase extends androidx.room.RoomDatabase {
    @org.jetbrains.annotations.NotNull()
    public static final java.lang.String DATABASE_NAME = "shilpakala_db";
    @org.jetbrains.annotations.NotNull()
    public static final com.shilpakala.showcase.data.local.ShilpaKalaDatabase.Companion Companion = null;
    
    public ShilpaKalaDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.shilpakala.showcase.data.local.dao.SculptureDao sculptureDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.shilpakala.showcase.data.local.dao.ArtistDao artistDao();
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/shilpakala/showcase/data/local/ShilpaKalaDatabase$Companion;", "", "()V", "DATABASE_NAME", "", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
    }
}
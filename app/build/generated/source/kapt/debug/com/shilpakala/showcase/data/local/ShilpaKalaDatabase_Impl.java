package com.shilpakala.showcase.data.local;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.shilpakala.showcase.data.local.dao.ArtistDao;
import com.shilpakala.showcase.data.local.dao.ArtistDao_Impl;
import com.shilpakala.showcase.data.local.dao.SculptureDao;
import com.shilpakala.showcase.data.local.dao.SculptureDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ShilpaKalaDatabase_Impl extends ShilpaKalaDatabase {
  private volatile SculptureDao _sculptureDao;

  private volatile ArtistDao _artistDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(2) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `sculptures` (`id` TEXT NOT NULL, `title` TEXT NOT NULL, `artistId` TEXT NOT NULL, `images` TEXT NOT NULL, `category` TEXT NOT NULL, `material` TEXT NOT NULL, `description` TEXT NOT NULL, `dimensions` TEXT NOT NULL, `weight` TEXT NOT NULL, `price` REAL NOT NULL, `story` TEXT NOT NULL, `heritageStyle` TEXT NOT NULL, `availability` INTEGER NOT NULL, `timelineStages` TEXT NOT NULL, `tags` TEXT NOT NULL, `isFeatured` INTEGER NOT NULL, `viewCount` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `artists` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `userId` TEXT NOT NULL, `photoUrl` TEXT NOT NULL, `biography` TEXT NOT NULL, `yearsOfExperience` INTEGER NOT NULL, `specialtyStyles` TEXT NOT NULL, `workshopLocation` TEXT NOT NULL, `contactNumber` TEXT NOT NULL, `socialLinks` TEXT NOT NULL, `isFeatured` INTEGER NOT NULL, `portfolioStats` TEXT NOT NULL, `isVerified` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f854670f2fe1dfa18aab57dd37568dfb')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `sculptures`");
        db.execSQL("DROP TABLE IF EXISTS `artists`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsSculptures = new HashMap<String, TableInfo.Column>(19);
        _columnsSculptures.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("title", new TableInfo.Column("title", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("artistId", new TableInfo.Column("artistId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("images", new TableInfo.Column("images", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("material", new TableInfo.Column("material", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("dimensions", new TableInfo.Column("dimensions", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("weight", new TableInfo.Column("weight", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("price", new TableInfo.Column("price", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("story", new TableInfo.Column("story", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("heritageStyle", new TableInfo.Column("heritageStyle", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("availability", new TableInfo.Column("availability", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("timelineStages", new TableInfo.Column("timelineStages", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("tags", new TableInfo.Column("tags", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("isFeatured", new TableInfo.Column("isFeatured", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("viewCount", new TableInfo.Column("viewCount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSculptures.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSculptures = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSculptures = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSculptures = new TableInfo("sculptures", _columnsSculptures, _foreignKeysSculptures, _indicesSculptures);
        final TableInfo _existingSculptures = TableInfo.read(db, "sculptures");
        if (!_infoSculptures.equals(_existingSculptures)) {
          return new RoomOpenHelper.ValidationResult(false, "sculptures(com.shilpakala.showcase.data.local.entity.SculptureEntity).\n"
                  + " Expected:\n" + _infoSculptures + "\n"
                  + " Found:\n" + _existingSculptures);
        }
        final HashMap<String, TableInfo.Column> _columnsArtists = new HashMap<String, TableInfo.Column>(13);
        _columnsArtists.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArtists.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArtists.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArtists.put("photoUrl", new TableInfo.Column("photoUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArtists.put("biography", new TableInfo.Column("biography", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArtists.put("yearsOfExperience", new TableInfo.Column("yearsOfExperience", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArtists.put("specialtyStyles", new TableInfo.Column("specialtyStyles", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArtists.put("workshopLocation", new TableInfo.Column("workshopLocation", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArtists.put("contactNumber", new TableInfo.Column("contactNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArtists.put("socialLinks", new TableInfo.Column("socialLinks", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArtists.put("isFeatured", new TableInfo.Column("isFeatured", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArtists.put("portfolioStats", new TableInfo.Column("portfolioStats", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsArtists.put("isVerified", new TableInfo.Column("isVerified", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysArtists = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesArtists = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoArtists = new TableInfo("artists", _columnsArtists, _foreignKeysArtists, _indicesArtists);
        final TableInfo _existingArtists = TableInfo.read(db, "artists");
        if (!_infoArtists.equals(_existingArtists)) {
          return new RoomOpenHelper.ValidationResult(false, "artists(com.shilpakala.showcase.data.local.entity.ArtistEntity).\n"
                  + " Expected:\n" + _infoArtists + "\n"
                  + " Found:\n" + _existingArtists);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "f854670f2fe1dfa18aab57dd37568dfb", "6038f30e5e37d0a08f27238b1170f574");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "sculptures","artists");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `sculptures`");
      _db.execSQL("DELETE FROM `artists`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(SculptureDao.class, SculptureDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ArtistDao.class, ArtistDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public SculptureDao sculptureDao() {
    if (_sculptureDao != null) {
      return _sculptureDao;
    } else {
      synchronized(this) {
        if(_sculptureDao == null) {
          _sculptureDao = new SculptureDao_Impl(this);
        }
        return _sculptureDao;
      }
    }
  }

  @Override
  public ArtistDao artistDao() {
    if (_artistDao != null) {
      return _artistDao;
    } else {
      synchronized(this) {
        if(_artistDao == null) {
          _artistDao = new ArtistDao_Impl(this);
        }
        return _artistDao;
      }
    }
  }
}

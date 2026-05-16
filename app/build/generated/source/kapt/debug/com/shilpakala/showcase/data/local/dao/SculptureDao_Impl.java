package com.shilpakala.showcase.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.shilpakala.showcase.data.local.converter.Converters;
import com.shilpakala.showcase.data.local.entity.SculptureEntity;
import com.shilpakala.showcase.domain.model.TimelineStage;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class SculptureDao_Impl implements SculptureDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SculptureEntity> __insertionAdapterOfSculptureEntity;

  private final Converters __converters = new Converters();

  private final SharedSQLiteStatement __preparedStmtOfDeleteById;

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public SculptureDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSculptureEntity = new EntityInsertionAdapter<SculptureEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `sculptures` (`id`,`title`,`artistId`,`images`,`category`,`material`,`description`,`dimensions`,`weight`,`price`,`story`,`heritageStyle`,`availability`,`timelineStages`,`tags`,`isFeatured`,`viewCount`,`createdAt`,`updatedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SculptureEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getTitle() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getTitle());
        }
        if (entity.getArtistId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getArtistId());
        }
        final String _tmp = __converters.fromStringList(entity.getImages());
        if (_tmp == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, _tmp);
        }
        if (entity.getCategory() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getCategory());
        }
        if (entity.getMaterial() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getMaterial());
        }
        if (entity.getDescription() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getDescription());
        }
        if (entity.getDimensions() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getDimensions());
        }
        if (entity.getWeight() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getWeight());
        }
        statement.bindDouble(10, entity.getPrice());
        if (entity.getStory() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getStory());
        }
        if (entity.getHeritageStyle() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getHeritageStyle());
        }
        final int _tmp_1 = entity.getAvailability() ? 1 : 0;
        statement.bindLong(13, _tmp_1);
        final String _tmp_2 = __converters.fromTimelineStageList(entity.getTimelineStages());
        if (_tmp_2 == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, _tmp_2);
        }
        final String _tmp_3 = __converters.fromStringList(entity.getTags());
        if (_tmp_3 == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, _tmp_3);
        }
        final int _tmp_4 = entity.isFeatured() ? 1 : 0;
        statement.bindLong(16, _tmp_4);
        statement.bindLong(17, entity.getViewCount());
        statement.bindLong(18, entity.getCreatedAt());
        statement.bindLong(19, entity.getUpdatedAt());
      }
    };
    this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM sculptures WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM sculptures";
        return _query;
      }
    };
  }

  @Override
  public Object insertSculptures(final List<SculptureEntity> sculptures,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSculptureEntity.insert(sculptures);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteById(final String id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteById.acquire();
        int _argIndex = 1;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, id);
        }
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAll.acquire();
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfClearAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SculptureEntity>> getAllSculptures() {
    final String _sql = "SELECT * FROM sculptures";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sculptures"}, new Callable<List<SculptureEntity>>() {
      @Override
      @NonNull
      public List<SculptureEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfArtistId = CursorUtil.getColumnIndexOrThrow(_cursor, "artistId");
          final int _cursorIndexOfImages = CursorUtil.getColumnIndexOrThrow(_cursor, "images");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfMaterial = CursorUtil.getColumnIndexOrThrow(_cursor, "material");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDimensions = CursorUtil.getColumnIndexOrThrow(_cursor, "dimensions");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfStory = CursorUtil.getColumnIndexOrThrow(_cursor, "story");
          final int _cursorIndexOfHeritageStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "heritageStyle");
          final int _cursorIndexOfAvailability = CursorUtil.getColumnIndexOrThrow(_cursor, "availability");
          final int _cursorIndexOfTimelineStages = CursorUtil.getColumnIndexOrThrow(_cursor, "timelineStages");
          final int _cursorIndexOfTags = CursorUtil.getColumnIndexOrThrow(_cursor, "tags");
          final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
          final int _cursorIndexOfViewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "viewCount");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<SculptureEntity> _result = new ArrayList<SculptureEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SculptureEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpArtistId;
            if (_cursor.isNull(_cursorIndexOfArtistId)) {
              _tmpArtistId = null;
            } else {
              _tmpArtistId = _cursor.getString(_cursorIndexOfArtistId);
            }
            final List<String> _tmpImages;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfImages)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfImages);
            }
            _tmpImages = __converters.toStringList(_tmp);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpMaterial;
            if (_cursor.isNull(_cursorIndexOfMaterial)) {
              _tmpMaterial = null;
            } else {
              _tmpMaterial = _cursor.getString(_cursorIndexOfMaterial);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpDimensions;
            if (_cursor.isNull(_cursorIndexOfDimensions)) {
              _tmpDimensions = null;
            } else {
              _tmpDimensions = _cursor.getString(_cursorIndexOfDimensions);
            }
            final String _tmpWeight;
            if (_cursor.isNull(_cursorIndexOfWeight)) {
              _tmpWeight = null;
            } else {
              _tmpWeight = _cursor.getString(_cursorIndexOfWeight);
            }
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            final String _tmpStory;
            if (_cursor.isNull(_cursorIndexOfStory)) {
              _tmpStory = null;
            } else {
              _tmpStory = _cursor.getString(_cursorIndexOfStory);
            }
            final String _tmpHeritageStyle;
            if (_cursor.isNull(_cursorIndexOfHeritageStyle)) {
              _tmpHeritageStyle = null;
            } else {
              _tmpHeritageStyle = _cursor.getString(_cursorIndexOfHeritageStyle);
            }
            final boolean _tmpAvailability;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAvailability);
            _tmpAvailability = _tmp_1 != 0;
            final List<TimelineStage> _tmpTimelineStages;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTimelineStages)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfTimelineStages);
            }
            _tmpTimelineStages = __converters.toTimelineStageList(_tmp_2);
            final List<String> _tmpTags;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfTags)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfTags);
            }
            _tmpTags = __converters.toStringList(_tmp_3);
            final boolean _tmpIsFeatured;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsFeatured);
            _tmpIsFeatured = _tmp_4 != 0;
            final int _tmpViewCount;
            _tmpViewCount = _cursor.getInt(_cursorIndexOfViewCount);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new SculptureEntity(_tmpId,_tmpTitle,_tmpArtistId,_tmpImages,_tmpCategory,_tmpMaterial,_tmpDescription,_tmpDimensions,_tmpWeight,_tmpPrice,_tmpStory,_tmpHeritageStyle,_tmpAvailability,_tmpTimelineStages,_tmpTags,_tmpIsFeatured,_tmpViewCount,_tmpCreatedAt,_tmpUpdatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getSculptureById(final String id,
      final Continuation<? super SculptureEntity> $completion) {
    final String _sql = "SELECT * FROM sculptures WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<SculptureEntity>() {
      @Override
      @Nullable
      public SculptureEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfArtistId = CursorUtil.getColumnIndexOrThrow(_cursor, "artistId");
          final int _cursorIndexOfImages = CursorUtil.getColumnIndexOrThrow(_cursor, "images");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfMaterial = CursorUtil.getColumnIndexOrThrow(_cursor, "material");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDimensions = CursorUtil.getColumnIndexOrThrow(_cursor, "dimensions");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfStory = CursorUtil.getColumnIndexOrThrow(_cursor, "story");
          final int _cursorIndexOfHeritageStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "heritageStyle");
          final int _cursorIndexOfAvailability = CursorUtil.getColumnIndexOrThrow(_cursor, "availability");
          final int _cursorIndexOfTimelineStages = CursorUtil.getColumnIndexOrThrow(_cursor, "timelineStages");
          final int _cursorIndexOfTags = CursorUtil.getColumnIndexOrThrow(_cursor, "tags");
          final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
          final int _cursorIndexOfViewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "viewCount");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final SculptureEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpArtistId;
            if (_cursor.isNull(_cursorIndexOfArtistId)) {
              _tmpArtistId = null;
            } else {
              _tmpArtistId = _cursor.getString(_cursorIndexOfArtistId);
            }
            final List<String> _tmpImages;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfImages)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfImages);
            }
            _tmpImages = __converters.toStringList(_tmp);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpMaterial;
            if (_cursor.isNull(_cursorIndexOfMaterial)) {
              _tmpMaterial = null;
            } else {
              _tmpMaterial = _cursor.getString(_cursorIndexOfMaterial);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpDimensions;
            if (_cursor.isNull(_cursorIndexOfDimensions)) {
              _tmpDimensions = null;
            } else {
              _tmpDimensions = _cursor.getString(_cursorIndexOfDimensions);
            }
            final String _tmpWeight;
            if (_cursor.isNull(_cursorIndexOfWeight)) {
              _tmpWeight = null;
            } else {
              _tmpWeight = _cursor.getString(_cursorIndexOfWeight);
            }
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            final String _tmpStory;
            if (_cursor.isNull(_cursorIndexOfStory)) {
              _tmpStory = null;
            } else {
              _tmpStory = _cursor.getString(_cursorIndexOfStory);
            }
            final String _tmpHeritageStyle;
            if (_cursor.isNull(_cursorIndexOfHeritageStyle)) {
              _tmpHeritageStyle = null;
            } else {
              _tmpHeritageStyle = _cursor.getString(_cursorIndexOfHeritageStyle);
            }
            final boolean _tmpAvailability;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAvailability);
            _tmpAvailability = _tmp_1 != 0;
            final List<TimelineStage> _tmpTimelineStages;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTimelineStages)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfTimelineStages);
            }
            _tmpTimelineStages = __converters.toTimelineStageList(_tmp_2);
            final List<String> _tmpTags;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfTags)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfTags);
            }
            _tmpTags = __converters.toStringList(_tmp_3);
            final boolean _tmpIsFeatured;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsFeatured);
            _tmpIsFeatured = _tmp_4 != 0;
            final int _tmpViewCount;
            _tmpViewCount = _cursor.getInt(_cursorIndexOfViewCount);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result = new SculptureEntity(_tmpId,_tmpTitle,_tmpArtistId,_tmpImages,_tmpCategory,_tmpMaterial,_tmpDescription,_tmpDimensions,_tmpWeight,_tmpPrice,_tmpStory,_tmpHeritageStyle,_tmpAvailability,_tmpTimelineStages,_tmpTags,_tmpIsFeatured,_tmpViewCount,_tmpCreatedAt,_tmpUpdatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SculptureEntity>> getFeaturedSculptures() {
    final String _sql = "SELECT * FROM sculptures WHERE isFeatured = 1 LIMIT 10";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"sculptures"}, new Callable<List<SculptureEntity>>() {
      @Override
      @NonNull
      public List<SculptureEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfArtistId = CursorUtil.getColumnIndexOrThrow(_cursor, "artistId");
          final int _cursorIndexOfImages = CursorUtil.getColumnIndexOrThrow(_cursor, "images");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfMaterial = CursorUtil.getColumnIndexOrThrow(_cursor, "material");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDimensions = CursorUtil.getColumnIndexOrThrow(_cursor, "dimensions");
          final int _cursorIndexOfWeight = CursorUtil.getColumnIndexOrThrow(_cursor, "weight");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfStory = CursorUtil.getColumnIndexOrThrow(_cursor, "story");
          final int _cursorIndexOfHeritageStyle = CursorUtil.getColumnIndexOrThrow(_cursor, "heritageStyle");
          final int _cursorIndexOfAvailability = CursorUtil.getColumnIndexOrThrow(_cursor, "availability");
          final int _cursorIndexOfTimelineStages = CursorUtil.getColumnIndexOrThrow(_cursor, "timelineStages");
          final int _cursorIndexOfTags = CursorUtil.getColumnIndexOrThrow(_cursor, "tags");
          final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
          final int _cursorIndexOfViewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "viewCount");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<SculptureEntity> _result = new ArrayList<SculptureEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SculptureEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpTitle;
            if (_cursor.isNull(_cursorIndexOfTitle)) {
              _tmpTitle = null;
            } else {
              _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            }
            final String _tmpArtistId;
            if (_cursor.isNull(_cursorIndexOfArtistId)) {
              _tmpArtistId = null;
            } else {
              _tmpArtistId = _cursor.getString(_cursorIndexOfArtistId);
            }
            final List<String> _tmpImages;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfImages)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfImages);
            }
            _tmpImages = __converters.toStringList(_tmp);
            final String _tmpCategory;
            if (_cursor.isNull(_cursorIndexOfCategory)) {
              _tmpCategory = null;
            } else {
              _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            }
            final String _tmpMaterial;
            if (_cursor.isNull(_cursorIndexOfMaterial)) {
              _tmpMaterial = null;
            } else {
              _tmpMaterial = _cursor.getString(_cursorIndexOfMaterial);
            }
            final String _tmpDescription;
            if (_cursor.isNull(_cursorIndexOfDescription)) {
              _tmpDescription = null;
            } else {
              _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            }
            final String _tmpDimensions;
            if (_cursor.isNull(_cursorIndexOfDimensions)) {
              _tmpDimensions = null;
            } else {
              _tmpDimensions = _cursor.getString(_cursorIndexOfDimensions);
            }
            final String _tmpWeight;
            if (_cursor.isNull(_cursorIndexOfWeight)) {
              _tmpWeight = null;
            } else {
              _tmpWeight = _cursor.getString(_cursorIndexOfWeight);
            }
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            final String _tmpStory;
            if (_cursor.isNull(_cursorIndexOfStory)) {
              _tmpStory = null;
            } else {
              _tmpStory = _cursor.getString(_cursorIndexOfStory);
            }
            final String _tmpHeritageStyle;
            if (_cursor.isNull(_cursorIndexOfHeritageStyle)) {
              _tmpHeritageStyle = null;
            } else {
              _tmpHeritageStyle = _cursor.getString(_cursorIndexOfHeritageStyle);
            }
            final boolean _tmpAvailability;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfAvailability);
            _tmpAvailability = _tmp_1 != 0;
            final List<TimelineStage> _tmpTimelineStages;
            final String _tmp_2;
            if (_cursor.isNull(_cursorIndexOfTimelineStages)) {
              _tmp_2 = null;
            } else {
              _tmp_2 = _cursor.getString(_cursorIndexOfTimelineStages);
            }
            _tmpTimelineStages = __converters.toTimelineStageList(_tmp_2);
            final List<String> _tmpTags;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfTags)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfTags);
            }
            _tmpTags = __converters.toStringList(_tmp_3);
            final boolean _tmpIsFeatured;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsFeatured);
            _tmpIsFeatured = _tmp_4 != 0;
            final int _tmpViewCount;
            _tmpViewCount = _cursor.getInt(_cursorIndexOfViewCount);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new SculptureEntity(_tmpId,_tmpTitle,_tmpArtistId,_tmpImages,_tmpCategory,_tmpMaterial,_tmpDescription,_tmpDimensions,_tmpWeight,_tmpPrice,_tmpStory,_tmpHeritageStyle,_tmpAvailability,_tmpTimelineStages,_tmpTags,_tmpIsFeatured,_tmpViewCount,_tmpCreatedAt,_tmpUpdatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}

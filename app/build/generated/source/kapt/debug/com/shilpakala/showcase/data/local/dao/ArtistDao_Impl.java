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
import com.shilpakala.showcase.data.local.entity.ArtistEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ArtistDao_Impl implements ArtistDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ArtistEntity> __insertionAdapterOfArtistEntity;

  private final Converters __converters = new Converters();

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public ArtistDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfArtistEntity = new EntityInsertionAdapter<ArtistEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `artists` (`id`,`name`,`userId`,`photoUrl`,`biography`,`yearsOfExperience`,`specialtyStyles`,`workshopLocation`,`contactNumber`,`socialLinks`,`isFeatured`,`portfolioStats`,`isVerified`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ArtistEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getName() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getName());
        }
        if (entity.getUserId() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getUserId());
        }
        if (entity.getPhotoUrl() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getPhotoUrl());
        }
        if (entity.getBiography() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getBiography());
        }
        statement.bindLong(6, entity.getYearsOfExperience());
        final String _tmp = __converters.fromStringList(entity.getSpecialtyStyles());
        if (_tmp == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, _tmp);
        }
        if (entity.getWorkshopLocation() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getWorkshopLocation());
        }
        if (entity.getContactNumber() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getContactNumber());
        }
        final String _tmp_1 = __converters.fromStringMap(entity.getSocialLinks());
        if (_tmp_1 == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, _tmp_1);
        }
        final int _tmp_2 = entity.isFeatured() ? 1 : 0;
        statement.bindLong(11, _tmp_2);
        final String _tmp_3 = __converters.fromStringMap(entity.getPortfolioStats());
        if (_tmp_3 == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, _tmp_3);
        }
        final int _tmp_4 = entity.isVerified() ? 1 : 0;
        statement.bindLong(13, _tmp_4);
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM artists";
        return _query;
      }
    };
  }

  @Override
  public Object insertArtists(final List<ArtistEntity> artists,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfArtistEntity.insert(artists);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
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
  public Flow<List<ArtistEntity>> getAllArtists() {
    final String _sql = "SELECT * FROM artists";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"artists"}, new Callable<List<ArtistEntity>>() {
      @Override
      @NonNull
      public List<ArtistEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfBiography = CursorUtil.getColumnIndexOrThrow(_cursor, "biography");
          final int _cursorIndexOfYearsOfExperience = CursorUtil.getColumnIndexOrThrow(_cursor, "yearsOfExperience");
          final int _cursorIndexOfSpecialtyStyles = CursorUtil.getColumnIndexOrThrow(_cursor, "specialtyStyles");
          final int _cursorIndexOfWorkshopLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "workshopLocation");
          final int _cursorIndexOfContactNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "contactNumber");
          final int _cursorIndexOfSocialLinks = CursorUtil.getColumnIndexOrThrow(_cursor, "socialLinks");
          final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
          final int _cursorIndexOfPortfolioStats = CursorUtil.getColumnIndexOrThrow(_cursor, "portfolioStats");
          final int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
          final List<ArtistEntity> _result = new ArrayList<ArtistEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ArtistEntity _item;
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            final String _tmpPhotoUrl;
            if (_cursor.isNull(_cursorIndexOfPhotoUrl)) {
              _tmpPhotoUrl = null;
            } else {
              _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            }
            final String _tmpBiography;
            if (_cursor.isNull(_cursorIndexOfBiography)) {
              _tmpBiography = null;
            } else {
              _tmpBiography = _cursor.getString(_cursorIndexOfBiography);
            }
            final int _tmpYearsOfExperience;
            _tmpYearsOfExperience = _cursor.getInt(_cursorIndexOfYearsOfExperience);
            final List<String> _tmpSpecialtyStyles;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfSpecialtyStyles)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfSpecialtyStyles);
            }
            _tmpSpecialtyStyles = __converters.toStringList(_tmp);
            final String _tmpWorkshopLocation;
            if (_cursor.isNull(_cursorIndexOfWorkshopLocation)) {
              _tmpWorkshopLocation = null;
            } else {
              _tmpWorkshopLocation = _cursor.getString(_cursorIndexOfWorkshopLocation);
            }
            final String _tmpContactNumber;
            if (_cursor.isNull(_cursorIndexOfContactNumber)) {
              _tmpContactNumber = null;
            } else {
              _tmpContactNumber = _cursor.getString(_cursorIndexOfContactNumber);
            }
            final Map<String, String> _tmpSocialLinks;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSocialLinks)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfSocialLinks);
            }
            _tmpSocialLinks = __converters.toStringMap(_tmp_1);
            final boolean _tmpIsFeatured;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
            _tmpIsFeatured = _tmp_2 != 0;
            final Map<String, String> _tmpPortfolioStats;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfPortfolioStats)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfPortfolioStats);
            }
            _tmpPortfolioStats = __converters.toStringMap(_tmp_3);
            final boolean _tmpIsVerified;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsVerified);
            _tmpIsVerified = _tmp_4 != 0;
            _item = new ArtistEntity(_tmpId,_tmpName,_tmpUserId,_tmpPhotoUrl,_tmpBiography,_tmpYearsOfExperience,_tmpSpecialtyStyles,_tmpWorkshopLocation,_tmpContactNumber,_tmpSocialLinks,_tmpIsFeatured,_tmpPortfolioStats,_tmpIsVerified);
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
  public Object getArtistById(final String id,
      final Continuation<? super ArtistEntity> $completion) {
    final String _sql = "SELECT * FROM artists WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ArtistEntity>() {
      @Override
      @Nullable
      public ArtistEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, "name");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfPhotoUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "photoUrl");
          final int _cursorIndexOfBiography = CursorUtil.getColumnIndexOrThrow(_cursor, "biography");
          final int _cursorIndexOfYearsOfExperience = CursorUtil.getColumnIndexOrThrow(_cursor, "yearsOfExperience");
          final int _cursorIndexOfSpecialtyStyles = CursorUtil.getColumnIndexOrThrow(_cursor, "specialtyStyles");
          final int _cursorIndexOfWorkshopLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "workshopLocation");
          final int _cursorIndexOfContactNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "contactNumber");
          final int _cursorIndexOfSocialLinks = CursorUtil.getColumnIndexOrThrow(_cursor, "socialLinks");
          final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
          final int _cursorIndexOfPortfolioStats = CursorUtil.getColumnIndexOrThrow(_cursor, "portfolioStats");
          final int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
          final ArtistEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpName;
            if (_cursor.isNull(_cursorIndexOfName)) {
              _tmpName = null;
            } else {
              _tmpName = _cursor.getString(_cursorIndexOfName);
            }
            final String _tmpUserId;
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _tmpUserId = null;
            } else {
              _tmpUserId = _cursor.getString(_cursorIndexOfUserId);
            }
            final String _tmpPhotoUrl;
            if (_cursor.isNull(_cursorIndexOfPhotoUrl)) {
              _tmpPhotoUrl = null;
            } else {
              _tmpPhotoUrl = _cursor.getString(_cursorIndexOfPhotoUrl);
            }
            final String _tmpBiography;
            if (_cursor.isNull(_cursorIndexOfBiography)) {
              _tmpBiography = null;
            } else {
              _tmpBiography = _cursor.getString(_cursorIndexOfBiography);
            }
            final int _tmpYearsOfExperience;
            _tmpYearsOfExperience = _cursor.getInt(_cursorIndexOfYearsOfExperience);
            final List<String> _tmpSpecialtyStyles;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfSpecialtyStyles)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfSpecialtyStyles);
            }
            _tmpSpecialtyStyles = __converters.toStringList(_tmp);
            final String _tmpWorkshopLocation;
            if (_cursor.isNull(_cursorIndexOfWorkshopLocation)) {
              _tmpWorkshopLocation = null;
            } else {
              _tmpWorkshopLocation = _cursor.getString(_cursorIndexOfWorkshopLocation);
            }
            final String _tmpContactNumber;
            if (_cursor.isNull(_cursorIndexOfContactNumber)) {
              _tmpContactNumber = null;
            } else {
              _tmpContactNumber = _cursor.getString(_cursorIndexOfContactNumber);
            }
            final Map<String, String> _tmpSocialLinks;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfSocialLinks)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfSocialLinks);
            }
            _tmpSocialLinks = __converters.toStringMap(_tmp_1);
            final boolean _tmpIsFeatured;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
            _tmpIsFeatured = _tmp_2 != 0;
            final Map<String, String> _tmpPortfolioStats;
            final String _tmp_3;
            if (_cursor.isNull(_cursorIndexOfPortfolioStats)) {
              _tmp_3 = null;
            } else {
              _tmp_3 = _cursor.getString(_cursorIndexOfPortfolioStats);
            }
            _tmpPortfolioStats = __converters.toStringMap(_tmp_3);
            final boolean _tmpIsVerified;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsVerified);
            _tmpIsVerified = _tmp_4 != 0;
            _result = new ArtistEntity(_tmpId,_tmpName,_tmpUserId,_tmpPhotoUrl,_tmpBiography,_tmpYearsOfExperience,_tmpSpecialtyStyles,_tmpWorkshopLocation,_tmpContactNumber,_tmpSocialLinks,_tmpIsFeatured,_tmpPortfolioStats,_tmpIsVerified);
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

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}

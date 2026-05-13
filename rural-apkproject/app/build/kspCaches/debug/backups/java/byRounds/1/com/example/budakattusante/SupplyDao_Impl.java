package com.example.budakattusante;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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
public final class SupplyDao_Impl implements SupplyDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SupplyEntity> __insertionAdapterOfSupplyEntity;

  public SupplyDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSupplyEntity = new EntityInsertionAdapter<SupplyEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `supply_tracking` (`id`,`productId`,`familyName`,`quantitySupplied`,`supplyDate`) VALUES (nullif(?, 0),?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SupplyEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getProductId());
        statement.bindString(3, entity.getFamilyName());
        statement.bindLong(4, entity.getQuantitySupplied());
        statement.bindString(5, entity.getSupplyDate());
      }
    };
  }

  @Override
  public Object insertSupply(final SupplyEntity supply,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSupplyEntity.insert(supply);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<SupplyEntity>> getSupplyByProductId(final int productId) {
    final String _sql = "SELECT * FROM supply_tracking WHERE productId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, productId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"supply_tracking"}, new Callable<List<SupplyEntity>>() {
      @Override
      @NonNull
      public List<SupplyEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfFamilyName = CursorUtil.getColumnIndexOrThrow(_cursor, "familyName");
          final int _cursorIndexOfQuantitySupplied = CursorUtil.getColumnIndexOrThrow(_cursor, "quantitySupplied");
          final int _cursorIndexOfSupplyDate = CursorUtil.getColumnIndexOrThrow(_cursor, "supplyDate");
          final List<SupplyEntity> _result = new ArrayList<SupplyEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SupplyEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpProductId;
            _tmpProductId = _cursor.getInt(_cursorIndexOfProductId);
            final String _tmpFamilyName;
            _tmpFamilyName = _cursor.getString(_cursorIndexOfFamilyName);
            final int _tmpQuantitySupplied;
            _tmpQuantitySupplied = _cursor.getInt(_cursorIndexOfQuantitySupplied);
            final String _tmpSupplyDate;
            _tmpSupplyDate = _cursor.getString(_cursorIndexOfSupplyDate);
            _item = new SupplyEntity(_tmpId,_tmpProductId,_tmpFamilyName,_tmpQuantitySupplied,_tmpSupplyDate);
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
  public Flow<Integer> getTotalSupplyByFamily(final String familyName) {
    final String _sql = "SELECT SUM(quantitySupplied) FROM supply_tracking WHERE familyName = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, familyName);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"supply_tracking"}, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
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

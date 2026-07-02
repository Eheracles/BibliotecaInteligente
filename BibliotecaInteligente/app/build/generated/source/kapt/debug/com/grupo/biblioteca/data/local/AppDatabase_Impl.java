package com.grupo.biblioteca.data.local;

import androidx.annotation.NonNull;
import androidx.room.InvalidationTracker;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import com.grupo.biblioteca.data.local.dao.LibroDao;
import com.grupo.biblioteca.data.local.dao.LibroDao_Impl;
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
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile LibroDao _libroDao;

  @Override
  @NonNull
  protected RoomOpenDelegate createOpenDelegate() {
    final RoomOpenDelegate _openDelegate = new RoomOpenDelegate(1, "24c7572fce6c1552d8d10230e9d91710", "6d239cd2fa78db1f8409bfc0d2093267") {
      @Override
      public void createAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `libros` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `libroApiId` INTEGER NOT NULL, `titulo` TEXT NOT NULL, `autor` TEXT NOT NULL, `isbn` TEXT NOT NULL, `coverUrl` TEXT NOT NULL, `categoria` TEXT NOT NULL, `estado` TEXT NOT NULL, `calificacion` REAL NOT NULL, `paginasLeidas` INTEGER NOT NULL, `totalPaginas` INTEGER NOT NULL, `notas` TEXT NOT NULL, `fechaAgregado` TEXT NOT NULL, `userId` TEXT NOT NULL)");
        SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '24c7572fce6c1552d8d10230e9d91710')");
      }

      @Override
      public void dropAllTables(@NonNull final SQLiteConnection connection) {
        SQLite.execSQL(connection, "DROP TABLE IF EXISTS `libros`");
      }

      @Override
      public void onCreate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      public void onOpen(@NonNull final SQLiteConnection connection) {
        internalInitInvalidationTracker(connection);
      }

      @Override
      public void onPreMigrate(@NonNull final SQLiteConnection connection) {
        DBUtil.dropFtsSyncTriggers(connection);
      }

      @Override
      public void onPostMigrate(@NonNull final SQLiteConnection connection) {
      }

      @Override
      @NonNull
      public RoomOpenDelegate.ValidationResult onValidateSchema(
          @NonNull final SQLiteConnection connection) {
        final Map<String, TableInfo.Column> _columnsLibros = new HashMap<String, TableInfo.Column>(14);
        _columnsLibros.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLibros.put("libroApiId", new TableInfo.Column("libroApiId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLibros.put("titulo", new TableInfo.Column("titulo", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLibros.put("autor", new TableInfo.Column("autor", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLibros.put("isbn", new TableInfo.Column("isbn", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLibros.put("coverUrl", new TableInfo.Column("coverUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLibros.put("categoria", new TableInfo.Column("categoria", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLibros.put("estado", new TableInfo.Column("estado", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLibros.put("calificacion", new TableInfo.Column("calificacion", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLibros.put("paginasLeidas", new TableInfo.Column("paginasLeidas", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLibros.put("totalPaginas", new TableInfo.Column("totalPaginas", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLibros.put("notas", new TableInfo.Column("notas", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLibros.put("fechaAgregado", new TableInfo.Column("fechaAgregado", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLibros.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final Set<TableInfo.ForeignKey> _foreignKeysLibros = new HashSet<TableInfo.ForeignKey>(0);
        final Set<TableInfo.Index> _indicesLibros = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoLibros = new TableInfo("libros", _columnsLibros, _foreignKeysLibros, _indicesLibros);
        final TableInfo _existingLibros = TableInfo.read(connection, "libros");
        if (!_infoLibros.equals(_existingLibros)) {
          return new RoomOpenDelegate.ValidationResult(false, "libros(com.grupo.biblioteca.data.local.entity.LibroEntity).\n"
                  + " Expected:\n" + _infoLibros + "\n"
                  + " Found:\n" + _existingLibros);
        }
        return new RoomOpenDelegate.ValidationResult(true, null);
      }
    };
    return _openDelegate;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final Map<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final Map<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "libros");
  }

  @Override
  public void clearAllTables() {
    super.performClear(false, "libros");
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final Map<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(LibroDao.class, LibroDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final Set<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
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
  public LibroDao libroDao() {
    if (_libroDao != null) {
      return _libroDao;
    } else {
      synchronized(this) {
        if(_libroDao == null) {
          _libroDao = new LibroDao_Impl(this);
        }
        return _libroDao;
      }
    }
  }
}

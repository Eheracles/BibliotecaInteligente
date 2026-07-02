package com.grupo.biblioteca.data.local.dao;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteStatement;
import com.grupo.biblioteca.data.local.entity.LibroEntity;
import java.lang.Class;
import java.lang.Float;
import java.lang.Integer;
import java.lang.NullPointerException;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation", "removal"})
public final class LibroDao_Impl implements LibroDao {
  private final RoomDatabase __db;

  private final EntityInsertAdapter<LibroEntity> __insertAdapterOfLibroEntity;

  private final EntityDeleteOrUpdateAdapter<LibroEntity> __deleteAdapterOfLibroEntity;

  private final EntityDeleteOrUpdateAdapter<LibroEntity> __updateAdapterOfLibroEntity;

  public LibroDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertAdapterOfLibroEntity = new EntityInsertAdapter<LibroEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `libros` (`id`,`libroApiId`,`titulo`,`autor`,`isbn`,`coverUrl`,`categoria`,`estado`,`calificacion`,`paginasLeidas`,`totalPaginas`,`notas`,`fechaAgregado`,`userId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final LibroEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getLibroApiId());
        if (entity.getTitulo() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getTitulo());
        }
        if (entity.getAutor() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getAutor());
        }
        if (entity.getIsbn() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getIsbn());
        }
        if (entity.getCoverUrl() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getCoverUrl());
        }
        if (entity.getCategoria() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getCategoria());
        }
        if (entity.getEstado() == null) {
          statement.bindNull(8);
        } else {
          statement.bindText(8, entity.getEstado());
        }
        statement.bindDouble(9, entity.getCalificacion());
        statement.bindLong(10, entity.getPaginasLeidas());
        statement.bindLong(11, entity.getTotalPaginas());
        if (entity.getNotas() == null) {
          statement.bindNull(12);
        } else {
          statement.bindText(12, entity.getNotas());
        }
        if (entity.getFechaAgregado() == null) {
          statement.bindNull(13);
        } else {
          statement.bindText(13, entity.getFechaAgregado());
        }
        if (entity.getUserId() == null) {
          statement.bindNull(14);
        } else {
          statement.bindText(14, entity.getUserId());
        }
      }
    };
    this.__deleteAdapterOfLibroEntity = new EntityDeleteOrUpdateAdapter<LibroEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `libros` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final LibroEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfLibroEntity = new EntityDeleteOrUpdateAdapter<LibroEntity>() {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `libros` SET `id` = ?,`libroApiId` = ?,`titulo` = ?,`autor` = ?,`isbn` = ?,`coverUrl` = ?,`categoria` = ?,`estado` = ?,`calificacion` = ?,`paginasLeidas` = ?,`totalPaginas` = ?,`notas` = ?,`fechaAgregado` = ?,`userId` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SQLiteStatement statement,
          @NonNull final LibroEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getLibroApiId());
        if (entity.getTitulo() == null) {
          statement.bindNull(3);
        } else {
          statement.bindText(3, entity.getTitulo());
        }
        if (entity.getAutor() == null) {
          statement.bindNull(4);
        } else {
          statement.bindText(4, entity.getAutor());
        }
        if (entity.getIsbn() == null) {
          statement.bindNull(5);
        } else {
          statement.bindText(5, entity.getIsbn());
        }
        if (entity.getCoverUrl() == null) {
          statement.bindNull(6);
        } else {
          statement.bindText(6, entity.getCoverUrl());
        }
        if (entity.getCategoria() == null) {
          statement.bindNull(7);
        } else {
          statement.bindText(7, entity.getCategoria());
        }
        if (entity.getEstado() == null) {
          statement.bindNull(8);
        } else {
          statement.bindText(8, entity.getEstado());
        }
        statement.bindDouble(9, entity.getCalificacion());
        statement.bindLong(10, entity.getPaginasLeidas());
        statement.bindLong(11, entity.getTotalPaginas());
        if (entity.getNotas() == null) {
          statement.bindNull(12);
        } else {
          statement.bindText(12, entity.getNotas());
        }
        if (entity.getFechaAgregado() == null) {
          statement.bindNull(13);
        } else {
          statement.bindText(13, entity.getFechaAgregado());
        }
        if (entity.getUserId() == null) {
          statement.bindNull(14);
        } else {
          statement.bindText(14, entity.getUserId());
        }
        statement.bindLong(15, entity.getId());
      }
    };
  }

  @Override
  public Object insertar(final LibroEntity libro, final Continuation<? super Unit> $completion) {
    if (libro == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __insertAdapterOfLibroEntity.insert(_connection, libro);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object eliminar(final LibroEntity libro, final Continuation<? super Unit> $completion) {
    if (libro == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __deleteAdapterOfLibroEntity.handle(_connection, libro);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public Object actualizar(final LibroEntity libro, final Continuation<? super Unit> $completion) {
    if (libro == null) throw new NullPointerException();
    return DBUtil.performSuspending(__db, false, true, (_connection) -> {
      __updateAdapterOfLibroEntity.handle(_connection, libro);
      return Unit.INSTANCE;
    }, $completion);
  }

  @Override
  public LiveData<List<LibroEntity>> getTodos(final String userId) {
    final String _sql = "SELECT * FROM libros WHERE userId = ? ORDER BY fechaAgregado DESC";
    return __db.getInvalidationTracker().createLiveData(new String[] {"libros"}, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfLibroApiId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "libroApiId");
        final int _columnIndexOfTitulo = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "titulo");
        final int _columnIndexOfAutor = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "autor");
        final int _columnIndexOfIsbn = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isbn");
        final int _columnIndexOfCoverUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "coverUrl");
        final int _columnIndexOfCategoria = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoria");
        final int _columnIndexOfEstado = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "estado");
        final int _columnIndexOfCalificacion = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "calificacion");
        final int _columnIndexOfPaginasLeidas = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "paginasLeidas");
        final int _columnIndexOfTotalPaginas = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalPaginas");
        final int _columnIndexOfNotas = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "notas");
        final int _columnIndexOfFechaAgregado = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "fechaAgregado");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final List<LibroEntity> _result = new ArrayList<LibroEntity>();
        while (_stmt.step()) {
          final LibroEntity _item;
          final int _tmpId;
          _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
          final int _tmpLibroApiId;
          _tmpLibroApiId = (int) (_stmt.getLong(_columnIndexOfLibroApiId));
          final String _tmpTitulo;
          if (_stmt.isNull(_columnIndexOfTitulo)) {
            _tmpTitulo = null;
          } else {
            _tmpTitulo = _stmt.getText(_columnIndexOfTitulo);
          }
          final String _tmpAutor;
          if (_stmt.isNull(_columnIndexOfAutor)) {
            _tmpAutor = null;
          } else {
            _tmpAutor = _stmt.getText(_columnIndexOfAutor);
          }
          final String _tmpIsbn;
          if (_stmt.isNull(_columnIndexOfIsbn)) {
            _tmpIsbn = null;
          } else {
            _tmpIsbn = _stmt.getText(_columnIndexOfIsbn);
          }
          final String _tmpCoverUrl;
          if (_stmt.isNull(_columnIndexOfCoverUrl)) {
            _tmpCoverUrl = null;
          } else {
            _tmpCoverUrl = _stmt.getText(_columnIndexOfCoverUrl);
          }
          final String _tmpCategoria;
          if (_stmt.isNull(_columnIndexOfCategoria)) {
            _tmpCategoria = null;
          } else {
            _tmpCategoria = _stmt.getText(_columnIndexOfCategoria);
          }
          final String _tmpEstado;
          if (_stmt.isNull(_columnIndexOfEstado)) {
            _tmpEstado = null;
          } else {
            _tmpEstado = _stmt.getText(_columnIndexOfEstado);
          }
          final float _tmpCalificacion;
          _tmpCalificacion = (float) (_stmt.getDouble(_columnIndexOfCalificacion));
          final int _tmpPaginasLeidas;
          _tmpPaginasLeidas = (int) (_stmt.getLong(_columnIndexOfPaginasLeidas));
          final int _tmpTotalPaginas;
          _tmpTotalPaginas = (int) (_stmt.getLong(_columnIndexOfTotalPaginas));
          final String _tmpNotas;
          if (_stmt.isNull(_columnIndexOfNotas)) {
            _tmpNotas = null;
          } else {
            _tmpNotas = _stmt.getText(_columnIndexOfNotas);
          }
          final String _tmpFechaAgregado;
          if (_stmt.isNull(_columnIndexOfFechaAgregado)) {
            _tmpFechaAgregado = null;
          } else {
            _tmpFechaAgregado = _stmt.getText(_columnIndexOfFechaAgregado);
          }
          final String _tmpUserId;
          if (_stmt.isNull(_columnIndexOfUserId)) {
            _tmpUserId = null;
          } else {
            _tmpUserId = _stmt.getText(_columnIndexOfUserId);
          }
          _item = new LibroEntity(_tmpId,_tmpLibroApiId,_tmpTitulo,_tmpAutor,_tmpIsbn,_tmpCoverUrl,_tmpCategoria,_tmpEstado,_tmpCalificacion,_tmpPaginasLeidas,_tmpTotalPaginas,_tmpNotas,_tmpFechaAgregado,_tmpUserId);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public LiveData<List<LibroEntity>> getPorEstado(final String userId, final String estado) {
    final String _sql = "SELECT * FROM libros WHERE userId = ? AND estado = ? ORDER BY fechaAgregado DESC";
    return __db.getInvalidationTracker().createLiveData(new String[] {"libros"}, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        _argIndex = 2;
        if (estado == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, estado);
        }
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfLibroApiId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "libroApiId");
        final int _columnIndexOfTitulo = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "titulo");
        final int _columnIndexOfAutor = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "autor");
        final int _columnIndexOfIsbn = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isbn");
        final int _columnIndexOfCoverUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "coverUrl");
        final int _columnIndexOfCategoria = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoria");
        final int _columnIndexOfEstado = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "estado");
        final int _columnIndexOfCalificacion = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "calificacion");
        final int _columnIndexOfPaginasLeidas = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "paginasLeidas");
        final int _columnIndexOfTotalPaginas = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalPaginas");
        final int _columnIndexOfNotas = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "notas");
        final int _columnIndexOfFechaAgregado = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "fechaAgregado");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final List<LibroEntity> _result = new ArrayList<LibroEntity>();
        while (_stmt.step()) {
          final LibroEntity _item;
          final int _tmpId;
          _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
          final int _tmpLibroApiId;
          _tmpLibroApiId = (int) (_stmt.getLong(_columnIndexOfLibroApiId));
          final String _tmpTitulo;
          if (_stmt.isNull(_columnIndexOfTitulo)) {
            _tmpTitulo = null;
          } else {
            _tmpTitulo = _stmt.getText(_columnIndexOfTitulo);
          }
          final String _tmpAutor;
          if (_stmt.isNull(_columnIndexOfAutor)) {
            _tmpAutor = null;
          } else {
            _tmpAutor = _stmt.getText(_columnIndexOfAutor);
          }
          final String _tmpIsbn;
          if (_stmt.isNull(_columnIndexOfIsbn)) {
            _tmpIsbn = null;
          } else {
            _tmpIsbn = _stmt.getText(_columnIndexOfIsbn);
          }
          final String _tmpCoverUrl;
          if (_stmt.isNull(_columnIndexOfCoverUrl)) {
            _tmpCoverUrl = null;
          } else {
            _tmpCoverUrl = _stmt.getText(_columnIndexOfCoverUrl);
          }
          final String _tmpCategoria;
          if (_stmt.isNull(_columnIndexOfCategoria)) {
            _tmpCategoria = null;
          } else {
            _tmpCategoria = _stmt.getText(_columnIndexOfCategoria);
          }
          final String _tmpEstado;
          if (_stmt.isNull(_columnIndexOfEstado)) {
            _tmpEstado = null;
          } else {
            _tmpEstado = _stmt.getText(_columnIndexOfEstado);
          }
          final float _tmpCalificacion;
          _tmpCalificacion = (float) (_stmt.getDouble(_columnIndexOfCalificacion));
          final int _tmpPaginasLeidas;
          _tmpPaginasLeidas = (int) (_stmt.getLong(_columnIndexOfPaginasLeidas));
          final int _tmpTotalPaginas;
          _tmpTotalPaginas = (int) (_stmt.getLong(_columnIndexOfTotalPaginas));
          final String _tmpNotas;
          if (_stmt.isNull(_columnIndexOfNotas)) {
            _tmpNotas = null;
          } else {
            _tmpNotas = _stmt.getText(_columnIndexOfNotas);
          }
          final String _tmpFechaAgregado;
          if (_stmt.isNull(_columnIndexOfFechaAgregado)) {
            _tmpFechaAgregado = null;
          } else {
            _tmpFechaAgregado = _stmt.getText(_columnIndexOfFechaAgregado);
          }
          final String _tmpUserId;
          if (_stmt.isNull(_columnIndexOfUserId)) {
            _tmpUserId = null;
          } else {
            _tmpUserId = _stmt.getText(_columnIndexOfUserId);
          }
          _item = new LibroEntity(_tmpId,_tmpLibroApiId,_tmpTitulo,_tmpAutor,_tmpIsbn,_tmpCoverUrl,_tmpCategoria,_tmpEstado,_tmpCalificacion,_tmpPaginasLeidas,_tmpTotalPaginas,_tmpNotas,_tmpFechaAgregado,_tmpUserId);
          _result.add(_item);
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public LiveData<Integer> contarPorEstado(final String userId, final String estado) {
    final String _sql = "SELECT COUNT(*) FROM libros WHERE userId = ? AND estado = ?";
    return __db.getInvalidationTracker().createLiveData(new String[] {"libros"}, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        _argIndex = 2;
        if (estado == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, estado);
        }
        final Integer _result;
        if (_stmt.step()) {
          final Integer _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (int) (_stmt.getLong(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public LiveData<Float> promedioCalificacion(final String userId) {
    final String _sql = "SELECT AVG(calificacion) FROM libros WHERE userId = ? AND calificacion > 0";
    return __db.getInvalidationTracker().createLiveData(new String[] {"libros"}, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        final Float _result;
        if (_stmt.step()) {
          final Float _tmp;
          if (_stmt.isNull(0)) {
            _tmp = null;
          } else {
            _tmp = (float) (_stmt.getDouble(0));
          }
          _result = _tmp;
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    });
  }

  @Override
  public Object buscarPorApiId(final String userId, final int apiId,
      final Continuation<? super LibroEntity> $completion) {
    final String _sql = "SELECT * FROM libros WHERE userId = ? AND libroApiId = ? LIMIT 1";
    return DBUtil.performSuspending(__db, true, false, (_connection) -> {
      final SQLiteStatement _stmt = _connection.prepare(_sql);
      try {
        int _argIndex = 1;
        if (userId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindText(_argIndex, userId);
        }
        _argIndex = 2;
        _stmt.bindLong(_argIndex, apiId);
        final int _columnIndexOfId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "id");
        final int _columnIndexOfLibroApiId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "libroApiId");
        final int _columnIndexOfTitulo = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "titulo");
        final int _columnIndexOfAutor = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "autor");
        final int _columnIndexOfIsbn = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "isbn");
        final int _columnIndexOfCoverUrl = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "coverUrl");
        final int _columnIndexOfCategoria = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "categoria");
        final int _columnIndexOfEstado = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "estado");
        final int _columnIndexOfCalificacion = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "calificacion");
        final int _columnIndexOfPaginasLeidas = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "paginasLeidas");
        final int _columnIndexOfTotalPaginas = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "totalPaginas");
        final int _columnIndexOfNotas = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "notas");
        final int _columnIndexOfFechaAgregado = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "fechaAgregado");
        final int _columnIndexOfUserId = SQLiteStatementUtil.getColumnIndexOrThrow(_stmt, "userId");
        final LibroEntity _result;
        if (_stmt.step()) {
          final int _tmpId;
          _tmpId = (int) (_stmt.getLong(_columnIndexOfId));
          final int _tmpLibroApiId;
          _tmpLibroApiId = (int) (_stmt.getLong(_columnIndexOfLibroApiId));
          final String _tmpTitulo;
          if (_stmt.isNull(_columnIndexOfTitulo)) {
            _tmpTitulo = null;
          } else {
            _tmpTitulo = _stmt.getText(_columnIndexOfTitulo);
          }
          final String _tmpAutor;
          if (_stmt.isNull(_columnIndexOfAutor)) {
            _tmpAutor = null;
          } else {
            _tmpAutor = _stmt.getText(_columnIndexOfAutor);
          }
          final String _tmpIsbn;
          if (_stmt.isNull(_columnIndexOfIsbn)) {
            _tmpIsbn = null;
          } else {
            _tmpIsbn = _stmt.getText(_columnIndexOfIsbn);
          }
          final String _tmpCoverUrl;
          if (_stmt.isNull(_columnIndexOfCoverUrl)) {
            _tmpCoverUrl = null;
          } else {
            _tmpCoverUrl = _stmt.getText(_columnIndexOfCoverUrl);
          }
          final String _tmpCategoria;
          if (_stmt.isNull(_columnIndexOfCategoria)) {
            _tmpCategoria = null;
          } else {
            _tmpCategoria = _stmt.getText(_columnIndexOfCategoria);
          }
          final String _tmpEstado;
          if (_stmt.isNull(_columnIndexOfEstado)) {
            _tmpEstado = null;
          } else {
            _tmpEstado = _stmt.getText(_columnIndexOfEstado);
          }
          final float _tmpCalificacion;
          _tmpCalificacion = (float) (_stmt.getDouble(_columnIndexOfCalificacion));
          final int _tmpPaginasLeidas;
          _tmpPaginasLeidas = (int) (_stmt.getLong(_columnIndexOfPaginasLeidas));
          final int _tmpTotalPaginas;
          _tmpTotalPaginas = (int) (_stmt.getLong(_columnIndexOfTotalPaginas));
          final String _tmpNotas;
          if (_stmt.isNull(_columnIndexOfNotas)) {
            _tmpNotas = null;
          } else {
            _tmpNotas = _stmt.getText(_columnIndexOfNotas);
          }
          final String _tmpFechaAgregado;
          if (_stmt.isNull(_columnIndexOfFechaAgregado)) {
            _tmpFechaAgregado = null;
          } else {
            _tmpFechaAgregado = _stmt.getText(_columnIndexOfFechaAgregado);
          }
          final String _tmpUserId;
          if (_stmt.isNull(_columnIndexOfUserId)) {
            _tmpUserId = null;
          } else {
            _tmpUserId = _stmt.getText(_columnIndexOfUserId);
          }
          _result = new LibroEntity(_tmpId,_tmpLibroApiId,_tmpTitulo,_tmpAutor,_tmpIsbn,_tmpCoverUrl,_tmpCategoria,_tmpEstado,_tmpCalificacion,_tmpPaginasLeidas,_tmpTotalPaginas,_tmpNotas,_tmpFechaAgregado,_tmpUserId);
        } else {
          _result = null;
        }
        return _result;
      } finally {
        _stmt.close();
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}

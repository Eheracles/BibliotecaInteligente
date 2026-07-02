package com.grupo.biblioteca.data.local.dao;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J \u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u00a7@\u00a2\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\'J\u0016\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J$\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00120\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\'J\u001c\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00120\u000e2\u0006\u0010\b\u001a\u00020\tH\'J\u0016\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000e2\u0006\u0010\b\u001a\u00020\tH\'\u00a8\u0006\u0017"}, d2 = {"Lcom/grupo/biblioteca/data/local/dao/LibroDao;", "", "actualizar", "", "libro", "Lcom/grupo/biblioteca/data/local/entity/LibroEntity;", "(Lcom/grupo/biblioteca/data/local/entity/LibroEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buscarPorApiId", "userId", "", "apiId", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "contarPorEstado", "Landroidx/lifecycle/LiveData;", "estado", "eliminar", "getPorEstado", "", "getTodos", "insertar", "promedioCalificacion", "", "app_debug"})
@androidx.room.Dao()
public abstract interface LibroDao {
    
    @androidx.room.Query(value = "SELECT * FROM libros WHERE userId = :userId ORDER BY fechaAgregado DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.grupo.biblioteca.data.local.entity.LibroEntity>> getTodos(@org.jetbrains.annotations.NotNull()
    java.lang.String userId);
    
    @androidx.room.Query(value = "SELECT * FROM libros WHERE userId = :userId AND estado = :estado ORDER BY fechaAgregado DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.grupo.biblioteca.data.local.entity.LibroEntity>> getPorEstado(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String estado);
    
    @androidx.room.Query(value = "SELECT COUNT(*) FROM libros WHERE userId = :userId AND estado = :estado")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.lang.Integer> contarPorEstado(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    java.lang.String estado);
    
    @androidx.room.Query(value = "SELECT AVG(calificacion) FROM libros WHERE userId = :userId AND calificacion > 0")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.lang.Float> promedioCalificacion(@org.jetbrains.annotations.NotNull()
    java.lang.String userId);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertar(@org.jetbrains.annotations.NotNull()
    com.grupo.biblioteca.data.local.entity.LibroEntity libro, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Update()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object actualizar(@org.jetbrains.annotations.NotNull()
    com.grupo.biblioteca.data.local.entity.LibroEntity libro, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object eliminar(@org.jetbrains.annotations.NotNull()
    com.grupo.biblioteca.data.local.entity.LibroEntity libro, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM libros WHERE userId = :userId AND libroApiId = :apiId LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object buscarPorApiId(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, int apiId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.grupo.biblioteca.data.local.entity.LibroEntity> $completion);
}
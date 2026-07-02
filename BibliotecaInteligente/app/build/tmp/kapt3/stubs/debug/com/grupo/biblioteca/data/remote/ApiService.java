package com.grupo.biblioteca.data.remote;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0003H\u00a7@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u0010H\u00a7@\u00a2\u0006\u0002\u0010\u0011J4\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\b\b\u0003\u0010\u0014\u001a\u00020\u00102\b\b\u0003\u0010\u0015\u001a\u00020\u00102\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00032\b\b\u0001\u0010\u001a\u001a\u00020\u001bH\u00a7@\u00a2\u0006\u0002\u0010\u001c\u00a8\u0006\u001d"}, d2 = {"Lcom/grupo/biblioteca/data/remote/ApiService;", "", "crearLibro", "Lretrofit2/Response;", "Lcom/grupo/biblioteca/data/remote/model/LibroApi;", "token", "", "libro", "Lcom/grupo/biblioteca/data/remote/model/CrearLibroRequest;", "(Ljava/lang/String;Lcom/grupo/biblioteca/data/remote/model/CrearLibroRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCategorias", "", "Lcom/grupo/biblioteca/data/remote/model/CategoriaApi;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLibroPorId", "id", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLibros", "Lcom/grupo/biblioteca/data/remote/model/LibrosResponse;", "page", "perPage", "search", "(IILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginApi", "Lcom/grupo/biblioteca/data/remote/model/LoginResponse;", "request", "Lcom/grupo/biblioteca/data/remote/model/LoginRequest;", "(Lcom/grupo/biblioteca/data/remote/model/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface ApiService {
    
    @retrofit2.http.GET(value = "books")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getLibros(@retrofit2.http.Query(value = "page")
    int page, @retrofit2.http.Query(value = "per_page")
    int perPage, @retrofit2.http.Query(value = "search")
    @org.jetbrains.annotations.Nullable()
    java.lang.String search, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.grupo.biblioteca.data.remote.model.LibrosResponse>> $completion);
    
    @retrofit2.http.GET(value = "books/{id}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getLibroPorId(@retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.grupo.biblioteca.data.remote.model.LibroApi>> $completion);
    
    @retrofit2.http.POST(value = "auth/login")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object loginApi(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.grupo.biblioteca.data.remote.model.LoginRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.grupo.biblioteca.data.remote.model.LoginResponse>> $completion);
    
    @retrofit2.http.POST(value = "books")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object crearLibro(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.grupo.biblioteca.data.remote.model.CrearLibroRequest libro, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.grupo.biblioteca.data.remote.model.LibroApi>> $completion);
    
    @retrofit2.http.GET(value = "categories")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCategorias(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.grupo.biblioteca.data.remote.model.CategoriaApi>>> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}
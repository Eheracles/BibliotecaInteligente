package com.grupo.biblioteca.ui.biblioteca;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0002\u0012\u0013BA\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\tJ\u001c\u0010\n\u001a\u00020\u00062\n\u0010\u000b\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rH\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2 = {"Lcom/grupo/biblioteca/ui/biblioteca/BibliotecaAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/grupo/biblioteca/data/local/entity/LibroEntity;", "Lcom/grupo/biblioteca/ui/biblioteca/BibliotecaAdapter$ViewHolder;", "onCalificar", "Lkotlin/Function1;", "", "onEliminar", "onCambiarEstado", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "onBindViewHolder", "holder", "position", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "DiffCallback", "ViewHolder", "app_debug"})
public final class BibliotecaAdapter extends androidx.recyclerview.widget.ListAdapter<com.grupo.biblioteca.data.local.entity.LibroEntity, com.grupo.biblioteca.ui.biblioteca.BibliotecaAdapter.ViewHolder> {
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.grupo.biblioteca.data.local.entity.LibroEntity, kotlin.Unit> onCalificar = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.grupo.biblioteca.data.local.entity.LibroEntity, kotlin.Unit> onEliminar = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<com.grupo.biblioteca.data.local.entity.LibroEntity, kotlin.Unit> onCambiarEstado = null;
    
    public BibliotecaAdapter(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.grupo.biblioteca.data.local.entity.LibroEntity, kotlin.Unit> onCalificar, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.grupo.biblioteca.data.local.entity.LibroEntity, kotlin.Unit> onEliminar, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.grupo.biblioteca.data.local.entity.LibroEntity, kotlin.Unit> onCambiarEstado) {
        super(null);
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.grupo.biblioteca.ui.biblioteca.BibliotecaAdapter.ViewHolder onCreateViewHolder(@org.jetbrains.annotations.NotNull()
    android.view.ViewGroup parent, int viewType) {
        return null;
    }
    
    @java.lang.Override()
    public void onBindViewHolder(@org.jetbrains.annotations.NotNull()
    com.grupo.biblioteca.ui.biblioteca.BibliotecaAdapter.ViewHolder holder, int position) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016\u00a8\u0006\t"}, d2 = {"Lcom/grupo/biblioteca/ui/biblioteca/BibliotecaAdapter$DiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/grupo/biblioteca/data/local/entity/LibroEntity;", "()V", "areContentsTheSame", "", "a", "b", "areItemsTheSame", "app_debug"})
    public static final class DiffCallback extends androidx.recyclerview.widget.DiffUtil.ItemCallback<com.grupo.biblioteca.data.local.entity.LibroEntity> {
        
        public DiffCallback() {
            super();
        }
        
        @java.lang.Override()
        public boolean areItemsTheSame(@org.jetbrains.annotations.NotNull()
        com.grupo.biblioteca.data.local.entity.LibroEntity a, @org.jetbrains.annotations.NotNull()
        com.grupo.biblioteca.data.local.entity.LibroEntity b) {
            return false;
        }
        
        @java.lang.Override()
        public boolean areContentsTheSame(@org.jetbrains.annotations.NotNull()
        com.grupo.biblioteca.data.local.entity.LibroEntity a, @org.jetbrains.annotations.NotNull()
        com.grupo.biblioteca.data.local.entity.LibroEntity b) {
            return false;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2 = {"Lcom/grupo/biblioteca/ui/biblioteca/BibliotecaAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/grupo/biblioteca/databinding/ItemLibroBibliotecaBinding;", "(Lcom/grupo/biblioteca/ui/biblioteca/BibliotecaAdapter;Lcom/grupo/biblioteca/databinding/ItemLibroBibliotecaBinding;)V", "bind", "", "libro", "Lcom/grupo/biblioteca/data/local/entity/LibroEntity;", "app_debug"})
    public final class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        @org.jetbrains.annotations.NotNull()
        private final com.grupo.biblioteca.databinding.ItemLibroBibliotecaBinding binding = null;
        
        public ViewHolder(@org.jetbrains.annotations.NotNull()
        com.grupo.biblioteca.databinding.ItemLibroBibliotecaBinding binding) {
            super(null);
        }
        
        public final void bind(@org.jetbrains.annotations.NotNull()
        com.grupo.biblioteca.data.local.entity.LibroEntity libro) {
        }
    }
}
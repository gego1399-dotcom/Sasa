package androidx.recyclerview.widget;

/* renamed from: androidx.recyclerview.widget.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1354b implements W {

    /* renamed from: a, reason: collision with root package name */
    public final Object f22214a;

    public /* synthetic */ C1354b(Object obj) {
        this.f22214a = obj;
    }

    @Override // androidx.recyclerview.widget.W
    public void a(int i10, int i11) {
        ((AbstractC1361e0) this.f22214a).notifyItemRangeInserted(i10, i11);
    }

    @Override // androidx.recyclerview.widget.W
    public void b(int i10, int i11) {
        ((AbstractC1361e0) this.f22214a).notifyItemRangeRemoved(i10, i11);
    }

    @Override // androidx.recyclerview.widget.W
    public void c(int i10, int i11, Object obj) {
        ((AbstractC1361e0) this.f22214a).notifyItemRangeChanged(i10, i11, obj);
    }

    @Override // androidx.recyclerview.widget.W
    public void d(int i10, int i11) {
        ((AbstractC1361e0) this.f22214a).notifyItemMoved(i10, i11);
    }
}

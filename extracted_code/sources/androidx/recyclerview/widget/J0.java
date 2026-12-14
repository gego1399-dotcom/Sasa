package androidx.recyclerview.widget;

/* loaded from: classes3.dex */
public final class J0 extends AbstractC1388s0 {

    /* renamed from: f, reason: collision with root package name */
    public boolean f22006f = false;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1353a0 f22007g;

    public J0(C1353a0 c1353a0) {
        this.f22007g = c1353a0;
    }

    @Override // androidx.recyclerview.widget.AbstractC1388s0
    public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
        super.onScrollStateChanged(recyclerView, i10);
        if (i10 == 0 && this.f22006f) {
            this.f22006f = false;
            this.f22007g.f();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1388s0
    public final void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        if (i10 == 0 && i11 == 0) {
            return;
        }
        this.f22006f = true;
    }
}

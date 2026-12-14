package y4;

import android.view.ViewGroup;

/* renamed from: y4.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5311d extends v {

    /* renamed from: a, reason: collision with root package name */
    public boolean f58273a = false;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f58274b;

    public C5311d(ViewGroup viewGroup) {
        this.f58274b = viewGroup;
    }

    @Override // y4.v, y4.s
    public final void a(u uVar) {
        q8.c.e(this.f58274b, false);
        this.f58273a = true;
    }

    @Override // y4.v, y4.s
    public final void b() {
        q8.c.e(this.f58274b, false);
    }

    @Override // y4.v, y4.s
    public final void c() {
        q8.c.e(this.f58274b, true);
    }

    @Override // y4.v, y4.s
    public final void d(u uVar) {
        if (!this.f58273a) {
            q8.c.e(this.f58274b, false);
        }
        uVar.B(this);
    }
}

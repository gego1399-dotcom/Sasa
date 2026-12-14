package h0;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class y0 implements Iterable, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final x0 f46011a;

    /* renamed from: b, reason: collision with root package name */
    public final int f46012b;

    /* renamed from: c, reason: collision with root package name */
    public final int f46013c;

    public y0(x0 x0Var, int i10, int i11) {
        this.f46011a = x0Var;
        this.f46012b = i10;
        this.f46013c = i11;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        x0 x0Var = this.f46011a;
        if (x0Var.f45986h != this.f46013c) {
            z0.f();
        }
        int i10 = this.f46012b;
        x0Var.w(i10);
        return new M(x0Var, i10 + 1, z0.a(i10, x0Var.f45979a) + i10);
    }
}

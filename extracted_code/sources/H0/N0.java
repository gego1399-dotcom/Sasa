package h0;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class N0 implements Iterable, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final x0 f45749a;

    /* renamed from: b, reason: collision with root package name */
    public final int f45750b;

    /* renamed from: c, reason: collision with root package name */
    public final C3474b f45751c;

    public N0(x0 x0Var, int i10, N n, C3474b c3474b) {
        this.f45749a = x0Var;
        this.f45750b = i10;
        this.f45751c = c3474b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new M(this.f45749a, this.f45750b, null, this.f45751c);
    }
}

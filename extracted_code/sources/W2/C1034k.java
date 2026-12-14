package W2;

import java.util.TreeSet;

/* renamed from: W2.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1034k {

    /* renamed from: a, reason: collision with root package name */
    public final TreeSet f17369a = new TreeSet(new I3.d(14));

    /* renamed from: b, reason: collision with root package name */
    public int f17370b;

    /* renamed from: c, reason: collision with root package name */
    public int f17371c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f17372d;

    public C1034k() {
        d();
    }

    public static int b(int i10, int i11) {
        int min;
        int i12 = i10 - i11;
        return (Math.abs(i12) <= 1000 || (min = (Math.min(i10, i11) - Math.max(i10, i11)) + 65535) >= 1000) ? i12 : i10 < i11 ? min : -min;
    }

    public final synchronized void a(C1033j c1033j) {
        this.f17370b = c1033j.f17367a.f17363c;
        this.f17369a.add(c1033j);
    }

    public final synchronized C1032i c(long j10) {
        if (this.f17369a.isEmpty()) {
            return null;
        }
        C1033j c1033j = (C1033j) this.f17369a.first();
        int i10 = c1033j.f17367a.f17363c;
        if (i10 != C1032i.a(this.f17371c) && j10 < c1033j.f17368b) {
            return null;
        }
        this.f17369a.pollFirst();
        this.f17371c = i10;
        return c1033j.f17367a;
    }

    public final synchronized void d() {
        this.f17369a.clear();
        this.f17372d = false;
        this.f17371c = -1;
        this.f17370b = -1;
    }
}

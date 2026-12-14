package io.sentry.cache.tape;

import Rh.C;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    public static final f f49032c = new f(0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final long f49033a;

    /* renamed from: b, reason: collision with root package name */
    public final int f49034b;

    public f(long j10, int i10) {
        this.f49033a = j10;
        this.f49034b = i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f.class.getSimpleName());
        sb2.append("[position=");
        sb2.append(this.f49033a);
        sb2.append(", length=");
        return C.k(this.f49034b, "]", sb2);
    }
}

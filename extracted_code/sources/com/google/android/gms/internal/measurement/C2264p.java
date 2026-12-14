package com.google.android.gms.internal.measurement;

import java.util.Set;
import java.util.logging.Level;

/* renamed from: com.google.android.gms.internal.measurement.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2264p extends AbstractC2146d1 {

    /* renamed from: b, reason: collision with root package name */
    public final Level f30345b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f30346c;

    /* renamed from: d, reason: collision with root package name */
    public final i9 f30347d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2264p(String str) {
        super(str);
        Level level = Level.ALL;
        Set set = C2274q.f30367f;
        this.f30345b = level;
        this.f30346c = C2274q.f30367f;
        this.f30347d = C2274q.f30368g;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2146d1
    public final boolean c(Level level) {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC2146d1
    public final void d(d9 d9Var) {
        D8 d8 = (D8) d9Var;
        String str = (String) d8.c().e(X8.f30080a);
        if (str == null) {
            str = (String) this.f30181a;
        }
        if (str == null) {
            K8 k82 = d8.f29633d;
            if (k82 == null) {
                throw new IllegalStateException("cannot request log site information prior to postProcess()");
            }
            str = k82.a();
            int indexOf = str.indexOf(36, str.lastIndexOf(46));
            if (indexOf >= 0) {
                str = str.substring(0, indexOf);
            }
        }
        C2274q.k(d8, A8.b(str), this.f30345b, this.f30346c, this.f30347d);
    }
}

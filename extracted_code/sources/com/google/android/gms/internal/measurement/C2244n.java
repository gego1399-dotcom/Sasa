package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* renamed from: com.google.android.gms.internal.measurement.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2244n extends r {

    /* renamed from: b, reason: collision with root package name */
    public static final C2244n f30327b = new C2244n(C2293s.f30411a);

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f30328a;

    public C2244n(r rVar) {
        this.f30328a = new AtomicReference(rVar);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final void a(String str, Level level, boolean z5) {
        ((r) this.f30328a.get()).a(str, level, z5);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final C2333w b() {
        return ((r) this.f30328a.get()).b();
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final AbstractC2184h c() {
        return ((r) this.f30328a.get()).c();
    }
}

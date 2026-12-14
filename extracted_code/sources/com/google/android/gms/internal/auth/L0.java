package com.google.android.gms.internal.auth;

/* loaded from: classes3.dex */
public final class L0 implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final M0 f29369a;

    /* renamed from: b, reason: collision with root package name */
    public Y f29370b;

    public L0() {
        M0 m02;
        m02 = M0.zzb;
        this.f29369a = m02;
        if (m02.g()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f29370b = m02.b();
    }

    public final Y a() {
        if (!this.f29370b.g()) {
            return this.f29370b;
        }
        Y y6 = this.f29370b;
        y6.getClass();
        C2086u0.f29455c.a(y6.getClass()).a(y6);
        y6.d();
        return this.f29370b;
    }

    public final Object clone() {
        L0 l02 = (L0) this.f29369a.h(5);
        l02.f29370b = a();
        return l02;
    }
}

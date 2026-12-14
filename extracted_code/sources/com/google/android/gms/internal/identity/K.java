package com.google.android.gms.internal.identity;

import io.sentry.config.a;

/* loaded from: classes3.dex */
public final class K extends L {

    /* renamed from: c, reason: collision with root package name */
    public final transient int f29502c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f29503d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ L f29504e;

    public K(L l10, int i10, int i11) {
        this.f29504e = l10;
        this.f29502c = i10;
        this.f29503d = i11;
    }

    @Override // com.google.android.gms.internal.identity.I
    public final Object[] f() {
        return this.f29504e.f();
    }

    @Override // java.util.List
    public final Object get(int i10) {
        a.X(i10, this.f29503d);
        return this.f29504e.get(i10 + this.f29502c);
    }

    @Override // com.google.android.gms.internal.identity.I
    public final int n() {
        return this.f29504e.n() + this.f29502c;
    }

    @Override // com.google.android.gms.internal.identity.I
    public final int r() {
        return this.f29504e.n() + this.f29502c + this.f29503d;
    }

    @Override // com.google.android.gms.internal.identity.I
    public final boolean s() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29503d;
    }

    @Override // com.google.android.gms.internal.identity.L, java.util.List
    /* renamed from: w */
    public final L subList(int i10, int i11) {
        a.Y(i10, i11, this.f29503d);
        int i12 = this.f29502c;
        return this.f29504e.subList(i10 + i12, i11 + i12);
    }
}

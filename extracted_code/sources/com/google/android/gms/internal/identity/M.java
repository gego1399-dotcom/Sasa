package com.google.android.gms.internal.identity;

import io.sentry.config.a;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class M extends L {

    /* renamed from: e, reason: collision with root package name */
    public static final M f29506e = new M(0, new Object[0]);

    /* renamed from: c, reason: collision with root package name */
    public final transient Object[] f29507c;

    /* renamed from: d, reason: collision with root package name */
    public final transient int f29508d;

    public M(int i10, Object[] objArr) {
        this.f29507c = objArr;
        this.f29508d = i10;
    }

    @Override // com.google.android.gms.internal.identity.I
    public final Object[] f() {
        return this.f29507c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        a.X(i10, this.f29508d);
        Object obj = this.f29507c[i10];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.android.gms.internal.identity.I
    public final int n() {
        return 0;
    }

    @Override // com.google.android.gms.internal.identity.I
    public final int r() {
        return this.f29508d;
    }

    @Override // com.google.android.gms.internal.identity.I
    public final boolean s() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29508d;
    }

    @Override // com.google.android.gms.internal.identity.L, com.google.android.gms.internal.identity.I
    public final int t(Object[] objArr) {
        Object[] objArr2 = this.f29507c;
        int i10 = this.f29508d;
        System.arraycopy(objArr2, 0, objArr, 0, i10);
        return i10;
    }
}

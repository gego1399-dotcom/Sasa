package com.google.android.gms.internal.auth;

import java.io.Serializable;

/* loaded from: classes3.dex */
public final class I implements Serializable, H {

    /* renamed from: a, reason: collision with root package name */
    public final H f29354a;

    /* renamed from: b, reason: collision with root package name */
    public volatile transient boolean f29355b;

    /* renamed from: c, reason: collision with root package name */
    public transient Object f29356c;

    public I(H h6) {
        this.f29354a = h6;
    }

    @Override // com.google.android.gms.internal.auth.H
    public final Object b() {
        if (!this.f29355b) {
            synchronized (this) {
                try {
                    if (!this.f29355b) {
                        Object b7 = this.f29354a.b();
                        this.f29356c = b7;
                        this.f29355b = true;
                        return b7;
                    }
                } finally {
                }
            }
        }
        return this.f29356c;
    }

    public final String toString() {
        return A.B.m("Suppliers.memoize(", (this.f29355b ? A.B.m("<supplier that returned ", String.valueOf(this.f29356c), ">") : this.f29354a).toString(), ")");
    }
}

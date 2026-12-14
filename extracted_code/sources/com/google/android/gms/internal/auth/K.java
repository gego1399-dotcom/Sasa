package com.google.android.gms.internal.auth;

/* loaded from: classes3.dex */
public final class K implements H {

    /* renamed from: a, reason: collision with root package name */
    public volatile H f29365a;

    /* renamed from: b, reason: collision with root package name */
    public Object f29366b;

    @Override // com.google.android.gms.internal.auth.H
    public final Object b() {
        H h6 = this.f29365a;
        J j10 = J.f29358a;
        if (h6 != j10) {
            synchronized (this) {
                try {
                    if (this.f29365a != j10) {
                        Object b7 = this.f29365a.b();
                        this.f29366b = b7;
                        this.f29365a = j10;
                        return b7;
                    }
                } finally {
                }
            }
        }
        return this.f29366b;
    }

    public final String toString() {
        Object obj = this.f29365a;
        if (obj == J.f29358a) {
            obj = A.B.m("<supplier that returned ", String.valueOf(this.f29366b), ">");
        }
        return A.B.m("Suppliers.memoize(", String.valueOf(obj), ")");
    }
}

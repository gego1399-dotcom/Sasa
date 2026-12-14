package com.google.android.gms.internal.auth;

import android.content.Context;

/* renamed from: com.google.android.gms.internal.auth.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2085u {

    /* renamed from: a, reason: collision with root package name */
    public final Context f29453a;

    /* renamed from: b, reason: collision with root package name */
    public final H f29454b;

    public C2085u(Context context, H h6) {
        this.f29453a = context;
        this.f29454b = h6;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2085u) {
            C2085u c2085u = (C2085u) obj;
            if (this.f29453a.equals(c2085u.f29453a) && this.f29454b.equals(c2085u.f29454b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f29453a.hashCode() ^ 1000003) * 1000003) ^ this.f29454b.hashCode();
    }

    public final String toString() {
        return A.B.o("FlagsContext{context=", this.f29453a.toString(), ", hermeticFileOverrides=", this.f29454b.toString(), "}");
    }
}

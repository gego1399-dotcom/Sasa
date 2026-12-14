package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/m;", "", "c", "a"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* data */ class C1973m {

    /* renamed from: a, reason: collision with root package name */
    public final long f28280a;

    /* renamed from: b, reason: collision with root package name */
    public final long f28281b;

    public C1973m(long j10, long j11) {
        this.f28280a = j10;
        this.f28281b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1973m)) {
            return false;
        }
        C1973m c1973m = (C1973m) obj;
        return this.f28280a == c1973m.f28280a && this.f28281b == c1973m.f28281b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28281b) + (Long.hashCode(this.f28280a) * 31);
    }

    public final String toString() {
        return "";
    }
}

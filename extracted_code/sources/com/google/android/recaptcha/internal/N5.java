package com.google.android.recaptcha.internal;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class N5 {

    /* renamed from: a, reason: collision with root package name */
    public final String f31872a;

    /* renamed from: b, reason: collision with root package name */
    public final char[] f31873b;

    /* renamed from: c, reason: collision with root package name */
    public final int f31874c;

    /* renamed from: d, reason: collision with root package name */
    public final int f31875d;

    /* renamed from: e, reason: collision with root package name */
    public final int f31876e;

    /* renamed from: f, reason: collision with root package name */
    public final int f31877f;

    /* renamed from: g, reason: collision with root package name */
    public final byte[] f31878g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f31879h;

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8 A[LOOP:1: B:33:0x00a4->B:35:0x00a8, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public N5(java.lang.String r9, char[] r10) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.N5.<init>(java.lang.String, char[]):void");
    }

    public final int a(char c2) {
        if (c2 > 127) {
            throw new R5("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c2))));
        }
        byte b7 = this.f31878g[c2];
        if (b7 != -1) {
            return b7;
        }
        if (c2 <= ' ' || c2 == 127) {
            throw new R5("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c2))));
        }
        throw new R5(Rh.C.s(new StringBuilder(String.valueOf(c2).length() + 24), "Unrecognized character: ", c2));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof N5) && Arrays.equals(this.f31873b, ((N5) obj).f31873b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f31873b) + 1237;
    }

    public final String toString() {
        return this.f31872a;
    }
}

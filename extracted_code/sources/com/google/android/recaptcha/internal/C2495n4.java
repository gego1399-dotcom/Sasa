package com.google.android.recaptcha.internal;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.android.recaptcha.internal.n4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2495n4 {

    /* renamed from: a, reason: collision with root package name */
    public final String f32542a;

    /* renamed from: b, reason: collision with root package name */
    public final long f32543b;

    /* renamed from: c, reason: collision with root package name */
    public final int f32544c;

    public C2495n4(int i10, long j10, String str) {
        this.f32542a = str;
        this.f32543b = j10;
        this.f32544c = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2495n4)) {
            return false;
        }
        C2495n4 c2495n4 = (C2495n4) obj;
        return Intrinsics.areEqual(c2495n4.f32542a, this.f32542a) && c2495n4.f32543b == this.f32543b && c2495n4.f32544c == this.f32544c;
    }
}

package com.google.android.recaptcha.internal;

import java.util.Arrays;

/* renamed from: com.google.android.recaptcha.internal.c6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C2398c6 {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f32227a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f32228b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f32229c;

    public C2398c6(long[] jArr, long[] jArr2, long[] jArr3) {
        this.f32227a = jArr;
        this.f32228b = jArr2;
        this.f32229c = jArr3;
    }

    public void a(long[] jArr, long[] jArr2) {
        System.arraycopy(jArr2, 0, jArr, 0, 10);
    }

    public final void b(C2398c6 c2398c6, int i10) {
        AbstractC2550t6.j(this.f32227a, c2398c6.f32227a, i10);
        AbstractC2550t6.j(this.f32228b, c2398c6.f32228b, i10);
        AbstractC2550t6.j(this.f32229c, c2398c6.f32229c, i10);
    }

    public C2398c6() {
        C2398c6 c2398c6 = M6.f31854a;
        this.f32227a = Arrays.copyOf(c2398c6.f32227a, 10);
        this.f32228b = Arrays.copyOf(c2398c6.f32228b, 10);
        this.f32229c = Arrays.copyOf(c2398c6.f32229c, 10);
    }
}

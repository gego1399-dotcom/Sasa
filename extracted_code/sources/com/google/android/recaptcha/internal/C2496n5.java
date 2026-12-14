package com.google.android.recaptcha.internal;

import java.util.Arrays;

/* renamed from: com.google.android.recaptcha.internal.n5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2496n5 {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f32545a;

    /* renamed from: b, reason: collision with root package name */
    public int f32546b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f32547c;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f32548d;

    /* renamed from: e, reason: collision with root package name */
    public int f32549e;

    public static int b(int i10, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i11 <= i10) {
            return i10;
        }
        int i12 = i10 + (i10 >> 1) + 1;
        if (i12 < i11) {
            int highestOneBit = Integer.highestOneBit(i11 - 1);
            i12 = highestOneBit + highestOneBit;
        }
        if (i12 < 0) {
            return Integer.MAX_VALUE;
        }
        return i12;
    }

    public final void a(Object obj) {
        int length = this.f32545a.length;
        int b7 = b(length, this.f32546b + 1);
        if (b7 > length || this.f32547c) {
            this.f32545a = Arrays.copyOf(this.f32545a, b7);
            this.f32547c = false;
        }
        Object[] objArr = this.f32545a;
        int i10 = this.f32546b;
        this.f32546b = i10 + 1;
        objArr[i10] = obj;
    }
}

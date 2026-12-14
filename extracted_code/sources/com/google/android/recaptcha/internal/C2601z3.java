package com.google.android.recaptcha.internal;

import kotlin.text.StringsKt;

/* renamed from: com.google.android.recaptcha.internal.z3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2601z3 implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public int f32846a;

    /* renamed from: b, reason: collision with root package name */
    public long f32847b;

    /* renamed from: c, reason: collision with root package name */
    public long f32848c;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return P4.y.D(Long.valueOf(this.f32847b), Long.valueOf(((C2601z3) obj).f32847b));
    }

    public final String toString() {
        String L12 = StringsKt.L1(10, String.valueOf(this.f32847b / this.f32846a));
        String L13 = StringsKt.L1(10, String.valueOf(this.f32848c));
        String L14 = StringsKt.L1(10, String.valueOf(this.f32847b));
        String L15 = StringsKt.L1(5, String.valueOf(this.f32846a));
        int length = String.valueOf(L12).length();
        StringBuilder sb2 = new StringBuilder(length + 41 + String.valueOf(L13).length() + 16 + String.valueOf(L14).length() + 14 + String.valueOf(L15).length());
        A.B.z(sb2, "avgExecutionTime: ", L12, " us| maxExecutionTime: ", L13);
        return A.B.r(sb2, " us| totalTime: ", L14, " us| #Usages: ", L15);
    }
}

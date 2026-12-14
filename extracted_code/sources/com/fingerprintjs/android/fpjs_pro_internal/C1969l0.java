package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/B1;", "b", "()Lcom/fingerprintjs/android/fpjs_pro_internal/B1;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.l0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1969l0 extends Lambda implements Function0<B1> {

    /* renamed from: c, reason: collision with root package name */
    public static int f28268c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f28269d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static int f28270e;

    /* renamed from: f, reason: collision with root package name */
    public static int f28271f;

    public static int setPivotYN16904() {
        int i10 = f28270e;
        int i11 = i10 % 6577381;
        f28270e = i10 + 1;
        if (i11 != 0) {
            return f28271f;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f28271f = freeMemory;
        return freeMemory;
    }

    public final B1 b() {
        int i10 = f28268c;
        int i11 = (i10 ^ 89) + ((i10 & 89) << 1);
        f28269d = i11 % 128;
        if (i11 % 2 == 0) {
            C1987p0.b();
            throw null;
        }
        B1 b7 = C1987p0.b();
        f28269d = (f28268c + 85) % 128;
        return b7;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ B1 invoke() {
        int i10 = f28269d;
        int i11 = ((i10 | 55) << 1) - (i10 ^ 55);
        f28268c = i11 % 128;
        if (i11 % 2 == 0) {
            return b();
        }
        b();
        throw null;
    }
}

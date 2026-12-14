package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "b", "()Ljava/lang/String;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class Y extends Lambda implements Function0<String> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27852d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27853e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Z f27854c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y(Z z5) {
        super(0);
        this.f27854c = z5;
    }

    public final String b() {
        int i10 = f27852d;
        int i11 = (i10 ^ 57) + ((i10 & 57) << 1);
        f27853e = i11 % 128;
        int i12 = i11 % 2;
        Z z5 = this.f27854c;
        if (i12 == 0) {
            Z.b(z5);
            C1925c1.a();
            throw null;
        }
        bh b7 = Z.b(z5);
        Context context = z5.f27866b;
        if (!C1925c1.a()) {
            throw new C1920b1(null, null, 3, null);
        }
        String pivotYN16904 = b7.setPivotYN16904(context);
        Intrinsics.checkNotNull(pivotYN16904);
        int i13 = f27852d + 9;
        f27853e = i13 % 128;
        if (i13 % 2 != 0) {
            return pivotYN16904;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ String invoke() {
        int i10 = f27853e;
        f27852d = (((i10 | 83) << 1) - (i10 ^ 83)) % 128;
        String b7 = b();
        int i11 = f27853e;
        int i12 = ((i11 | 13) << 1) - (i11 ^ 13);
        f27852d = i12 % 128;
        if (i12 % 2 == 0) {
            return b7;
        }
        throw null;
    }
}

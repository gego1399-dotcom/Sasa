package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.fingerprintjs.android.fpjs_pro.Error;
import com.fingerprintjs.android.fpjs_pro_internal.fO27287;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/N14263A23323;", "Lcom/fingerprintjs/android/fpjs_pro_internal/h0;", "", "component9", "()Lcom/fingerprintjs/android/fpjs_pro_internal/N14263A23323;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class X2 extends Lambda implements Function0<N14263A23323<? extends InterfaceC1949h0, ? extends Throwable>> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27849d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27850e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1917a3 f27851c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X2(C1917a3 c1917a3) {
        super(0);
        this.f27851c = c1917a3;
    }

    public static /* synthetic */ N14263A23323 a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        Object m66constructorimpl;
        int i16 = ~i11;
        int i17 = ~i14;
        int i18 = (~(i17 | i13)) | i16;
        int i19 = ~i13;
        int i20 = ~(i17 | i19 | i11);
        int i21 = (~(i13 | i16)) | i17 | (~(i19 | i11));
        int i22 = (-287834112) * i12;
        int i23 = ((-145752064) * i10) + ((-667418624) * i15) + i22 + ((-1076876666) * i21) + (1076876666 * i20) + (i18 * 1076876666) + ((-1364710777) * i14) + ((789042555 * i11) - 1205338112);
        int j10 = Re.j.j(i10, -1284996642, (325770565 * i15) + i11 + i14 + i12);
        if (Re.j.k(j10, -1931083776, (i10 * (-291900814)) + (i15 * (-1223611789)) + (i12 * (-1991010217)) + (i21 * 906) + (i20 * (-906)) + (i18 * (-906)) + (i14 * (-1991009311)) + (i11 * (-1991011123)) + 595473426, -1558839296, (1116340224 * j10) + i23) != 1) {
            X2 x22 = (X2) objArr[0];
            int i24 = f27849d;
            f27850e = AbstractC1704b.d(i24 & 117, ~(i24 | 117), 1, 128);
            N14263A23323 a2 = a(new Object[]{x22}, Error.a(), 265508967, Error.a(), Error.a(), -265508966, Error.a());
            int i25 = f27850e;
            f27849d = ((i25 & 47) + (i25 | 47)) % 128;
            return a2;
        }
        X2 x23 = (X2) objArr[0];
        int i26 = f27849d + 69;
        f27850e = i26 % 128;
        int i27 = i26 % 2;
        C1917a3 c1917a3 = x23.f27851c;
        try {
        } catch (Throwable th2) {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (i27 == 0) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m66constructorimpl(((fO27287.AnonymousClass2) C1917a3.f(c1917a3)).invoke());
            throw null;
        }
        Result.Companion companion3 = Result.INSTANCE;
        m66constructorimpl = Result.m66constructorimpl(((fO27287.AnonymousClass2) C1917a3.f(c1917a3)).invoke());
        N14263A23323 component5 = bk.component5(m66constructorimpl);
        int i28 = f27850e;
        int i29 = i28 ^ 7;
        int i30 = ((((i28 & 7) | i29) << 1) - (~(-i29))) - 1;
        f27849d = i30 % 128;
        if (i30 % 2 != 0) {
            int i31 = 30 / 0;
        }
        return component5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ N14263A23323<? extends InterfaceC1949h0, ? extends Throwable> invoke() {
        int a2 = Error.a();
        return a(new Object[]{this}, Error.a(), 709093657, Error.a(), a2, -709093657, Error.a());
    }
}

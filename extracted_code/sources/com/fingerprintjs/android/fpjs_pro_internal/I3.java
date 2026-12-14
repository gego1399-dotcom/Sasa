package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "component9", "()V"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
final class I3 extends Lambda implements Function0<Unit> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27199d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27200e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N2 f27201c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I3(N2 n22) {
        super(0);
        this.f27201c = n22;
    }

    public static /* synthetic */ Object a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = (~(i13 | i15)) | i11;
        int i17 = ((-484569389) * i16) + (806482222 * i11) + ((-162656556) * i13) + 1587019776;
        int i18 = ~i13;
        int i19 = ~((~i11) | i18 | i15);
        int i20 = (i19 * 484569389) + i17;
        int i21 = (~(i15 | i11)) | (~(i18 | (~i15)));
        int i22 = (-395313152) * i10;
        int i23 = (904921088 * i12) + i22 + (321912832 * i14) + (484569389 * i21) + i20;
        int j10 = Re.j.j(i12, 2077170981, (1616745821 * i10) + i13 + i11 + i14);
        int i24 = i16 * (-457);
        int i25 = i19 * 457;
        int i26 = i21 * 457;
        int i27 = i14 * (-1558553459);
        int i28 = i10 * 397062201;
        int i29 = i12 * 609114465;
        if (Re.j.k(j10, -138936320, i29 + i28 + i27 + i26 + i25 + i24 + (i11 * (-1558553002)) + (i13 * (-1558553916)) + 318941677, 1630011392, (345505792 * j10) + i23) != 1) {
            I3 i32 = (I3) objArr[0];
            int i30 = f27199d;
            int i31 = ((i30 | 115) << 1) - (i30 ^ 115);
            f27200e = i31 % 128;
            int i33 = i31 % 2;
            Object[] objArr2 = {i32};
            int b7 = C2005u.b();
            int b8 = C2005u.b();
            int b10 = C2005u.b();
            int b11 = C2005u.b();
            if (i33 != 0) {
                a(objArr2, b10, 1156651960, b11, -1156651959, b8, b7);
                return Unit.INSTANCE;
            }
            a(objArr2, b10, 1156651960, b11, -1156651959, b8, b7);
            int i34 = 71 / 0;
            return Unit.INSTANCE;
        }
        I3 i35 = (I3) objArr[0];
        int i36 = f27200e;
        int i37 = i36 & 39;
        int i38 = ((i36 ^ 39) | i37) << 1;
        int i39 = -((i36 | 39) & (~i37));
        f27199d = ((i38 ^ i39) + ((i39 & i38) << 1)) % 128;
        i35.f27201c.f27298f = AbstractC1940f1.e();
        int i40 = f27200e;
        int i41 = i40 & 53;
        int i42 = ((i40 ^ 53) | i41) << 1;
        int i43 = -((i40 | 53) & (~i41));
        int i44 = ((i42 | i43) << 1) - (i43 ^ i42);
        f27199d = i44 % 128;
        if (i44 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, kotlin.Unit] */
    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int b7 = C2005u.b();
        return a(new Object[]{this}, C2005u.b(), -194867754, C2005u.b(), 194867754, C2005u.b(), b7);
    }
}

package com.fingerprintjs.android.fpjs_pro_internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "component5", "(I)V"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
final class K3 extends Lambda implements Function1<Integer, Unit> {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N2 f27226c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K3(N2 n22) {
        super(1);
        this.f27226c = n22;
    }

    public static /* synthetic */ Unit a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i15;
        int i17 = ~((~i12) | i16);
        int i18 = ~(i13 | i16);
        int i19 = i17 | i18;
        int i20 = i18 | i12;
        int i21 = ~(i16 | i12);
        int i22 = (1290797056 * i14) + ((-767557632) * i11) + ((-837287936) * i10) + (189531495 * i21) + ((-189531495) * i20) + (i19 * 189531495) + ((-647756440) * i12) + (((-1026819430) * i15) - 865599488);
        int j10 = Re.j.j(i14, 977123338, (1577873432 * i11) + i15 + i12 + i10);
        if (Re.j.k(j10, 70909952, (i14 * (-1884272278)) + (i11 * 1546282648) + (i10 * (-1177406223)) + (i21 * 503) + (i20 * (-503)) + (i19 * 503) + (i12 * (-1177405720)) + (i15 * (-1177406726)) + 1326046462, 451280896, ((-539361280) * j10) + i22) == 1) {
            a(new Object[]{(K3) objArr[0], Integer.valueOf(((Number) objArr[1]).intValue())}, P1.a(), P1.a(), 1710537111, P1.a(), P1.a(), -1710537111);
            return Unit.INSTANCE;
        }
        K3 k32 = (K3) objArr[0];
        ((Number) objArr[1]).intValue();
        k32.f27226c.f27301i = AbstractC1940f1.e();
        return null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Integer num) {
        return a(new Object[]{this, num}, P1.a(), P1.a(), -1503428249, P1.a(), P1.a(), 1503428250);
    }
}

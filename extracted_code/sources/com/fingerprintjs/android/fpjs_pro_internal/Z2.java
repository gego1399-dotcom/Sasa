package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "", "vD14832N6715", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
final class Z2 extends Lambda implements Function1<Throwable, Unit> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27871d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27872e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f27873c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z2(AtomicBoolean atomicBoolean) {
        super(1);
        this.f27873c = atomicBoolean;
    }

    public static /* synthetic */ Unit a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i10;
        int i17 = ~i15;
        int i18 = (~((~i13) | i17)) | i16;
        int i19 = i10 | i17;
        int i20 = (~(i13 | i16 | i17)) | (~(i15 | i10));
        int i21 = (-243269632) * i11;
        int i22 = ((-895483904) * i12) + i21 + ((-1205862400) * i14) + (1605645861 * i20) + (1083675574 * i19) + (i18 * 1605645861) + (2005429323 * i10) + ((1483459036 * i15) - 1284505600);
        int j10 = Re.j.j(i12, -609071723, (2049387148 * i11) + i15 + i10 + i14);
        if (Re.j.k(j10, 2020605952, (i12 * 126640917) + (i11 * (-616405876)) + (i14 * 335896449) + (i20 * 933) + (i19 * (-1866)) + (i18 * 933) + (i10 * 335898315) + ((i15 * 335895516) - 1139737737), -544210944, ((-1334837248) * j10) + i22) != 1) {
            Z2 z22 = (Z2) objArr[0];
            int i23 = f27872e;
            int i24 = i23 & 95;
            f27871d = AbstractC1704b.d(i24, ~(-(-((i23 ^ 95) | i24))), 1, 128);
            z22.f27873c.set(true);
            int i25 = f27871d + 86;
            int i26 = (i25 ^ (-1)) + (i25 << 1);
            f27872e = i26 % 128;
            if (i26 % 2 != 0) {
                return null;
            }
            throw null;
        }
        Z2 z23 = (Z2) objArr[0];
        Object obj = objArr[1];
        int i27 = f27871d;
        int i28 = i27 & 75;
        f27872e = ((((i27 ^ 75) | i28) << 1) - ((i27 | 75) & (~i28))) % 128;
        a(new Object[]{z23, (Throwable) obj}, 264020188, C1995r1.b(), C1995r1.b(), C1995r1.b(), C1995r1.b(), -264020188);
        Unit unit = Unit.INSTANCE;
        int i29 = f27871d + 20;
        f27872e = ((i29 ^ (-1)) + (i29 << 1)) % 128;
        return unit;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th2) {
        return a(new Object[]{this, th2}, -1518163777, C1995r1.b(), C1995r1.b(), C1995r1.b(), C1995r1.b(), 1518163778);
    }
}

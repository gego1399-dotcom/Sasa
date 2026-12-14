package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.Process;
import com.google.android.gms.location.LocationRequest;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "component5", "()V"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
final class J3 extends Lambda implements Function0<Unit> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27214d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27215e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static int f27216f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static int f27217g = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ N2 f27218c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J3(N2 n22) {
        super(0);
        this.f27218c = n22;
    }

    public static /* synthetic */ Unit a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~(i12 | i10);
        int i17 = (~i13) | (~i10);
        int i18 = (~i17) | i12;
        int i19 = (~(i10 | i13)) | (~((~i12) | i13)) | (~(i17 | i12));
        int i20 = ((-1643118592) * i14) + (1710751744 * i15) + ((-1190395904) * i11) + (1233194106 * i19) + (1828579084 * i18) + ((-1233194106) * i16) + (42798203 * i12) + ((i13 * 42798203) - 224002048);
        int j10 = Re.j.j(i14, -829309908, ((-101282902) * i15) + i13 + i12 + i11);
        if (Re.j.k(j10, 1017511936, (i14 * (-1871011668)) + (i15 * (-1587019414)) + (i11 * 1745018721) + (i19 * 58) + (i18 * (-116)) + (i16 * (-58)) + (i12 * 1745018779) + (i13 * 1745018779) + 1790267665, -1139146752, ((-1134166016) * j10) + i20) == 1) {
            J3 j32 = (J3) objArr[0];
            int i21 = f27216f;
            f27217g = ((i21 ^ 83) + ((i21 & 83) << 1)) % 128;
            a(new Object[]{j32}, copy$D8871.component5(), copy$D8871.component5(), -356537301, 356537301, copy$D8871.component5(), copy$D8871.component5());
            Unit unit = Unit.INSTANCE;
            int i22 = f27216f;
            int i23 = ((i22 | 122) << 1) - (i22 ^ 122);
            f27217g = ((i23 ^ (-1)) + (i23 << 1)) % 128;
            return unit;
        }
        J3 j33 = (J3) objArr[0];
        int i24 = f27216f;
        int i25 = ((i24 ^ LocationRequest.PRIORITY_LOW_POWER) + ((i24 & LocationRequest.PRIORITY_LOW_POWER) << 1)) - 1;
        f27217g = i25 % 128;
        if (i25 % 2 == 0) {
            j33.f27218c.f27299g = AbstractC1940f1.e();
            throw null;
        }
        j33.f27218c.f27299g = AbstractC1940f1.e();
        int i26 = f27217g;
        int i27 = i26 ^ 41;
        f27216f = ((((i26 & 41) | i27) << 1) - i27) % 128;
        return null;
    }

    public static int setPivotYN16904() {
        int i10 = f27214d;
        int i11 = i10 % 5056198;
        f27214d = i10 + 1;
        if (i11 != 0) {
            return f27215e;
        }
        int myPid = Process.myPid();
        f27215e = myPid;
        return myPid;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        return a(new Object[]{this}, copy$D8871.component5(), copy$D8871.component5(), -1829528680, 1829528681, copy$D8871.component5(), copy$D8871.component5());
    }
}

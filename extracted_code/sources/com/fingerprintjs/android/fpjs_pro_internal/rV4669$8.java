package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.fingerprintjs.android.fpjs_pro.Error;
import com.fingerprintjs.android.fpjs_pro.FingerprintJSProResponse;
import com.fingerprintjs.android.fpjs_pro.UnknownError;
import com.google.android.gms.location.LocationRequest;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "vD14832N6715", "()V"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class rV4669$8 extends Lambda implements Function0<Unit> {

    /* renamed from: j, reason: collision with root package name */
    public static int f28402j = 0;

    /* renamed from: k, reason: collision with root package name */
    public static int f28403k = 0;

    /* renamed from: l, reason: collision with root package name */
    public static int f28404l = 0;
    public static int m = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1917a3 f28405c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Long f28406d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Integer f28407e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Map f28408f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f28409g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function1 f28410h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function1 f28411i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rV4669$8(C1917a3 c1917a3, Long l10, Integer num, Map map, String str, Function1 function1, Function1 function12) {
        super(0);
        this.f28405c = c1917a3;
        this.f28406d = l10;
        this.f28407e = num;
        this.f28408f = map;
        this.f28409g = str;
        this.f28410h = function1;
        this.f28411i = function12;
    }

    public static int D8871() {
        int i10 = f28402j;
        int i11 = i10 % 8184510;
        f28402j = i10 + 1;
        if (i11 != 0) {
            return f28403k;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f28403k = freeMemory;
        return freeMemory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Unit a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        Object m66constructorimpl;
        int i16 = ~i10;
        int i17 = i12 | i16 | (~i11);
        int i18 = ~i12;
        int i19 = (i18 * (-4778405)) + (4778405 * i17) + ((-674687396) * i12) + (((-665130586) * i10) - 357761024);
        int i20 = (~(i11 | i16)) | (~(i16 | i18));
        int i21 = ((-742522880) * i14) + ((-1056047104) * i13) + ((-669908992) * i15) + ((-4778405) * i20) + i19;
        int j10 = Re.j.j(i14, 1942122663, ((-92689393) * i13) + i10 + i12 + i15);
        if (Re.j.k(j10, 173867008, ((-1279783457) * i14) + (439444615 * i13) + (1048061961 * i15) + (i20 * 307) + (i18 * 307) + (i17 * (-307)) + (i12 * 1048062268) + (i10 * 1048061654) + 1366922925, -1898250240, ((-592117760) * j10) + i21) == 1) {
            rV4669$8 rv4669_8 = (rV4669$8) objArr[0];
            int i22 = m;
            int i23 = i22 & 43;
            int i24 = (i22 | 43) & (~i23);
            int i25 = -(-(i23 << 1));
            f28404l = (((i24 | i25) << 1) - (i24 ^ i25)) % 128;
            a(new Object[]{rv4669_8}, 415805562, G2.a(), -415805562, G2.a(), G2.a(), G2.a());
            Unit unit = Unit.INSTANCE;
            int i26 = m;
            int i27 = i26 & 65;
            int i28 = (i27 - (~(-(-((i26 ^ 65) | i27))))) - 1;
            f28404l = i28 % 128;
            if (i28 % 2 == 0) {
                return unit;
            }
            throw null;
        }
        rV4669$8 rv4669_82 = (rV4669$8) objArr[0];
        int i29 = f28404l;
        int i30 = i29 & 97;
        m = AbstractC1704b.d((i29 | 97) & (~i30), ~(i30 << 1), 1, 128);
        N14263A23323 n14263a23323 = (N14263A23323) C1917a3.n(new Object[]{rv4669_82.f28405c}, H3.component9(), H3.component9(), H3.component9(), H3.component9(), -1183857065, 1183857074);
        Long l10 = rv4669_82.f28406d;
        Integer num = rv4669_82.f28407e;
        Map map = rv4669_82.f28408f;
        String str = rv4669_82.f28409g;
        Function1 function1 = rv4669_82.f28410h;
        Function1 function12 = rv4669_82.f28411i;
        if (n14263a23323 instanceof component8) {
            int i31 = m;
            f28404l = AbstractC1704b.d((i31 | 74) << 1, i31 ^ 74, 1, 128);
            M3 m32 = (M3) ((InterfaceC1949h0) ((component8) n14263a23323).component9);
            m32.getClass();
            N14263A23323 n14263a233232 = (N14263A23323) M3.a(new Object[]{m32, l10, num, map, str}, J3.setPivotYN16904(), J3.setPivotYN16904(), J3.setPivotYN16904(), J3.setPivotYN16904(), -1474673271, 1474673272);
            if (n14263a233232 instanceof component8) {
                int i32 = f28404l;
                int i33 = i32 & LocationRequest.PRIORITY_NO_POWER;
                int i34 = (i33 - (~(-(-((i32 ^ LocationRequest.PRIORITY_NO_POWER) | i33))))) - 1;
                m = i34 % 128;
                if (i34 % 2 == 0) {
                    function1.invoke((FingerprintJSProResponse) ((component8) n14263a233232).component9);
                    throw null;
                }
                function1.invoke((FingerprintJSProResponse) ((component8) n14263a233232).component9);
            } else {
                if (!(n14263a233232 instanceof setTopP6481)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i35 = m;
                int i36 = i35 & 23;
                int i37 = (i35 ^ 23) | i36;
                int i38 = (i36 & i37) + (i37 | i36);
                f28404l = i38 % 128;
                if (i38 % 2 != 0) {
                    function12.invoke((Error) ((setTopP6481) n14263a233232).vD14832N6715);
                    int i39 = 31 / 0;
                } else {
                    function12.invoke((Error) ((setTopP6481) n14263a233232).vD14832N6715);
                }
                int i40 = f28404l;
                int i41 = (i40 ^ 106) + ((i40 & 106) << 1);
                m = ((i41 ^ (-1)) + (i41 << 1)) % 128;
            }
        }
        if (n14263a23323 instanceof setTopP6481) {
            int i42 = f28404l;
            int i43 = i42 & 47;
            m = (i43 + ((i42 ^ 47) | i43)) % 128;
            Throwable th2 = (Throwable) ((setTopP6481) n14263a23323).vD14832N6715;
            StringBuilder sb2 = new StringBuilder("Internal unexpected error occurred. Please contact support.\n");
            sb2.append(th2.toString());
            sb2.append('\n');
            try {
                Result.Companion companion = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl(th2.getStackTrace());
            } catch (Throwable th3) {
                Result.Companion companion2 = Result.INSTANCE;
                m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th3));
            }
            Object[] objArr2 = (Object[]) component13.vD14832N6715(bk.component5(m66constructorimpl), null);
            if (objArr2 == null) {
                objArr2 = new StackTraceElement[0];
            }
            sb2.append(CollectionsKt.T(ArraysKt.filterNotNull(objArr2), "\n", null, null, C1950h1.f28185c, 30));
            sb2.append('\n');
            function12.invoke(new UnknownError(null, sb2.toString(), 1, null));
            m = (f28404l + 41) % 128;
        }
        int i44 = f28404l;
        int i45 = ((i44 ^ 85) | (i44 & 85)) << 1;
        int i46 = -(((~i44) & 85) | (i44 & (-86)));
        int i47 = ((i45 | i46) << 1) - (i46 ^ i45);
        m = i47 % 128;
        if (i47 % 2 == 0) {
            int i48 = 98 / 0;
        }
        return null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        return a(new Object[]{this}, -361354383, G2.a(), 361354384, G2.a(), G2.a(), G2.a());
    }
}

package com.fingerprintjs.android.fpjs_pro_internal;

import android.net.Uri;
import android.view.View;
import android.view.ViewConfiguration;
import com.fingerprintjs.android.fpjs_pro_internal.AbstractC1992q1;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class kC4266 implements cf {

    /* renamed from: d, reason: collision with root package name */
    public static int f28261d;

    /* renamed from: a, reason: collision with root package name */
    public final String f28262a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1992q1.a f28263b;

    /* renamed from: c, reason: collision with root package name */
    public final kotlin.collections.t f28264c;

    public kC4266(rP23717 rp23717) {
        rp23717.getClass();
        int i10 = rP23717.f28391f;
        rP23717.f28390e = ((i10 ^ 111) + ((i10 & 111) << 1)) % 128;
        Qj.g gVar = rp23717.f28395d;
        String str = rp23717.f28393b;
        try {
            Object[] objArr = {0L, new C1945g1(gVar, str), 1, null};
            Object e10 = am.e(853678683);
            Uri parse = Uri.parse(String.format(rp23717.f28392a, Arrays.copyOf(new Object[]{Integer.valueOf(((Number) component13.vD14832N6715((N14263A23323) ((Method) (e10 == null ? am.c((char) (40619 - View.resolveSizeAndState(0, 0, 0)), View.MeasureSpec.getSize(0) + 52, (ViewConfiguration.getJumpTapTimeout() >> 16) + 222, 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class}) : e10)).invoke(null, objArr), Integer.valueOf(gVar.f12957a))).intValue()), str}, 2)));
            Intrinsics.checkNotNull(parse);
            Uri.Builder buildUpon = parse.buildUpon();
            Intrinsics.checkNotNull(buildUpon);
            String vD14832N6715 = P28427.K.f27414e.vD14832N6715();
            C2011v1 c2011v1 = C2011v1.f28482a;
            buildUpon.appendQueryParameter(vD14832N6715, C2011v1.a(rp23717.f28394c));
            String obj = buildUpon.build().toString();
            int i11 = rP23717.f28390e;
            rP23717.f28391f = ((i11 & 81) + (i11 | 81)) % 128;
            this.f28262a = obj;
            this.f28263b = AbstractC1992q1.a.f28367a;
            this.f28264c = kotlin.collections.t.f50853a;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public static /* synthetic */ Object b(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i11;
        int i17 = ~i13;
        int i18 = ~((~i10) | i17);
        int i19 = i10 | i17;
        int i20 = (1092222976 * i12) + (952107008 * i15) + ((-271974400) * i14) + ((-282608405) * i19) + (282608405 * i18) + (i16 * 282608405) + (10634006 * i11) + (((-554582804) * i13) - 1671495680);
        int j10 = Re.j.j(i12, -1809372279, ((-189913888) * i15) + i13 + i11 + i14);
        if (Re.j.k(j10, -2050686976, (i12 * (-1872984789)) + (i15 * 1843362976) + (i14 * 986544659) + (i19 * 881) + (i18 * (-881)) + (i16 * (-881)) + (i11 * 986543778) + (i13 * 986545540) + 223666697, 1179713536, ((-70844416) * j10) + i20) != 1) {
            kC4266 kc4266 = (kC4266) objArr[0];
            int i21 = f28261d;
            String str = kc4266.f28262a;
            if ((i21 + 73) % 2 != 0) {
                return str;
            }
            throw null;
        }
        kC4266 kc42662 = (kC4266) objArr[0];
        int i22 = f28261d + 71;
        int i23 = i22 % 128;
        int i24 = i22 % 2;
        AbstractC1992q1.a aVar = kc42662.f28263b;
        if (i24 == 0) {
            throw null;
        }
        int i25 = (i23 & 33) + (i23 | 33);
        f28261d = i25 % 128;
        if (i25 % 2 != 0) {
            int i26 = 72 / 0;
        }
        return aVar;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.cf
    public final Map D8871() {
        if ((f28261d + 99) % 2 != 0) {
            return this.f28264c;
        }
        throw null;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.cf
    public final Map a(ca caVar) {
        if ((f28261d + 67) % 2 == 0) {
            int i10 = 39 / 0;
        }
        return kotlin.collections.t.f50853a;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.cf
    public final String component5() {
        return (String) b(new Object[]{this}, bi.a(), -858905425, bi.a(), 858905425, bi.a(), bi.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.cf
    public final /* synthetic */ AbstractC1992q1 setPivotYN16904() {
        int i10 = (f28261d + 23) % 2;
        Object[] objArr = {this};
        int a2 = bi.a();
        int a10 = bi.a();
        int a11 = bi.a();
        int a12 = bi.a();
        if (i10 != 0) {
            return (AbstractC1992q1.a) b(objArr, a2, 24265793, a12, -24265792, a10, a11);
        }
        throw null;
    }
}

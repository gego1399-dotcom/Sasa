package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.ClientTimeout;
import com.fingerprintjs.android.fpjs_pro.Error;
import com.fingerprintjs.android.fpjs_pro.FingerprintJSProResponse;
import com.fingerprintjs.android.fpjs_pro.UnknownError;
import com.fingerprintjs.android.fpjs_pro_internal.bp;
import com.fingerprintjs.android.fpjs_pro_internal.getRightG17489;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class yY18494 implements iA15411 {

    /* renamed from: c, reason: collision with root package name */
    public static int f28546c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f28547d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static int f28548e;

    /* renamed from: f, reason: collision with root package name */
    public static int f28549f;

    /* renamed from: a, reason: collision with root package name */
    public final C1960j1 f28550a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f28551b;

    public yY18494(C1960j1 c1960j1, boolean z5) {
        this.f28550a = c1960j1;
        this.f28551b = z5;
    }

    public static int component9() {
        int i10 = f28548e;
        int i11 = i10 % 8053569;
        f28548e = i10 + 1;
        if (i11 != 0) {
            return f28549f;
        }
        int a2 = Rh.C.a(69242132);
        f28549f = a2;
        return a2;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.iA15411
    public final N14263A23323 D8871(E17257D21259 e17257d21259, Integer num, Function0 function0, Function0 function02) {
        N14263A23323 settopp6481;
        bp D8871 = bp.Companion.D8871(bp.INSTANCE, num);
        I2 i22 = new I2(this.f28550a.a(e17257d21259, num, num, function0, function02).component5(), this.f28551b, null, 4, null);
        AbstractC1940f1.f28059d = (AbstractC1940f1.f28058c + 93) % 128;
        if (i22.component5() == null) {
            settopp6481 = new setTopP6481(new com.fingerprintjs.android.fpjs_pro.r("Network error. Check your connection or the endpoint URL"));
            int i10 = AbstractC1940f1.f28059d + 103;
            AbstractC1940f1.f28058c = i10 % 128;
            if (i10 % 2 != 0) {
                throw null;
            }
        } else {
            Error c2 = i22.c();
            int component9 = getRightG17489.e.component9();
            FingerprintJSProResponse fingerprintJSProResponse = (FingerprintJSProResponse) I2.b(new Object[]{i22}, getRightG17489.e.component9(), getRightG17489.e.component9(), -932556039, 932556040, getRightG17489.e.component9(), component9);
            if (c2 == null) {
                AbstractC1940f1.f28059d = (AbstractC1940f1.f28058c + 107) % 128;
                if (fingerprintJSProResponse != null) {
                    N14263A23323 component8Var = new component8(fingerprintJSProResponse);
                    rV4669$8.D8871();
                    rV4669$8.D8871();
                    settopp6481 = component8Var;
                }
            }
            Error c4 = i22.c();
            if (c4 == null) {
                c4 = new UnknownError(null, null, 3, null);
            }
            settopp6481 = new setTopP6481(c4);
            AbstractC1940f1.f28059d = (AbstractC1940f1.f28058c + 75) % 128;
        }
        if (settopp6481 instanceof component8) {
            int i11 = f28546c;
            f28547d = ((i11 & 121) + (i11 | 121)) % 128;
            return settopp6481;
        }
        if (!(settopp6481 instanceof setTopP6481)) {
            throw new NoWhenBranchMatchedException();
        }
        int i12 = f28546c;
        int i13 = ((i12 ^ 53) + ((i12 & 53) << 1)) % 128;
        f28547d = i13;
        Object obj = (Error) ((setTopP6481) settopp6481).vD14832N6715;
        if (obj instanceof com.fingerprintjs.android.fpjs_pro.r) {
            int i14 = ((i13 | 17) << 1) - (i13 ^ 17);
            f28546c = i14 % 128;
            if (i14 % 2 != 0) {
                D8871.setPivotYN16904();
                throw null;
            }
            Long pivotYN16904 = D8871.setPivotYN16904();
            if (pivotYN16904 == null) {
                int i15 = f28546c;
                f28547d = (((i15 | 25) << 1) - (i15 ^ 25)) % 128;
            } else if (pivotYN16904.longValue() < 0) {
                int i16 = f28546c + 67;
                f28547d = i16 % 128;
                if (i16 % 2 != 0) {
                    obj = new ClientTimeout();
                    return new setTopP6481(obj);
                }
            }
        }
        int i17 = f28547d;
        f28546c = ((i17 ^ 57) + ((i17 & 57) << 1)) % 128;
        return new setTopP6481(obj);
    }
}

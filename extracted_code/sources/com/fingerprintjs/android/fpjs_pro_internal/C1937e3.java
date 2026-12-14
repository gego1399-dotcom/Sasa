package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.E0;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.fingerprintjs.android.fpjs_pro_internal.component2;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001J+\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/DataStateSignal;", "", "Lcom/cloned/github/michaelbull/result/Result;", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/telephony/DataState;", "", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/telephony/DataStateResult;", "result", "Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", "", RemoteMessageConst.FROM, "(Lcom/cloned/github/michaelbull/result/Result;)Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", "", "name", "Ljava/lang/String;", "fpjs-pro_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.e3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1937e3 {

    /* renamed from: a, reason: collision with root package name */
    public static final C1937e3 f28048a = new C1937e3();

    /* renamed from: b, reason: collision with root package name */
    public static final String f28049b = P28427.C1850r6.f27683e.vD14832N6715();

    /* JADX WARN: Multi-variable type inference failed */
    public static gF31878 a(N14263A23323 n14263a23323) {
        int i10;
        boolean z5 = n14263a23323 instanceof component8;
        String str = f28049b;
        if (!z5) {
            if (!(n14263a23323 instanceof setTopP6481)) {
                throw new NoWhenBranchMatchedException();
            }
            return new U1(str, null, component2.b.a.f27999f);
        }
        E0 e02 = (E0) ((component8) n14263a23323).component9;
        int i11 = G3.f27163a;
        int i12 = ((i11 | 79) << 1) - (i11 ^ 79);
        G3.f27164b = i12 % 128;
        if (i12 % 2 == 0) {
            Intrinsics.areEqual(e02, E0.c.f27085a);
            throw null;
        }
        if (Intrinsics.areEqual(e02, E0.c.f27085a)) {
            int i13 = G3.f27163a + 31;
            G3.f27164b = i13 % 128;
            if (i13 % 2 == 0) {
                int i14 = 57 / 0;
            }
            i10 = 0;
        } else if (Intrinsics.areEqual(e02, E0.f.f27088a)) {
            int i15 = G3.f27163a;
            G3.f27164b = ((i15 & 43) + (i15 | 43)) % 128;
            i10 = 1;
        } else {
            if (Intrinsics.areEqual(e02, E0.a.f27083a)) {
                int i16 = G3.f27163a;
                int i17 = ((i16 | 117) << 1) - (i16 ^ 117);
                G3.f27164b = i17 % 128;
                i10 = i17 % 2 != 0 ? 2 : 3;
                int i18 = i16 + 69;
                G3.f27164b = i18 % 128;
                if (i18 % 2 == 0) {
                    throw null;
                }
            } else if (Intrinsics.areEqual(e02, E0.b.f27084a)) {
                int i19 = G3.f27164b;
                int i20 = ((i19 | 7) << 1) - (i19 ^ 7);
                G3.f27163a = i20 % 128;
                if (i20 % 2 != 0) {
                    int i21 = 2 / 0;
                }
            } else if (Intrinsics.areEqual(e02, E0.e.f27087a)) {
                int i22 = (G3.f27163a + 25) % 128;
                G3.f27164b = i22;
                G3.f27163a = (((i22 | 11) << 1) - (i22 ^ 11)) % 128;
                i10 = 4;
            } else if (Intrinsics.areEqual(e02, E0.d.f27086a)) {
                int i23 = G3.f27164b;
                int i24 = ((i23 | 125) << 1) - (i23 ^ 125);
                G3.f27163a = i24 % 128;
                i10 = i24 % 2 != 0 ? 2 : 5;
            } else {
                if (!Intrinsics.areEqual(e02, E0.g.f27089a)) {
                    throw new NoWhenBranchMatchedException();
                }
                G3.f27163a = (G3.f27164b + 69) % 128;
                i10 = 6;
            }
        }
        int i25 = G3.f27164b;
        int i26 = (i25 ^ 91) + ((i25 & 91) << 1);
        G3.f27163a = i26 % 128;
        if (i26 % 2 != 0) {
            int i27 = 75 / 0;
        }
        return new V1(Integer.valueOf(i10), str);
    }
}

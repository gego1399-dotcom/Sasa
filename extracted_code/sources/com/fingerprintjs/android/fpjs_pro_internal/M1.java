package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.fingerprintjs.android.fpjs_pro_internal.component2;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001J+\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/PhoneTypeSignal;", "", "Lcom/cloned/github/michaelbull/result/Result;", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/telephony/PhoneType;", "", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/telephony/PhoneTypeResult;", "result", "Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", "", RemoteMessageConst.FROM, "(Lcom/cloned/github/michaelbull/result/Result;)Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", "", "name", "Ljava/lang/String;", "fpjs-pro_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class M1 {

    /* renamed from: a, reason: collision with root package name */
    public static final M1 f27257a = new M1();

    /* renamed from: b, reason: collision with root package name */
    public static final String f27258b = P28427.C1789k1.f27622e.vD14832N6715();

    /* renamed from: c, reason: collision with root package name */
    public static int f27259c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27260d = 1;

    static {
        if (AbstractC1704b.d(1, -92, 1, 2) != 0) {
            int i10 = 72 / 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static gF31878 a(N14263A23323 n14263a23323) {
        int i10 = f27259c;
        int i11 = (i10 ^ 13) + ((i10 & 13) << 1);
        f27260d = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        boolean z5 = n14263a23323 instanceof component8;
        String str = f27258b;
        if (!z5) {
            if (!(n14263a23323 instanceof setTopP6481)) {
                throw new NoWhenBranchMatchedException();
            }
            U1 u12 = new U1(str, null, component2.b.a.f27999f);
            int i12 = f27260d;
            f27259c = ((i12 ^ 15) + ((i12 & 15) << 1)) % 128;
            return u12;
        }
        C0 c0 = (C0) ((component8) n14263a23323).component9;
        int i13 = AbstractC1977m3.f28291b;
        int i14 = ((i13 | 27) << 1) - (i13 ^ 27);
        AbstractC1977m3.f28290a = i14 % 128;
        if (i14 % 2 != 0) {
            AbstractC1977m3.a(c0);
            throw null;
        }
        V1 v12 = new V1(Integer.valueOf(AbstractC1977m3.a(c0)), str);
        int i15 = f27260d;
        int i16 = (i15 ^ 27) + ((i15 & 27) << 1);
        f27259c = i16 % 128;
        if (i16 % 2 != 0) {
            int i17 = 73 / 0;
        }
        return v12;
    }
}

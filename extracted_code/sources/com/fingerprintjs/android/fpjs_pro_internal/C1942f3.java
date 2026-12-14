package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.fingerprintjs.android.fpjs_pro_internal.S0;
import com.fingerprintjs.android.fpjs_pro_internal.component2;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001J+\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/IsActiveNetworkVpnSignal;", "", "Lcom/cloned/github/michaelbull/result/Result;", "", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/vpn/VpnInfoProvider$IsActiveNetworkVpnError;", "Lcom/fingerprintjs/android/fpjs_pro/raw_signal_providers/vpn/IsActiveNetworkVpn;", "isActiveNetworkVpn", "Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", RemoteMessageConst.FROM, "(Lcom/cloned/github/michaelbull/result/Result;)Lcom/fingerprintjs/android/fpjs_pro/api/fetch_visitor_id_request/signals/ProSignal;", "", "name", "Ljava/lang/String;", "fpjs-pro_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.f3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1942f3 {

    /* renamed from: a, reason: collision with root package name */
    public static final C1942f3 f28066a = new C1942f3();

    /* renamed from: b, reason: collision with root package name */
    public static final String f28067b = P28427.C1720b4.f27553e.vD14832N6715();

    static {
        if (AbstractC1704b.d(1, -32, 1, 2) != 0) {
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static gF31878 a(N14263A23323 n14263a23323) {
        component2.b bVar;
        boolean z5 = n14263a23323 instanceof component8;
        String str = f28067b;
        if (z5) {
            Boolean bool = (Boolean) ((component8) n14263a23323).component9;
            bool.getClass();
            return new V1(bool, str);
        }
        if (!(n14263a23323 instanceof setTopP6481)) {
            throw new NoWhenBranchMatchedException();
        }
        S0 s02 = (S0) ((setTopP6481) n14263a23323).vD14832N6715;
        if (Intrinsics.areEqual(s02, S0.a.f27779a)) {
            bVar = component2.b.C0001b.f28002f;
        } else {
            if (!Intrinsics.areEqual(s02, S0.b.f27780a)) {
                throw new NoWhenBranchMatchedException();
            }
            bVar = component2.b.a.f27999f;
        }
        return new U1(str, null, bVar);
    }
}

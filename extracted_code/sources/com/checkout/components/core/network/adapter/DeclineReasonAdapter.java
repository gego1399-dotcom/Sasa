package com.checkout.components.core.network.adapter;

import Dj.b;
import Ig.InterfaceC0528n;
import Ig.T;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.Metadata;
import kotlin.collections.C4073c;
import kotlin.jvm.internal.Intrinsics;
import l8.EnumC4145a;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/checkout/components/core/network/adapter/DeclineReasonAdapter;", "", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Ll8/a;", "fromJson", "(Ljava/lang/String;)Ll8/a;", Param.REASON, "toJson", "(Ll8/a;)Ljava/lang/String;", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DeclineReasonAdapter {
    @InterfaceC0528n
    public final EnumC4145a fromJson(String value) {
        Object obj;
        Intrinsics.d(value, "value");
        b bVar = EnumC4145a.f51343d;
        bVar.getClass();
        C4073c c4073c = new C4073c(bVar);
        while (true) {
            if (!c4073c.hasNext()) {
                obj = null;
                break;
            }
            obj = c4073c.next();
            if (Intrinsics.areEqual(((EnumC4145a) obj).f51344a, value)) {
                break;
            }
        }
        EnumC4145a enumC4145a = (EnumC4145a) obj;
        return enumC4145a == null ? EnumC4145a.f51341b : enumC4145a;
    }

    @T
    public final String toJson(EnumC4145a reason) {
        Intrinsics.d(reason, "reason");
        return reason.f51344a;
    }
}

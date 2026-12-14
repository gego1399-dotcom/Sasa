package com.checkout.components.core.network.adapter;

import Dj.b;
import Ig.InterfaceC0528n;
import Ig.T;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.C4073c;
import kotlin.jvm.internal.Intrinsics;
import l8.e;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/checkout/components/core/network/adapter/PaymentStatusAdapter;", "", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Ll8/e;", "fromJson", "(Ljava/lang/String;)Ll8/e;", Param.REASON, "toJson", "(Ll8/e;)Ljava/lang/String;", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentStatusAdapter {
    @InterfaceC0528n
    public final e fromJson(String value) {
        Intrinsics.d(value, "value");
        b bVar = e.f51347c;
        bVar.getClass();
        C4073c c4073c = new C4073c(bVar);
        while (c4073c.hasNext()) {
            e eVar = (e) c4073c.next();
            if (Intrinsics.areEqual(eVar.f51348a, value)) {
                return eVar;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @T
    public final String toJson(e reason) {
        Intrinsics.d(reason, "reason");
        return reason.f51348a;
    }
}

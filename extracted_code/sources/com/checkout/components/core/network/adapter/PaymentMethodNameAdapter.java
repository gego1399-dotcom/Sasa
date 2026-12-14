package com.checkout.components.core.network.adapter;

import Ig.InterfaceC0528n;
import Ig.T;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/checkout/components/core/network/adapter/PaymentMethodNameAdapter;", "", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "Lcom/checkout/components/interfaces/model/PaymentMethodName;", "fromJson", "(Ljava/lang/String;)Lcom/checkout/components/interfaces/model/PaymentMethodName;", "name", "toJson", "(Lcom/checkout/components/interfaces/model/PaymentMethodName;)Ljava/lang/String;", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PaymentMethodNameAdapter {
    @InterfaceC0528n
    public final PaymentMethodName fromJson(String value) {
        Object obj;
        Intrinsics.d(value, "value");
        Iterator<T> it = PaymentMethodName.INSTANCE.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (Intrinsics.areEqual(((PaymentMethodName) obj).getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String(), value)) {
                break;
            }
        }
        PaymentMethodName paymentMethodName = (PaymentMethodName) obj;
        return paymentMethodName == null ? new PaymentMethodName(value) : paymentMethodName;
    }

    @T
    public final String toJson(PaymentMethodName name) {
        Intrinsics.d(name, "name");
        return name.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String();
    }
}

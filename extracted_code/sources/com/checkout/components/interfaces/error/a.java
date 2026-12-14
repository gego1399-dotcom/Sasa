package com.checkout.components.interfaces.error;

import A.B;
import K8.b;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorDetails;
import com.checkout.components.interfaces.model.ComponentName;
import j0.f;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class a {
    public static final CheckoutError.Integration a(b bVar) {
        CheckoutErrorCode checkoutErrorCode = CheckoutErrorCode.COMPONENT_NOT_SUPPORTED;
        ComponentName componentName = bVar.f9098c;
        return new CheckoutError.Integration(B.m("Component ", componentName.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String(), " is not supported"), checkoutErrorCode, new CheckoutErrorDetails.Integration(bVar.f9096a, bVar.f9097b, componentName));
    }

    public static final CheckoutErrorDetails.Internal b(K8.a aVar) {
        Intrinsics.d(aVar, "<this>");
        b bVar = (b) aVar;
        return new CheckoutErrorDetails.Internal(bVar.f9096a, bVar.f9097b, bVar.f9098c);
    }

    public static final String c(CheckoutError checkoutError) {
        Intrinsics.d(checkoutError, "<this>");
        if (checkoutError instanceof CheckoutError.Integration) {
            return "integration_error";
        }
        if (checkoutError instanceof CheckoutError.Internal) {
            return "internal_error";
        }
        if (checkoutError instanceof CheckoutError.PaymentMethod) {
            return "payment_method_error";
        }
        if (checkoutError instanceof CheckoutError.Request) {
            return "request_error";
        }
        if (checkoutError instanceof CheckoutError.Submit) {
            return "submit_error";
        }
        if (checkoutError instanceof CheckoutError.Validation) {
            return "validation_error";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final CheckoutError.Integration d(K8.a aVar) {
        Intrinsics.d(aVar, "<this>");
        CheckoutErrorCode checkoutErrorCode = CheckoutErrorCode.METHOD_NOT_SUPPORTED;
        b bVar = (b) aVar;
        ComponentName componentName = bVar.f9098c;
        return new CheckoutError.Integration(f.h(componentName.getCom.google.android.gms.measurement.api.AppMeasurementSdk.ConditionalUserProperty.VALUE java.lang.String(), " does not support this method"), checkoutErrorCode, new CheckoutErrorDetails.Integration(bVar.f9096a, bVar.f9097b, componentName));
    }

    public static final CheckoutErrorDetails.PaymentMethod e(K8.a aVar, String str) {
        Intrinsics.d(aVar, "<this>");
        b bVar = (b) aVar;
        return new CheckoutErrorDetails.PaymentMethod(bVar.f9096a, bVar.f9097b, bVar.f9098c, str);
    }

    public static CheckoutErrorDetails.Request f(K8.a aVar, List list, String str, Integer num, int i10) {
        List list2 = (i10 & 2) != 0 ? null : list;
        String str2 = (i10 & 4) != 0 ? null : str;
        Integer num2 = (i10 & 8) != 0 ? null : num;
        Intrinsics.d(aVar, "<this>");
        b bVar = (b) aVar;
        return new CheckoutErrorDetails.Request(bVar.f9096a, bVar.f9097b, bVar.f9098c, null, list2, str2, num2);
    }
}

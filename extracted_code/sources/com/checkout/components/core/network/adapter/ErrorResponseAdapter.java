package com.checkout.components.core.network.adapter;

import Ig.InterfaceC0528n;
import Ig.T;
import com.checkout.components.core.network.model.response.ErrorResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\u00020\u00052\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\u0006\u0010\b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/checkout/components/core/network/adapter/ErrorResponseAdapter;", "", "", "", "json", "Lcom/checkout/components/core/network/model/response/ErrorResponse;", "fromJson", "(Ljava/util/Map;)Lcom/checkout/components/core/network/model/response/ErrorResponse;", "errorResponse", "toJson", "(Lcom/checkout/components/core/network/model/response/ErrorResponse;)Ljava/util/Map;", "core_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ErrorResponseAdapter {
    @InterfaceC0528n
    public final ErrorResponse fromJson(Map<String, ? extends Object> json) {
        Intrinsics.d(json, "json");
        Object obj = json.get("request_id");
        ArrayList arrayList = null;
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = json.get("error_type");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = json.get("error_codes");
        List list = obj3 instanceof List ? (List) obj3 : null;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj4 : list) {
                if (obj4 instanceof String) {
                    arrayList.add(obj4);
                }
            }
        }
        return new ErrorResponse(str, str2, arrayList);
    }

    @T
    public final Map<String, Object> toJson(ErrorResponse errorResponse) {
        Intrinsics.d(errorResponse, "errorResponse");
        return y.q(new Pair("request_id", errorResponse.requestId), new Pair("error_type", errorResponse.errorType), new Pair("error_codes", errorResponse.errorCodes));
    }
}

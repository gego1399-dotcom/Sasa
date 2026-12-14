package com.deliveryhero.perseus.hits;

import com.deliveryhero.perseus.PerseusEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003*\u00020\u0004H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"MISSING_VALUE", "", RRWebOptionsEvent.JsonKeys.PAYLOAD, "", "Lcom/deliveryhero/perseus/PerseusEvent;", "perseus_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class EventPayloadKt {
    private static final String MISSING_VALUE = "null";

    public static final Map<String, String> payload(PerseusEvent perseusEvent) {
        Intrinsics.d(perseusEvent, "<this>");
        Map<String, String> params = perseusEvent.getParams();
        LinkedHashMap linkedHashMap = new LinkedHashMap(z.l(params.size()));
        Iterator<T> it = params.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            String str = (String) entry.getValue();
            if (str == null) {
                str = MISSING_VALUE;
            }
            linkedHashMap.put(key, str);
        }
        return linkedHashMap;
    }
}

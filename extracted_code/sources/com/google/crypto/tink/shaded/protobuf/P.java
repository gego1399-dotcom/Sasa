package com.google.crypto.tink.shaded.protobuf;

import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class P {
    public static void a(Object obj, Object obj2) {
        O o3 = (O) obj;
        A.B.u(obj2);
        if (o3.isEmpty()) {
            return;
        }
        Iterator it = o3.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getKey();
            entry.getValue();
            throw null;
        }
    }

    public static O b(Object obj, Object obj2) {
        O o3 = (O) obj;
        O o10 = (O) obj2;
        if (!o10.isEmpty()) {
            if (!o3.d()) {
                o3 = o3.g();
            }
            o3.f(o10);
        }
        return o3;
    }
}

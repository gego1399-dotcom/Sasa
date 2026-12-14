package com.incognia.internal;

import java.util.UUID;

/* loaded from: classes.dex */
public abstract class cxz {

    /* renamed from: b, reason: collision with root package name */
    public static final String f37060b = (String) wGk.f38472U.getValue();

    public static String b() {
        Nk6 nk6 = QHn.sVU;
        String str = f37060b;
        String W5 = nk6.W(str);
        if (W5 != null) {
            return W5;
        }
        String uuid = UUID.randomUUID().toString();
        nk6.b(str, uuid);
        return uuid;
    }
}

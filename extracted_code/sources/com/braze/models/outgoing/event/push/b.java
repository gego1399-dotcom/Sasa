package com.braze.models.outgoing.event.push;

import com.braze.models.k;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class b {
    public static String a(k event) {
        Intrinsics.d(event, "event");
        String string = ((com.braze.models.outgoing.event.b) event).f24852b.getString("cid");
        Intrinsics.c(string, "getString(...)");
        return string;
    }
}

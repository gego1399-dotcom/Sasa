package com.braze.storage;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class c1 {
    public static String a(com.braze.models.k event) {
        Intrinsics.d(event, "event");
        int i10 = com.braze.models.outgoing.event.push.c.f24859j;
        String a2 = com.braze.models.outgoing.event.push.b.a(event);
        return ((com.braze.models.outgoing.event.b) event).d() + a2;
    }
}

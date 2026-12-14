package com.braze.events.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.models.response.m f24540a;

    public w(com.braze.models.response.m serverConfig) {
        Intrinsics.d(serverConfig, "serverConfig");
        this.f24540a = serverConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && Intrinsics.areEqual(this.f24540a, ((w) obj).f24540a);
    }

    public final int hashCode() {
        return this.f24540a.hashCode();
    }

    public final String toString() {
        return "ServerConfigReceivedEvent(serverConfig=" + this.f24540a + ")";
    }
}

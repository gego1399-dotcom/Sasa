package com.braze.events.internal;

import com.braze.managers.d1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final d1 f24538a;

    public t(d1 debugConfig) {
        Intrinsics.d(debugConfig, "debugConfig");
        this.f24538a = debugConfig;
    }

    public final d1 a() {
        return this.f24538a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Intrinsics.areEqual(this.f24538a, ((t) obj).f24538a);
    }

    public final int hashCode() {
        return this.f24538a.hashCode();
    }

    public final String toString() {
        return "SdkDebuggerConfigUpdateEvent(debugConfig=" + this.f24538a + ")";
    }
}

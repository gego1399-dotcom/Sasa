package com.braze.events.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f24539a;

    public v(ArrayList logs) {
        Intrinsics.d(logs, "logs");
        this.f24539a = logs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && Intrinsics.areEqual(this.f24539a, ((v) obj).f24539a);
    }

    public final int hashCode() {
        return this.f24539a.hashCode();
    }

    public final String toString() {
        return "SdkDebuggerSendLogEvent(logs=" + this.f24539a + ")";
    }
}

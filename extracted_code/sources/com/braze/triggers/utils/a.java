package com.braze.triggers.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final com.braze.triggers.enums.b f25455a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25456b;

    public a(com.braze.triggers.enums.b pathType, String remoteUrl) {
        Intrinsics.d(pathType, "pathType");
        Intrinsics.d(remoteUrl, "remoteUrl");
        this.f25455a = pathType;
        this.f25456b = remoteUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f25455a == aVar.f25455a && Intrinsics.areEqual(this.f25456b, aVar.f25456b);
    }

    public final int hashCode() {
        return this.f25456b.hashCode() + (this.f25455a.hashCode() * 31);
    }

    public final String toString() {
        return "RemotePath(pathType=" + this.f25455a + ", remoteUrl=" + this.f25456b + ")";
    }
}

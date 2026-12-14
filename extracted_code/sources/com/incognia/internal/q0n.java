package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class q0n {

    /* renamed from: W, reason: collision with root package name */
    public final Boolean f37909W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37910b;

    public q0n(String str, Boolean bool) {
        this.f37910b = str;
        this.f37909W = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q0n)) {
            return false;
        }
        q0n q0nVar = (q0n) obj;
        return Intrinsics.areEqual(this.f37910b, q0nVar.f37910b) && Intrinsics.areEqual(this.f37909W, q0nVar.f37909W);
    }

    public final int hashCode() {
        String str = this.f37910b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.f37909W;
        return hashCode + (bool != null ? bool.hashCode() : 0);
    }
}

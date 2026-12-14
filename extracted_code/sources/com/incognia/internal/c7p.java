package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c7p {

    /* renamed from: W, reason: collision with root package name */
    public final long f37017W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37018b;

    public c7p(String str, long j10) {
        this.f37018b = str;
        this.f37017W = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c7p)) {
            return false;
        }
        c7p c7pVar = (c7p) obj;
        return Intrinsics.areEqual(this.f37018b, c7pVar.f37018b) && this.f37017W == c7pVar.f37017W;
    }

    public final int hashCode() {
        return Long.hashCode(this.f37017W) + (this.f37018b.hashCode() * 31);
    }
}

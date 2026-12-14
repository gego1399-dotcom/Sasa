package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class gW3 {

    /* renamed from: W, reason: collision with root package name */
    public final Long f37275W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37276b;

    public gW3(String str, Long l10) {
        this.f37276b = str;
        this.f37275W = l10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gW3)) {
            return false;
        }
        gW3 gw3 = (gW3) obj;
        return Intrinsics.areEqual(this.f37276b, gw3.f37276b) && Intrinsics.areEqual(this.f37275W, gw3.f37275W);
    }

    public final int hashCode() {
        String str = this.f37276b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.f37275W;
        return hashCode + (l10 != null ? l10.hashCode() : 0);
    }
}

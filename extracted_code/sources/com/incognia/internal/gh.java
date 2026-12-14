package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class gh {

    /* renamed from: W, reason: collision with root package name */
    public final String f37279W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37280b;

    public gh(String str, String str2) {
        this.f37280b = str;
        this.f37279W = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gh)) {
            return false;
        }
        gh ghVar = (gh) obj;
        return Intrinsics.areEqual(this.f37280b, ghVar.f37280b) && Intrinsics.areEqual(this.f37279W, ghVar.f37279W);
    }

    public final int hashCode() {
        String str = this.f37280b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f37279W;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }
}

package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class fKN {

    /* renamed from: W, reason: collision with root package name */
    public final String f37198W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37199b;

    public fKN(String str, String str2) {
        this.f37199b = str;
        this.f37198W = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fKN)) {
            return false;
        }
        fKN fkn = (fKN) obj;
        return Intrinsics.areEqual(this.f37199b, fkn.f37199b) && Intrinsics.areEqual(this.f37198W, fkn.f37198W);
    }

    public final int hashCode() {
        String str = this.f37199b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f37198W;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }
}

package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class jo {

    /* renamed from: W, reason: collision with root package name */
    public final uR2 f37502W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37503b;

    public jo(String str, uR2 ur2) {
        this.f37503b = str;
        this.f37502W = ur2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jo)) {
            return false;
        }
        jo joVar = (jo) obj;
        return Intrinsics.areEqual(this.f37503b, joVar.f37503b) && Intrinsics.areEqual(this.f37502W, joVar.f37502W);
    }

    public final int hashCode() {
        String str = this.f37503b;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        uR2 ur2 = this.f37502W;
        return hashCode + (ur2 != null ? ur2.hashCode() : 0);
    }
}

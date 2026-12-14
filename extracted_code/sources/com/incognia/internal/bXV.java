package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class bXV {

    /* renamed from: W, reason: collision with root package name */
    public final String f36980W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36981b;

    public bXV(String str, String str2) {
        this.f36981b = str;
        this.f36980W = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bXV)) {
            return false;
        }
        bXV bxv = (bXV) obj;
        return Intrinsics.areEqual(this.f36981b, bxv.f36981b) && Intrinsics.areEqual(this.f36980W, bxv.f36980W);
    }

    public final int hashCode() {
        String str = this.f36981b;
        return Long.hashCode(1776277729192L) + ZnG.b(70901, VpS.b(this.f36980W, (str == null ? 0 : str.hashCode()) * 31, 31), 31);
    }
}

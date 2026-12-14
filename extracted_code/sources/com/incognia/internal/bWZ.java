package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class bWZ extends cQM {

    /* renamed from: f9, reason: collision with root package name */
    public final int f36977f9;
    public final String sVU;

    public bWZ(int i10, String str) {
        super("Network Exception: URL: " + str + " Status: " + i10, null, 8);
        this.f36977f9 = i10;
        this.sVU = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bWZ)) {
            return false;
        }
        bWZ bwz = (bWZ) obj;
        return this.f36977f9 == bwz.f36977f9 && Intrinsics.areEqual(this.sVU, bwz.sVU);
    }

    public final int hashCode() {
        return this.sVU.hashCode() + (Integer.hashCode(this.f36977f9) * 31);
    }
}

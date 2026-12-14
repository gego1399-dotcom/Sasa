package com.shakebugs.shake.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class p9 {

    /* renamed from: a, reason: collision with root package name */
    private final int f40985a;

    /* renamed from: b, reason: collision with root package name */
    private final String f40986b;

    public p9(int i10, String timeFrame) {
        Intrinsics.d(timeFrame, "timeFrame");
        this.f40985a = i10;
        this.f40986b = timeFrame;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p9)) {
            return false;
        }
        p9 p9Var = (p9) obj;
        return this.f40985a == p9Var.f40985a && Intrinsics.areEqual(this.f40986b, p9Var.f40986b);
    }

    public int hashCode() {
        return this.f40986b.hashCode() + (Integer.hashCode(this.f40985a) * 31);
    }

    public String toString() {
        if (this.f40985a <= 0) {
            return this.f40986b;
        }
        return this.f40985a + this.f40986b;
    }

    public /* synthetic */ p9(int i10, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? "" : str);
    }
}

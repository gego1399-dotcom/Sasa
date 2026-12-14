package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class xf7 {

    /* renamed from: W, reason: collision with root package name */
    public final Boolean f38636W;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f38637b;

    public xf7(ArrayList arrayList, Boolean bool) {
        this.f38637b = arrayList;
        this.f38636W = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xf7)) {
            return false;
        }
        xf7 xf7Var = (xf7) obj;
        return Intrinsics.areEqual(this.f38637b, xf7Var.f38637b) && Intrinsics.areEqual(this.f38636W, xf7Var.f38636W);
    }

    public final int hashCode() {
        return this.f38636W.hashCode() + (this.f38637b.hashCode() * 31);
    }
}

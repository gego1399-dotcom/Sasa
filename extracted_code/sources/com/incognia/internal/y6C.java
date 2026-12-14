package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class y6C {

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f38658W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38659b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lambda f38660f9;

    /* JADX WARN: Multi-variable type inference failed */
    public y6C(String str, pl2 pl2Var, Function1 function1) {
        this.f38659b = str;
        this.f38658W = pl2Var;
        this.f38660f9 = (Lambda) function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y6C)) {
            return false;
        }
        y6C y6c = (y6C) obj;
        return Intrinsics.areEqual(this.f38659b, y6c.f38659b) && Intrinsics.areEqual(this.f38658W, y6c.f38658W) && Intrinsics.areEqual(this.f38660f9, y6c.f38660f9);
    }

    public final int hashCode() {
        return this.f38660f9.hashCode() + ((this.f38658W.hashCode() + (this.f38659b.hashCode() * 31)) * 31);
    }
}

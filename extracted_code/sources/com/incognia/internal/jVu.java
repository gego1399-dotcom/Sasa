package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class jVu {

    /* renamed from: W, reason: collision with root package name */
    public final pXB f37481W;

    /* renamed from: b, reason: collision with root package name */
    public final n2I f37482b;

    /* renamed from: f9, reason: collision with root package name */
    public final Function1 f37483f9;

    public jVu(n2I n2i, pXB pxb, u0w u0wVar) {
        this.f37482b = n2i;
        this.f37481W = pxb;
        this.f37483f9 = u0wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jVu)) {
            return false;
        }
        jVu jvu = (jVu) obj;
        return Intrinsics.areEqual(this.f37482b, jvu.f37482b) && Intrinsics.areEqual(this.f37481W, jvu.f37481W) && Intrinsics.areEqual(this.f37483f9, jvu.f37483f9);
    }

    public final int hashCode() {
        return this.f37483f9.hashCode() + ((this.f37481W.hashCode() + (this.f37482b.hashCode() * 31)) * 31);
    }

    public jVu(n2I n2i, pXB pxb) {
        HB6 hb6 = HB6.f35615b;
        this.f37482b = n2i;
        this.f37481W = pxb;
        this.f37483f9 = hb6;
    }
}

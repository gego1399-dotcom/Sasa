package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class Xu extends cQM {

    /* renamed from: f9, reason: collision with root package name */
    public final String f36758f9;

    public Xu(String str) {
        super(Rh.C.p("Network Exception: Network unavailable URL: ", str), null, 9);
        this.f36758f9 = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Xu) && Intrinsics.areEqual(this.f36758f9, ((Xu) obj).f36758f9);
    }

    public final int hashCode() {
        return this.f36758f9.hashCode();
    }
}

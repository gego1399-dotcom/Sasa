package com.incognia.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class JBP {

    /* renamed from: W, reason: collision with root package name */
    public final Boolean f35723W;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f35724b;

    public JBP(Boolean bool, Boolean bool2) {
        this.f35724b = bool;
        this.f35723W = bool2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JBP)) {
            return false;
        }
        JBP jbp = (JBP) obj;
        return Intrinsics.areEqual(this.f35724b, jbp.f35724b) && Intrinsics.areEqual(this.f35723W, jbp.f35723W);
    }

    public final int hashCode() {
        Boolean bool = this.f35724b;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f35723W;
        return hashCode + (bool2 != null ? bool2.hashCode() : 0);
    }
}

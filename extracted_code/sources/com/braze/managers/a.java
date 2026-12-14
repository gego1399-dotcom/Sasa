package com.braze.managers;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Class f24624a;

    public a(Class javaClass) {
        Intrinsics.d(javaClass, "javaClass");
        this.f24624a = javaClass;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.areEqual(this.f24624a, ((a) obj).f24624a);
    }

    public final int hashCode() {
        return this.f24624a.hashCode();
    }

    public final String toString() {
        return "ActivitySessionWrapper(javaClass=" + this.f24624a + ")";
    }
}

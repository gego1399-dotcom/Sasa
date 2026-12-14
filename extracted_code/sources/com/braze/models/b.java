package com.braze.models;

import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b implements m {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f24812a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f24813b;

    public b(LinkedHashSet eventsList) {
        Intrinsics.d(eventsList, "eventsList");
        this.f24812a = eventsList;
        this.f24813b = eventsList.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.areEqual(this.f24812a, ((b) obj).f24812a);
    }

    public final int hashCode() {
        return this.f24812a.hashCode();
    }

    @Override // com.braze.models.m
    public final boolean isEmpty() {
        return this.f24813b;
    }

    public final String toString() {
        return "BrazeEventContainer(eventsList=" + this.f24812a + ")";
    }
}

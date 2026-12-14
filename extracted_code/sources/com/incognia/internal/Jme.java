package com.incognia.internal;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Jme {

    /* renamed from: W, reason: collision with root package name */
    public final LinkedHashMap f35753W;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f35754b;

    public Jme() {
        this.f35754b = null;
        this.f35753W = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jme)) {
            return false;
        }
        Jme jme = (Jme) obj;
        return Intrinsics.areEqual(this.f35754b, jme.f35754b) && Intrinsics.areEqual(this.f35753W, jme.f35753W);
    }

    public final int hashCode() {
        ArrayList arrayList = this.f35754b;
        int hashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        LinkedHashMap linkedHashMap = this.f35753W;
        return hashCode + (linkedHashMap != null ? linkedHashMap.hashCode() : 0);
    }

    public Jme(ArrayList arrayList, LinkedHashMap linkedHashMap) {
        this.f35754b = arrayList;
        this.f35753W = linkedHashMap;
    }
}

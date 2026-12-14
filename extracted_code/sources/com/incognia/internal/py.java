package com.incognia.internal;

import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class py {

    /* renamed from: W, reason: collision with root package name */
    public final HashMap f37902W;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f37903b;

    public py(ArrayList arrayList, HashMap hashMap) {
        this.f37903b = arrayList;
        this.f37902W = hashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof py)) {
            return false;
        }
        py pyVar = (py) obj;
        return Intrinsics.areEqual(this.f37903b, pyVar.f37903b) && Intrinsics.areEqual(this.f37902W, pyVar.f37902W);
    }

    public final int hashCode() {
        int hashCode = this.f37903b.hashCode() * 31;
        HashMap hashMap = this.f37902W;
        return hashCode + (hashMap == null ? 0 : hashMap.hashCode());
    }
}

package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class vh {
    public static final String sVU = (String) wGk.WJ.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final String f38358W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38359b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f38360f9 = LazyKt.lazy(new HZV(this));

    public vh(String str, String str2) {
        this.f38359b = str;
        this.f38358W = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vh)) {
            return false;
        }
        vh vhVar = (vh) obj;
        return Intrinsics.areEqual(this.f38359b, vhVar.f38359b) && Intrinsics.areEqual(this.f38358W, vhVar.f38358W);
    }

    public final int hashCode() {
        return this.f38358W.hashCode() + (this.f38359b.hashCode() * 31);
    }
}

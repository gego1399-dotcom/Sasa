package Yg;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f18837a;

    public a(String str) {
        this.f18837a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.areEqual(this.f18837a, ((a) obj).f18837a);
    }

    public final int hashCode() {
        return this.f18837a.hashCode();
    }

    public final String toString() {
        return B.m("IconConfig(name=", this.f18837a, ")");
    }
}

package Oa;

import A.AbstractC0032a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f11262a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f11263b;

    public a(String name, boolean z5) {
        Intrinsics.d(name, "name");
        this.f11262a = name;
        this.f11263b = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f11262a, aVar.f11262a) && this.f11263b == aVar.f11263b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode = this.f11262a.hashCode() * 31;
        boolean z5 = this.f11263b;
        int i10 = z5;
        if (z5 != 0) {
            i10 = 1;
        }
        return hashCode + i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GateKeeper(name=");
        sb2.append(this.f11262a);
        sb2.append(", value=");
        return AbstractC0032a.h(sb2, this.f11263b, ')');
    }
}

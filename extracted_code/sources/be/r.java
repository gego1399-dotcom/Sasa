package be;

import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f23043a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f23044b;

    public r(ArrayList arrayList, HashMap hashMap) {
        this.f23043a = arrayList;
        this.f23044b = hashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f23043a.equals(rVar.f23043a)) {
            return this.f23044b.equals(rVar.f23044b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f23044b.hashCode() + (this.f23043a.hashCode() * 31);
    }

    public final String toString() {
        return kotlin.jvm.internal.j.b0(this.f23043a) + " (params: " + this.f23044b + ")";
    }
}

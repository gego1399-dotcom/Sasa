package Lg;

import Ig.r;
import Rj.o;
import Rj.u;
import j0.f;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f9837a;

    /* renamed from: b, reason: collision with root package name */
    public final r f9838b;

    /* renamed from: c, reason: collision with root package name */
    public final u f9839c;

    /* renamed from: d, reason: collision with root package name */
    public final o f9840d;

    /* renamed from: e, reason: collision with root package name */
    public final int f9841e;

    public a(String jsonName, r rVar, u uVar, o oVar, int i10) {
        Intrinsics.d(jsonName, "jsonName");
        this.f9837a = jsonName;
        this.f9838b = rVar;
        this.f9839c = uVar;
        this.f9840d = oVar;
        this.f9841e = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.areEqual(this.f9837a, aVar.f9837a) && Intrinsics.areEqual(this.f9838b, aVar.f9838b) && Intrinsics.areEqual(this.f9839c, aVar.f9839c) && Intrinsics.areEqual(this.f9840d, aVar.f9840d) && this.f9841e == aVar.f9841e;
    }

    public final int hashCode() {
        int hashCode = (this.f9839c.hashCode() + ((this.f9838b.hashCode() + (this.f9837a.hashCode() * 31)) * 31)) * 31;
        o oVar = this.f9840d;
        return Integer.hashCode(this.f9841e) + ((hashCode + (oVar == null ? 0 : oVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Binding(jsonName=");
        sb2.append(this.f9837a);
        sb2.append(", adapter=");
        sb2.append(this.f9838b);
        sb2.append(", property=");
        sb2.append(this.f9839c);
        sb2.append(", parameter=");
        sb2.append(this.f9840d);
        sb2.append(", propertyIndex=");
        return f.j(sb2, this.f9841e, ')');
    }
}

package nk;

import Qk.AbstractC0744z;
import h1.AbstractC3533l;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0744z f53282a;

    /* renamed from: b, reason: collision with root package name */
    public final List f53283b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f53284c;

    /* renamed from: d, reason: collision with root package name */
    public final List f53285d;

    public w(AbstractC0744z abstractC0744z, List valueParameters, ArrayList arrayList, List errors) {
        Intrinsics.d(valueParameters, "valueParameters");
        Intrinsics.d(errors, "errors");
        this.f53282a = abstractC0744z;
        this.f53283b = valueParameters;
        this.f53284c = arrayList;
        this.f53285d = errors;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return Intrinsics.areEqual(this.f53282a, wVar.f53282a) && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f53283b, wVar.f53283b) && Intrinsics.areEqual(this.f53284c, wVar.f53284c) && Intrinsics.areEqual(this.f53285d, wVar.f53285d);
    }

    public final int hashCode() {
        return this.f53285d.hashCode() + ((this.f53284c.hashCode() + A.B.g(this.f53282a.hashCode() * 961, 31, this.f53283b)) * 961);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MethodSignatureData(returnType=");
        sb2.append(this.f53282a);
        sb2.append(", receiverType=null, valueParameters=");
        sb2.append(this.f53283b);
        sb2.append(", typeParameters=");
        sb2.append(this.f53284c);
        sb2.append(", hasStableParameterNames=false, errors=");
        return AbstractC3533l.k(sb2, this.f53285d, ')');
    }
}

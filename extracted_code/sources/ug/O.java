package ug;

import h1.AbstractC3533l;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class O {

    /* renamed from: a, reason: collision with root package name */
    public final String f55559a;

    /* renamed from: b, reason: collision with root package name */
    public final List f55560b;

    /* renamed from: c, reason: collision with root package name */
    public final List f55561c;

    public O(String str, List list, List descriptors) {
        Intrinsics.d(descriptors, "descriptors");
        this.f55559a = str;
        this.f55560b = list;
        this.f55561c = descriptors;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f55559a, this.f55560b, this.f55561c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), O.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        O o3 = (O) obj;
        return r0.r.f(this.f55559a, o3.f55559a) && r0.r.f(this.f55560b, o3.f55560b) && r0.r.f(this.f55561c, o3.f55561c);
    }

    public final int hashCode() {
        return r0.r.g(this.f55561c) + ((r0.r.g(this.f55560b) + ((r0.r.g(this.f55559a) + (O.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("UniversalBleCharacteristic(uuid=");
        sb2.append(this.f55559a);
        sb2.append(", properties=");
        sb2.append(this.f55560b);
        sb2.append(", descriptors=");
        return AbstractC3533l.k(sb2, this.f55561c, ')');
    }
}

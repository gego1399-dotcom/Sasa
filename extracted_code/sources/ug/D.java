package ug;

import h1.AbstractC3533l;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public final String f55524a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f55525b;

    /* renamed from: c, reason: collision with root package name */
    public final List f55526c;

    public D(String str, List list, boolean z5) {
        this.f55524a = str;
        this.f55525b = z5;
        this.f55526c = list;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f55524a, Boolean.valueOf(this.f55525b), this.f55526c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), D.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        D d7 = (D) obj;
        return r0.r.f(this.f55524a, d7.f55524a) && r0.r.f(Boolean.valueOf(this.f55525b), Boolean.valueOf(d7.f55525b)) && r0.r.f(this.f55526c, d7.f55526c);
    }

    public final int hashCode() {
        return r0.r.g(this.f55526c) + ((r0.r.g(Boolean.valueOf(this.f55525b)) + ((r0.r.g(this.f55524a) + (D.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PeripheralService(uuid=");
        sb2.append(this.f55524a);
        sb2.append(", primary=");
        sb2.append(this.f55525b);
        sb2.append(", characteristics=");
        return AbstractC3533l.k(sb2, this.f55526c, ')');
    }
}

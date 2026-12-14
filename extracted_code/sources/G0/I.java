package G0;

import A.AbstractC0032a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class I extends K implements Iterable, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public final String f5305a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5306b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5307c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5308d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5309e;

    /* renamed from: f, reason: collision with root package name */
    public final float f5310f;

    /* renamed from: g, reason: collision with root package name */
    public final float f5311g;

    /* renamed from: h, reason: collision with root package name */
    public final float f5312h;

    /* renamed from: i, reason: collision with root package name */
    public final List f5313i;

    /* renamed from: j, reason: collision with root package name */
    public final List f5314j;

    public I(String str, float f6, float f10, float f11, float f12, float f13, float f14, float f15, List list, ArrayList arrayList) {
        this.f5305a = str;
        this.f5306b = f6;
        this.f5307c = f10;
        this.f5308d = f11;
        this.f5309e = f12;
        this.f5310f = f13;
        this.f5311g = f14;
        this.f5312h = f15;
        this.f5313i = list;
        this.f5314j = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof I)) {
            I i10 = (I) obj;
            return Intrinsics.areEqual(this.f5305a, i10.f5305a) && this.f5306b == i10.f5306b && this.f5307c == i10.f5307c && this.f5308d == i10.f5308d && this.f5309e == i10.f5309e && this.f5310f == i10.f5310f && this.f5311g == i10.f5311g && this.f5312h == i10.f5312h && Intrinsics.areEqual(this.f5313i, i10.f5313i) && Intrinsics.areEqual(this.f5314j, i10.f5314j);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5314j.hashCode() + A.B.g(AbstractC0032a.c(this.f5312h, AbstractC0032a.c(this.f5311g, AbstractC0032a.c(this.f5310f, AbstractC0032a.c(this.f5309e, AbstractC0032a.c(this.f5308d, AbstractC0032a.c(this.f5307c, AbstractC0032a.c(this.f5306b, this.f5305a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.f5313i);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new H(this);
    }
}

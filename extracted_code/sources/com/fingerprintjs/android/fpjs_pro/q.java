package com.fingerprintjs.android.fpjs_pro;

import A.AbstractC0032a;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final int f26921a;

    /* renamed from: b, reason: collision with root package name */
    public final double f26922b;

    /* renamed from: c, reason: collision with root package name */
    public final double f26923c;

    /* renamed from: d, reason: collision with root package name */
    public final String f26924d;

    /* renamed from: e, reason: collision with root package name */
    public final String f26925e;

    /* renamed from: f, reason: collision with root package name */
    public final m f26926f;

    /* renamed from: g, reason: collision with root package name */
    public final o f26927g;

    /* renamed from: h, reason: collision with root package name */
    public final n f26928h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f26929i;

    public q(int i10, double d7, double d8, String str, String str2, m mVar, o oVar, n nVar, LinkedList linkedList) {
        this.f26921a = i10;
        this.f26922b = d7;
        this.f26923c = d8;
        this.f26924d = str;
        this.f26925e = str2;
        this.f26926f = mVar;
        this.f26927g = oVar;
        this.f26928h = nVar;
        this.f26929i = linkedList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f26921a == qVar.f26921a && Double.compare(this.f26922b, qVar.f26922b) == 0 && Double.compare(this.f26923c, qVar.f26923c) == 0 && Intrinsics.areEqual(this.f26924d, qVar.f26924d) && Intrinsics.areEqual(this.f26925e, qVar.f26925e) && Intrinsics.areEqual(this.f26926f, qVar.f26926f) && Intrinsics.areEqual(this.f26927g, qVar.f26927g) && Intrinsics.areEqual(this.f26928h, qVar.f26928h) && Intrinsics.areEqual(this.f26929i, qVar.f26929i);
    }

    public final int hashCode() {
        return this.f26929i.hashCode() + ((this.f26928h.hashCode() + ((this.f26927g.hashCode() + ((this.f26926f.f26914a.hashCode() + ((this.f26925e.hashCode() + ((this.f26924d.hashCode() + AbstractC0032a.b(this.f26923c, AbstractC0032a.b(this.f26922b, Integer.hashCode(this.f26921a) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IpLocation(accuracyRadius=");
        sb2.append(this.f26921a);
        sb2.append(", latitude=");
        sb2.append(this.f26922b);
        sb2.append(", longitude=");
        sb2.append(this.f26923c);
        sb2.append(", postalCode=");
        A.B.z(sb2, this.f26924d, ", timezone=", this.f26925e, ", city=");
        sb2.append(this.f26926f);
        sb2.append(", country=");
        sb2.append(this.f26927g);
        sb2.append(", continent=");
        sb2.append(this.f26928h);
        sb2.append(", subdivisions=");
        sb2.append(this.f26929i);
        sb2.append(")");
        return sb2.toString();
    }
}

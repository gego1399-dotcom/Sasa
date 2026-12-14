package W9;

import A.B;
import Rh.C;
import com.checkout.components.interfaces.uicustomisation.BorderRadius;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c extends l {
    public static final /* synthetic */ int u = 0;

    /* renamed from: k, reason: collision with root package name */
    public final Z9.g f17800k;

    /* renamed from: l, reason: collision with root package name */
    public final Z9.g f17801l;
    public final Z9.g m;
    public final Z9.f n;

    /* renamed from: o, reason: collision with root package name */
    public final Z9.g f17802o;

    /* renamed from: p, reason: collision with root package name */
    public final Z9.g f17803p;

    /* renamed from: q, reason: collision with root package name */
    public final q f17804q;

    /* renamed from: r, reason: collision with root package name */
    public final long f17805r;

    /* renamed from: s, reason: collision with root package name */
    public final long f17806s;

    /* renamed from: t, reason: collision with root package name */
    public final long f17807t;

    static {
        int i10 = BorderRadius.$stable;
    }

    public c(Z9.g gVar, Z9.g gVar2, Z9.g gVar3, Z9.f fVar, Z9.g gVar4, Z9.g gVar5, q qVar, long j10, long j11, long j12) {
        this.f17800k = gVar;
        this.f17801l = gVar2;
        this.m = gVar3;
        this.n = fVar;
        this.f17802o = gVar4;
        this.f17803p = gVar5;
        this.f17804q = qVar;
        this.f17805r = j10;
        this.f17806s = j11;
        this.f17807t = j12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f17800k, cVar.f17800k) && Intrinsics.areEqual(this.f17801l, cVar.f17801l) && Intrinsics.areEqual(this.m, cVar.m) && Intrinsics.areEqual(this.n, cVar.n) && Intrinsics.areEqual(this.f17802o, cVar.f17802o) && Intrinsics.areEqual(this.f17803p, cVar.f17803p) && Intrinsics.areEqual(this.f17804q, cVar.f17804q) && this.f17805r == cVar.f17805r && this.f17806s == cVar.f17806s && this.f17807t == cVar.f17807t;
    }

    public final int hashCode() {
        return Long.hashCode(this.f17807t) + B.f(B.f((this.f17804q.hashCode() + ((this.f17803p.hashCode() + ((this.f17802o.hashCode() + ((this.n.hashCode() + ((this.m.hashCode() + ((this.f17801l.hashCode() + (this.f17800k.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f17805r), 31, this.f17806s);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CountryPickerStyle(countryNameStyle=");
        sb2.append(this.f17800k);
        sb2.append(", dialingCodeStyle=");
        sb2.append(this.f17801l);
        sb2.append(", emojiStyle=");
        sb2.append(this.m);
        sb2.append(", searchFieldStyle=");
        sb2.append(this.n);
        sb2.append(", notFoundViewTitleStyle=");
        sb2.append(this.f17802o);
        sb2.append(", notFoundViewSubtitleStyle=");
        sb2.append(this.f17803p);
        sb2.append(", topAppBarViewStyle=");
        sb2.append(this.f17804q);
        sb2.append(", containerColor=");
        sb2.append(this.f17805r);
        B.y(sb2, ", selectedRadioButtonColor=", this.f17806s, ", unSelectedRadioButtonColor=");
        return C.l(this.f17807t, ")", sb2);
    }
}

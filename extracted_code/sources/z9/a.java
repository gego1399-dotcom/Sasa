package Z9;

import A.B;
import W9.n;
import com.checkout.components.interfaces.uicustomisation.BorderRadius;
import com.checkout.components.interfaces.uicustomisation.font.FontFamily;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: j, reason: collision with root package name */
    public static final int f19170j = FontFamily.$stable | BorderRadius.$stable;

    /* renamed from: a, reason: collision with root package name */
    public final long f19171a;

    /* renamed from: b, reason: collision with root package name */
    public final long f19172b;

    /* renamed from: c, reason: collision with root package name */
    public final long f19173c;

    /* renamed from: d, reason: collision with root package name */
    public final long f19174d;

    /* renamed from: e, reason: collision with root package name */
    public final long f19175e;

    /* renamed from: f, reason: collision with root package name */
    public final n f19176f;

    /* renamed from: g, reason: collision with root package name */
    public final BorderRadius f19177g;

    /* renamed from: h, reason: collision with root package name */
    public final g f19178h;

    /* renamed from: i, reason: collision with root package name */
    public final b f19179i;

    public a(long j10, long j11, long j12, long j13, long j14, n shape, BorderRadius borderRadius, g textStyle, b bVar) {
        Intrinsics.d(shape, "shape");
        Intrinsics.d(borderRadius, "borderRadius");
        Intrinsics.d(textStyle, "textStyle");
        this.f19171a = j10;
        this.f19172b = j11;
        this.f19173c = j12;
        this.f19174d = j13;
        this.f19175e = j14;
        this.f19176f = shape;
        this.f19177g = borderRadius;
        this.f19178h = textStyle;
        this.f19179i = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f19171a == aVar.f19171a && this.f19172b == aVar.f19172b && this.f19173c == aVar.f19173c && this.f19174d == aVar.f19174d && this.f19175e == aVar.f19175e && this.f19176f == aVar.f19176f && Intrinsics.areEqual(this.f19177g, aVar.f19177g) && Intrinsics.areEqual(this.f19178h, aVar.f19178h) && Intrinsics.areEqual(this.f19179i, aVar.f19179i);
    }

    public final int hashCode() {
        return this.f19179i.hashCode() + ((this.f19178h.hashCode() + ((this.f19177g.hashCode() + ((this.f19176f.hashCode() + B.f(B.f(B.f(B.f(Long.hashCode(this.f19171a) * 31, 31, this.f19172b), 31, this.f19173c), 31, this.f19174d), 31, this.f19175e)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder n = j0.f.n("ButtonStyle(containerColor=", this.f19171a, ", disabledContainerColor=");
        n.append(this.f19172b);
        B.y(n, ", successContainerColor=", this.f19173c, ", contentColor=");
        n.append(this.f19174d);
        B.y(n, ", disabledContentColor=", this.f19175e, ", shape=");
        n.append(this.f19176f);
        n.append(", borderRadius=");
        n.append(this.f19177g);
        n.append(", textStyle=");
        n.append(this.f19178h);
        n.append(", containerStyle=");
        n.append(this.f19179i);
        n.append(")");
        return n.toString();
    }

    public /* synthetic */ a(long j10, long j11, long j12, long j13, long j14, BorderRadius borderRadius, g gVar, int i10) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? 0L : j11, (i10 & 4) != 0 ? 4278190080L : j12, (i10 & 8) != 0 ? 4278190080L : j13, (i10 & 16) != 0 ? 4278190080L : j14, (i10 & 32) != 0 ? n.f17841a : n.f17842b, (i10 & 64) != 0 ? new BorderRadius(0, 0, 0, 0, 15, null) : borderRadius, (i10 & 128) != 0 ? new g((String) null, (Integer) null, (h) null, 15) : gVar, new b(null, 15));
    }
}

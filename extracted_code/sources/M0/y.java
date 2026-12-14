package M0;

import A.AbstractC0032a;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import z0.C5364b;

/* loaded from: classes3.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final long f10042a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10043b;

    /* renamed from: c, reason: collision with root package name */
    public final long f10044c;

    /* renamed from: d, reason: collision with root package name */
    public final long f10045d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f10046e;

    /* renamed from: f, reason: collision with root package name */
    public final float f10047f;

    /* renamed from: g, reason: collision with root package name */
    public final int f10048g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f10049h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f10050i;

    /* renamed from: j, reason: collision with root package name */
    public final long f10051j;

    /* renamed from: k, reason: collision with root package name */
    public final long f10052k;

    public y(long j10, long j11, long j12, long j13, boolean z5, float f6, int i10, boolean z6, ArrayList arrayList, long j14, long j15) {
        this.f10042a = j10;
        this.f10043b = j11;
        this.f10044c = j12;
        this.f10045d = j13;
        this.f10046e = z5;
        this.f10047f = f6;
        this.f10048g = i10;
        this.f10049h = z6;
        this.f10050i = arrayList;
        this.f10051j = j14;
        this.f10052k = j15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return v.d(this.f10042a, yVar.f10042a) && this.f10043b == yVar.f10043b && C5364b.b(this.f10044c, yVar.f10044c) && C5364b.b(this.f10045d, yVar.f10045d) && this.f10046e == yVar.f10046e && Float.compare(this.f10047f, yVar.f10047f) == 0 && this.f10048g == yVar.f10048g && this.f10049h == yVar.f10049h && Intrinsics.areEqual(this.f10050i, yVar.f10050i) && C5364b.b(this.f10051j, yVar.f10051j) && C5364b.b(this.f10052k, yVar.f10052k);
    }

    public final int hashCode() {
        return Long.hashCode(this.f10052k) + A.B.f((this.f10050i.hashCode() + A.B.h(A.B.e(this.f10048g, AbstractC0032a.c(this.f10047f, A.B.h(A.B.f(A.B.f(A.B.f(Long.hashCode(this.f10042a) * 31, 31, this.f10043b), 31, this.f10044c), 31, this.f10045d), 31, this.f10046e), 31), 31), 31, this.f10049h)) * 31, 31, this.f10051j);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PointerInputEventData(id=");
        sb2.append((Object) ("PointerId(value=" + this.f10042a + ')'));
        sb2.append(", uptime=");
        sb2.append(this.f10043b);
        sb2.append(", positionOnScreen=");
        sb2.append((Object) C5364b.h(this.f10044c));
        sb2.append(", position=");
        sb2.append((Object) C5364b.h(this.f10045d));
        sb2.append(", down=");
        sb2.append(this.f10046e);
        sb2.append(", pressure=");
        sb2.append(this.f10047f);
        sb2.append(", type=");
        int i10 = this.f10048g;
        sb2.append((Object) (i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "Unknown" : "Eraser" : "Stylus" : "Mouse" : "Touch"));
        sb2.append(", activeHover=");
        sb2.append(this.f10049h);
        sb2.append(", historical=");
        sb2.append(this.f10050i);
        sb2.append(", scrollDelta=");
        sb2.append((Object) C5364b.h(this.f10051j));
        sb2.append(", originalEventPosition=");
        sb2.append((Object) C5364b.h(this.f10052k));
        sb2.append(')');
        return sb2.toString();
    }
}

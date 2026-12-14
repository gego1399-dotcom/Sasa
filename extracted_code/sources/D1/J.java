package d1;

import A.AbstractC0032a;
import A0.AbstractC0069m;
import A0.C0067k;
import Ak.C0111h;
import I.Q;
import android.graphics.RectF;
import android.text.Layout;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import e1.C3168q;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import o1.EnumC4473j;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public final I f41635a;

    /* renamed from: b, reason: collision with root package name */
    public final C2843n f41636b;

    /* renamed from: c, reason: collision with root package name */
    public final long f41637c;

    /* renamed from: d, reason: collision with root package name */
    public final float f41638d;

    /* renamed from: e, reason: collision with root package name */
    public final float f41639e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f41640f;

    public J(I i10, C2843n c2843n, long j10) {
        this.f41635a = i10;
        this.f41636b = c2843n;
        this.f41637c = j10;
        ArrayList arrayList = c2843n.f41696h;
        boolean isEmpty = arrayList.isEmpty();
        float f6 = BitmapDescriptorFactory.HUE_RED;
        this.f41638d = isEmpty ? 0.0f : ((p) arrayList.get(0)).f41699a.f41657d.d(0);
        if (!arrayList.isEmpty()) {
            p pVar = (p) CollectionsKt.V(arrayList);
            f6 = pVar.f41699a.f41657d.d(r4.f43893g - 1) + pVar.f41704f;
        }
        this.f41639e = f6;
        this.f41640f = c2843n.f41695g;
    }

    public final EnumC4473j a(int i10) {
        C2843n c2843n = this.f41636b;
        ArrayList arrayList = c2843n.f41696h;
        c2843n.l(i10);
        p pVar = (p) arrayList.get(i10 == ((C2836g) c2843n.f41689a.f9360b).f41673b.length() ? CollectionsKt.O(arrayList) : D.d(i10, arrayList));
        return pVar.f41699a.f41657d.f43892f.isRtlCharAt(pVar.d(i10)) ? EnumC4473j.f53336b : EnumC4473j.f53335a;
    }

    public final C5365c b(int i10) {
        float i11;
        float i12;
        float h6;
        float h10;
        C2843n c2843n = this.f41636b;
        c2843n.k(i10);
        ArrayList arrayList = c2843n.f41696h;
        p pVar = (p) arrayList.get(D.d(i10, arrayList));
        C2830a c2830a = pVar.f41699a;
        int d7 = pVar.d(i10);
        CharSequence charSequence = c2830a.f41658e;
        if (d7 < 0 || d7 >= charSequence.length()) {
            StringBuilder l10 = j0.f.l(d7, "offset(", ") is out of bounds [0,");
            l10.append(charSequence.length());
            l10.append(')');
            j1.a.a(l10.toString());
        }
        C3168q c3168q = c2830a.f41657d;
        Layout layout = c3168q.f43892f;
        int lineForOffset = layout.getLineForOffset(d7);
        float g8 = c3168q.g(lineForOffset);
        float e10 = c3168q.e(lineForOffset);
        boolean z5 = layout.getParagraphDirection(lineForOffset) == 1;
        boolean isRtlCharAt = layout.isRtlCharAt(d7);
        if (!z5 || isRtlCharAt) {
            if (z5 && isRtlCharAt) {
                h6 = c3168q.i(d7, false);
                h10 = c3168q.i(d7 + 1, true);
            } else if (isRtlCharAt) {
                h6 = c3168q.h(d7, false);
                h10 = c3168q.h(d7 + 1, true);
            } else {
                i11 = c3168q.i(d7, false);
                i12 = c3168q.i(d7 + 1, true);
            }
            float f6 = h6;
            i11 = h10;
            i12 = f6;
        } else {
            i11 = c3168q.h(d7, false);
            i12 = c3168q.h(d7 + 1, true);
        }
        RectF rectF = new RectF(i11, g8, i12, e10);
        return pVar.a(new C5365c(rectF.left, rectF.top, rectF.right, rectF.bottom));
    }

    public final C5365c c(int i10) {
        C2843n c2843n = this.f41636b;
        ArrayList arrayList = c2843n.f41696h;
        c2843n.l(i10);
        p pVar = (p) arrayList.get(i10 == ((C2836g) c2843n.f41689a.f9360b).f41673b.length() ? CollectionsKt.O(arrayList) : D.d(i10, arrayList));
        C2830a c2830a = pVar.f41699a;
        int d7 = pVar.d(i10);
        CharSequence charSequence = c2830a.f41658e;
        C3168q c3168q = c2830a.f41657d;
        if (d7 < 0 || d7 > charSequence.length()) {
            StringBuilder l10 = j0.f.l(d7, "offset(", ") is out of bounds [0,");
            l10.append(charSequence.length());
            l10.append(']');
            j1.a.a(l10.toString());
        }
        float h6 = c3168q.h(d7, false);
        int lineForOffset = c3168q.f43892f.getLineForOffset(d7);
        return pVar.a(new C5365c(h6, c3168q.g(lineForOffset), h6, c3168q.e(lineForOffset)));
    }

    public final float d(int i10) {
        C2843n c2843n = this.f41636b;
        c2843n.m(i10);
        ArrayList arrayList = c2843n.f41696h;
        p pVar = (p) arrayList.get(D.e(i10, arrayList));
        C2830a c2830a = pVar.f41699a;
        int i11 = i10 - pVar.f41702d;
        C3168q c3168q = c2830a.f41657d;
        return c3168q.f43892f.getLineLeft(i11) + (i11 == c3168q.f43893g + (-1) ? c3168q.f43896j : BitmapDescriptorFactory.HUE_RED);
    }

    public final float e(int i10) {
        C2843n c2843n = this.f41636b;
        c2843n.m(i10);
        ArrayList arrayList = c2843n.f41696h;
        p pVar = (p) arrayList.get(D.e(i10, arrayList));
        C2830a c2830a = pVar.f41699a;
        int i11 = i10 - pVar.f41702d;
        C3168q c3168q = c2830a.f41657d;
        return c3168q.f43892f.getLineRight(i11) + (i11 == c3168q.f43893g + (-1) ? c3168q.f43897k : BitmapDescriptorFactory.HUE_RED);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j10 = (J) obj;
        return Intrinsics.areEqual(this.f41635a, j10.f41635a) && Intrinsics.areEqual(this.f41636b, j10.f41636b) && q1.r.a(this.f41637c, j10.f41637c) && this.f41638d == j10.f41638d && this.f41639e == j10.f41639e && Intrinsics.areEqual(this.f41640f, j10.f41640f);
    }

    public final int f(int i10) {
        C2843n c2843n = this.f41636b;
        c2843n.m(i10);
        ArrayList arrayList = c2843n.f41696h;
        p pVar = (p) arrayList.get(D.e(i10, arrayList));
        C2830a c2830a = pVar.f41699a;
        return c2830a.f41657d.f43892f.getLineStart(i10 - pVar.f41702d) + pVar.f41700b;
    }

    public final EnumC4473j g(int i10) {
        C2843n c2843n = this.f41636b;
        ArrayList arrayList = c2843n.f41696h;
        c2843n.l(i10);
        p pVar = (p) arrayList.get(i10 == ((C2836g) c2843n.f41689a.f9360b).f41673b.length() ? CollectionsKt.O(arrayList) : D.d(i10, arrayList));
        C2830a c2830a = pVar.f41699a;
        int d7 = pVar.d(i10);
        C3168q c3168q = c2830a.f41657d;
        return c3168q.f43892f.getParagraphDirection(c3168q.f43892f.getLineForOffset(d7)) == 1 ? EnumC4473j.f53335a : EnumC4473j.f53336b;
    }

    public final C0067k h(int i10, int i11) {
        C2843n c2843n = this.f41636b;
        C2836g c2836g = (C2836g) c2843n.f41689a.f9360b;
        if (i10 < 0 || i10 > i11 || i11 > c2836g.f41673b.length()) {
            StringBuilder k10 = j0.f.k(i10, i11, "Start(", ") or End(", ") is out of range [0..");
            k10.append(c2836g.f41673b.length());
            k10.append("), or start > end!");
            j1.a.a(k10.toString());
        }
        if (i10 == i11) {
            return AbstractC0069m.a();
        }
        C0067k a2 = AbstractC0069m.a();
        D.g(c2843n.f41696h, D.b(i10, i11), new Q(a2, i10, i11, 2));
        return a2;
    }

    public final int hashCode() {
        return this.f41640f.hashCode() + AbstractC0032a.c(this.f41639e, AbstractC0032a.c(this.f41638d, A.B.f((this.f41636b.hashCode() + (this.f41635a.hashCode() * 31)) * 31, 31, this.f41637c), 31), 31);
    }

    public final long i(int i10) {
        int v10;
        int i11;
        int u;
        C2843n c2843n = this.f41636b;
        ArrayList arrayList = c2843n.f41696h;
        c2843n.l(i10);
        p pVar = (p) arrayList.get(i10 == ((C2836g) c2843n.f41689a.f9360b).f41673b.length() ? CollectionsKt.O(arrayList) : D.d(i10, arrayList));
        C2830a c2830a = pVar.f41699a;
        int d7 = pVar.d(i10);
        C0111h j10 = c2830a.f41657d.j();
        if (j10.r(j10.v(d7))) {
            j10.b(d7);
            v10 = d7;
            while (v10 != -1 && (!j10.r(v10) || j10.n(v10))) {
                v10 = j10.v(v10);
            }
        } else {
            j10.b(d7);
            v10 = j10.q(d7) ? (!j10.o(d7) || j10.m(d7)) ? j10.v(d7) : d7 : j10.m(d7) ? j10.v(d7) : -1;
        }
        if (v10 == -1) {
            v10 = d7;
        }
        if (j10.n(j10.u(d7))) {
            j10.b(d7);
            i11 = d7;
            while (i11 != -1 && (j10.r(i11) || !j10.n(i11))) {
                i11 = j10.u(i11);
            }
        } else {
            j10.b(d7);
            if (j10.m(d7)) {
                if (!j10.o(d7) || j10.q(d7)) {
                    u = j10.u(d7);
                    i11 = u;
                } else {
                    i11 = d7;
                }
            } else if (j10.q(d7)) {
                u = j10.u(d7);
                i11 = u;
            } else {
                i11 = -1;
            }
        }
        if (i11 != -1) {
            d7 = i11;
        }
        return pVar.b(D.b(v10, d7), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f41635a + ", multiParagraph=" + this.f41636b + ", size=" + ((Object) q1.r.b(this.f41637c)) + ", firstBaseline=" + this.f41638d + ", lastBaseline=" + this.f41639e + ", placeholderRects=" + this.f41640f + ')';
    }
}

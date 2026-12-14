package d1;

import A0.AbstractC0073q;
import A0.InterfaceC0074s;
import A0.P;
import A0.T;
import D.C0246t;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import android.text.TextUtils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import e1.AbstractC3169r;
import e1.C3167p;
import e1.C3168q;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import o1.C4475l;
import q1.AbstractC4632d;
import q1.C4631c;
import z0.C5365c;

/* renamed from: d1.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2843n {

    /* renamed from: a, reason: collision with root package name */
    public final Km.f f41689a;

    /* renamed from: b, reason: collision with root package name */
    public final int f41690b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f41691c;

    /* renamed from: d, reason: collision with root package name */
    public final float f41692d;

    /* renamed from: e, reason: collision with root package name */
    public final float f41693e;

    /* renamed from: f, reason: collision with root package name */
    public final int f41694f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f41695g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f41696h;

    public C2843n(Km.f fVar, long j10, int i10, int i11) {
        boolean z5;
        int i12;
        int g8;
        int i13;
        this.f41689a = fVar;
        this.f41690b = i10;
        if (C4631c.j(j10) != 0 || C4631c.i(j10) != 0) {
            j1.a.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) fVar.f9364f;
        int size = arrayList2.size();
        float f6 = 0.0f;
        int i14 = 0;
        int i15 = 0;
        while (i14 < size) {
            q qVar = (q) arrayList2.get(i14);
            l1.d dVar = qVar.f41706a;
            int h6 = C4631c.h(j10);
            if (C4631c.c(j10)) {
                i12 = i14;
                g8 = C4631c.g(j10) - ((int) Math.ceil(f6));
                if (g8 < 0) {
                    g8 = 0;
                }
            } else {
                i12 = i14;
                g8 = C4631c.g(j10);
            }
            C2830a c2830a = new C2830a(dVar, this.f41690b - i15, i11, AbstractC4632d.b(h6, g8, 5));
            float b7 = c2830a.b() + f6;
            C3168q c3168q = c2830a.f41657d;
            int i16 = i15 + c3168q.f43893g;
            arrayList.add(new p(c2830a, qVar.f41707b, qVar.f41708c, i15, i16, f6, b7));
            if (!c3168q.f43890d) {
                if (i16 == this.f41690b) {
                    i13 = i12;
                    if (i13 != CollectionsKt.O((ArrayList) this.f41689a.f9364f)) {
                    }
                } else {
                    i13 = i12;
                }
                i14 = i13 + 1;
                i15 = i16;
                f6 = b7;
            }
            z5 = true;
            i15 = i16;
            f6 = b7;
            break;
        }
        z5 = false;
        this.f41693e = f6;
        this.f41694f = i15;
        this.f41691c = z5;
        this.f41696h = arrayList;
        this.f41692d = C4631c.h(j10);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i17 = 0; i17 < size2; i17++) {
            p pVar = (p) arrayList.get(i17);
            List list = pVar.f41699a.f41659f;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i18 = 0; i18 < size3; i18++) {
                C5365c c5365c = (C5365c) list.get(i18);
                arrayList4.add(c5365c != null ? pVar.a(c5365c) : null);
            }
            CollectionsKt__MutableCollectionsKt.addAll(arrayList3, arrayList4);
        }
        if (arrayList3.size() < ((List) this.f41689a.f9361c).size()) {
            int size4 = ((List) this.f41689a.f9361c).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i19 = 0; i19 < size4; i19++) {
                arrayList5.add(null);
            }
            arrayList3 = CollectionsKt.h0(arrayList3, arrayList5);
        }
        this.f41695g = arrayList3;
    }

    public static void i(C2843n c2843n, InterfaceC0074s interfaceC0074s, long j10, P p10, C4475l c4475l, C0.e eVar) {
        interfaceC0074s.k();
        ArrayList arrayList = c2843n.f41696h;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            p pVar = (p) arrayList.get(i10);
            pVar.f41699a.f(interfaceC0074s, j10, p10, c4475l, eVar);
            interfaceC0074s.h(BitmapDescriptorFactory.HUE_RED, pVar.f41699a.b());
        }
        interfaceC0074s.i();
    }

    public static void j(C2843n c2843n, InterfaceC0074s interfaceC0074s, AbstractC0073q abstractC0073q, float f6, P p10, C4475l c4475l, C0.e eVar) {
        interfaceC0074s.k();
        ArrayList arrayList = c2843n.f41696h;
        if (arrayList.size() <= 1) {
            l1.j.a(c2843n, interfaceC0074s, abstractC0073q, f6, p10, c4475l, eVar);
        } else if (abstractC0073q instanceof T) {
            l1.j.a(c2843n, interfaceC0074s, abstractC0073q, f6, p10, c4475l, eVar);
        } else {
            if (!(abstractC0073q instanceof A0.O)) {
                throw new NoWhenBranchMatchedException();
            }
            int size = arrayList.size();
            float f10 = 0.0f;
            float f11 = 0.0f;
            for (int i10 = 0; i10 < size; i10++) {
                p pVar = (p) arrayList.get(i10);
                f11 += pVar.f41699a.b();
                f10 = Math.max(f10, pVar.f41699a.d());
            }
            Shader b7 = ((A0.O) abstractC0073q).b((Float.floatToRawIntBits(f10) << 32) | (Float.floatToRawIntBits(f11) & 4294967295L));
            Matrix matrix = new Matrix();
            b7.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i11 = 0; i11 < size2; i11++) {
                C2830a c2830a = ((p) arrayList.get(i11)).f41699a;
                c2830a.g(interfaceC0074s, new A0.r(b7), f6, p10, c4475l, eVar);
                interfaceC0074s.h(BitmapDescriptorFactory.HUE_RED, c2830a.b());
                matrix.setTranslate(BitmapDescriptorFactory.HUE_RED, -c2830a.b());
                b7.setLocalMatrix(matrix);
            }
        }
        interfaceC0074s.i();
    }

    public final void a(long j10, float[] fArr) {
        k(L.f(j10));
        l(L.e(j10));
        kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        uVar.f50900a = 0;
        D.g(this.f41696h, j10, new C0246t(j10, fArr, uVar, new kotlin.jvm.internal.t()));
    }

    public final float b(int i10) {
        m(i10);
        ArrayList arrayList = this.f41696h;
        p pVar = (p) arrayList.get(D.e(i10, arrayList));
        C2830a c2830a = pVar.f41699a;
        return c2830a.f41657d.e(i10 - pVar.f41702d) + pVar.f41704f;
    }

    public final int c(int i10, boolean z5) {
        int f6;
        m(i10);
        ArrayList arrayList = this.f41696h;
        p pVar = (p) arrayList.get(D.e(i10, arrayList));
        C2830a c2830a = pVar.f41699a;
        int i11 = i10 - pVar.f41702d;
        C3168q c3168q = c2830a.f41657d;
        if (z5) {
            Layout layout = c3168q.f43892f;
            C3167p c3167p = AbstractC3169r.f43902a;
            if (layout.getEllipsisCount(i11) <= 0 || c3168q.f43888b != TextUtils.TruncateAt.END) {
                Km.f c2 = c3168q.c();
                Layout layout2 = (Layout) c2.f9360b;
                f6 = c2.J(layout2.getLineEnd(i11), layout2.getLineStart(i11));
            } else {
                f6 = layout.getEllipsisStart(i11) + layout.getLineStart(i11);
            }
        } else {
            f6 = c3168q.f(i11);
        }
        return f6 + pVar.f41700b;
    }

    public final int d(int i10) {
        int length = ((C2836g) this.f41689a.f9360b).f41673b.length();
        ArrayList arrayList = this.f41696h;
        p pVar = (p) arrayList.get(i10 >= length ? CollectionsKt.O(arrayList) : i10 < 0 ? 0 : D.d(i10, arrayList));
        return pVar.f41699a.f41657d.f43892f.getLineForOffset(pVar.d(i10)) + pVar.f41702d;
    }

    public final int e(float f6) {
        ArrayList arrayList = this.f41696h;
        p pVar = (p) arrayList.get(D.f(arrayList, f6));
        int i10 = pVar.f41701c - pVar.f41700b;
        int i11 = pVar.f41702d;
        if (i10 == 0) {
            return i11;
        }
        C2830a c2830a = pVar.f41699a;
        float f10 = f6 - pVar.f41704f;
        C3168q c3168q = c2830a.f41657d;
        return c3168q.f43892f.getLineForVertical(((int) f10) - c3168q.f43894h) + i11;
    }

    public final float f(int i10) {
        m(i10);
        ArrayList arrayList = this.f41696h;
        p pVar = (p) arrayList.get(D.e(i10, arrayList));
        C2830a c2830a = pVar.f41699a;
        return c2830a.f41657d.g(i10 - pVar.f41702d) + pVar.f41704f;
    }

    public final int g(long j10) {
        int i10 = (int) (j10 & 4294967295L);
        float intBitsToFloat = Float.intBitsToFloat(i10);
        ArrayList arrayList = this.f41696h;
        p pVar = (p) arrayList.get(D.f(arrayList, intBitsToFloat));
        int i11 = pVar.f41701c;
        int i12 = pVar.f41700b;
        if (i11 - i12 == 0) {
            return i12;
        }
        C2830a c2830a = pVar.f41699a;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j10 >> 32));
        float intBitsToFloat3 = Float.intBitsToFloat(i10) - pVar.f41704f;
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat3) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat2) << 32);
        C3168q c3168q = c2830a.f41657d;
        int lineForVertical = c3168q.f43892f.getLineForVertical(((int) Float.intBitsToFloat((int) (4294967295L & floatToRawIntBits))) - c3168q.f43894h);
        return c3168q.f43892f.getOffsetForHorizontal(lineForVertical, (c3168q.b(lineForVertical) * (-1)) + Float.intBitsToFloat((int) (floatToRawIntBits >> 32))) + i12;
    }

    public final long h(C5365c c5365c, int i10, Sd.a aVar) {
        long j10;
        long j11;
        float f6 = c5365c.f58661b;
        ArrayList arrayList = this.f41696h;
        int f10 = D.f(arrayList, f6);
        float f11 = ((p) arrayList.get(f10)).f41705g;
        float f12 = c5365c.f58663d;
        if (f11 >= f12 || f10 == CollectionsKt.O(arrayList)) {
            p pVar = (p) arrayList.get(f10);
            return pVar.b(pVar.f41699a.c(pVar.c(c5365c), i10, aVar), true);
        }
        int f13 = D.f(arrayList, f12);
        long j12 = L.f41645b;
        while (true) {
            j10 = L.f41645b;
            if (!L.b(j12, j10) || f10 > f13) {
                break;
            }
            p pVar2 = (p) arrayList.get(f10);
            j12 = pVar2.b(pVar2.f41699a.c(pVar2.c(c5365c), i10, aVar), true);
            f10++;
        }
        if (L.b(j12, j10)) {
            return j10;
        }
        while (true) {
            j11 = L.f41645b;
            if (!L.b(j10, j11) || f10 > f13) {
                break;
            }
            p pVar3 = (p) arrayList.get(f13);
            j10 = pVar3.b(pVar3.f41699a.c(pVar3.c(c5365c), i10, aVar), true);
            f13--;
        }
        return L.b(j10, j11) ? j12 : D.b((int) (j12 >> 32), (int) (4294967295L & j10));
    }

    public final void k(int i10) {
        boolean z5 = false;
        Km.f fVar = this.f41689a;
        if (i10 >= 0 && i10 < ((C2836g) fVar.f9360b).f41673b.length()) {
            z5 = true;
        }
        if (z5) {
            return;
        }
        StringBuilder l10 = j0.f.l(i10, "offset(", ") is out of bounds [0, ");
        l10.append(((C2836g) fVar.f9360b).f41673b.length());
        l10.append(')');
        j1.a.a(l10.toString());
    }

    public final void l(int i10) {
        boolean z5 = false;
        Km.f fVar = this.f41689a;
        if (i10 >= 0 && i10 <= ((C2836g) fVar.f9360b).f41673b.length()) {
            z5 = true;
        }
        if (z5) {
            return;
        }
        StringBuilder l10 = j0.f.l(i10, "offset(", ") is out of bounds [0, ");
        l10.append(((C2836g) fVar.f9360b).f41673b.length());
        l10.append(']');
        j1.a.a(l10.toString());
    }

    public final void m(int i10) {
        boolean z5 = false;
        int i11 = this.f41694f;
        if (i10 >= 0 && i10 < i11) {
            z5 = true;
        }
        if (z5) {
            return;
        }
        j1.a.a("lineIndex(" + i10 + ") is out of bounds [0, " + i11 + ')');
    }
}

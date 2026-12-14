package d1;

import A0.AbstractC0060d;
import A0.AbstractC0073q;
import A0.InterfaceC0074s;
import A0.P;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dc.C2912h0;
import e1.AbstractC3153b;
import e1.AbstractC3165n;
import e1.AbstractC3169r;
import e1.C3162k;
import e1.C3167p;
import e1.C3168q;
import f1.C3248b;
import f1.C3249c;
import f1.InterfaceC3250d;
import java.util.List;
import l1.AbstractC4129b;
import l1.C4128a;
import o1.C4475l;
import q1.C4631c;
import z0.C5365c;

/* renamed from: d1.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2830a {

    /* renamed from: a, reason: collision with root package name */
    public final l1.d f41654a;

    /* renamed from: b, reason: collision with root package name */
    public final int f41655b;

    /* renamed from: c, reason: collision with root package name */
    public final long f41656c;

    /* renamed from: d, reason: collision with root package name */
    public final C3168q f41657d;

    /* renamed from: e, reason: collision with root package name */
    public final CharSequence f41658e;

    /* renamed from: f, reason: collision with root package name */
    public final List f41659f;

    /* JADX WARN: Removed duplicated region for block: B:102:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x027c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2830a(l1.d r21, int r22, int r23, long r24) {
        /*
            Method dump skipped, instructions count: 843
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.C2830a.<init>(l1.d, int, int, long):void");
    }

    public final C3168q a(int i10, int i11, TextUtils.TruncateAt truncateAt, int i12, int i13, int i14, int i15, int i16, CharSequence charSequence) {
        u uVar;
        float d7 = d();
        l1.d dVar = this.f41654a;
        l1.e eVar = dVar.f51194g;
        int i17 = dVar.f51199l;
        C3162k c3162k = dVar.f51196i;
        M m = dVar.f51189b;
        C4128a c4128a = AbstractC4129b.f51186a;
        w wVar = m.f41651c;
        return new C3168q(charSequence, d7, eVar, i10, truncateAt, i17, (wVar == null || (uVar = wVar.f41724b) == null) ? false : uVar.f41721a, i12, i14, i15, i16, i13, i11, c3162k);
    }

    public final float b() {
        return this.f41657d.a();
    }

    public final long c(C5365c c5365c, int i10, Sd.a aVar) {
        InterfaceC3250d c3248b;
        int i11;
        int[] iArr;
        RectF w6 = A0.M.w(c5365c);
        int i12 = (i10 != 0 && i10 == 1) ? 1 : 0;
        B.F f6 = new B.F(20, aVar);
        C3168q c3168q = this.f41657d;
        Layout layout = c3168q.f43892f;
        int i13 = Build.VERSION.SDK_INT;
        if (i13 >= 34) {
            iArr = AbstractC3153b.a(c3168q, w6, i12, f6);
        } else {
            Km.f c2 = c3168q.c();
            if (i12 == 1) {
                c3248b = new C2912h0(4, layout.getText(), c3168q.j(), false);
            } else {
                CharSequence text = layout.getText();
                c3248b = i13 >= 29 ? new C3248b(text, c3168q.f43887a) : new C3249c(text);
            }
            InterfaceC3250d interfaceC3250d = c3248b;
            int lineForVertical = layout.getLineForVertical((int) w6.top);
            if (w6.top <= c3168q.e(lineForVertical) || (lineForVertical = lineForVertical + 1) < c3168q.f43893g) {
                int i14 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) w6.bottom);
                if (lineForVertical2 != 0 || w6.bottom >= c3168q.g(0)) {
                    int e10 = AbstractC3165n.e(c3168q, layout, c2, i14, w6, interfaceC3250d, f6, true);
                    while (true) {
                        i11 = i14;
                        if (e10 != -1 || i11 >= lineForVertical2) {
                            break;
                        }
                        i14 = i11 + 1;
                        e10 = AbstractC3165n.e(c3168q, layout, c2, i14, w6, interfaceC3250d, f6, true);
                    }
                    if (e10 != -1) {
                        int i15 = lineForVertical2;
                        int e11 = AbstractC3165n.e(c3168q, layout, c2, i15, w6, interfaceC3250d, f6, false);
                        while (e11 == -1 && i11 < i15) {
                            i15--;
                            e11 = AbstractC3165n.e(c3168q, layout, c2, i15, w6, interfaceC3250d, f6, false);
                        }
                        if (e11 != -1) {
                            iArr = new int[]{interfaceC3250d.d(e10 + 1), interfaceC3250d.f(e11 - 1)};
                        }
                    }
                }
            }
            iArr = null;
        }
        return iArr == null ? L.f41645b : D.b(iArr[0], iArr[1]);
    }

    public final float d() {
        return C4631c.h(this.f41656c);
    }

    public final void e(InterfaceC0074s interfaceC0074s) {
        Canvas a2 = AbstractC0060d.a(interfaceC0074s);
        C3168q c3168q = this.f41657d;
        if (c3168q.f43890d) {
            a2.save();
            a2.clipRect(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, d(), b());
        }
        int i10 = c3168q.f43894h;
        if (a2.getClipBounds(c3168q.f43900p)) {
            if (i10 != 0) {
                a2.translate(BitmapDescriptorFactory.HUE_RED, i10);
            }
            C3167p c3167p = AbstractC3169r.f43902a;
            c3167p.f43886a = a2;
            c3168q.f43892f.draw(c3167p);
            if (i10 != 0) {
                a2.translate(BitmapDescriptorFactory.HUE_RED, (-1) * i10);
            }
        }
        if (c3168q.f43890d) {
            a2.restore();
        }
    }

    public final void f(InterfaceC0074s interfaceC0074s, long j10, P p10, C4475l c4475l, C0.e eVar) {
        l1.e eVar2 = this.f41654a.f51194g;
        int i10 = eVar2.f51202c;
        eVar2.d(j10);
        eVar2.f(p10);
        eVar2.g(c4475l);
        eVar2.e(eVar);
        eVar2.b(3);
        e(interfaceC0074s);
        eVar2.b(i10);
    }

    public final void g(InterfaceC0074s interfaceC0074s, AbstractC0073q abstractC0073q, float f6, P p10, C4475l c4475l, C0.e eVar) {
        l1.e eVar2 = this.f41654a.f51194g;
        int i10 = eVar2.f51202c;
        float d7 = d();
        float b7 = b();
        eVar2.c(abstractC0073q, (Float.floatToRawIntBits(b7) & 4294967295L) | (Float.floatToRawIntBits(d7) << 32), f6);
        eVar2.f(p10);
        eVar2.g(c4475l);
        eVar2.e(eVar);
        eVar2.b(3);
        e(interfaceC0074s);
        eVar2.b(i10);
    }
}

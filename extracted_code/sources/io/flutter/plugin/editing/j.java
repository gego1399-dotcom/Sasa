package io.flutter.plugin.editing;

import B.V0;
import R6.p;
import Rh.G;
import Rh.I;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import android.view.autofill.AutofillValue;
import com.google.android.gms.internal.measurement.C2132b7;

/* loaded from: classes.dex */
public final class j implements a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f47389a;

    public /* synthetic */ j(k kVar) {
        this.f47389a = kVar;
    }

    public void a(int i10, G g8) {
        k kVar = this.f47389a;
        View view = kVar.f47390a;
        kVar.d();
        kVar.f47395f = g8;
        kVar.f47394e = new C2132b7(2, i10);
        kVar.f47397h.e(kVar);
        V0 v02 = g8.f14479j;
        kVar.f47397h = new f(v02 != null ? (I) v02.f1078c : null, view);
        if (v02 == null) {
            kVar.f47396g = null;
        } else {
            G[] gArr = g8.f14481l;
            SparseArray sparseArray = new SparseArray();
            kVar.f47396g = sparseArray;
            if (gArr == null) {
                sparseArray.put(((String) v02.f1080e).hashCode(), g8);
            } else {
                for (G g9 : gArr) {
                    V0 v03 = g9.f14479j;
                    if (v03 != null) {
                        String str = (String) v03.f1080e;
                        kVar.f47396g.put(str.hashCode(), g9);
                        kVar.f47392c.notifyValueChanged(view, str.hashCode(), AutofillValue.forText(((I) v03.f1078c).f14485a));
                    }
                }
            }
        }
        kVar.f47398i = true;
        if (kVar.f47394e.f30155a == 3) {
            kVar.f47403p = false;
        }
        kVar.m = null;
        kVar.f47397h.a(kVar);
    }

    public void b(double d7, double d8, double[] dArr) {
        double[] dArr2 = new double[4];
        boolean z5 = dArr[3] == 0.0d && dArr[7] == 0.0d && dArr[15] == 1.0d;
        double d10 = dArr[12];
        double d11 = dArr[15];
        double d12 = d10 / d11;
        dArr2[1] = d12;
        dArr2[0] = d12;
        double d13 = dArr[13] / d11;
        dArr2[3] = d13;
        dArr2[2] = d13;
        p pVar = new p(13, dArr, dArr2, z5);
        pVar.u(d7, 0.0d);
        pVar.u(d7, d8);
        pVar.u(0.0d, d8);
        k kVar = this.f47389a;
        double d14 = kVar.f47390a.getContext().getResources().getDisplayMetrics().density;
        kVar.m = new Rect((int) (dArr2[0] * d14), (int) (dArr2[2] * d14), (int) Math.ceil(dArr2[1] * d14), (int) Math.ceil(dArr2[3] * d14));
    }

    public void c(I i10) {
        I i11;
        k kVar = this.f47389a;
        View view = kVar.f47390a;
        if (!kVar.f47398i && (i11 = kVar.f47402o) != null && i11.b()) {
            I i12 = kVar.f47402o;
            int i13 = i12.f14489e;
            int i14 = i12.f14488d;
            int i15 = i13 - i14;
            int i16 = i10.f14489e;
            int i17 = i10.f14488d;
            boolean z5 = true;
            if (i15 == i16 - i17) {
                int i18 = 0;
                while (true) {
                    if (i18 >= i15) {
                        z5 = false;
                        break;
                    } else if (i12.f14485a.charAt(i18 + i14) != i10.f14485a.charAt(i18 + i17)) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            kVar.f47398i = z5;
        }
        kVar.f47402o = i10;
        kVar.f47397h.f(i10);
        if (kVar.f47398i) {
            kVar.f47391b.restartInput(view);
            kVar.f47398i = false;
        }
    }
}

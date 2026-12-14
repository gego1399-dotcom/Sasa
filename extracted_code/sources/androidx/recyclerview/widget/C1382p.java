package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* renamed from: androidx.recyclerview.widget.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1382p extends AbstractC1371j0 {

    /* renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f22283s;

    /* renamed from: g, reason: collision with root package name */
    public boolean f22284g;

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f22285h;

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f22286i;

    /* renamed from: j, reason: collision with root package name */
    public ArrayList f22287j;

    /* renamed from: k, reason: collision with root package name */
    public ArrayList f22288k;

    /* renamed from: l, reason: collision with root package name */
    public ArrayList f22289l;
    public ArrayList m;
    public ArrayList n;

    /* renamed from: o, reason: collision with root package name */
    public ArrayList f22290o;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f22291p;

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f22292q;

    /* renamed from: r, reason: collision with root package name */
    public ArrayList f22293r;

    public static void h(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((G0) arrayList.get(size)).itemView.animate().cancel();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1371j0
    public final boolean a(G0 g02, G0 g03, Hi.g gVar, Hi.g gVar2) {
        int i10;
        int i11;
        int i12 = gVar.f6663b;
        int i13 = gVar.f6664c;
        if (g03.shouldIgnore()) {
            int i14 = gVar.f6663b;
            i11 = gVar.f6664c;
            i10 = i14;
        } else {
            i10 = gVar2.f6663b;
            i11 = gVar2.f6664c;
        }
        if (g02 == g03) {
            return g(g02, i12, i13, i10, i11);
        }
        float translationX = g02.itemView.getTranslationX();
        float translationY = g02.itemView.getTranslationY();
        float alpha = g02.itemView.getAlpha();
        l(g02);
        g02.itemView.setTranslationX(translationX);
        g02.itemView.setTranslationY(translationY);
        g02.itemView.setAlpha(alpha);
        l(g03);
        g03.itemView.setTranslationX(-((int) ((i10 - i12) - translationX)));
        g03.itemView.setTranslationY(-((int) ((i11 - i13) - translationY)));
        g03.itemView.setAlpha(BitmapDescriptorFactory.HUE_RED);
        ArrayList arrayList = this.f22288k;
        C1378n c1378n = new C1378n();
        c1378n.f22268a = g02;
        c1378n.f22269b = g03;
        c1378n.f22270c = i12;
        c1378n.f22271d = i13;
        c1378n.f22272e = i10;
        c1378n.f22273f = i11;
        arrayList.add(c1378n);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC1371j0
    public final void d(G0 g02) {
        ArrayList arrayList = this.f22289l;
        ArrayList arrayList2 = this.m;
        ArrayList arrayList3 = this.n;
        View view = g02.itemView;
        view.animate().cancel();
        ArrayList arrayList4 = this.f22287j;
        int size = arrayList4.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((C1380o) arrayList4.get(size)).f22278a == g02) {
                view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                view.setTranslationX(BitmapDescriptorFactory.HUE_RED);
                c(g02);
                arrayList4.remove(size);
            }
        }
        j(this.f22288k, g02);
        if (this.f22285h.remove(g02)) {
            view.setAlpha(1.0f);
            c(g02);
        }
        if (this.f22286i.remove(g02)) {
            view.setAlpha(1.0f);
            c(g02);
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList5 = (ArrayList) arrayList3.get(size2);
            j(arrayList5, g02);
            if (arrayList5.isEmpty()) {
                arrayList3.remove(size2);
            }
        }
        for (int size3 = arrayList2.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList6 = (ArrayList) arrayList2.get(size3);
            int size4 = arrayList6.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((C1380o) arrayList6.get(size4)).f22278a == g02) {
                    view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                    view.setTranslationX(BitmapDescriptorFactory.HUE_RED);
                    c(g02);
                    arrayList6.remove(size4);
                    if (arrayList6.isEmpty()) {
                        arrayList2.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList.get(size5);
            if (arrayList7.remove(g02)) {
                view.setAlpha(1.0f);
                c(g02);
                if (arrayList7.isEmpty()) {
                    arrayList.remove(size5);
                }
            }
        }
        this.f22292q.remove(g02);
        this.f22290o.remove(g02);
        this.f22293r.remove(g02);
        this.f22291p.remove(g02);
        i();
    }

    @Override // androidx.recyclerview.widget.AbstractC1371j0
    public final void e() {
        ArrayList arrayList = this.n;
        ArrayList arrayList2 = this.f22289l;
        ArrayList arrayList3 = this.m;
        ArrayList arrayList4 = this.f22288k;
        ArrayList arrayList5 = this.f22286i;
        ArrayList arrayList6 = this.f22285h;
        ArrayList arrayList7 = this.f22287j;
        int size = arrayList7.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C1380o c1380o = (C1380o) arrayList7.get(size);
            View view = c1380o.f22278a.itemView;
            view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
            view.setTranslationX(BitmapDescriptorFactory.HUE_RED);
            c(c1380o.f22278a);
            arrayList7.remove(size);
        }
        for (int size2 = arrayList6.size() - 1; size2 >= 0; size2--) {
            c((G0) arrayList6.get(size2));
            arrayList6.remove(size2);
        }
        int size3 = arrayList5.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            G0 g02 = (G0) arrayList5.get(size3);
            g02.itemView.setAlpha(1.0f);
            c(g02);
            arrayList5.remove(size3);
        }
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            C1378n c1378n = (C1378n) arrayList4.get(size4);
            G0 g03 = c1378n.f22268a;
            if (g03 != null) {
                k(c1378n, g03);
            }
            G0 g04 = c1378n.f22269b;
            if (g04 != null) {
                k(c1378n, g04);
            }
        }
        arrayList4.clear();
        if (f()) {
            for (int size5 = arrayList3.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList8 = (ArrayList) arrayList3.get(size5);
                for (int size6 = arrayList8.size() - 1; size6 >= 0; size6--) {
                    C1380o c1380o2 = (C1380o) arrayList8.get(size6);
                    View view2 = c1380o2.f22278a.itemView;
                    view2.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                    view2.setTranslationX(BitmapDescriptorFactory.HUE_RED);
                    c(c1380o2.f22278a);
                    arrayList8.remove(size6);
                    if (arrayList8.isEmpty()) {
                        arrayList3.remove(arrayList8);
                    }
                }
            }
            for (int size7 = arrayList2.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList9 = (ArrayList) arrayList2.get(size7);
                for (int size8 = arrayList9.size() - 1; size8 >= 0; size8--) {
                    G0 g05 = (G0) arrayList9.get(size8);
                    g05.itemView.setAlpha(1.0f);
                    c(g05);
                    arrayList9.remove(size8);
                    if (arrayList9.isEmpty()) {
                        arrayList2.remove(arrayList9);
                    }
                }
            }
            for (int size9 = arrayList.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    C1378n c1378n2 = (C1378n) arrayList10.get(size10);
                    G0 g06 = c1378n2.f22268a;
                    if (g06 != null) {
                        k(c1378n2, g06);
                    }
                    G0 g07 = c1378n2.f22269b;
                    if (g07 != null) {
                        k(c1378n2, g07);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList.remove(arrayList10);
                    }
                }
            }
            h(this.f22292q);
            h(this.f22291p);
            h(this.f22290o);
            h(this.f22293r);
            ArrayList arrayList11 = this.f22245b;
            if (arrayList11.size() > 0) {
                arrayList11.get(0).getClass();
                throw new ClassCastException();
            }
            arrayList11.clear();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1371j0
    public final boolean f() {
        return (this.f22286i.isEmpty() && this.f22288k.isEmpty() && this.f22287j.isEmpty() && this.f22285h.isEmpty() && this.f22291p.isEmpty() && this.f22292q.isEmpty() && this.f22290o.isEmpty() && this.f22293r.isEmpty() && this.m.isEmpty() && this.f22289l.isEmpty() && this.n.isEmpty()) ? false : true;
    }

    public final boolean g(G0 g02, int i10, int i11, int i12, int i13) {
        View view = g02.itemView;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) g02.itemView.getTranslationY());
        l(g02);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            c(g02);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        ArrayList arrayList = this.f22287j;
        C1380o c1380o = new C1380o();
        c1380o.f22278a = g02;
        c1380o.f22279b = translationX;
        c1380o.f22280c = translationY;
        c1380o.f22281d = i12;
        c1380o.f22282e = i13;
        arrayList.add(c1380o);
        return true;
    }

    public final void i() {
        if (f()) {
            return;
        }
        ArrayList arrayList = this.f22245b;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            arrayList.get(0).getClass();
            throw new ClassCastException();
        }
    }

    public final void j(ArrayList arrayList, G0 g02) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1378n c1378n = (C1378n) arrayList.get(size);
            if (k(c1378n, g02) && c1378n.f22268a == null && c1378n.f22269b == null) {
                arrayList.remove(c1378n);
            }
        }
    }

    public final boolean k(C1378n c1378n, G0 g02) {
        if (c1378n.f22269b == g02) {
            c1378n.f22269b = null;
        } else {
            if (c1378n.f22268a != g02) {
                return false;
            }
            c1378n.f22268a = null;
        }
        g02.itemView.setAlpha(1.0f);
        g02.itemView.setTranslationX(BitmapDescriptorFactory.HUE_RED);
        g02.itemView.setTranslationY(BitmapDescriptorFactory.HUE_RED);
        c(g02);
        return true;
    }

    public final void l(G0 g02) {
        if (f22283s == null) {
            f22283s = new ValueAnimator().getInterpolator();
        }
        g02.itemView.animate().setInterpolator(f22283s);
        d(g02);
    }
}

package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC1370j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22241a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f22242b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22243c;

    public /* synthetic */ RunnableC1370j(int i10, Object obj, Object obj2) {
        this.f22241a = i10;
        this.f22243c = obj;
        this.f22242b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22241a) {
            case 0:
                C1382p c1382p = (C1382p) this.f22243c;
                ArrayList arrayList = (ArrayList) this.f22242b;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C1380o c1380o = (C1380o) it.next();
                    G0 g02 = c1380o.f22278a;
                    int i10 = c1380o.f22279b;
                    int i11 = c1380o.f22280c;
                    int i12 = c1380o.f22281d;
                    int i13 = c1380o.f22282e;
                    c1382p.getClass();
                    View view = g02.itemView;
                    int i14 = i12 - i10;
                    int i15 = i13 - i11;
                    if (i14 != 0) {
                        view.animate().translationX(BitmapDescriptorFactory.HUE_RED);
                    }
                    if (i15 != 0) {
                        view.animate().translationY(BitmapDescriptorFactory.HUE_RED);
                    }
                    ViewPropertyAnimator animate = view.animate();
                    c1382p.f22291p.add(g02);
                    animate.setDuration(c1382p.f22248e).setListener(new C1374l(c1382p, g02, i14, view, i15, animate)).start();
                }
                arrayList.clear();
                c1382p.m.remove(arrayList);
                break;
            case 1:
                C1382p c1382p2 = (C1382p) this.f22243c;
                ArrayList arrayList2 = (ArrayList) this.f22242b;
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    C1378n c1378n = (C1378n) it2.next();
                    ArrayList arrayList3 = c1382p2.f22293r;
                    long j10 = c1382p2.f22249f;
                    G0 g03 = c1378n.f22268a;
                    View view2 = g03 == null ? null : g03.itemView;
                    G0 g04 = c1378n.f22269b;
                    View view3 = g04 != null ? g04.itemView : null;
                    if (view2 != null) {
                        ViewPropertyAnimator duration = view2.animate().setDuration(j10);
                        arrayList3.add(c1378n.f22268a);
                        duration.translationX(c1378n.f22272e - c1378n.f22270c);
                        duration.translationY(c1378n.f22273f - c1378n.f22271d);
                        duration.alpha(BitmapDescriptorFactory.HUE_RED).setListener(new C1376m(c1382p2, c1378n, duration, view2, 0)).start();
                    }
                    if (view3 != null) {
                        ViewPropertyAnimator animate2 = view3.animate();
                        arrayList3.add(c1378n.f22269b);
                        animate2.translationX(BitmapDescriptorFactory.HUE_RED).translationY(BitmapDescriptorFactory.HUE_RED).setDuration(j10).alpha(1.0f).setListener(new C1376m(c1382p2, c1378n, animate2, view3, 1)).start();
                    }
                }
                arrayList2.clear();
                c1382p2.n.remove(arrayList2);
                break;
            case 2:
                C1382p c1382p3 = (C1382p) this.f22243c;
                ArrayList arrayList4 = (ArrayList) this.f22242b;
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    G0 g05 = (G0) it3.next();
                    c1382p3.getClass();
                    View view4 = g05.itemView;
                    ViewPropertyAnimator animate3 = view4.animate();
                    c1382p3.f22290o.add(g05);
                    animate3.alpha(1.0f).setDuration(c1382p3.f22246c).setListener(new C1372k(c1382p3, g05, view4, animate3)).start();
                }
                arrayList4.clear();
                c1382p3.f22289l.remove(arrayList4);
                break;
            default:
                androidx.fragment.app.B0 b0 = (androidx.fragment.app.B0) this.f22243c;
                C1364g c1364g = (C1364g) b0.f21356f;
                if (c1364g.f22232g == b0.f21352b) {
                    List list = (List) b0.f21354d;
                    C1389t c1389t = (C1389t) this.f22242b;
                    Runnable runnable = (Runnable) b0.f21355e;
                    List list2 = c1364g.f22231f;
                    c1364g.f22230e = list;
                    c1364g.f22231f = Collections.unmodifiableList(list);
                    c1389t.a(c1364g.f22226a);
                    c1364g.a(list2, runnable);
                    break;
                }
                break;
        }
    }
}

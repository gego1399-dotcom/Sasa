package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* renamed from: androidx.recyclerview.widget.b0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC1355b0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22215a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f22216b;

    public /* synthetic */ RunnableC1355b0(RecyclerView recyclerView, int i10) {
        this.f22215a = i10;
        this.f22216b = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        int i10 = this.f22215a;
        RecyclerView recyclerView = this.f22216b;
        switch (i10) {
            case 0:
                if (recyclerView.u && !recyclerView.isLayoutRequested()) {
                    if (!recyclerView.f22155s) {
                        recyclerView.requestLayout();
                        break;
                    } else if (!recyclerView.f22159x) {
                        recyclerView.n();
                        break;
                    } else {
                        recyclerView.f22158w = true;
                        break;
                    }
                }
                break;
            default:
                AbstractC1371j0 abstractC1371j0 = recyclerView.f22103M;
                if (abstractC1371j0 != null) {
                    C1382p c1382p = (C1382p) abstractC1371j0;
                    long j10 = c1382p.f22247d;
                    ArrayList arrayList = c1382p.f22285h;
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList2 = c1382p.f22287j;
                    boolean isEmpty2 = arrayList2.isEmpty();
                    ArrayList arrayList3 = c1382p.f22288k;
                    boolean isEmpty3 = arrayList3.isEmpty();
                    ArrayList arrayList4 = c1382p.f22286i;
                    boolean isEmpty4 = arrayList4.isEmpty();
                    if (!isEmpty || !isEmpty2 || !isEmpty4 || !isEmpty3) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            G0 g02 = (G0) it.next();
                            View view = g02.itemView;
                            ViewPropertyAnimator animate = view.animate();
                            c1382p.f22292q.add(g02);
                            animate.setDuration(j10).alpha(BitmapDescriptorFactory.HUE_RED).setListener(new C1372k(c1382p, g02, animate, view)).start();
                            arrayList = arrayList;
                            isEmpty = isEmpty;
                        }
                        boolean z6 = isEmpty;
                        arrayList.clear();
                        if (!isEmpty2) {
                            ArrayList arrayList5 = new ArrayList();
                            arrayList5.addAll(arrayList2);
                            c1382p.m.add(arrayList5);
                            arrayList2.clear();
                            RunnableC1370j runnableC1370j = new RunnableC1370j(0, c1382p, arrayList5);
                            if (z6) {
                                runnableC1370j.run();
                            } else {
                                View view2 = ((C1380o) arrayList5.get(0)).f22278a.itemView;
                                WeakHashMap weakHashMap = R1.W.f13115a;
                                view2.postOnAnimationDelayed(runnableC1370j, j10);
                            }
                        }
                        if (!isEmpty3) {
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.addAll(arrayList3);
                            c1382p.n.add(arrayList6);
                            arrayList3.clear();
                            RunnableC1370j runnableC1370j2 = new RunnableC1370j(1, c1382p, arrayList6);
                            if (z6) {
                                runnableC1370j2.run();
                            } else {
                                View view3 = ((C1378n) arrayList6.get(0)).f22268a.itemView;
                                WeakHashMap weakHashMap2 = R1.W.f13115a;
                                view3.postOnAnimationDelayed(runnableC1370j2, j10);
                            }
                        }
                        if (!isEmpty4) {
                            ArrayList arrayList7 = new ArrayList();
                            arrayList7.addAll(arrayList4);
                            c1382p.f22289l.add(arrayList7);
                            arrayList4.clear();
                            RunnableC1370j runnableC1370j3 = new RunnableC1370j(2, c1382p, arrayList7);
                            if (!z6 || !isEmpty2 || !isEmpty3) {
                                if (z6) {
                                    j10 = 0;
                                }
                                long max = Math.max(!isEmpty2 ? c1382p.f22248e : 0L, isEmpty3 ? 0L : c1382p.f22249f) + j10;
                                z5 = false;
                                View view4 = ((G0) arrayList7.get(0)).itemView;
                                WeakHashMap weakHashMap3 = R1.W.f13115a;
                                view4.postOnAnimationDelayed(runnableC1370j3, max);
                                recyclerView.f22129c1 = z5;
                                break;
                            } else {
                                runnableC1370j3.run();
                            }
                        }
                    }
                }
                z5 = false;
                recyclerView.f22129c1 = z5;
        }
    }
}

package androidx.recyclerview.widget;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class E implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    public static final ThreadLocal f21963e = new ThreadLocal();

    /* renamed from: f, reason: collision with root package name */
    public static final C1384q f21964f = new C1384q(1);

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f21965a;

    /* renamed from: b, reason: collision with root package name */
    public long f21966b;

    /* renamed from: c, reason: collision with root package name */
    public long f21967c;

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f21968d;

    public static G0 c(RecyclerView recyclerView, int i10, long j10) {
        int h6 = recyclerView.f22134f.h();
        for (int i11 = 0; i11 < h6; i11++) {
            G0 K5 = RecyclerView.K(recyclerView.f22134f.g(i11));
            if (K5.mPosition == i10 && !K5.isInvalid()) {
                return null;
            }
        }
        v0 v0Var = recyclerView.f22128c;
        try {
            recyclerView.R();
            G0 k10 = v0Var.k(i10, j10);
            if (k10 != null) {
                if (!k10.isBound() || k10.isInvalid()) {
                    v0Var.a(k10, false);
                } else {
                    v0Var.h(k10.itemView);
                }
            }
            recyclerView.S(false);
            return k10;
        } catch (Throwable th2) {
            recyclerView.S(false);
            throw th2;
        }
    }

    public final void a(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.f22155s && this.f21966b == 0) {
            this.f21966b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        C c2 = recyclerView.V0;
        c2.f21942a = i10;
        c2.f21943b = i11;
    }

    public final void b(long j10) {
        D d7;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        D d8;
        ArrayList arrayList = this.f21968d;
        ArrayList arrayList2 = this.f21965a;
        int size = arrayList2.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i11);
            int windowVisibility = recyclerView3.getWindowVisibility();
            C c2 = recyclerView3.V0;
            if (windowVisibility == 0) {
                c2.b(recyclerView3, false);
                i10 += c2.f21945d;
            }
        }
        arrayList.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i13);
            if (recyclerView4.getWindowVisibility() == 0) {
                C c4 = recyclerView4.V0;
                int abs = Math.abs(c4.f21943b) + Math.abs(c4.f21942a);
                for (int i14 = 0; i14 < c4.f21945d * 2; i14 += 2) {
                    if (i12 >= arrayList.size()) {
                        d8 = new D();
                        arrayList.add(d8);
                    } else {
                        d8 = (D) arrayList.get(i12);
                    }
                    int[] iArr = c4.f21944c;
                    int i15 = iArr[i14 + 1];
                    d8.f21958a = i15 <= abs;
                    d8.f21959b = abs;
                    d8.f21960c = i15;
                    d8.f21961d = recyclerView4;
                    d8.f21962e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(arrayList, f21964f);
        for (int i16 = 0; i16 < arrayList.size() && (recyclerView = (d7 = (D) arrayList.get(i16)).f21961d) != null; i16++) {
            G0 c10 = c(recyclerView, d7.f21962e, d7.f21958a ? Long.MAX_VALUE : j10);
            if (c10 != null && c10.mNestedRecyclerView != null && c10.isBound() && !c10.isInvalid() && (recyclerView2 = c10.mNestedRecyclerView.get()) != null) {
                if (recyclerView2.f22094D && recyclerView2.f22134f.h() != 0) {
                    v0 v0Var = recyclerView2.f22128c;
                    AbstractC1371j0 abstractC1371j0 = recyclerView2.f22103M;
                    if (abstractC1371j0 != null) {
                        abstractC1371j0.e();
                    }
                    AbstractC1381o0 abstractC1381o0 = recyclerView2.n;
                    if (abstractC1381o0 != null) {
                        abstractC1381o0.removeAndRecycleAllViews(v0Var);
                        recyclerView2.n.removeAndRecycleScrapInt(v0Var);
                    }
                    v0Var.f22323a.clear();
                    v0Var.f();
                }
                C c11 = recyclerView2.V0;
                c11.b(recyclerView2, true);
                if (c11.f21945d != 0) {
                    try {
                        int i17 = N1.g.f10492a;
                        Trace.beginSection("RV Nested Prefetch");
                        C0 c0 = recyclerView2.f22120W0;
                        AbstractC1361e0 abstractC1361e0 = recyclerView2.m;
                        c0.f21949d = 1;
                        c0.f21950e = abstractC1361e0.getItemCount();
                        c0.f21952g = false;
                        c0.f21953h = false;
                        c0.f21954i = false;
                        for (int i18 = 0; i18 < c11.f21945d * 2; i18 += 2) {
                            c(recyclerView2, c11.f21944c[i18], j10);
                        }
                        Trace.endSection();
                        d7.f21958a = false;
                        d7.f21959b = 0;
                        d7.f21960c = 0;
                        d7.f21961d = null;
                        d7.f21962e = 0;
                    } catch (Throwable th2) {
                        int i19 = N1.g.f10492a;
                        Trace.endSection();
                        throw th2;
                    }
                }
            }
            d7.f21958a = false;
            d7.f21959b = 0;
            d7.f21960c = 0;
            d7.f21961d = null;
            d7.f21962e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f21965a;
        try {
            int i10 = N1.g.f10492a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long j10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i11);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j10 = Math.max(recyclerView.getDrawingTime(), j10);
                    }
                }
                if (j10 != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(j10) + this.f21967c);
                }
            }
            this.f21966b = 0L;
            Trace.endSection();
        } catch (Throwable th2) {
            this.f21966b = 0L;
            int i12 = N1.g.f10492a;
            Trace.endSection();
            throw th2;
        }
    }
}

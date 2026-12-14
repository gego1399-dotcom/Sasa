package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* renamed from: androidx.recyclerview.widget.c0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1357c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f22220a;

    public /* synthetic */ C1357c0(RecyclerView recyclerView) {
        this.f22220a = recyclerView;
    }

    public void a(C1352a c1352a) {
        int i10 = c1352a.f22206a;
        RecyclerView recyclerView = this.f22220a;
        if (i10 == 1) {
            recyclerView.n.onItemsAdded(recyclerView, c1352a.f22207b, c1352a.f22209d);
            return;
        }
        if (i10 == 2) {
            recyclerView.n.onItemsRemoved(recyclerView, c1352a.f22207b, c1352a.f22209d);
        } else if (i10 == 4) {
            recyclerView.n.onItemsUpdated(recyclerView, c1352a.f22207b, c1352a.f22209d, c1352a.f22208c);
        } else {
            if (i10 != 8) {
                return;
            }
            recyclerView.n.onItemsMoved(recyclerView, c1352a.f22207b, c1352a.f22209d, 1);
        }
    }

    public G0 b(int i10) {
        RecyclerView recyclerView = this.f22220a;
        int h6 = recyclerView.f22134f.h();
        int i11 = 0;
        G0 g02 = null;
        while (true) {
            if (i11 >= h6) {
                break;
            }
            G0 K5 = RecyclerView.K(recyclerView.f22134f.g(i11));
            if (K5 != null && !K5.isRemoved() && K5.mPosition == i10) {
                if (!recyclerView.f22134f.f22240c.contains(K5.itemView)) {
                    g02 = K5;
                    break;
                }
                g02 = K5;
            }
            i11++;
        }
        if (g02 != null) {
            if (!recyclerView.f22134f.f22240c.contains(g02.itemView)) {
                return g02;
            }
        }
        return null;
    }

    public void c(int i10, int i11, Object obj) {
        int i12;
        int i13;
        RecyclerView recyclerView = this.f22220a;
        int h6 = recyclerView.f22134f.h();
        int i14 = i11 + i10;
        for (int i15 = 0; i15 < h6; i15++) {
            View g8 = recyclerView.f22134f.g(i15);
            G0 K5 = RecyclerView.K(g8);
            if (K5 != null && !K5.shouldIgnore() && (i13 = K5.mPosition) >= i10 && i13 < i14) {
                K5.addFlags(2);
                K5.addChangePayload(obj);
                ((C1383p0) g8.getLayoutParams()).f22296c = true;
            }
        }
        v0 v0Var = recyclerView.f22128c;
        ArrayList arrayList = v0Var.f22325c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            G0 g02 = (G0) arrayList.get(size);
            if (g02 != null && (i12 = g02.mPosition) >= i10 && i12 < i14) {
                g02.addFlags(2);
                v0Var.g(size);
            }
        }
        recyclerView.f22125a1 = true;
    }

    public void d(int i10, int i11) {
        RecyclerView recyclerView = this.f22220a;
        int h6 = recyclerView.f22134f.h();
        for (int i12 = 0; i12 < h6; i12++) {
            G0 K5 = RecyclerView.K(recyclerView.f22134f.g(i12));
            if (K5 != null && !K5.shouldIgnore() && K5.mPosition >= i10) {
                K5.offsetPosition(i11, false);
                recyclerView.f22120W0.f21951f = true;
            }
        }
        ArrayList arrayList = recyclerView.f22128c.f22325c;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            G0 g02 = (G0) arrayList.get(i13);
            if (g02 != null && g02.mPosition >= i10) {
                g02.offsetPosition(i11, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f22123Z0 = true;
    }

    public void e(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        RecyclerView recyclerView = this.f22220a;
        int h6 = recyclerView.f22134f.h();
        int i19 = -1;
        if (i10 < i11) {
            i13 = i10;
            i12 = i11;
            i14 = -1;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i20 = 0; i20 < h6; i20++) {
            G0 K5 = RecyclerView.K(recyclerView.f22134f.g(i20));
            if (K5 != null && (i18 = K5.mPosition) >= i13 && i18 <= i12) {
                if (i18 == i10) {
                    K5.offsetPosition(i11 - i10, false);
                } else {
                    K5.offsetPosition(i14, false);
                }
                recyclerView.f22120W0.f21951f = true;
            }
        }
        ArrayList arrayList = recyclerView.f22128c.f22325c;
        if (i10 < i11) {
            i16 = i10;
            i15 = i11;
        } else {
            i15 = i10;
            i16 = i11;
            i19 = 1;
        }
        int size = arrayList.size();
        for (int i21 = 0; i21 < size; i21++) {
            G0 g02 = (G0) arrayList.get(i21);
            if (g02 != null && (i17 = g02.mPosition) >= i16 && i17 <= i15) {
                if (i17 == i10) {
                    g02.offsetPosition(i11 - i10, false);
                } else {
                    g02.offsetPosition(i19, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f22123Z0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f(androidx.recyclerview.widget.G0 r9, Hi.g r10, Hi.g r11) {
        /*
            r8 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r8.f22220a
            r0.getClass()
            r1 = 0
            r9.setIsRecyclable(r1)
            androidx.recyclerview.widget.j0 r1 = r0.f22103M
            r2 = r1
            androidx.recyclerview.widget.p r2 = (androidx.recyclerview.widget.C1382p) r2
            if (r10 == 0) goto L20
            r2.getClass()
            int r4 = r10.f6663b
            int r6 = r11.f6663b
            if (r4 != r6) goto L22
            int r1 = r10.f6664c
            int r3 = r11.f6664c
            if (r1 == r3) goto L20
            goto L22
        L20:
            r3 = r9
            goto L2c
        L22:
            int r5 = r10.f6664c
            int r7 = r11.f6664c
            r3 = r9
            boolean r9 = r2.g(r3, r4, r5, r6, r7)
            goto L3b
        L2c:
            r2.l(r3)
            android.view.View r9 = r3.itemView
            r10 = 0
            r9.setAlpha(r10)
            java.util.ArrayList r9 = r2.f22286i
            r9.add(r3)
            r9 = 1
        L3b:
            if (r9 == 0) goto L40
            r0.U()
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C1357c0.f(androidx.recyclerview.widget.G0, Hi.g, Hi.g):void");
    }

    public void g(G0 g02, Hi.g gVar, Hi.g gVar2) {
        boolean z5;
        RecyclerView recyclerView = this.f22220a;
        recyclerView.f22128c.l(g02);
        recyclerView.f(g02);
        g02.setIsRecyclable(false);
        C1382p c1382p = (C1382p) recyclerView.f22103M;
        c1382p.getClass();
        int i10 = gVar.f6663b;
        int i11 = gVar.f6664c;
        View view = g02.itemView;
        int left = gVar2 == null ? view.getLeft() : gVar2.f6663b;
        int top = gVar2 == null ? view.getTop() : gVar2.f6664c;
        if (g02.isRemoved() || (i10 == left && i11 == top)) {
            c1382p.l(g02);
            c1382p.f22285h.add(g02);
            z5 = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            z5 = c1382p.g(g02, i10, i11, left, top);
        }
        if (z5) {
            recyclerView.U();
        }
    }

    public void h(int i10) {
        RecyclerView recyclerView = this.f22220a;
        View childAt = recyclerView.getChildAt(i10);
        if (childAt != null) {
            recyclerView.p(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i10);
    }
}

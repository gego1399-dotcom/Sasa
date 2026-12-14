package androidx.recyclerview.widget;

import R1.C0747b;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/* loaded from: classes3.dex */
public final class v0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f22323a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f22324b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f22325c;

    /* renamed from: d, reason: collision with root package name */
    public final List f22326d;

    /* renamed from: e, reason: collision with root package name */
    public int f22327e;

    /* renamed from: f, reason: collision with root package name */
    public int f22328f;

    /* renamed from: g, reason: collision with root package name */
    public u0 f22329g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f22330h;

    public v0(RecyclerView recyclerView) {
        this.f22330h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f22323a = arrayList;
        this.f22324b = null;
        this.f22325c = new ArrayList();
        this.f22326d = Collections.unmodifiableList(arrayList);
        this.f22327e = 2;
        this.f22328f = 2;
    }

    public final void a(G0 g02, boolean z5) {
        RecyclerView.j(g02);
        View view = g02.itemView;
        RecyclerView recyclerView = this.f22330h;
        I0 i02 = recyclerView.f22131d1;
        if (i02 != null) {
            H0 h02 = i02.f22005e;
            R1.W.l(view, h02 != null ? (C0747b) h02.f22002e.remove(view) : null);
        }
        if (z5) {
            ArrayList arrayList = recyclerView.f22150o;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                throw new ClassCastException();
            }
            AbstractC1361e0 abstractC1361e0 = recyclerView.m;
            if (abstractC1361e0 != null) {
                abstractC1361e0.onViewRecycled(g02);
            }
            if (recyclerView.f22120W0 != null) {
                recyclerView.f22136g.j(g02);
            }
        }
        g02.mBindingAdapter = null;
        g02.mOwnerRecyclerView = null;
        u0 c2 = c();
        c2.getClass();
        int itemViewType = g02.getItemViewType();
        ArrayList arrayList2 = c2.a(itemViewType).f22309a;
        if (((t0) c2.f22316a.get(itemViewType)).f22310b <= arrayList2.size()) {
            jc.g.h(g02.itemView);
        } else {
            g02.resetInternal();
            arrayList2.add(g02);
        }
    }

    public final int b(int i10) {
        RecyclerView recyclerView = this.f22330h;
        if (i10 >= 0 && i10 < recyclerView.f22120W0.b()) {
            return !recyclerView.f22120W0.f21952g ? i10 : recyclerView.f22132e.o(i10, 0);
        }
        StringBuilder l10 = j0.f.l(i10, "invalid position ", ". State item count is ");
        l10.append(recyclerView.f22120W0.b());
        l10.append(recyclerView.A());
        throw new IndexOutOfBoundsException(l10.toString());
    }

    public final u0 c() {
        if (this.f22329g == null) {
            u0 u0Var = new u0();
            u0Var.f22316a = new SparseArray();
            u0Var.f22317b = 0;
            u0Var.f22318c = Collections.newSetFromMap(new IdentityHashMap());
            this.f22329g = u0Var;
            d();
        }
        return this.f22329g;
    }

    public final void d() {
        RecyclerView recyclerView;
        AbstractC1361e0 abstractC1361e0;
        u0 u0Var = this.f22329g;
        if (u0Var == null || (abstractC1361e0 = (recyclerView = this.f22330h).m) == null || !recyclerView.f22155s) {
            return;
        }
        u0Var.f22318c.add(abstractC1361e0);
    }

    public final void e(AbstractC1361e0 abstractC1361e0, boolean z5) {
        u0 u0Var = this.f22329g;
        if (u0Var != null) {
            SparseArray sparseArray = u0Var.f22316a;
            Set set = u0Var.f22318c;
            set.remove(abstractC1361e0);
            if (set.size() != 0 || z5) {
                return;
            }
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                ArrayList arrayList = ((t0) sparseArray.get(sparseArray.keyAt(i10))).f22309a;
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    jc.g.h(((G0) arrayList.get(i11)).itemView);
                }
            }
        }
    }

    public final void f() {
        ArrayList arrayList = this.f22325c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        if (RecyclerView.f22087t1) {
            C c2 = this.f22330h.V0;
            int[] iArr = c2.f21944c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            c2.f21945d = 0;
        }
    }

    public final void g(int i10) {
        ArrayList arrayList = this.f22325c;
        a((G0) arrayList.get(i10), true);
        arrayList.remove(i10);
    }

    public final void h(View view) {
        G0 K5 = RecyclerView.K(view);
        boolean isTmpDetached = K5.isTmpDetached();
        RecyclerView recyclerView = this.f22330h;
        if (isTmpDetached) {
            recyclerView.removeDetachedView(view, false);
        }
        if (K5.isScrap()) {
            K5.unScrap();
        } else if (K5.wasReturnedFromScrap()) {
            K5.clearReturnedFromScrapFlag();
        }
        i(K5);
        if (recyclerView.f22103M == null || K5.isRecyclable()) {
            return;
        }
        recyclerView.f22103M.d(K5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0090, code lost:
    
        r6 = r6 - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(androidx.recyclerview.widget.G0 r12) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.v0.i(androidx.recyclerview.widget.G0):void");
    }

    public final void j(View view) {
        AbstractC1371j0 abstractC1371j0;
        G0 K5 = RecyclerView.K(view);
        boolean hasAnyOfTheFlags = K5.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.f22330h;
        if (!hasAnyOfTheFlags && K5.isUpdated() && (abstractC1371j0 = recyclerView.f22103M) != null) {
            C1382p c1382p = (C1382p) abstractC1371j0;
            if (K5.getUnmodifiedPayloads().isEmpty() && c1382p.f22284g && !K5.isInvalid()) {
                if (this.f22324b == null) {
                    this.f22324b = new ArrayList();
                }
                K5.setScrapContainer(this, true);
                this.f22324b.add(K5);
                return;
            }
        }
        if (K5.isInvalid() && !K5.isRemoved() && !recyclerView.m.hasStableIds()) {
            throw new IllegalArgumentException(Re.j.o(recyclerView, new StringBuilder("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.")));
        }
        K5.setScrapContainer(this, false);
        this.f22323a.add(K5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:170:0x0400, code lost:
    
        if ((r13 + r11) >= r30) goto L222;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:139:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0217  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.G0 k(int r29, long r30) {
        /*
            Method dump skipped, instructions count: 1234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.v0.k(int, long):androidx.recyclerview.widget.G0");
    }

    public final void l(G0 g02) {
        if (g02.mInChangeScrap) {
            this.f22324b.remove(g02);
        } else {
            this.f22323a.remove(g02);
        }
        g02.mScrapContainer = null;
        g02.mInChangeScrap = false;
        g02.clearReturnedFromScrapFlag();
    }

    public final void m() {
        AbstractC1381o0 abstractC1381o0 = this.f22330h.n;
        this.f22328f = this.f22327e + (abstractC1381o0 != null ? abstractC1381o0.mPrefetchMaxCountObserved : 0);
        ArrayList arrayList = this.f22325c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f22328f; size--) {
            g(size);
        }
    }
}

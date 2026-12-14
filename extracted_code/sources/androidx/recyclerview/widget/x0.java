package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class x0 extends AbstractC1365g0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f22338c;

    public x0(RecyclerView recyclerView) {
        this.f22338c = recyclerView;
    }

    public final void a() {
        boolean z5 = RecyclerView.f22086s1;
        RecyclerView recyclerView = this.f22338c;
        if (!z5 || !recyclerView.f22156t || !recyclerView.f22155s) {
            recyclerView.f22091A = true;
            recyclerView.requestLayout();
        } else {
            RunnableC1355b0 runnableC1355b0 = recyclerView.f22140i;
            WeakHashMap weakHashMap = R1.W.f13115a;
            recyclerView.postOnAnimation(runnableC1355b0);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1365g0
    public final void onChanged() {
        RecyclerView recyclerView = this.f22338c;
        recyclerView.i(null);
        recyclerView.f22120W0.f21951f = true;
        recyclerView.W(true);
        if (recyclerView.f22132e.q()) {
            return;
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.AbstractC1365g0
    public final void onItemRangeChanged(int i10, int i11, Object obj) {
        RecyclerView recyclerView = this.f22338c;
        recyclerView.i(null);
        S0.C0 c0 = recyclerView.f22132e;
        ArrayList arrayList = (ArrayList) c0.f14638c;
        if (i11 < 1) {
            return;
        }
        arrayList.add(c0.s(obj, 4, i10, i11));
        c0.f14636a |= 4;
        if (arrayList.size() == 1) {
            a();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1365g0
    public final void onItemRangeInserted(int i10, int i11) {
        RecyclerView recyclerView = this.f22338c;
        recyclerView.i(null);
        S0.C0 c0 = recyclerView.f22132e;
        ArrayList arrayList = (ArrayList) c0.f14638c;
        if (i11 < 1) {
            return;
        }
        arrayList.add(c0.s(null, 1, i10, i11));
        c0.f14636a |= 1;
        if (arrayList.size() == 1) {
            a();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1365g0
    public final void onItemRangeMoved(int i10, int i11, int i12) {
        RecyclerView recyclerView = this.f22338c;
        recyclerView.i(null);
        S0.C0 c0 = recyclerView.f22132e;
        ArrayList arrayList = (ArrayList) c0.f14638c;
        if (i10 == i11) {
            return;
        }
        if (i12 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        arrayList.add(c0.s(null, 8, i10, i11));
        c0.f14636a |= 8;
        if (arrayList.size() == 1) {
            a();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1365g0
    public final void onItemRangeRemoved(int i10, int i11) {
        RecyclerView recyclerView = this.f22338c;
        recyclerView.i(null);
        S0.C0 c0 = recyclerView.f22132e;
        ArrayList arrayList = (ArrayList) c0.f14638c;
        if (i11 < 1) {
            return;
        }
        arrayList.add(c0.s(null, 2, i10, i11));
        c0.f14636a |= 2;
        if (arrayList.size() == 1) {
            a();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC1365g0
    public final void onStateRestorationPolicyChanged() {
        AbstractC1361e0 abstractC1361e0;
        RecyclerView recyclerView = this.f22338c;
        if (recyclerView.f22130d == null || (abstractC1361e0 = recyclerView.m) == null || !abstractC1361e0.canRestoreState()) {
            return;
        }
        recyclerView.requestLayout();
    }
}

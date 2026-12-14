package Dc;

import Rh.C;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes3.dex */
public final class d extends kotlin.jvm.internal.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3499a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1.b f3500b;

    public /* synthetic */ d(C1.b bVar, int i10) {
        this.f3499a = i10;
        this.f3500b = bVar;
    }

    @Override // kotlin.jvm.internal.k
    public int H(View view) {
        switch (this.f3499a) {
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f3500b;
                return sideSheetBehavior.f31373l + sideSheetBehavior.f31374o;
            default:
                return super.H(view);
        }
    }

    @Override // kotlin.jvm.internal.k
    public int I() {
        switch (this.f3499a) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f3500b;
                return bottomSheetBehavior.f31151I ? bottomSheetBehavior.f31162T : bottomSheetBehavior.f31149G;
            default:
                return super.I();
        }
    }

    @Override // kotlin.jvm.internal.k
    public final void P(int i10) {
        switch (this.f3499a) {
            case 0:
                if (i10 == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f3500b;
                    if (bottomSheetBehavior.f31153K) {
                        bottomSheetBehavior.K(1);
                        break;
                    }
                }
                break;
            default:
                if (i10 == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f3500b;
                    if (sideSheetBehavior.f31368g) {
                        sideSheetBehavior.x(1);
                        break;
                    }
                }
                break;
        }
    }

    @Override // kotlin.jvm.internal.k
    public final void Q(View view, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        switch (this.f3499a) {
            case 0:
                ((BottomSheetBehavior) this.f3500b).z(i11);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f3500b;
                WeakReference weakReference = sideSheetBehavior.f31376q;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    sideSheetBehavior.f31362a.t0(marginLayoutParams, view.getLeft(), view.getRight());
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.f31380v;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                sideSheetBehavior.f31362a.h(i10);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw C.h(it);
                }
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.f31362a.X(r6) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (java.lang.Math.abs(r7 - r0.f31362a.F()) < java.lang.Math.abs(r7 - r0.f31362a.H())) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0080, code lost:
    
        if (r7 > r0.f31147E) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d0, code lost:
    
        if (java.lang.Math.abs(r6.getTop() - r0.D()) < java.lang.Math.abs(r6.getTop() - r0.f31147E)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011b, code lost:
    
        if (java.lang.Math.abs(r7 - r0.f31146D) < java.lang.Math.abs(r7 - r0.f31149G)) goto L29;
     */
    @Override // kotlin.jvm.internal.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R(android.view.View r6, float r7, float r8) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Dc.d.R(android.view.View, float, float):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0045, code lost:
    
        if (r6.canScrollVertically(-1) != false) goto L36;
     */
    @Override // kotlin.jvm.internal.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Z(android.view.View r5, int r6) {
        /*
            r4 = this;
            int r0 = r4.f3499a
            switch(r0) {
                case 0: goto L1c;
                default: goto L5;
            }
        L5:
            C1.b r6 = r4.f3500b
            com.google.android.material.sidesheet.SideSheetBehavior r6 = (com.google.android.material.sidesheet.SideSheetBehavior) r6
            int r0 = r6.f31369h
            r1 = 0
            r2 = 1
            if (r0 != r2) goto L10
            goto L1b
        L10:
            java.lang.ref.WeakReference r6 = r6.f31375p
            if (r6 == 0) goto L1b
            java.lang.Object r6 = r6.get()
            if (r6 != r5) goto L1b
            r1 = r2
        L1b:
            return r1
        L1c:
            C1.b r0 = r4.f3500b
            com.google.android.material.bottomsheet.BottomSheetBehavior r0 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r0
            int r1 = r0.f31154L
            r2 = 1
            if (r1 != r2) goto L26
            goto L56
        L26:
            boolean r3 = r0.b0
            if (r3 == 0) goto L2b
            goto L56
        L2b:
            r3 = 3
            if (r1 != r3) goto L48
            int r1 = r0.f31168Z
            if (r1 != r6) goto L48
            java.lang.ref.WeakReference r6 = r0.f31164V
            if (r6 == 0) goto L3d
            java.lang.Object r6 = r6.get()
            android.view.View r6 = (android.view.View) r6
            goto L3e
        L3d:
            r6 = 0
        L3e:
            if (r6 == 0) goto L48
            r1 = -1
            boolean r6 = r6.canScrollVertically(r1)
            if (r6 == 0) goto L48
            goto L56
        L48:
            java.lang.System.currentTimeMillis()
            java.lang.ref.WeakReference r6 = r0.f31163U
            if (r6 == 0) goto L56
            java.lang.Object r6 = r6.get()
            if (r6 != r5) goto L56
            goto L57
        L56:
            r2 = 0
        L57:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Dc.d.Z(android.view.View, int):boolean");
    }

    @Override // kotlin.jvm.internal.k
    public final int p(View view, int i10) {
        switch (this.f3499a) {
            case 0:
                return view.getLeft();
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f3500b;
                return Ol.l.p(i10, sideSheetBehavior.f31362a.L(), sideSheetBehavior.f31362a.J());
        }
    }

    @Override // kotlin.jvm.internal.k
    public final int q(View view, int i10) {
        switch (this.f3499a) {
            case 0:
                return Ol.l.p(i10, ((BottomSheetBehavior) this.f3500b).D(), I());
            default:
                return view.getTop();
        }
    }
}

package Dc;

import A.s0;
import R1.N;
import R1.W;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.talabat.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import l.AbstractDialogC4084C;

/* loaded from: classes3.dex */
public final class m extends AbstractDialogC4084C {

    /* renamed from: g, reason: collision with root package name */
    public BottomSheetBehavior f3518g;

    /* renamed from: h, reason: collision with root package name */
    public FrameLayout f3519h;

    /* renamed from: i, reason: collision with root package name */
    public CoordinatorLayout f3520i;

    /* renamed from: j, reason: collision with root package name */
    public FrameLayout f3521j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f3522k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f3523l;
    public boolean m;
    public l n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f3524o;

    /* renamed from: p, reason: collision with root package name */
    public com.google.android.gms.auth.api.signin.internal.i f3525p;

    /* renamed from: q, reason: collision with root package name */
    public final k f3526q;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public m(android.view.ContextThemeWrapper r4, int r5) {
        /*
            r3 = this;
            r0 = 1
            if (r5 != 0) goto L1b
            android.util.TypedValue r5 = new android.util.TypedValue
            r5.<init>()
            android.content.res.Resources$Theme r1 = r4.getTheme()
            r2 = 2130968712(0x7f040088, float:1.7546085E38)
            boolean r1 = r1.resolveAttribute(r2, r5, r0)
            if (r1 == 0) goto L18
            int r5 = r5.resourceId
            goto L1b
        L18:
            r5 = 2132018017(0x7f140361, float:1.9674329E38)
        L1b:
            r3.<init>(r4, r5)
            r3.f3522k = r0
            r3.f3523l = r0
            Dc.k r4 = new Dc.k
            r4.<init>(r3)
            r3.f3526q = r4
            l.p r4 = r3.c()
            r4.h(r0)
            android.content.Context r4 = r3.getContext()
            android.content.res.Resources$Theme r4 = r4.getTheme()
            r5 = 2130969066(0x7f0401ea, float:1.7546803E38)
            int[] r5 = new int[]{r5}
            android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5)
            r5 = 0
            boolean r4 = r4.getBoolean(r5, r5)
            r3.f3524o = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Dc.m.<init>(android.view.ContextThemeWrapper, int):void");
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (this.f3518g == null) {
            e();
        }
        super.cancel();
    }

    public final void e() {
        if (this.f3519h == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.f3519h = frameLayout;
            this.f3520i = (CoordinatorLayout) frameLayout.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f3519h.findViewById(R.id.design_bottom_sheet);
            this.f3521j = frameLayout2;
            BottomSheetBehavior B10 = BottomSheetBehavior.B(frameLayout2);
            this.f3518g = B10;
            ArrayList arrayList = B10.f31165W;
            k kVar = this.f3526q;
            if (!arrayList.contains(kVar)) {
                arrayList.add(kVar);
            }
            this.f3518g.H(this.f3522k);
            this.f3525p = new com.google.android.gms.auth.api.signin.internal.i(this.f3518g, this.f3521j);
        }
    }

    public final FrameLayout f(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        e();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f3519h.findViewById(R.id.coordinator);
        int i11 = 0;
        if (i10 != 0 && view == null) {
            view = getLayoutInflater().inflate(i10, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f3524o) {
            FrameLayout frameLayout = this.f3521j;
            s0 s0Var = new s0(18, this);
            WeakHashMap weakHashMap = W.f13115a;
            N.c(frameLayout, s0Var);
        }
        this.f3521j.removeAllViews();
        if (layoutParams == null) {
            this.f3521j.addView(view);
        } else {
            this.f3521j.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new h(i11, this));
        W.l(this.f3521j, new i(i11, this));
        this.f3521j.setOnTouchListener(new j(0));
        return this.f3519h;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z5 = this.f3524o && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f3519h;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z5);
            }
            CoordinatorLayout coordinatorLayout = this.f3520i;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z5);
            }
            Hf.c.Q(window, !z5);
            l lVar = this.n;
            if (lVar != null) {
                lVar.e(window);
            }
        }
        com.google.android.gms.auth.api.signin.internal.i iVar = this.f3525p;
        if (iVar == null) {
            return;
        }
        View view = (View) iVar.f28679d;
        Oc.d dVar = (Oc.d) iVar.f28677b;
        if (this.f3522k) {
            if (dVar != null) {
                dVar.b((Oc.b) iVar.f28678c, view, false);
            }
        } else if (dVar != null) {
            dVar.c(view);
        }
    }

    @Override // l.AbstractDialogC4084C, e.p, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(LinearLayoutManager.INVALID_OFFSET);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        Oc.d dVar;
        l lVar = this.n;
        if (lVar != null) {
            lVar.e(null);
        }
        com.google.android.gms.auth.api.signin.internal.i iVar = this.f3525p;
        if (iVar == null || (dVar = (Oc.d) iVar.f28677b) == null) {
            return;
        }
        dVar.c((View) iVar.f28679d);
    }

    @Override // e.p, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.f3518g;
        if (bottomSheetBehavior == null || bottomSheetBehavior.f31154L != 5) {
            return;
        }
        bottomSheetBehavior.J(4);
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z5) {
        com.google.android.gms.auth.api.signin.internal.i iVar;
        super.setCancelable(z5);
        if (this.f3522k != z5) {
            this.f3522k = z5;
            BottomSheetBehavior bottomSheetBehavior = this.f3518g;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.H(z5);
            }
            if (getWindow() == null || (iVar = this.f3525p) == null) {
                return;
            }
            View view = (View) iVar.f28679d;
            Oc.d dVar = (Oc.d) iVar.f28677b;
            if (this.f3522k) {
                if (dVar != null) {
                    dVar.b((Oc.b) iVar.f28678c, view, false);
                }
            } else if (dVar != null) {
                dVar.c(view);
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z5) {
        super.setCanceledOnTouchOutside(z5);
        if (z5 && !this.f3522k) {
            this.f3522k = true;
        }
        this.f3523l = z5;
        this.m = true;
    }

    @Override // l.AbstractDialogC4084C, e.p, android.app.Dialog
    public final void setContentView(int i10) {
        super.setContentView(f(null, i10, null));
    }

    @Override // l.AbstractDialogC4084C, e.p, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(f(view, 0, null));
    }

    @Override // l.AbstractDialogC4084C, e.p, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(f(view, 0, layoutParams));
    }
}

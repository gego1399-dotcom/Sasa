package Dc;

import D4.AbstractC0257e;
import R1.H0;
import R1.I0;
import R1.J0;
import R1.L0;
import R1.W;
import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.WeakHashMap;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final class l extends e {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f3514a;

    /* renamed from: b, reason: collision with root package name */
    public final H0 f3515b;

    /* renamed from: c, reason: collision with root package name */
    public Window f3516c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3517d;

    public l(H0 h02, View view) {
        ColorStateList backgroundTintList;
        this.f3515b = h02;
        Tc.g gVar = BottomSheetBehavior.B(view).f31180i;
        if (gVar != null) {
            backgroundTintList = gVar.f15743a.f15730c;
        } else {
            WeakHashMap weakHashMap = W.f13115a;
            backgroundTintList = view.getBackgroundTintList();
        }
        if (backgroundTintList != null) {
            this.f3514a = Boolean.valueOf(AbstractC5192a.D(backgroundTintList.getDefaultColor()));
            return;
        }
        ColorStateList c2 = AbstractC0257e.c(view.getBackground());
        Integer valueOf = c2 != null ? Integer.valueOf(c2.getDefaultColor()) : null;
        if (valueOf != null) {
            this.f3514a = Boolean.valueOf(AbstractC5192a.D(valueOf.intValue()));
        } else {
            this.f3514a = null;
        }
    }

    @Override // Dc.e
    public final void a(View view) {
        d(view);
    }

    @Override // Dc.e
    public final void b(View view) {
        d(view);
    }

    @Override // Dc.e
    public final void c(View view, int i10) {
        d(view);
    }

    public final void d(View view) {
        int top = view.getTop();
        H0 h02 = this.f3515b;
        if (top < h02.d()) {
            Window window = this.f3516c;
            if (window != null) {
                Boolean bool = this.f3514a;
                boolean booleanValue = bool == null ? this.f3517d : bool.booleanValue();
                C3.c cVar = new C3.c(window.getDecorView());
                int i10 = Build.VERSION.SDK_INT;
                (i10 >= 35 ? new L0(window, cVar) : i10 >= 30 ? new J0(window, cVar) : new I0(window, cVar)).X(booleanValue);
            }
            view.setPadding(view.getPaddingLeft(), h02.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            return;
        }
        if (view.getTop() != 0) {
            Window window2 = this.f3516c;
            if (window2 != null) {
                boolean z5 = this.f3517d;
                C3.c cVar2 = new C3.c(window2.getDecorView());
                int i11 = Build.VERSION.SDK_INT;
                (i11 >= 35 ? new L0(window2, cVar2) : i11 >= 30 ? new J0(window2, cVar2) : new I0(window2, cVar2)).X(z5);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final void e(Window window) {
        if (this.f3516c == window) {
            return;
        }
        this.f3516c = window;
        if (window != null) {
            C3.c cVar = new C3.c(window.getDecorView());
            int i10 = Build.VERSION.SDK_INT;
            this.f3517d = (i10 >= 35 ? new L0(window, cVar) : i10 >= 30 ? new J0(window, cVar) : new I0(window, cVar)).G();
        }
    }
}

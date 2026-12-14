package R1;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Objects;
import java.util.WeakHashMap;

/* renamed from: R1.g0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ViewOnApplyWindowInsetsListenerC0758g0 implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0752d0 f13155a;

    /* renamed from: b, reason: collision with root package name */
    public H0 f13156b;

    public ViewOnApplyWindowInsetsListenerC0758g0(View view, AbstractC0752d0 abstractC0752d0) {
        H0 h02;
        this.f13155a = abstractC0752d0;
        WeakHashMap weakHashMap = W.f13115a;
        H0 a2 = O.a(view);
        if (a2 != null) {
            int i10 = Build.VERSION.SDK_INT;
            h02 = (i10 >= 36 ? new u0(a2) : i10 >= 35 ? new t0(a2) : i10 >= 34 ? new s0(a2) : i10 >= 31 ? new r0(a2) : i10 >= 30 ? new q0(a2) : i10 >= 29 ? new p0(a2) : new n0(a2)).b();
        } else {
            h02 = null;
        }
        this.f13156b = h02;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z5;
        if (!view.isLaidOut()) {
            this.f13156b = H0.g(view, windowInsets);
            return C0760h0.j(view, windowInsets);
        }
        H0 g8 = H0.g(view, windowInsets);
        E0 e02 = g8.f13098a;
        if (this.f13156b == null) {
            WeakHashMap weakHashMap = W.f13115a;
            this.f13156b = O.a(view);
        }
        if (this.f13156b == null) {
            this.f13156b = g8;
            return C0760h0.j(view, windowInsets);
        }
        AbstractC0752d0 k10 = C0760h0.k(view);
        if (k10 != null && Objects.equals((H0) k10.f13137b, g8)) {
            return C0760h0.j(view, windowInsets);
        }
        int[] iArr2 = new int[1];
        int[] iArr3 = new int[1];
        H0 h02 = this.f13156b;
        int i10 = 1;
        while (i10 <= 512) {
            I1.b i11 = e02.i(i10);
            I1.b i12 = h02.f13098a.i(i10);
            int i13 = i11.f6917a;
            int i14 = i11.f6920d;
            int i15 = i11.f6919c;
            int i16 = i11.f6918b;
            int i17 = i12.f6917a;
            int i18 = i12.f6920d;
            int i19 = i12.f6919c;
            int i20 = i12.f6918b;
            if (i13 > i17 || i16 > i20 || i15 > i19 || i14 > i18) {
                iArr = iArr2;
                z5 = true;
            } else {
                iArr = iArr2;
                z5 = false;
            }
            if (z5 != (i13 < i17 || i16 < i20 || i15 < i19 || i14 < i18)) {
                if (z5) {
                    iArr[0] = iArr[0] | i10;
                } else {
                    iArr3[0] = iArr3[0] | i10;
                }
            }
            i10 <<= 1;
            iArr2 = iArr;
        }
        int i21 = iArr2[0];
        int i22 = iArr3[0];
        int i23 = i21 | i22;
        if (i23 == 0) {
            this.f13156b = g8;
            return C0760h0.j(view, windowInsets);
        }
        H0 h03 = this.f13156b;
        m0 m0Var = new m0(i23, (i21 & 8) != 0 ? C0760h0.f13165e : (i22 & 8) != 0 ? C0760h0.f13166f : (i21 & 519) != 0 ? C0760h0.f13167g : (i22 & 519) != 0 ? C0760h0.f13168h : null, (i23 & 8) != 0 ? 160L : 250L);
        m0Var.f13183a.e(BitmapDescriptorFactory.HUE_RED);
        ValueAnimator duration = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f).setDuration(m0Var.f13183a.b());
        I1.b i24 = e02.i(i23);
        I1.b i25 = h03.f13098a.i(i23);
        int min = Math.min(i24.f6917a, i25.f6917a);
        int i26 = i24.f6918b;
        int i27 = i25.f6918b;
        int min2 = Math.min(i26, i27);
        int i28 = i24.f6919c;
        int i29 = i25.f6919c;
        int min3 = Math.min(i28, i29);
        int i30 = i24.f6920d;
        int i31 = i25.f6920d;
        io.sentry.internal.debugmeta.b bVar = new io.sentry.internal.debugmeta.b(21, I1.b.c(min, min2, min3, Math.min(i30, i31)), I1.b.c(Math.max(i24.f6917a, i25.f6917a), Math.max(i26, i27), Math.max(i28, i29), Math.max(i30, i31)));
        C0760h0.g(view, m0Var, g8, false);
        duration.addUpdateListener(new C0754e0(m0Var, g8, h03, i23, view));
        duration.addListener(new C0746a0(1, view, m0Var));
        ViewTreeObserverOnPreDrawListenerC0781z.a(view, new RunnableC0756f0(view, m0Var, bVar, duration, 0));
        this.f13156b = g8;
        return C0760h0.j(view, windowInsets);
    }
}

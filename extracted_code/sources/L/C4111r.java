package l;

import R1.H0;
import R1.InterfaceC0779x;
import R1.O;
import R1.W;
import R1.n0;
import R1.p0;
import R1.q0;
import R1.r0;
import R1.s0;
import R1.t0;
import R1.u0;
import R1.v0;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.InterfaceC1237k0;
import androidx.appcompat.widget.o1;
import androidx.appcompat.widget.p1;
import com.talabat.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* renamed from: l.r, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4111r implements InterfaceC0779x, InterfaceC1237k0, q.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51129a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LayoutInflaterFactory2C4082A f51130b;

    public /* synthetic */ C4111r(LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A, int i10) {
        this.f51129a = i10;
        this.f51130b = layoutInflaterFactory2C4082A;
    }

    @Override // R1.InterfaceC0779x
    public H0 C(H0 h02, View view) {
        int i10;
        boolean z5;
        boolean z6;
        boolean z10;
        H0 h03 = h02;
        int d7 = h03.d();
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = this.f51130b;
        Context context = layoutInflaterFactory2C4082A.f50993k;
        int d8 = h03.d();
        ActionBarContextView actionBarContextView = layoutInflaterFactory2C4082A.f51001v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            i10 = 0;
            z5 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutInflaterFactory2C4082A.f51001v.getLayoutParams();
            if (layoutInflaterFactory2C4082A.f51001v.isShown()) {
                if (layoutInflaterFactory2C4082A.f50981R0 == null) {
                    layoutInflaterFactory2C4082A.f50981R0 = new Rect();
                    layoutInflaterFactory2C4082A.f50983S0 = new Rect();
                }
                Rect rect = layoutInflaterFactory2C4082A.f50981R0;
                Rect rect2 = layoutInflaterFactory2C4082A.f50983S0;
                rect.set(h03.b(), h03.d(), h03.c(), h03.a());
                ViewGroup viewGroup = layoutInflaterFactory2C4082A.f50960A;
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean z11 = p1.f20581a;
                    o1.a(viewGroup, rect, rect2);
                } else {
                    if (!p1.f20581a) {
                        p1.f20581a = true;
                        try {
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                            p1.f20582b = declaredMethod;
                            if (!declaredMethod.isAccessible()) {
                                p1.f20582b.setAccessible(true);
                            }
                        } catch (NoSuchMethodException unused) {
                        }
                    }
                    Method method = p1.f20582b;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, rect, rect2);
                        } catch (Exception unused2) {
                        }
                    }
                }
                int i11 = rect.top;
                int i12 = rect.left;
                int i13 = rect.right;
                ViewGroup viewGroup2 = layoutInflaterFactory2C4082A.f50960A;
                WeakHashMap weakHashMap = W.f13115a;
                H0 a2 = O.a(viewGroup2);
                int b7 = a2 == null ? 0 : a2.b();
                int c2 = a2 == null ? 0 : a2.c();
                if (marginLayoutParams.topMargin == i11 && marginLayoutParams.leftMargin == i12 && marginLayoutParams.rightMargin == i13) {
                    z10 = false;
                } else {
                    marginLayoutParams.topMargin = i11;
                    marginLayoutParams.leftMargin = i12;
                    marginLayoutParams.rightMargin = i13;
                    z10 = true;
                }
                if (i11 <= 0 || layoutInflaterFactory2C4082A.f50962C != null) {
                    View view2 = layoutInflaterFactory2C4082A.f50962C;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i14 = marginLayoutParams2.height;
                        int i15 = marginLayoutParams.topMargin;
                        if (i14 != i15 || marginLayoutParams2.leftMargin != b7 || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i15;
                            marginLayoutParams2.leftMargin = b7;
                            marginLayoutParams2.rightMargin = c2;
                            layoutInflaterFactory2C4082A.f50962C.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    layoutInflaterFactory2C4082A.f50962C = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b7;
                    layoutParams.rightMargin = c2;
                    layoutInflaterFactory2C4082A.f50960A.addView(layoutInflaterFactory2C4082A.f50962C, -1, layoutParams);
                }
                View view4 = layoutInflaterFactory2C4082A.f50962C;
                boolean z12 = view4 != null;
                if (z12 && view4.getVisibility() != 0) {
                    View view5 = layoutInflaterFactory2C4082A.f50962C;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!layoutInflaterFactory2C4082A.f50967H && z12) {
                    d8 = 0;
                }
                z6 = z10;
                z5 = z12;
                i10 = 0;
            } else {
                i10 = 0;
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                    z5 = false;
                    z6 = true;
                } else {
                    z5 = false;
                    z6 = false;
                }
            }
            if (z6) {
                layoutInflaterFactory2C4082A.f51001v.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = layoutInflaterFactory2C4082A.f50962C;
        if (view6 != null) {
            view6.setVisibility(z5 ? i10 : 8);
        }
        if (d7 != d8) {
            int b8 = h03.b();
            int c4 = h03.c();
            int a10 = h03.a();
            int i16 = Build.VERSION.SDK_INT;
            v0 u0Var = i16 >= 36 ? new u0(h03) : i16 >= 35 ? new t0(h03) : i16 >= 34 ? new s0(h03) : i16 >= 31 ? new r0(h03) : i16 >= 30 ? new q0(h03) : i16 >= 29 ? new p0(h03) : new n0(h03);
            u0Var.h(I1.b.c(b8, d8, c4, a10));
            h03 = u0Var.b();
        }
        WeakHashMap weakHashMap2 = W.f13115a;
        WindowInsets f6 = h03.f();
        if (f6 == null) {
            return h03;
        }
        WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(f6);
        return !onApplyWindowInsets.equals(f6) ? H0.g(view, onApplyWindowInsets) : h03;
    }

    @Override // q.v
    public void c(q.k kVar, boolean z5) {
        C4119z c4119z;
        switch (this.f51129a) {
            case 2:
                this.f51130b.r(kVar);
                break;
            default:
                q.k k10 = kVar.k();
                int i10 = 0;
                boolean z6 = k10 != kVar;
                if (z6) {
                    kVar = k10;
                }
                LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = this.f51130b;
                C4119z[] c4119zArr = layoutInflaterFactory2C4082A.f50971L;
                int length = c4119zArr != null ? c4119zArr.length : 0;
                while (true) {
                    if (i10 >= length) {
                        c4119z = null;
                    } else {
                        c4119z = c4119zArr[i10];
                        if (c4119z == null || c4119z.f51150h != kVar) {
                            i10++;
                        }
                    }
                }
                if (c4119z != null) {
                    if (!z6) {
                        layoutInflaterFactory2C4082A.s(c4119z, z5);
                        break;
                    } else {
                        layoutInflaterFactory2C4082A.q(c4119z.f51143a, c4119z, k10);
                        layoutInflaterFactory2C4082A.s(c4119z, true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // q.v
    public boolean f(q.k kVar) {
        Window.Callback callback;
        switch (this.f51129a) {
            case 2:
                Window.Callback callback2 = this.f51130b.f50994l.getCallback();
                if (callback2 != null) {
                    callback2.onMenuOpened(108, kVar);
                    break;
                }
                break;
            default:
                if (kVar == kVar.k()) {
                    LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = this.f51130b;
                    if (layoutInflaterFactory2C4082A.f50965F && (callback = layoutInflaterFactory2C4082A.f50994l.getCallback()) != null && !layoutInflaterFactory2C4082A.f50978Q) {
                        callback.onMenuOpened(108, kVar);
                        break;
                    }
                }
                break;
        }
        return true;
    }
}

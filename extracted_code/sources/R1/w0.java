package R1;

import C2.AbstractC0226t;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class w0 extends E0 {
    public static boolean n = false;

    /* renamed from: o, reason: collision with root package name */
    public static Method f13213o;

    /* renamed from: p, reason: collision with root package name */
    public static Class f13214p;

    /* renamed from: q, reason: collision with root package name */
    public static Field f13215q;

    /* renamed from: r, reason: collision with root package name */
    public static Field f13216r;

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets f13217c;

    /* renamed from: d, reason: collision with root package name */
    public I1.b[] f13218d;

    /* renamed from: e, reason: collision with root package name */
    public I1.b f13219e;

    /* renamed from: f, reason: collision with root package name */
    public H0 f13220f;

    /* renamed from: g, reason: collision with root package name */
    public I1.b f13221g;

    /* renamed from: h, reason: collision with root package name */
    public int f13222h;

    /* renamed from: i, reason: collision with root package name */
    public C0765k f13223i;

    /* renamed from: j, reason: collision with root package name */
    public int f13224j;

    /* renamed from: k, reason: collision with root package name */
    public int f13225k;

    /* renamed from: l, reason: collision with root package name */
    public Rect[][] f13226l;
    public Rect[][] m;

    public w0(H0 h02, WindowInsets windowInsets) {
        super(h02);
        this.f13219e = null;
        this.f13226l = new Rect[10][];
        this.m = new Rect[10][];
        this.f13217c = windowInsets;
    }

    private C0765k D(View view) {
        Display display;
        if (view == null || (display = view.getDisplay()) == null) {
            return null;
        }
        Point point = new Point();
        display.getRealSize(point);
        if (this.f13089a.f13098a.t()) {
            return C0765k.a(point.x, point.y, true, 0, 0, 0, 0);
        }
        A f6 = AbstractC0226t.f(display, 0);
        A f10 = AbstractC0226t.f(display, 1);
        A f11 = AbstractC0226t.f(display, 2);
        A f12 = AbstractC0226t.f(display, 3);
        return C0765k.a(point.x, point.y, false, f6 != null ? f6.a() : 0, f10 != null ? f10.a() : 0, f11 != null ? f11.a() : 0, f12 != null ? f12.a() : 0);
    }

    private static List<Rect> E(Rect[][] rectArr, int i10) {
        Rect[] rectArr2;
        Rect[] rectArr3 = null;
        for (int i11 = 1; i11 <= 512; i11 <<= 1) {
            if ((i10 & i11) != 0 && (rectArr2 = rectArr[za.f.g0(i11)]) != null) {
                if (rectArr3 == null) {
                    rectArr3 = rectArr2;
                } else {
                    Rect[] rectArr4 = new Rect[rectArr3.length + rectArr2.length];
                    System.arraycopy(rectArr3, 0, rectArr4, 0, rectArr3.length);
                    System.arraycopy(rectArr2, 0, rectArr4, rectArr3.length, rectArr2.length);
                    rectArr3 = rectArr4;
                }
            }
        }
        return rectArr3 == null ? Collections.EMPTY_LIST : Arrays.asList(rectArr3);
    }

    private Rect[] F(I1.b bVar) {
        ArrayList arrayList = new ArrayList();
        int i10 = bVar.f6917a;
        int i11 = bVar.f6920d;
        int i12 = bVar.f6919c;
        int i13 = bVar.f6918b;
        if (i10 != 0) {
            arrayList.add(new Rect(0, 0, bVar.f6917a, this.f13224j));
        }
        if (i13 != 0) {
            arrayList.add(new Rect(0, 0, this.f13225k, i13));
        }
        if (i12 != 0) {
            int i14 = this.f13225k;
            arrayList.add(new Rect(i14 - i12, 0, i14, this.f13224j));
        }
        if (i11 != 0) {
            int i15 = this.f13224j;
            arrayList.add(new Rect(0, i15 - i11, this.f13225k, i15));
        }
        return (Rect[]) arrayList.toArray(new Rect[arrayList.size()]);
    }

    private I1.b G(int i10, boolean z5) {
        I1.b bVar = I1.b.f6916e;
        for (int i11 = 1; i11 <= 512; i11 <<= 1) {
            if ((i10 & i11) != 0) {
                bVar = I1.b.a(bVar, H(i11, z5));
            }
        }
        return bVar;
    }

    private I1.b I() {
        H0 h02 = this.f13220f;
        return h02 != null ? h02.f13098a.l() : I1.b.f6916e;
    }

    private I1.b J(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!n) {
            L();
        }
        Method method = f13213o;
        if (method != null && f13214p != null && f13215q != null) {
            try {
                Object invoke = method.invoke(view, null);
                if (invoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) f13215q.get(f13216r.get(invoke));
                if (rect != null) {
                    return I1.b.c(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e10) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
            }
        }
        return null;
    }

    private static void L() {
        try {
            f13213o = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f13214p = cls;
            f13215q = cls.getDeclaredField("mVisibleInsets");
            f13216r = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f13215q.setAccessible(true);
            f13216r.setAccessible(true);
        } catch (ReflectiveOperationException e10) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e10.getMessage(), e10);
        }
        n = true;
    }

    public static boolean M(int i10, int i11) {
        return (i10 & 6) == (i11 & 6);
    }

    @Override // R1.E0
    public void A(int i10) {
        this.f13222h = i10;
    }

    @Override // R1.E0
    public void B(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.f13226l = (Rect[][]) rectArr.clone();
    }

    @Override // R1.E0
    public void C(Rect[][] rectArr) {
        Objects.requireNonNull(rectArr);
        this.m = (Rect[][]) rectArr.clone();
    }

    public I1.b H(int i10, boolean z5) {
        I1.b l10;
        int i11;
        I1.b bVar = I1.b.f6916e;
        if (i10 == 1) {
            return z5 ? I1.b.c(0, Math.max(I().f6918b, n().f6918b), 0, 0) : (this.f13222h & 4) != 0 ? bVar : I1.b.c(0, n().f6918b, 0, 0);
        }
        if (i10 == 2) {
            if (z5) {
                I1.b I10 = I();
                I1.b l11 = l();
                return I1.b.c(Math.max(I10.f6917a, l11.f6917a), 0, Math.max(I10.f6919c, l11.f6919c), Math.max(I10.f6920d, l11.f6920d));
            }
            if ((this.f13222h & 2) != 0) {
                return bVar;
            }
            I1.b n3 = n();
            H0 h02 = this.f13220f;
            l10 = h02 != null ? h02.f13098a.l() : null;
            int i12 = n3.f6920d;
            if (l10 != null) {
                i12 = Math.min(i12, l10.f6920d);
            }
            return I1.b.c(n3.f6917a, 0, n3.f6919c, i12);
        }
        if (i10 != 8) {
            if (i10 == 16) {
                return m();
            }
            if (i10 == 32) {
                return k();
            }
            if (i10 == 64) {
                return o();
            }
            if (i10 != 128) {
                return bVar;
            }
            H0 h03 = this.f13220f;
            C0761i h6 = h03 != null ? h03.f13098a.h() : h();
            return h6 != null ? I1.b.c(h6.b(), h6.d(), h6.c(), h6.a()) : bVar;
        }
        I1.b[] bVarArr = this.f13218d;
        l10 = bVarArr != null ? bVarArr[za.f.g0(8)] : null;
        if (l10 != null) {
            return l10;
        }
        I1.b n10 = n();
        I1.b I11 = I();
        int i13 = n10.f6920d;
        if (i13 > I11.f6920d) {
            return I1.b.c(0, 0, 0, i13);
        }
        I1.b bVar2 = this.f13221g;
        return (bVar2 == null || bVar2.equals(bVar) || (i11 = this.f13221g.f6920d) <= I11.f6920d) ? bVar : I1.b.c(0, 0, 0, i11);
    }

    public boolean K(int i10) {
        if (i10 != 1 && i10 != 2) {
            if (i10 == 4) {
                return false;
            }
            if (i10 != 8 && i10 != 128) {
                return true;
            }
        }
        return !H(i10, false).equals(I1.b.f6916e);
    }

    @Override // R1.E0
    public void d(View view) {
        this.f13225k = view.getWidth();
        this.f13224j = view.getHeight();
        I1.b J10 = J(view);
        if (J10 == null) {
            J10 = I1.b.f6916e;
        }
        x(J10);
    }

    @Override // R1.E0
    public void e(H0 h02) {
        h02.f13098a.y(this.f13220f);
        I1.b bVar = this.f13221g;
        E0 e02 = h02.f13098a;
        e02.x(bVar);
        e02.A(this.f13222h);
        e02.v(this.f13223i);
        e02.B(this.f13226l);
        e02.C(this.m);
    }

    @Override // R1.E0
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return Objects.equals(this.f13221g, w0Var.f13221g) && M(this.f13222h, w0Var.f13222h);
    }

    @Override // R1.E0
    public List<Rect> f(int i10) {
        return E(this.f13226l, i10);
    }

    @Override // R1.E0
    public List<Rect> g(int i10) {
        return E(this.m, i10);
    }

    @Override // R1.E0
    public I1.b i(int i10) {
        return G(i10, false);
    }

    @Override // R1.E0
    public I1.b j(int i10) {
        return G(i10, true);
    }

    @Override // R1.E0
    public final I1.b n() {
        if (this.f13219e == null) {
            WindowInsets windowInsets = this.f13217c;
            this.f13219e = I1.b.c(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f13219e;
    }

    @Override // R1.E0
    public void p(View view) {
        this.f13223i = D(view);
    }

    @Override // R1.E0
    public void q() {
        for (int i10 = 1; i10 <= 512; i10 <<= 1) {
            int g02 = za.f.g0(i10);
            this.f13226l[g02] = F(i(i10));
            if (i10 != 8) {
                this.m[g02] = F(j(i10));
            }
        }
    }

    @Override // R1.E0
    public H0 r(int i10, int i11, int i12, int i13) {
        H0 g8 = H0.g(null, this.f13217c);
        int i14 = Build.VERSION.SDK_INT;
        v0 u0Var = i14 >= 36 ? new u0(g8) : i14 >= 35 ? new t0(g8) : i14 >= 34 ? new s0(g8) : i14 >= 31 ? new r0(g8) : i14 >= 30 ? new q0(g8) : i14 >= 29 ? new p0(g8) : new n0(g8);
        u0Var.h(H0.e(n(), i10, i11, i12, i13));
        u0Var.f(H0.e(l(), i10, i11, i12, i13));
        return u0Var.b();
    }

    @Override // R1.E0
    public boolean t() {
        return this.f13217c.isRound();
    }

    @Override // R1.E0
    public boolean u(int i10) {
        for (int i11 = 1; i11 <= 512; i11 <<= 1) {
            if ((i10 & i11) != 0 && !K(i11)) {
                return false;
            }
        }
        return true;
    }

    @Override // R1.E0
    public void v(C0765k c0765k) {
        this.f13223i = c0765k;
    }

    @Override // R1.E0
    public void w(I1.b[] bVarArr) {
        this.f13218d = bVarArr;
    }

    @Override // R1.E0
    public void x(I1.b bVar) {
        this.f13221g = bVar;
    }

    @Override // R1.E0
    public void y(H0 h02) {
        this.f13220f = h02;
    }

    public w0(H0 h02, w0 w0Var) {
        this(h02, new WindowInsets(w0Var.f13217c));
    }
}

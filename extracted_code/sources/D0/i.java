package D0;

import A.P;
import A0.AbstractC0058b;
import A0.AbstractC0060d;
import A0.C0059c;
import A0.C0070n;
import A0.C0075t;
import A0.C0076u;
import A0.InterfaceC0074s;
import A0.M;
import C2.AbstractC0226t;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import q1.InterfaceC4633e;
import q1.r;
import q1.t;

/* loaded from: classes3.dex */
public final class i implements e {

    /* renamed from: x, reason: collision with root package name */
    public static final h f3119x = new h();

    /* renamed from: b, reason: collision with root package name */
    public final E0.a f3120b;

    /* renamed from: c, reason: collision with root package name */
    public final C0075t f3121c;

    /* renamed from: d, reason: collision with root package name */
    public final n f3122d;

    /* renamed from: e, reason: collision with root package name */
    public final Resources f3123e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f3124f;

    /* renamed from: g, reason: collision with root package name */
    public Paint f3125g;

    /* renamed from: h, reason: collision with root package name */
    public int f3126h;

    /* renamed from: i, reason: collision with root package name */
    public int f3127i;

    /* renamed from: j, reason: collision with root package name */
    public long f3128j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f3129k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f3130l;
    public boolean m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f3131o;

    /* renamed from: p, reason: collision with root package name */
    public float f3132p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3133q;

    /* renamed from: r, reason: collision with root package name */
    public float f3134r;

    /* renamed from: s, reason: collision with root package name */
    public float f3135s;

    /* renamed from: t, reason: collision with root package name */
    public float f3136t;
    public long u;

    /* renamed from: v, reason: collision with root package name */
    public long f3137v;

    /* renamed from: w, reason: collision with root package name */
    public float f3138w;

    public i(E0.a aVar) {
        C0075t c0075t = new C0075t();
        C0.b bVar = new C0.b();
        this.f3120b = aVar;
        this.f3121c = c0075t;
        n nVar = new n(aVar, c0075t, bVar);
        this.f3122d = nVar;
        this.f3123e = aVar.getResources();
        this.f3124f = new Rect();
        aVar.addView(nVar);
        nVar.setClipBounds(null);
        this.f3128j = 0L;
        View.generateViewId();
        this.n = 3;
        this.f3131o = 0;
        this.f3132p = 1.0f;
        this.f3134r = 1.0f;
        this.f3135s = 1.0f;
        long j10 = C0076u.f320b;
        this.u = j10;
        this.f3137v = j10;
    }

    @Override // D0.e
    public final void A(float f6) {
        this.f3138w = f6;
        this.f3122d.setRotation(f6);
    }

    @Override // D0.e
    public final void B(Outline outline, long j10) {
        n nVar = this.f3122d;
        nVar.f3145e = outline;
        nVar.invalidateOutline();
        if ((this.m || nVar.getClipToOutline()) && outline != null) {
            nVar.setClipToOutline(true);
            if (this.m) {
                this.m = false;
                this.f3129k = true;
            }
        }
        this.f3130l = outline != null;
    }

    @Override // D0.e
    public final void C(float f6) {
        this.f3135s = f6;
        this.f3122d.setScaleY(f6);
    }

    @Override // D0.e
    public final void D(long j10) {
        long j11 = 9223372034707292159L & j10;
        n nVar = this.f3122d;
        if (j11 != 9205357640488583168L) {
            this.f3133q = false;
            nVar.setPivotX(Float.intBitsToFloat((int) (j10 >> 32)));
            nVar.setPivotY(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                o.v(nVar);
                return;
            }
            this.f3133q = true;
            nVar.setPivotX(((int) (this.f3128j >> 32)) / 2.0f);
            nVar.setPivotY(((int) (this.f3128j & 4294967295L)) / 2.0f);
        }
    }

    @Override // D0.e
    public final float E() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // D0.e
    public final void F() {
        this.f3122d.setTranslationY(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // D0.e
    public final float G() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // D0.e
    public final void H() {
        this.f3122d.setTranslationX(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // D0.e
    public final float I() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // D0.e
    public final void J(int i10) {
        this.f3131o = i10;
        N();
    }

    @Override // D0.e
    public final float K() {
        return this.f3136t;
    }

    @Override // D0.e
    public final float L() {
        return this.f3135s;
    }

    public final void M(int i10) {
        n nVar = this.f3122d;
        boolean z5 = true;
        if (i10 == 1) {
            nVar.setLayerType(2, this.f3125g);
        } else if (i10 == 2) {
            nVar.setLayerType(0, this.f3125g);
            z5 = false;
        } else {
            nVar.setLayerType(0, this.f3125g);
        }
        nVar.setCanUseCompositingLayer$ui_graphics_release(z5);
    }

    public final void N() {
        int i10 = this.f3131o;
        if (i10 != 1 && this.n == 3) {
            M(i10);
        } else {
            M(1);
        }
    }

    @Override // D0.e
    public final void a(InterfaceC0074s interfaceC0074s) {
        Rect rect;
        boolean z5 = this.f3129k;
        n nVar = this.f3122d;
        if (z5) {
            if ((this.m || nVar.getClipToOutline()) && !this.f3130l) {
                rect = this.f3124f;
                rect.left = 0;
                rect.top = 0;
                rect.right = nVar.getWidth();
                rect.bottom = nVar.getHeight();
            } else {
                rect = null;
            }
            nVar.setClipBounds(rect);
        }
        if (AbstractC0060d.a(interfaceC0074s).isHardwareAccelerated()) {
            this.f3120b.a(interfaceC0074s, nVar, nVar.getDrawingTime());
        }
    }

    @Override // D0.e
    public final void b(int i10) {
        this.n = i10;
        Paint paint = this.f3125g;
        if (paint == null) {
            paint = new Paint();
            this.f3125g = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(AbstractC0058b.e(i10)));
        N();
    }

    @Override // D0.e
    public final void c() {
        this.f3120b.removeViewInLayout(this.f3122d);
    }

    @Override // D0.e
    public final int d() {
        return this.f3131o;
    }

    @Override // D0.e
    public final C0070n e() {
        return null;
    }

    @Override // D0.e
    public final void f(int i10, int i11, long j10) {
        boolean a2 = r.a(this.f3128j, j10);
        n nVar = this.f3122d;
        if (a2) {
            int i12 = this.f3126h;
            if (i12 != i10) {
                nVar.offsetLeftAndRight(i10 - i12);
            }
            int i13 = this.f3127i;
            if (i13 != i11) {
                nVar.offsetTopAndBottom(i11 - i13);
            }
        } else {
            if (this.m || nVar.getClipToOutline()) {
                this.f3129k = true;
            }
            int i14 = (int) (j10 >> 32);
            int i15 = (int) (4294967295L & j10);
            nVar.layout(i10, i11, i10 + i14, i11 + i15);
            this.f3128j = j10;
            if (this.f3133q) {
                nVar.setPivotX(i14 / 2.0f);
                nVar.setPivotY(i15 / 2.0f);
            }
        }
        this.f3126h = i10;
        this.f3127i = i11;
    }

    @Override // D0.e
    public final float g() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // D0.e
    public final float getAlpha() {
        return this.f3132p;
    }

    @Override // D0.e
    public final float i() {
        return this.f3138w;
    }

    @Override // D0.e
    public final long j() {
        return this.u;
    }

    @Override // D0.e
    public final void k() {
        this.f3122d.setRotationX(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // D0.e
    public final void l() {
        this.f3122d.setRotationY(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // D0.e
    public final long m() {
        return this.f3137v;
    }

    @Override // D0.e
    public final void n(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.u = j10;
            o.D(this.f3122d, M.y(j10));
        }
    }

    @Override // D0.e
    public final void o() {
        Paint paint = this.f3125g;
        if (paint == null) {
            paint = new Paint();
            this.f3125g = paint;
        }
        paint.setColorFilter(null);
        N();
    }

    @Override // D0.e
    public final void p(float f6) {
        this.f3134r = f6;
        this.f3122d.setScaleX(f6);
    }

    @Override // D0.e
    public final float q() {
        return this.f3122d.getCameraDistance() / this.f3123e.getDisplayMetrics().densityDpi;
    }

    @Override // D0.e
    public final void r(boolean z5) {
        boolean z6 = false;
        this.m = z5 && !this.f3130l;
        this.f3129k = true;
        if (z5 && this.f3130l) {
            z6 = true;
        }
        this.f3122d.setClipToOutline(z6);
    }

    @Override // D0.e
    public final void s(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3137v = j10;
            o.E(this.f3122d, M.y(j10));
        }
    }

    @Override // D0.e
    public final void setAlpha(float f6) {
        this.f3132p = f6;
        this.f3122d.setAlpha(f6);
    }

    @Override // D0.e
    public final Matrix t() {
        return this.f3122d.getMatrix();
    }

    @Override // D0.e
    public final void u(float f6) {
        this.f3122d.setCameraDistance(f6 * this.f3123e.getDisplayMetrics().densityDpi);
    }

    @Override // D0.e
    public final int v() {
        return this.n;
    }

    @Override // D0.e
    public final void w(InterfaceC4633e interfaceC4633e, t tVar, c cVar, P p10) {
        n nVar = this.f3122d;
        ViewParent parent = nVar.getParent();
        E0.a aVar = this.f3120b;
        if (parent == null) {
            aVar.addView(nVar);
        }
        nVar.f3147g = interfaceC4633e;
        nVar.f3148h = tVar;
        nVar.f3149i = p10;
        nVar.f3150j = cVar;
        if (nVar.isAttachedToWindow()) {
            nVar.setVisibility(4);
            nVar.setVisibility(0);
            try {
                C0075t c0075t = this.f3121c;
                h hVar = f3119x;
                C0059c c0059c = c0075t.f319a;
                Canvas canvas = c0059c.f286a;
                c0059c.f286a = hVar;
                aVar.a(c0059c, nVar, nVar.getDrawingTime());
                c0075t.f319a.f286a = canvas;
            } catch (ClassCastException unused) {
            }
        }
    }

    @Override // D0.e
    public final float x() {
        return this.f3134r;
    }

    @Override // D0.e
    public final void y(float f6) {
        this.f3136t = f6;
        this.f3122d.setElevation(f6);
    }

    @Override // D0.e
    public final void z() {
        if (Build.VERSION.SDK_INT >= 31) {
            AbstractC0226t.n(this.f3122d);
        }
    }
}

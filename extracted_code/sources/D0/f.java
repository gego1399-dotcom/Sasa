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
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.view.DisplayListCanvas;
import android.view.RenderNode;
import androidx.compose.ui.platform.AndroidComposeView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;
import q1.r;
import q1.s;
import q1.t;

/* loaded from: classes3.dex */
public final class f implements e {

    /* renamed from: x, reason: collision with root package name */
    public static final AtomicBoolean f3082x = new AtomicBoolean(true);

    /* renamed from: b, reason: collision with root package name */
    public final C0075t f3083b;

    /* renamed from: c, reason: collision with root package name */
    public final C0.b f3084c;

    /* renamed from: d, reason: collision with root package name */
    public final RenderNode f3085d;

    /* renamed from: e, reason: collision with root package name */
    public long f3086e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f3087f;

    /* renamed from: g, reason: collision with root package name */
    public Matrix f3088g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f3089h;

    /* renamed from: i, reason: collision with root package name */
    public long f3090i;

    /* renamed from: j, reason: collision with root package name */
    public int f3091j;

    /* renamed from: k, reason: collision with root package name */
    public int f3092k;

    /* renamed from: l, reason: collision with root package name */
    public float f3093l;
    public boolean m;
    public float n;

    /* renamed from: o, reason: collision with root package name */
    public float f3094o;

    /* renamed from: p, reason: collision with root package name */
    public float f3095p;

    /* renamed from: q, reason: collision with root package name */
    public long f3096q;

    /* renamed from: r, reason: collision with root package name */
    public long f3097r;

    /* renamed from: s, reason: collision with root package name */
    public float f3098s;

    /* renamed from: t, reason: collision with root package name */
    public float f3099t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f3100v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f3101w;

    public f(AndroidComposeView androidComposeView, C0075t c0075t, C0.b bVar) {
        this.f3083b = c0075t;
        this.f3084c = bVar;
        RenderNode create = RenderNode.create("Compose", androidComposeView);
        this.f3085d = create;
        this.f3086e = 0L;
        this.f3090i = 0L;
        if (f3082x.getAndSet(false)) {
            create.setScaleX(create.getScaleX());
            create.setScaleY(create.getScaleY());
            create.setTranslationX(create.getTranslationX());
            create.setTranslationY(create.getTranslationY());
            create.setElevation(create.getElevation());
            create.setRotation(create.getRotation());
            create.setRotationX(create.getRotationX());
            create.setRotationY(create.getRotationY());
            create.setCameraDistance(create.getCameraDistance());
            create.setPivotX(create.getPivotX());
            create.setPivotY(create.getPivotY());
            create.setClipToOutline(create.getClipToOutline());
            create.setClipToBounds(false);
            create.setAlpha(create.getAlpha());
            create.isValid();
            create.setLeftTopRightBottom(0, 0, 0, 0);
            create.offsetLeftAndRight(0);
            create.offsetTopAndBottom(0);
            if (Build.VERSION.SDK_INT >= 28) {
                l.c(create, l.a(create));
                l.d(create, l.b(create));
            }
            k.a(create);
            create.setLayerType(0);
            create.setHasOverlappingRendering(create.hasOverlappingRendering());
        }
        create.setClipToBounds(false);
        N(0);
        this.f3091j = 0;
        this.f3092k = 3;
        this.f3093l = 1.0f;
        this.n = 1.0f;
        this.f3094o = 1.0f;
        long j10 = C0076u.f320b;
        this.f3096q = j10;
        this.f3097r = j10;
        this.f3099t = 8.0f;
    }

    @Override // D0.e
    public final void A(float f6) {
        this.f3098s = f6;
        this.f3085d.setRotation(f6);
    }

    @Override // D0.e
    public final void B(Outline outline, long j10) {
        this.f3090i = j10;
        this.f3085d.setOutline(outline);
        this.f3089h = outline != null;
        M();
    }

    @Override // D0.e
    public final void C(float f6) {
        this.f3094o = f6;
        this.f3085d.setScaleY(f6);
    }

    @Override // D0.e
    public final void D(long j10) {
        if ((9223372034707292159L & j10) == 9205357640488583168L) {
            this.m = true;
            this.f3085d.setPivotX(((int) (this.f3086e >> 32)) / 2.0f);
            this.f3085d.setPivotY(((int) (4294967295L & this.f3086e)) / 2.0f);
        } else {
            this.m = false;
            this.f3085d.setPivotX(Float.intBitsToFloat((int) (j10 >> 32)));
            this.f3085d.setPivotY(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        }
    }

    @Override // D0.e
    public final float E() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // D0.e
    public final void F() {
        this.f3085d.setTranslationY(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // D0.e
    public final float G() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // D0.e
    public final void H() {
        this.f3085d.setTranslationX(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // D0.e
    public final float I() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // D0.e
    public final void J(int i10) {
        this.f3091j = i10;
        O();
    }

    @Override // D0.e
    public final float K() {
        return this.f3095p;
    }

    @Override // D0.e
    public final float L() {
        return this.f3094o;
    }

    public final void M() {
        boolean z5 = this.u;
        boolean z6 = false;
        boolean z10 = z5 && !this.f3089h;
        if (z5 && this.f3089h) {
            z6 = true;
        }
        if (z10 != this.f3100v) {
            this.f3100v = z10;
            this.f3085d.setClipToBounds(z10);
        }
        if (z6 != this.f3101w) {
            this.f3101w = z6;
            this.f3085d.setClipToOutline(z6);
        }
    }

    public final void N(int i10) {
        RenderNode renderNode = this.f3085d;
        if (i10 == 1) {
            renderNode.setLayerType(2);
            renderNode.setLayerPaint(this.f3087f);
            renderNode.setHasOverlappingRendering(true);
        } else if (i10 == 2) {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f3087f);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setLayerType(0);
            renderNode.setLayerPaint(this.f3087f);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void O() {
        int i10 = this.f3091j;
        if (i10 != 1 && this.f3092k == 3) {
            N(i10);
        } else {
            N(1);
        }
    }

    @Override // D0.e
    public final void a(InterfaceC0074s interfaceC0074s) {
        DisplayListCanvas a2 = AbstractC0060d.a(interfaceC0074s);
        Intrinsics.b(a2, "null cannot be cast to non-null type android.view.DisplayListCanvas");
        a2.drawRenderNode(this.f3085d);
    }

    @Override // D0.e
    public final void b(int i10) {
        if (this.f3092k == i10) {
            return;
        }
        this.f3092k = i10;
        Paint paint = this.f3087f;
        if (paint == null) {
            paint = new Paint();
            this.f3087f = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(AbstractC0058b.e(i10)));
        O();
    }

    @Override // D0.e
    public final void c() {
        k.a(this.f3085d);
    }

    @Override // D0.e
    public final int d() {
        return this.f3091j;
    }

    @Override // D0.e
    public final C0070n e() {
        return null;
    }

    @Override // D0.e
    public final void f(int i10, int i11, long j10) {
        int i12 = (int) (j10 >> 32);
        int i13 = (int) (4294967295L & j10);
        this.f3085d.setLeftTopRightBottom(i10, i11, i10 + i12, i11 + i13);
        if (r.a(this.f3086e, j10)) {
            return;
        }
        if (this.m) {
            this.f3085d.setPivotX(i12 / 2.0f);
            this.f3085d.setPivotY(i13 / 2.0f);
        }
        this.f3086e = j10;
    }

    @Override // D0.e
    public final float g() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // D0.e
    public final float getAlpha() {
        return this.f3093l;
    }

    @Override // D0.e
    public final boolean h() {
        return this.f3085d.isValid();
    }

    @Override // D0.e
    public final float i() {
        return this.f3098s;
    }

    @Override // D0.e
    public final long j() {
        return this.f3096q;
    }

    @Override // D0.e
    public final void k() {
        this.f3085d.setRotationX(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // D0.e
    public final void l() {
        this.f3085d.setRotationY(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // D0.e
    public final long m() {
        return this.f3097r;
    }

    @Override // D0.e
    public final void n(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3096q = j10;
            l.c(this.f3085d, M.y(j10));
        }
    }

    @Override // D0.e
    public final void o() {
        O();
    }

    @Override // D0.e
    public final void p(float f6) {
        this.n = f6;
        this.f3085d.setScaleX(f6);
    }

    @Override // D0.e
    public final float q() {
        return this.f3099t;
    }

    @Override // D0.e
    public final void r(boolean z5) {
        this.u = z5;
        M();
    }

    @Override // D0.e
    public final void s(long j10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f3097r = j10;
            l.d(this.f3085d, M.y(j10));
        }
    }

    @Override // D0.e
    public final void setAlpha(float f6) {
        this.f3093l = f6;
        this.f3085d.setAlpha(f6);
    }

    @Override // D0.e
    public final Matrix t() {
        Matrix matrix = this.f3088g;
        if (matrix == null) {
            matrix = new Matrix();
            this.f3088g = matrix;
        }
        this.f3085d.getMatrix(matrix);
        return matrix;
    }

    @Override // D0.e
    public final void u(float f6) {
        this.f3099t = f6;
        this.f3085d.setCameraDistance(-f6);
    }

    @Override // D0.e
    public final int v() {
        return this.f3092k;
    }

    @Override // D0.e
    public final void w(InterfaceC4633e interfaceC4633e, t tVar, c cVar, P p10) {
        Canvas start = this.f3085d.start(Math.max((int) (this.f3086e >> 32), (int) (this.f3090i >> 32)), Math.max((int) (this.f3086e & 4294967295L), (int) (this.f3090i & 4294967295L)));
        try {
            C0059c c0059c = this.f3083b.f319a;
            Canvas canvas = c0059c.f286a;
            c0059c.f286a = start;
            C0.b bVar = this.f3084c;
            com.google.android.gms.auth.api.signin.internal.i iVar = bVar.f2201b;
            long k10 = s.k(this.f3086e);
            C0.a aVar = ((C0.b) iVar.f28679d).f2200a;
            InterfaceC4633e interfaceC4633e2 = aVar.f2196a;
            t tVar2 = aVar.f2197b;
            InterfaceC0074s v10 = iVar.v();
            long G5 = iVar.G();
            c cVar2 = (c) iVar.f28678c;
            iVar.M(interfaceC4633e);
            iVar.N(tVar);
            iVar.L(c0059c);
            iVar.O(k10);
            iVar.f28678c = cVar;
            c0059c.k();
            try {
                p10.invoke(bVar);
                c0059c.i();
                iVar.M(interfaceC4633e2);
                iVar.N(tVar2);
                iVar.L(v10);
                iVar.O(G5);
                iVar.f28678c = cVar2;
                c0059c.f286a = canvas;
                this.f3085d.end(start);
            } catch (Throwable th2) {
                c0059c.i();
                com.google.android.gms.auth.api.signin.internal.i iVar2 = bVar.f2201b;
                iVar2.M(interfaceC4633e2);
                iVar2.N(tVar2);
                iVar2.L(v10);
                iVar2.O(G5);
                iVar2.f28678c = cVar2;
                throw th2;
            }
        } catch (Throwable th3) {
            this.f3085d.end(start);
            throw th3;
        }
    }

    @Override // D0.e
    public final float x() {
        return this.n;
    }

    @Override // D0.e
    public final void y(float f6) {
        this.f3095p = f6;
        this.f3085d.setElevation(f6);
    }

    @Override // D0.e
    public final void z() {
    }
}

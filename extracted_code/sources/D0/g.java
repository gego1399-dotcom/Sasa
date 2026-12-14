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
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.RecordingCanvas;
import android.graphics.RenderNode;
import android.os.Build;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import q1.InterfaceC4633e;
import q1.s;
import q1.t;

/* loaded from: classes3.dex */
public final class g implements e {

    /* renamed from: b, reason: collision with root package name */
    public final C0075t f3102b;

    /* renamed from: c, reason: collision with root package name */
    public final C0.b f3103c;

    /* renamed from: d, reason: collision with root package name */
    public final RenderNode f3104d;

    /* renamed from: e, reason: collision with root package name */
    public long f3105e;

    /* renamed from: f, reason: collision with root package name */
    public Paint f3106f;

    /* renamed from: g, reason: collision with root package name */
    public Matrix f3107g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f3108h;

    /* renamed from: i, reason: collision with root package name */
    public float f3109i;

    /* renamed from: j, reason: collision with root package name */
    public int f3110j;

    /* renamed from: k, reason: collision with root package name */
    public float f3111k;

    /* renamed from: l, reason: collision with root package name */
    public float f3112l;
    public float m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public long f3113o;

    /* renamed from: p, reason: collision with root package name */
    public float f3114p;

    /* renamed from: q, reason: collision with root package name */
    public float f3115q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f3116r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f3117s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3118t;
    public int u;

    public g() {
        C0075t c0075t = new C0075t();
        C0.b bVar = new C0.b();
        this.f3102b = c0075t;
        this.f3103c = bVar;
        RenderNode renderNode = new RenderNode("graphicsLayer");
        this.f3104d = renderNode;
        this.f3105e = 0L;
        renderNode.setClipToBounds(false);
        N(renderNode, 0);
        this.f3109i = 1.0f;
        this.f3110j = 3;
        this.f3111k = 1.0f;
        this.f3112l = 1.0f;
        long j10 = C0076u.f320b;
        this.n = j10;
        this.f3113o = j10;
        this.f3115q = 8.0f;
        this.u = 0;
    }

    @Override // D0.e
    public final void A(float f6) {
        this.f3114p = f6;
        this.f3104d.setRotationZ(f6);
    }

    @Override // D0.e
    public final void B(Outline outline, long j10) {
        this.f3104d.setOutline(outline);
        this.f3108h = outline != null;
        M();
    }

    @Override // D0.e
    public final void C(float f6) {
        this.f3112l = f6;
        this.f3104d.setScaleY(f6);
    }

    @Override // D0.e
    public final void D(long j10) {
        if ((9223372034707292159L & j10) == 9205357640488583168L) {
            this.f3104d.resetPivot();
        } else {
            this.f3104d.setPivotX(Float.intBitsToFloat((int) (j10 >> 32)));
            this.f3104d.setPivotY(Float.intBitsToFloat((int) (j10 & 4294967295L)));
        }
    }

    @Override // D0.e
    public final float E() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // D0.e
    public final void F() {
        this.f3104d.setTranslationY(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // D0.e
    public final float G() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // D0.e
    public final void H() {
        this.f3104d.setTranslationX(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // D0.e
    public final float I() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // D0.e
    public final void J(int i10) {
        this.u = i10;
        O();
    }

    @Override // D0.e
    public final float K() {
        return this.m;
    }

    @Override // D0.e
    public final float L() {
        return this.f3112l;
    }

    public final void M() {
        boolean z5 = this.f3116r;
        boolean z6 = false;
        boolean z10 = z5 && !this.f3108h;
        if (z5 && this.f3108h) {
            z6 = true;
        }
        if (z10 != this.f3117s) {
            this.f3117s = z10;
            this.f3104d.setClipToBounds(z10);
        }
        if (z6 != this.f3118t) {
            this.f3118t = z6;
            this.f3104d.setClipToOutline(z6);
        }
    }

    public final void N(RenderNode renderNode, int i10) {
        if (i10 == 1) {
            renderNode.setUseCompositingLayer(true, this.f3106f);
            renderNode.setHasOverlappingRendering(true);
        } else if (i10 == 2) {
            renderNode.setUseCompositingLayer(false, this.f3106f);
            renderNode.setHasOverlappingRendering(false);
        } else {
            renderNode.setUseCompositingLayer(false, this.f3106f);
            renderNode.setHasOverlappingRendering(true);
        }
    }

    public final void O() {
        int i10 = this.u;
        if (i10 != 1 && this.f3110j == 3) {
            N(this.f3104d, i10);
        } else {
            N(this.f3104d, 1);
        }
    }

    @Override // D0.e
    public final void a(InterfaceC0074s interfaceC0074s) {
        AbstractC0060d.a(interfaceC0074s).drawRenderNode(this.f3104d);
    }

    @Override // D0.e
    public final void b(int i10) {
        this.f3110j = i10;
        Paint paint = this.f3106f;
        if (paint == null) {
            paint = new Paint();
            this.f3106f = paint;
        }
        paint.setBlendMode(AbstractC0058b.d(i10));
        O();
    }

    @Override // D0.e
    public final void c() {
        this.f3104d.discardDisplayList();
    }

    @Override // D0.e
    public final int d() {
        return this.u;
    }

    @Override // D0.e
    public final C0070n e() {
        return null;
    }

    @Override // D0.e
    public final void f(int i10, int i11, long j10) {
        this.f3104d.setPosition(i10, i11, ((int) (j10 >> 32)) + i10, ((int) (4294967295L & j10)) + i11);
        this.f3105e = s.k(j10);
    }

    @Override // D0.e
    public final float g() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // D0.e
    public final float getAlpha() {
        return this.f3109i;
    }

    @Override // D0.e
    public final boolean h() {
        return this.f3104d.hasDisplayList();
    }

    @Override // D0.e
    public final float i() {
        return this.f3114p;
    }

    @Override // D0.e
    public final long j() {
        return this.n;
    }

    @Override // D0.e
    public final void k() {
        this.f3104d.setRotationX(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // D0.e
    public final void l() {
        this.f3104d.setRotationY(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // D0.e
    public final long m() {
        return this.f3113o;
    }

    @Override // D0.e
    public final void n(long j10) {
        this.n = j10;
        this.f3104d.setAmbientShadowColor(M.y(j10));
    }

    @Override // D0.e
    public final void o() {
        Paint paint = this.f3106f;
        if (paint == null) {
            paint = new Paint();
            this.f3106f = paint;
        }
        paint.setColorFilter(null);
        O();
    }

    @Override // D0.e
    public final void p(float f6) {
        this.f3111k = f6;
        this.f3104d.setScaleX(f6);
    }

    @Override // D0.e
    public final float q() {
        return this.f3115q;
    }

    @Override // D0.e
    public final void r(boolean z5) {
        this.f3116r = z5;
        M();
    }

    @Override // D0.e
    public final void s(long j10) {
        this.f3113o = j10;
        this.f3104d.setSpotShadowColor(M.y(j10));
    }

    @Override // D0.e
    public final void setAlpha(float f6) {
        this.f3109i = f6;
        this.f3104d.setAlpha(f6);
    }

    @Override // D0.e
    public final Matrix t() {
        Matrix matrix = this.f3107g;
        if (matrix == null) {
            matrix = new Matrix();
            this.f3107g = matrix;
        }
        this.f3104d.getMatrix(matrix);
        return matrix;
    }

    @Override // D0.e
    public final void u(float f6) {
        this.f3115q = f6;
        this.f3104d.setCameraDistance(f6);
    }

    @Override // D0.e
    public final int v() {
        return this.f3110j;
    }

    @Override // D0.e
    public final void w(InterfaceC4633e interfaceC4633e, t tVar, c cVar, P p10) {
        C0.b bVar = this.f3103c;
        RecordingCanvas beginRecording = this.f3104d.beginRecording();
        try {
            C0075t c0075t = this.f3102b;
            C0059c c0059c = c0075t.f319a;
            Canvas canvas = c0059c.f286a;
            c0059c.f286a = beginRecording;
            com.google.android.gms.auth.api.signin.internal.i iVar = bVar.f2201b;
            iVar.M(interfaceC4633e);
            iVar.N(tVar);
            iVar.f28678c = cVar;
            iVar.O(this.f3105e);
            iVar.L(c0059c);
            p10.invoke(bVar);
            c0075t.f319a.f286a = canvas;
        } finally {
            this.f3104d.endRecording();
        }
    }

    @Override // D0.e
    public final float x() {
        return this.f3111k;
    }

    @Override // D0.e
    public final void y(float f6) {
        this.m = f6;
        this.f3104d.setElevation(f6);
    }

    @Override // D0.e
    public final void z() {
        if (Build.VERSION.SDK_INT >= 31) {
            AbstractC0226t.m(this.f3104d);
        }
    }
}

package D0;

import A0.C0059c;
import A0.C0075t;
import A0.InterfaceC0074s;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import kotlin.jvm.functions.Function1;
import q1.InterfaceC4633e;
import q1.t;

/* loaded from: classes3.dex */
public final class n extends View {

    /* renamed from: k, reason: collision with root package name */
    public static final m f3140k = new m(0);

    /* renamed from: a, reason: collision with root package name */
    public final E0.a f3141a;

    /* renamed from: b, reason: collision with root package name */
    public final C0075t f3142b;

    /* renamed from: c, reason: collision with root package name */
    public final C0.b f3143c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3144d;

    /* renamed from: e, reason: collision with root package name */
    public Outline f3145e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3146f;

    /* renamed from: g, reason: collision with root package name */
    public InterfaceC4633e f3147g;

    /* renamed from: h, reason: collision with root package name */
    public t f3148h;

    /* renamed from: i, reason: collision with root package name */
    public Function1 f3149i;

    /* renamed from: j, reason: collision with root package name */
    public c f3150j;

    public n(E0.a aVar, C0075t c0075t, C0.b bVar) {
        super(aVar.getContext());
        this.f3141a = aVar;
        this.f3142b = c0075t;
        this.f3143c = bVar;
        setOutlineProvider(f3140k);
        this.f3146f = true;
        this.f3147g = C0.c.f2204a;
        this.f3148h = t.f54259a;
        e.f3081a.getClass();
        this.f3149i = d.f3080b;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        C0075t c0075t = this.f3142b;
        C0059c c0059c = c0075t.f319a;
        Canvas canvas2 = c0059c.f286a;
        c0059c.f286a = canvas;
        InterfaceC4633e interfaceC4633e = this.f3147g;
        t tVar = this.f3148h;
        float width = getWidth();
        float height = getHeight();
        long floatToRawIntBits = (Float.floatToRawIntBits(height) & 4294967295L) | (Float.floatToRawIntBits(width) << 32);
        c cVar = this.f3150j;
        Function1 function1 = this.f3149i;
        C0.b bVar = this.f3143c;
        com.google.android.gms.auth.api.signin.internal.i iVar = bVar.f2201b;
        C0.a aVar = ((C0.b) iVar.f28679d).f2200a;
        InterfaceC4633e interfaceC4633e2 = aVar.f2196a;
        t tVar2 = aVar.f2197b;
        InterfaceC0074s v10 = iVar.v();
        com.google.android.gms.auth.api.signin.internal.i iVar2 = bVar.f2201b;
        long G5 = iVar2.G();
        c cVar2 = (c) iVar2.f28678c;
        iVar2.M(interfaceC4633e);
        iVar2.N(tVar);
        iVar2.L(c0059c);
        iVar2.O(floatToRawIntBits);
        iVar2.f28678c = cVar;
        c0059c.k();
        try {
            function1.invoke(bVar);
            c0059c.i();
            iVar2.M(interfaceC4633e2);
            iVar2.N(tVar2);
            iVar2.L(v10);
            iVar2.O(G5);
            iVar2.f28678c = cVar2;
            c0075t.f319a.f286a = canvas2;
            this.f3144d = false;
        } catch (Throwable th2) {
            c0059c.i();
            iVar2.M(interfaceC4633e2);
            iVar2.N(tVar2);
            iVar2.L(v10);
            iVar2.O(G5);
            iVar2.f28678c = cVar2;
            throw th2;
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    public final boolean getCanUseCompositingLayer$ui_graphics_release() {
        return this.f3146f;
    }

    public final C0075t getCanvasHolder() {
        return this.f3142b;
    }

    public final View getOwnerView() {
        return this.f3141a;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.f3146f;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.f3144d) {
            return;
        }
        this.f3144d = true;
        super.invalidate();
    }

    @Override // android.view.View
    public final void onLayout(boolean z5, int i10, int i11, int i12, int i13) {
    }

    public final void setCanUseCompositingLayer$ui_graphics_release(boolean z5) {
        if (this.f3146f != z5) {
            this.f3146f = z5;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z5) {
        this.f3144d = z5;
    }
}

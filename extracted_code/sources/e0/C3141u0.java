package e0;

import A.C0041j;
import B.C0128c;
import T0.AbstractC0891a;
import android.content.Context;
import android.os.Build;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* renamed from: e0.u0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3141u0 extends AbstractC0891a {

    /* renamed from: i, reason: collision with root package name */
    public final boolean f43759i;

    /* renamed from: j, reason: collision with root package name */
    public final Function0 f43760j;

    /* renamed from: k, reason: collision with root package name */
    public final C0128c f43761k;

    /* renamed from: l, reason: collision with root package name */
    public final dl.G f43762l;
    public final InterfaceC3475b0 m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f43763o;

    public C3141u0(Context context, boolean z5, Function0 function0, C0128c c0128c, dl.G g8) {
        super(context);
        this.f43759i = z5;
        this.f43760j = function0;
        this.f43761k = c0128c;
        this.f43762l = g8;
        this.m = androidx.compose.runtime.d.j(U.f43459a);
    }

    @Override // T0.AbstractC0891a
    public final void a(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(576708319);
        if ((((c3507s.h(this) ? 4 : 2) | i10) & 3) == 2 && c3507s.z()) {
            c3507s.Q();
        } else {
            ((Function2) ((h0.H0) this.m).getValue()).invoke(c3507s, 0);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0041j(i10, 5, this);
        }
    }

    @Override // T0.AbstractC0891a
    public final boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f43763o;
    }

    @Override // T0.AbstractC0891a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        int i10;
        super.onAttachedToWindow();
        if (!this.f43759i || (i10 = Build.VERSION.SDK_INT) < 33) {
            return;
        }
        if (this.n == null) {
            Function0 function0 = this.f43760j;
            this.n = i10 >= 34 ? AbstractC3139t0.a(function0, this.f43761k, this.f43762l) : AbstractC3132p0.a(function0);
        }
        AbstractC3132p0.b(this, this.n);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (Build.VERSION.SDK_INT >= 33) {
            AbstractC3132p0.c(this, this.n);
        }
        this.n = null;
    }
}

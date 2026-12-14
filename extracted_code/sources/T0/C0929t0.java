package T0;

import A.C0041j;
import android.content.Context;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function2;

/* renamed from: T0.t0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0929t0 extends AbstractC0891a {

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC3475b0 f15458i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f15459j;

    public C0929t0(Context context) {
        super(context);
        this.f15458i = androidx.compose.runtime.d.j(null);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // T0.AbstractC0891a
    public final void a(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(420213850);
        int i11 = (c3507s.h(this) ? 4 : 2) | i10;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            Function2 function2 = (Function2) ((h0.H0) this.f15458i).getValue();
            if (function2 == null) {
                c3507s.W(-1238798753);
            } else {
                c3507s.W(98586082);
                function2.invoke(c3507s, 0);
            }
            c3507s.p(false);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0041j(i10, 2, this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return C0929t0.class.getName();
    }

    @Override // T0.AbstractC0891a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f15459j;
    }

    public final void setContent(Function2 function2) {
        this.f15459j = true;
        ((h0.H0) this.f15458i).setValue(function2);
        if (isAttachedToWindow()) {
            c();
        }
    }
}

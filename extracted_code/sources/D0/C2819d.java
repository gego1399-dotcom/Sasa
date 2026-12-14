package d0;

import A.AbstractC0032a;
import A0.C0076u;
import A0.M;
import D.X;
import D.Y;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.android.recaptcha.internal.C2565v3;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: d0.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2819d implements X {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f41552a;

    /* renamed from: b, reason: collision with root package name */
    public final float f41553b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC3475b0 f41554c;

    public C2819d(boolean z5, float f6, InterfaceC3475b0 interfaceC3475b0) {
        this.f41552a = z5;
        this.f41553b = f6;
        this.f41554c = interfaceC3475b0;
    }

    @Override // D.X
    public final Y a(G.j jVar, C3507s c3507s) {
        long j10;
        c3507s.W(988743187);
        C2818c c2818c = (C2818c) c3507s.j(AbstractC2826k.f41573a);
        InterfaceC3475b0 interfaceC3475b0 = this.f41554c;
        if (((C0076u) interfaceC3475b0.getValue()).f328a != 16) {
            c3507s.W(762952444);
            c3507s.p(false);
            j10 = ((C0076u) interfaceC3475b0.getValue()).f328a;
        } else {
            c3507s.W(763010228);
            c2818c.getClass();
            c3507s.W(2042140174);
            j10 = C0076u.f320b;
            M.q(j10);
            c3507s.p(false);
            c3507s.p(false);
        }
        InterfaceC3475b0 l10 = androidx.compose.runtime.d.l(new C0076u(j10), c3507s);
        c2818c.getClass();
        c3507s.W(-1629816343);
        C2820e c2820e = ((double) M.q(C0076u.f320b)) > 0.5d ? AbstractC2826k.f41574b : AbstractC2826k.f41575c;
        c3507s.p(false);
        InterfaceC3475b0 l11 = androidx.compose.runtime.d.l(c2820e, c3507s);
        c3507s.W(331259447);
        ViewGroup b7 = AbstractC2827l.b((View) c3507s.j(AndroidCompositionLocals_androidKt.f21103f));
        boolean f6 = c3507s.f(jVar) | c3507s.f(this) | c3507s.f(b7);
        Object K5 = c3507s.K();
        Object obj = C3498n.f45850a;
        if (f6 || K5 == obj) {
            Object c2816a = new C2816a(this.f41552a, this.f41553b, l10, l11, b7);
            c3507s.g0(c2816a);
            K5 = c2816a;
        }
        C2816a c2816a2 = (C2816a) K5;
        c3507s.p(false);
        boolean f10 = c3507s.f(jVar) | c3507s.h(c2816a2);
        Object K9 = c3507s.K();
        if (f10 || K9 == obj) {
            K9 = new C2565v3(jVar, c2816a2, null, 4);
            c3507s.g0(K9);
        }
        C3474b.g(c2816a2, jVar, (Function2) K9, c3507s);
        c3507s.p(false);
        return c2816a2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2819d)) {
            return false;
        }
        C2819d c2819d = (C2819d) obj;
        return this.f41552a == c2819d.f41552a && q1.i.a(this.f41553b, c2819d.f41553b) && Intrinsics.areEqual(this.f41554c, c2819d.f41554c);
    }

    public final int hashCode() {
        return this.f41554c.hashCode() + AbstractC0032a.c(this.f41553b, Boolean.hashCode(this.f41552a) * 31, 31);
    }
}

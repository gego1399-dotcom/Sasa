package androidx.compose.ui.graphics.vector;

import A.D;
import A.s0;
import A0.C0070n;
import F0.a;
import G0.C0394c;
import G0.G;
import androidx.compose.runtime.d;
import com.google.android.gms.auth.api.signin.internal.i;
import h0.E0;
import h0.H0;
import h0.InterfaceC3475b0;
import kotlin.Metadata;
import q1.t;
import z0.C5367e;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/graphics/vector/VectorPainter;", "LF0/a;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class VectorPainter extends a {

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC3475b0 f20905e = d.j(new C5367e(0));

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC3475b0 f20906f = d.j(Boolean.FALSE);

    /* renamed from: g, reason: collision with root package name */
    public final G f20907g;

    /* renamed from: h, reason: collision with root package name */
    public final E0 f20908h;

    /* renamed from: i, reason: collision with root package name */
    public float f20909i;

    /* renamed from: j, reason: collision with root package name */
    public C0070n f20910j;

    /* renamed from: k, reason: collision with root package name */
    public int f20911k;

    public VectorPainter(C0394c c0394c) {
        G g8 = new G(c0394c);
        g8.f5296f = new D(4, this);
        this.f20907g = g8;
        this.f20908h = d.g(0);
        this.f20909i = 1.0f;
        this.f20911k = -1;
    }

    @Override // F0.a
    public final void a(float f6) {
        this.f20909i = f6;
    }

    @Override // F0.a
    public final void b(C0070n c0070n) {
        this.f20910j = c0070n;
    }

    @Override // F0.a
    public final long d() {
        return ((C5367e) ((H0) this.f20905e).getValue()).f58672a;
    }

    @Override // F0.a
    public final void e(C0.d dVar) {
        C0070n c0070n = this.f20910j;
        G g8 = this.f20907g;
        if (c0070n == null) {
            c0070n = (C0070n) ((H0) g8.f5297g).getValue();
        }
        if (((Boolean) ((H0) this.f20906f).getValue()).booleanValue() && dVar.getLayoutDirection() == t.f54260b) {
            long o02 = dVar.o0();
            i j02 = dVar.j0();
            long G5 = j02.G();
            j02.v().k();
            try {
                ((s0) j02.f28677b).H(-1.0f, 1.0f, o02);
                g8.e(dVar, this.f20909i, c0070n);
            } finally {
                j02.v().i();
                j02.O(G5);
            }
        } else {
            g8.e(dVar, this.f20909i, c0070n);
        }
        this.f20911k = this.f20908h.e();
    }
}

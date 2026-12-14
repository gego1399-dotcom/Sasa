package f;

import Rd.A0;
import V3.C0988s;
import com.shakebugs.shake.internal.V;
import dl.E0;
import dl.G;
import dl.J;
import fl.EnumC3320a;
import fl.i;
import g.C3324a;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: f.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3227c {

    /* renamed from: b, reason: collision with root package name */
    public final C3324a f44254b;

    /* renamed from: c, reason: collision with root package name */
    public final G f44255c;

    /* renamed from: e, reason: collision with root package name */
    public i f44257e;

    /* renamed from: f, reason: collision with root package name */
    public E0 f44258f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f44259g;

    /* renamed from: a, reason: collision with root package name */
    public final C0988s f44253a = new C0988s(2, this);

    /* renamed from: d, reason: collision with root package name */
    public Function2 f44256d = new Rg.f(2, null, 5);

    public C3227c(G g8, C3229e c3229e) {
        this.f44254b = new C3324a(this, c3229e);
        this.f44255c = g8;
    }

    public final boolean a() {
        return this.f44253a.isEnabled() && this.f44254b.f18606d;
    }

    public final void b() {
        i iVar = this.f44257e;
        if (iVar != null) {
            iVar.h(new CancellationException("onBack cancelled"), true);
        }
        E0 e02 = this.f44258f;
        if (e02 != null) {
            e02.b(null);
        }
        this.f44257e = null;
        this.f44258f = null;
        this.f44259g = false;
    }

    public final void c() {
        if (this.f44257e != null && !this.f44259g) {
            b();
        }
        Continuation continuation = null;
        if (this.f44257e == null) {
            this.f44259g = false;
            this.f44257e = A0.a(-2, EnumC3320a.f44789a, null, 4);
            this.f44258f = J.x(this.f44255c, null, null, new V(this, continuation, 7), 3);
        }
        i iVar = this.f44257e;
        if (iVar != null) {
            iVar.g(null);
        }
        this.f44259g = false;
    }

    public final void d() {
        b();
        if (a()) {
            this.f44259g = true;
            this.f44257e = A0.a(-2, EnumC3320a.f44789a, null, 4);
            this.f44258f = J.x(this.f44255c, null, null, new V(this, (Continuation) null, 7), 3);
        }
    }

    public final void e(boolean z5) {
        E0 e02;
        if (!z5 && a() && (e02 = this.f44258f) != null && !e02.i()) {
            b();
        }
        this.f44253a.setEnabled(z5);
        this.f44254b.f(z5);
    }
}

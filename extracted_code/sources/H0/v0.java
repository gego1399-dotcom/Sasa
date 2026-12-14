package h0;

import dl.C3059o0;
import dl.C3064r0;
import dl.InterfaceC3061p0;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import s0.C4761d;

/* loaded from: classes3.dex */
public final class v0 implements dl.G, s0 {

    /* renamed from: d, reason: collision with root package name */
    public static final C3484g f45961d = new C3484g();

    /* renamed from: a, reason: collision with root package name */
    public final Aj.k f45962a;

    /* renamed from: b, reason: collision with root package name */
    public final v0 f45963b = this;

    /* renamed from: c, reason: collision with root package name */
    public volatile Aj.k f45964c;

    public v0(Aj.k kVar) {
        this.f45962a = kVar;
    }

    @Override // h0.s0
    public final void a() {
    }

    public final void b() {
        synchronized (this.f45963b) {
            try {
                Aj.k kVar = this.f45964c;
                if (kVar == null) {
                    this.f45964c = f45961d;
                } else {
                    dl.J.g(kVar, new K());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // dl.G
    public final Aj.k getCoroutineContext() {
        Aj.k kVar;
        Aj.k kVar2 = this.f45964c;
        if (kVar2 == null || kVar2 == f45961d) {
            C4761d c4761d = (C4761d) this.f45962a.get(C4761d.f54718b);
            Aj.k u0Var = c4761d != null ? new u0(c4761d, this) : Aj.l.f841a;
            synchronized (this.f45963b) {
                try {
                    Aj.k kVar3 = this.f45964c;
                    if (kVar3 == null) {
                        Aj.k kVar4 = this.f45962a;
                        kVar = kVar4.plus(new C3064r0((InterfaceC3061p0) kVar4.get(C3059o0.f43021a))).plus(Aj.l.f841a).plus(u0Var);
                    } else if (kVar3 == f45961d) {
                        Aj.k kVar5 = this.f45962a;
                        C3064r0 c3064r0 = new C3064r0((InterfaceC3061p0) kVar5.get(C3059o0.f43021a));
                        c3064r0.B(new K());
                        kVar = kVar5.plus(c3064r0).plus(Aj.l.f841a).plus(u0Var);
                    } else {
                        kVar = kVar3;
                    }
                    this.f45964c = kVar;
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            kVar2 = kVar;
        }
        Intrinsics.checkNotNull(kVar2);
        return kVar2;
    }

    @Override // h0.s0
    public final void j() {
        b();
    }

    @Override // h0.s0
    public final void n() {
        b();
    }
}

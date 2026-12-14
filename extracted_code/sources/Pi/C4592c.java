package pi;

import Aj.k;
import Fi.InterfaceC0391p;
import Fi.x;
import Fi.y;
import io.ktor.utils.io.InterfaceC3796t;
import kotlin.jvm.functions.Function1;

/* renamed from: pi.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4592c extends Ci.c {

    /* renamed from: a, reason: collision with root package name */
    public final C4590a f54002a;

    /* renamed from: b, reason: collision with root package name */
    public final Ci.c f54003b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f54004c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0391p f54005d;

    /* renamed from: e, reason: collision with root package name */
    public final k f54006e;

    public C4592c(C4590a c4590a, Ci.c cVar, Function1 function1, InterfaceC0391p interfaceC0391p) {
        this.f54002a = c4590a;
        this.f54003b = cVar;
        this.f54004c = function1;
        this.f54005d = interfaceC0391p;
        this.f54006e = cVar.getCoroutineContext();
    }

    @Override // Fi.u
    public final InterfaceC0391p a() {
        return this.f54005d;
    }

    @Override // Ci.c
    public final C4595f b() {
        return this.f54002a;
    }

    @Override // Ci.c
    public final InterfaceC3796t c() {
        return (InterfaceC3796t) this.f54004c.invoke(this.f54003b);
    }

    @Override // Ci.c
    public final Oi.d d() {
        return this.f54003b.d();
    }

    @Override // Ci.c
    public final Oi.d e() {
        return this.f54003b.e();
    }

    @Override // Ci.c
    public final y f() {
        return this.f54003b.f();
    }

    @Override // Ci.c
    public final x g() {
        return this.f54003b.g();
    }

    @Override // dl.G
    public final k getCoroutineContext() {
        return this.f54006e;
    }
}

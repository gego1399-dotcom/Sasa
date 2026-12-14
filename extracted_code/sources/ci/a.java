package Ci;

import Aj.k;
import Fi.InterfaceC0391p;
import Fi.x;
import Fi.y;
import io.ktor.utils.io.C3795s;
import io.ktor.utils.io.InterfaceC3796t;
import io.ktor.utils.io.J;
import pi.C4595f;
import pi.C4598i;

/* loaded from: classes4.dex */
public final class a extends c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2733a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final y f2734b;

    /* renamed from: c, reason: collision with root package name */
    public final x f2735c;

    /* renamed from: d, reason: collision with root package name */
    public final Oi.d f2736d;

    /* renamed from: e, reason: collision with root package name */
    public final Oi.d f2737e;

    /* renamed from: f, reason: collision with root package name */
    public final k f2738f;

    /* renamed from: g, reason: collision with root package name */
    public final C4595f f2739g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f2740h;

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC0391p f2741i;

    public a(C4595f c4595f, Bi.g gVar) {
        this.f2739g = c4595f;
        this.f2738f = gVar.f2066f;
        this.f2734b = gVar.f2061a;
        this.f2735c = gVar.f2064d;
        this.f2736d = gVar.f2062b;
        this.f2737e = gVar.f2067g;
        Object obj = gVar.f2065e;
        InterfaceC3796t interfaceC3796t = obj instanceof InterfaceC3796t ? (InterfaceC3796t) obj : null;
        if (interfaceC3796t == null) {
            InterfaceC3796t.f47716a.getClass();
            interfaceC3796t = C3795s.f47715b;
        }
        this.f2740h = interfaceC3796t;
        this.f2741i = gVar.f2063c;
    }

    @Override // Fi.u
    public final InterfaceC0391p a() {
        switch (this.f2733a) {
            case 0:
                return (si.e) this.f2741i;
            default:
                return this.f2741i;
        }
    }

    @Override // Ci.c
    public final C4595f b() {
        switch (this.f2733a) {
            case 0:
                return this.f2739g;
            default:
                return (C4598i) this.f2739g;
        }
    }

    @Override // Ci.c
    public final InterfaceC3796t c() {
        switch (this.f2733a) {
            case 0:
                return (InterfaceC3796t) this.f2740h;
            default:
                return J.a((byte[]) this.f2740h);
        }
    }

    @Override // Ci.c
    public final Oi.d d() {
        switch (this.f2733a) {
        }
        return this.f2736d;
    }

    @Override // Ci.c
    public final Oi.d e() {
        switch (this.f2733a) {
        }
        return this.f2737e;
    }

    @Override // Ci.c
    public final y f() {
        switch (this.f2733a) {
        }
        return this.f2734b;
    }

    @Override // Ci.c
    public final x g() {
        switch (this.f2733a) {
        }
        return this.f2735c;
    }

    @Override // dl.G
    public final k getCoroutineContext() {
        switch (this.f2733a) {
        }
        return this.f2738f;
    }

    public a(C4598i c4598i, byte[] bArr, c cVar) {
        this.f2739g = c4598i;
        this.f2740h = bArr;
        this.f2734b = cVar.f();
        this.f2735c = cVar.g();
        this.f2736d = cVar.d();
        this.f2737e = cVar.e();
        this.f2741i = cVar.a();
        this.f2738f = cVar.getCoroutineContext();
    }
}

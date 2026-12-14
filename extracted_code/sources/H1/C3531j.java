package h1;

import androidx.room.I;
import com.google.android.gms.internal.identity.C2111q;
import dc.C2912h0;
import kotlin.Unit;
import y.C5278v;

/* renamed from: h1.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3531j implements InterfaceC3529h {

    /* renamed from: a, reason: collision with root package name */
    public final G6.e f46047a;

    /* renamed from: b, reason: collision with root package name */
    public final C3522a f46048b;

    /* renamed from: c, reason: collision with root package name */
    public final C2912h0 f46049c;

    /* renamed from: d, reason: collision with root package name */
    public final n f46050d;

    /* renamed from: e, reason: collision with root package name */
    public final C2111q f46051e;

    /* renamed from: f, reason: collision with root package name */
    public final W7.p f46052f;

    public C3531j(G6.e eVar, C3522a c3522a) {
        C2912h0 c2912h0 = AbstractC3532k.f46053a;
        n nVar = new n(AbstractC3532k.f46054b);
        C2111q c2111q = new C2111q();
        this.f46047a = eVar;
        this.f46048b = c3522a;
        this.f46049c = c2912h0;
        this.f46050d = nVar;
        this.f46051e = c2111q;
        this.f46052f = new W7.p(17, this);
    }

    public final InterfaceC3521G a(C3518D c3518d) {
        C2912h0 c2912h0 = this.f46049c;
        W7.h hVar = new W7.h(12, this, c3518d);
        synchronized (((ie.i) c2912h0.f42119b)) {
            InterfaceC3521G interfaceC3521G = (InterfaceC3521G) ((C5278v) c2912h0.f42120c).c(c3518d);
            if (interfaceC3521G != null) {
                if (interfaceC3521G.a()) {
                    return interfaceC3521G;
                }
            }
            try {
                InterfaceC3521G interfaceC3521G2 = (InterfaceC3521G) hVar.invoke(new W7.h(13, c2912h0, c3518d));
                synchronized (((ie.i) c2912h0.f42119b)) {
                    try {
                        if (((C5278v) c2912h0.f42120c).c(c3518d) == null && interfaceC3521G2.a()) {
                            ((C5278v) c2912h0.f42120c).d(c3518d, interfaceC3521G2);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return interfaceC3521G2;
            } catch (Exception e10) {
                throw new IllegalStateException("Could not load font", e10);
            }
        }
    }

    public final InterfaceC3521G b(AbstractC3530i abstractC3530i, s sVar, int i10, int i11) {
        C3522a c3522a = this.f46048b;
        c3522a.getClass();
        int i12 = c3522a.f46029a;
        s sVar2 = (i12 == 0 || i12 == Integer.MAX_VALUE) ? sVar : new s(I.U(sVar.f46071a + i12, 1, 1000));
        this.f46047a.getClass();
        return a(new C3518D(abstractC3530i, sVar2, i10, i11, null));
    }
}

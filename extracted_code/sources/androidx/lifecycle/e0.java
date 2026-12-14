package androidx.lifecycle;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.shakebugs.shake.internal.InterfaceC2758k1;
import com.shakebugs.shake.internal.InterfaceC2803w1;
import com.shakebugs.shake.internal.b6;
import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import com.shakebugs.shake.internal.o4;
import com.shakebugs.shake.internal.q6;
import com.shakebugs.shake.internal.q7;
import dc.AbstractC2931r0;
import dc.BinderC2916j0;
import dc.C2918k0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import nc.C4390i0;
import nc.C4394j1;
import nc.O0;

/* loaded from: classes3.dex */
public final class e0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21720a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f21721b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f21722c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f21723d;

    public e0(o4 o4Var, NetworkRequest networkRequest, boolean z5) {
        this.f21723d = o4Var;
        this.f21722c = networkRequest;
        this.f21721b = z5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q6 q6Var;
        InterfaceC2803w1 interfaceC2803w1;
        InterfaceC2758k1 interfaceC2758k1;
        b6 b6Var;
        InterfaceC2758k1 interfaceC2758k12;
        q7 q7Var;
        switch (this.f21720a) {
            case 0:
                if (!this.f21721b) {
                    ((C1351z) this.f21722c).f((EnumC1342p) this.f21723d);
                    this.f21721b = true;
                    break;
                }
                break;
            case 1:
                o4 o4Var = (o4) this.f21723d;
                q6Var = o4Var.f40897e;
                NetworkRequest networkRequest = (NetworkRequest) this.f21722c;
                q6Var.a(networkRequest);
                interfaceC2803w1 = o4Var.f40894b;
                if (interfaceC2803w1.n()) {
                    q7Var = o4Var.f40898f;
                    q7Var.a(networkRequest);
                }
                if (!this.f21721b) {
                    interfaceC2758k1 = o4Var.f40893a;
                    interfaceC2758k1.a(networkRequest);
                    break;
                } else {
                    b6Var = o4Var.f40895c;
                    NetworkRequest a2 = b6Var.a(networkRequest);
                    if (a2 != null) {
                        interfaceC2758k12 = o4Var.f40893a;
                        interfaceC2758k12.a(a2);
                        break;
                    }
                }
                break;
            case 2:
                String str = (String) this.f21722c;
                C2918k0 c2918k0 = ((BinderC2916j0) this.f21723d).f42137a;
                if (c2918k0.f42155k != 2) {
                    AbstractC2931r0.s("Container load callback completed after timeout");
                    break;
                } else {
                    if (this.f21721b) {
                        c2918k0.f42155k = 3;
                        AbstractC1704b.h(Rh.C.f(18, str), 2);
                    } else {
                        c2918k0.f42155k = 4;
                        String valueOf = String.valueOf(str);
                        AbstractC2931r0.t(valueOf.length() != 0 ? "Error loading container:".concat(valueOf) : new String("Error loading container:"));
                    }
                    while (!c2918k0.f42156l.isEmpty()) {
                        c2918k0.f42148d.execute((Runnable) c2918k0.f42156l.remove());
                    }
                    break;
                }
            default:
                C4394j1 p10 = ((C4390i0) ((O0) this.f21723d).f50144b).p();
                AtomicReference atomicReference = (AtomicReference) this.f21722c;
                boolean z5 = this.f21721b;
                p10.B();
                p10.C();
                p10.P(new Eb.g(p10, atomicReference, p10.R(false), z5));
                break;
        }
    }

    public e0(BinderC2916j0 binderC2916j0, boolean z5, String str) {
        this.f21723d = binderC2916j0;
        this.f21721b = z5;
        this.f21722c = str;
    }

    public e0(O0 o02, AtomicReference atomicReference, boolean z5) {
        this.f21722c = atomicReference;
        this.f21721b = z5;
        Objects.requireNonNull(o02);
        this.f21723d = o02;
    }

    public e0(C1351z registry, EnumC1342p event) {
        Intrinsics.d(registry, "registry");
        Intrinsics.d(event, "event");
        this.f21722c = registry;
        this.f21723d = event;
    }
}

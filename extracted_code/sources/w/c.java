package W;

import B.C0136g;
import Bj.h;
import Cj.i;
import D.f0;
import D.j0;
import dl.J;
import h0.C3474b;
import h0.C3497m0;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p0.C4557b;

/* loaded from: classes3.dex */
public final class c implements f {

    /* renamed from: a, reason: collision with root package name */
    public final C4557b f17204a;

    /* renamed from: b, reason: collision with root package name */
    public final j0 f17205b = new j0();

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC3475b0 f17206c = androidx.compose.runtime.d.j(null);

    public c(C4557b c4557b) {
        this.f17204a = c4557b;
    }

    @Override // W.f
    public final Object a(e eVar, i iVar) {
        U.f fVar = new U.f(this, new b(eVar), null, 3);
        f0 f0Var = f0.f2907a;
        j0 j0Var = this.f17205b;
        j0Var.getClass();
        Object k10 = J.k(new C0136g(j0Var, fVar, (Continuation) null), iVar);
        return k10 == h.getCOROUTINE_SUSPENDED() ? k10 : Unit.INSTANCE;
    }

    public final void b(final Function0 function0, InterfaceC3500o interfaceC3500o, final int i10) {
        final Function0 function02;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(723898654);
        int i11 = (c3507s.f(this) ? 32 : 16) | i10;
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            b bVar = (b) ((H0) this.f17206c).getValue();
            if (bVar == null) {
                C3497m0 r5 = c3507s.r();
                if (r5 != null) {
                    final int i12 = 0;
                    r5.f45846d = new Function2(this, function0, i10, i12) { // from class: W.a

                        /* renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f17199a;

                        /* renamed from: b, reason: collision with root package name */
                        public final /* synthetic */ c f17200b;

                        /* renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ Function0 f17201c;

                        {
                            this.f17199a = i12;
                            this.f17200b = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i13 = this.f17199a;
                            InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                            ((Integer) obj2).getClass();
                            switch (i13) {
                                case 0:
                                    this.f17200b.b(this.f17201c, interfaceC3500o2, C3474b.t(7));
                                    break;
                                default:
                                    this.f17200b.b(this.f17201c, interfaceC3500o2, C3474b.t(7));
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    return;
                }
                return;
            }
            function02 = function0;
            this.f17204a.k(bVar, bVar.f17202a, function02, c3507s, 384);
        } else {
            function02 = function0;
            c3507s.Q();
        }
        C3497m0 r6 = c3507s.r();
        if (r6 != null) {
            final int i13 = 1;
            r6.f45846d = new Function2(this, function02, i10, i13) { // from class: W.a

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f17199a;

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ c f17200b;

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Function0 f17201c;

                {
                    this.f17199a = i13;
                    this.f17200b = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i132 = this.f17199a;
                    InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj;
                    ((Integer) obj2).getClass();
                    switch (i132) {
                        case 0:
                            this.f17200b.b(this.f17201c, interfaceC3500o2, C3474b.t(7));
                            break;
                        default:
                            this.f17200b.b(this.f17201c, interfaceC3500o2, C3474b.t(7));
                            break;
                    }
                    return Unit.INSTANCE;
                }
            };
        }
    }
}

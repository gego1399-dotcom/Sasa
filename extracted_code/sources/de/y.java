package de;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzao;
import com.google.android.gms.measurement.internal.zzr;
import ee.C3204b;
import ee.C3207e;
import fe.InterfaceC3305b;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Callable;
import nc.BinderC4405n0;
import nc.C4395k;
import nc.C4416t0;
import nc.E1;
import nc.EnumC4414s0;

/* loaded from: classes3.dex */
public final class y implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42463a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42464b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42465c;

    public /* synthetic */ y(int i10, Object obj, Object obj2) {
        this.f42463a = i10;
        this.f42464b = obj;
        this.f42465c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f42463a) {
            case 0:
                ((F) this.f42464b).f42346g.n((ie.g) this.f42465c);
                return null;
            case 1:
                F f6 = (F) this.f42464b;
                InterfaceC3305b interfaceC3305b = f6.f42346g;
                C2957h c2957h = (C2957h) this.f42465c;
                interfaceC3305b.k(ie.g.a(c2957h));
                return F.a(f6, new C3204b(C3207e.f44073e, c2957h));
            case 2:
                F f10 = (F) this.f42464b;
                ie.g gVar = (ie.g) f10.f42342c.get((G) this.f42465c);
                if (gVar == null) {
                    return Collections.EMPTY_LIST;
                }
                f10.f42346g.k(gVar);
                return F.b(f10, gVar, new C3204b(new C3207e(2, gVar.f47158b, true), C2957h.f42393d));
            case 3:
                BinderC4405n0 binderC4405n0 = (BinderC4405n0) this.f42464b;
                binderC4405n0.f52753a.W();
                C4395k c4395k = binderC4405n0.f52753a.f52282d;
                E1.U(c4395k);
                return c4395k.y0((String) this.f42465c);
            case 4:
                BinderC4405n0 binderC4405n02 = (BinderC4405n0) this.f42464b;
                binderC4405n02.f52753a.W();
                return new zzao(binderC4405n02.f52753a.q0(((zzr) this.f42465c).f30851a));
            default:
                zzr zzrVar = (zzr) this.f42465c;
                String str = (String) Preconditions.checkNotNull(zzrVar.f30851a);
                E1 e12 = (E1) this.f42464b;
                C4416t0 f11 = e12.f(str);
                EnumC4414s0 enumC4414s0 = EnumC4414s0.ANALYTICS_STORAGE;
                if (f11.i(enumC4414s0) && C4416t0.c(100, zzrVar.f30867s).i(enumC4414s0)) {
                    return e12.d0(zzrVar).F();
                }
                e12.b().f52434o.b("Analytics storage consent denied. Returning null app instance id");
                return null;
        }
    }

    public y(E1 e12, zzr zzrVar) {
        this.f42463a = 5;
        this.f42465c = zzrVar;
        Objects.requireNonNull(e12);
        this.f42464b = e12;
    }
}

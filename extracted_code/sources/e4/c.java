package e4;

import A2.k;
import Bj.g;
import Bj.h;
import V2.w;
import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import dl.C3056n;
import dl.J;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import za.i;

/* loaded from: classes3.dex */
public abstract class c extends i {

    /* renamed from: k, reason: collision with root package name */
    public final MeasurementManager f43936k;

    public c(MeasurementManager measurementManager) {
        this.f43936k = measurementManager;
    }

    public static Object B0(c cVar, Uri uri, InputEvent inputEvent, Continuation<? super Unit> continuation) {
        C3056n c3056n = new C3056n(1, g.intercepted(continuation));
        c3056n.s();
        cVar.f43936k.registerSource(uri, inputEvent, new w(0), new N1.c(c3056n));
        Object r5 = c3056n.r();
        if (r5 == h.getCOROUTINE_SUSPENDED()) {
            k.Q(continuation);
        }
        return r5 == h.getCOROUTINE_SUSPENDED() ? r5 : Unit.INSTANCE;
    }

    public static /* synthetic */ Object C0(c cVar, d dVar, Continuation<? super Unit> continuation) {
        Object k10 = J.k(new Qg.g(cVar, null, 17), continuation);
        return k10 == h.getCOROUTINE_SUSPENDED() ? k10 : Unit.INSTANCE;
    }

    public static Object D0(c cVar, Uri uri, Continuation<? super Unit> continuation) {
        C3056n c3056n = new C3056n(1, g.intercepted(continuation));
        c3056n.s();
        cVar.f43936k.registerTrigger(uri, new w(0), new N1.c(c3056n));
        Object r5 = c3056n.r();
        if (r5 == h.getCOROUTINE_SUSPENDED()) {
            k.Q(continuation);
        }
        return r5 == h.getCOROUTINE_SUSPENDED() ? r5 : Unit.INSTANCE;
    }

    public static Object F0(c cVar, e eVar, Continuation<? super Unit> continuation) {
        new C3056n(1, g.intercepted(continuation)).s();
        MeasurementManager measurementManager = cVar.f43936k;
        throw null;
    }

    public static Object H0(c cVar, f fVar, Continuation<? super Unit> continuation) {
        new C3056n(1, g.intercepted(continuation)).s();
        MeasurementManager measurementManager = cVar.f43936k;
        throw null;
    }

    public static Object y0(c cVar, AbstractC3179a abstractC3179a, Continuation<? super Unit> continuation) {
        new C3056n(1, g.intercepted(continuation)).s();
        MeasurementManager measurementManager = cVar.f43936k;
        throw null;
    }

    public static Object z0(c cVar, Continuation<? super Integer> continuation) {
        C3056n c3056n = new C3056n(1, g.intercepted(continuation));
        c3056n.s();
        cVar.f43936k.getMeasurementApiStatus(new w(0), new N1.c(c3056n));
        Object r5 = c3056n.r();
        if (r5 == h.getCOROUTINE_SUSPENDED()) {
            k.Q(continuation);
        }
        return r5;
    }

    public Object A0(d dVar, Continuation<? super Unit> continuation) {
        return C0(this, dVar, continuation);
    }

    public Object E0(e eVar, Continuation<? super Unit> continuation) {
        return F0(this, eVar, continuation);
    }

    public Object G0(f fVar, Continuation<? super Unit> continuation) {
        return H0(this, fVar, continuation);
    }

    @Override // za.i
    public Object K(Continuation<? super Integer> continuation) {
        return z0(this, continuation);
    }

    @Override // za.i
    public Object l0(Uri uri, InputEvent inputEvent, Continuation<? super Unit> continuation) {
        return B0(this, uri, inputEvent, continuation);
    }

    @Override // za.i
    public Object m0(Uri uri, Continuation<? super Unit> continuation) {
        return D0(this, uri, continuation);
    }

    public Object x0(AbstractC3179a abstractC3179a, Continuation<? super Unit> continuation) {
        return y0(this, abstractC3179a, continuation);
    }
}

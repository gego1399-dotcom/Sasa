package Ck;

import B.C0164u0;
import F.Z;
import Gl.I;
import Gl.InterfaceC0408e;
import P.O;
import P.W;
import T0.C0933v0;
import T0.S0;
import a0.C1067V;
import ak.InterfaceC1184c;
import android.view.InputDevice;
import android.view.KeyEvent;
import com.google.android.recaptcha.internal.C2492n1;
import com.google.android.recaptcha.internal.C2501o1;
import com.google.android.recaptcha.internal.E;
import com.google.android.recaptcha.internal.R1;
import dl.C3056n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import r0.C4677b;

/* loaded from: classes4.dex */
public final class k implements Function1, InterfaceC0408e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2775a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2776b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f2777c;

    public /* synthetic */ k(int i10, Object obj, Object obj2) {
        this.f2775a = i10;
        this.f2776b = obj;
        this.f2777c = obj2;
    }

    @Override // Gl.InterfaceC0408e
    public void i(Kl.j jVar, IOException iOException) {
        if (jVar.f9321o) {
            return;
        }
        C3056n c3056n = (C3056n) this.f2777c;
        Result.Companion companion = Result.INSTANCE;
        c3056n.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(iOException)));
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z5;
        long j10;
        switch (this.f2775a) {
            case 0:
                InterfaceC1184c second = (InterfaceC1184c) obj;
                n nVar = (n) this.f2776b;
                InterfaceC1184c interfaceC1184c = (InterfaceC1184c) this.f2777c;
                Intrinsics.d(second, "second");
                nVar.d(interfaceC1184c, second);
                return Unit.INSTANCE;
            case 1:
                return ((Z) this.f2776b).invoke(((List) this.f2777c).get(((Number) obj).intValue()));
            case 2:
                KeyEvent keyEvent = ((K0.b) obj).f8782a;
                if (((P.Z) this.f2776b).a() == O.f11681b && keyEvent.getKeyCode() == 4) {
                    z5 = true;
                    if (K0.c.F(keyEvent) == 1) {
                        ((C1067V) this.f2777c).i(null);
                        return Boolean.valueOf(z5);
                    }
                }
                z5 = false;
                return Boolean.valueOf(z5);
            case 3:
                KeyEvent keyEvent2 = ((K0.b) obj).f8782a;
                y0.j jVar = (y0.j) this.f2776b;
                InputDevice device = keyEvent2.getDevice();
                boolean z6 = false;
                if (device != null && device.supportsSource(513) && !device.isVirtual() && K0.c.F(keyEvent2) == 2 && keyEvent2.getSource() != 257) {
                    if (W.m(19, keyEvent2)) {
                        z6 = ((y0.l) jVar).g(5);
                    } else if (W.m(20, keyEvent2)) {
                        z6 = ((y0.l) jVar).g(6);
                    } else if (W.m(21, keyEvent2)) {
                        z6 = ((y0.l) jVar).g(3);
                    } else if (W.m(22, keyEvent2)) {
                        z6 = ((y0.l) jVar).g(4);
                    } else if (W.m(23, keyEvent2)) {
                        S0 s02 = ((P.Z) this.f2777c).f11752c;
                        if (s02 != null) {
                            ((C0933v0) s02).b();
                        }
                        z6 = true;
                    }
                }
                return Boolean.valueOf(z6);
            case 4:
                return ((C0164u0) this.f2776b).f1294b.invoke(((List) this.f2777c).get(((Number) obj).intValue()));
            case 5:
                C2501o1 c2501o1 = (C2501o1) obj;
                String w6 = c2501o1.w();
                C2501o1 c2501o12 = (C2501o1) ((D0.a) this.f2776b).f3053d;
                if (!Intrinsics.areEqual(c2501o12 != null ? c2501o12.w() : null, w6)) {
                    return null;
                }
                R1 r12 = (R1) this.f2777c;
                C2492n1 c2492n1 = (C2492n1) c2501o1.j();
                String w10 = r12.w();
                c2492n1.b();
                ((C2501o1) c2492n1.f31925b).D(w10);
                E x10 = r12.x();
                c2492n1.b();
                ((C2501o1) c2492n1.f31925b).E(x10);
                return (C2501o1) c2492n1.e();
            case 6:
                A6.c cVar = (A6.c) this.f2776b;
                Object obj2 = cVar.f655b;
                C3056n c3056n = (C3056n) this.f2777c;
                synchronized (obj2) {
                    ((ArrayList) cVar.f656c).remove(c3056n);
                }
                return Unit.INSTANCE;
            case 7:
                try {
                    ((Kl.j) this.f2776b).cancel();
                } catch (Throwable unused) {
                }
                return Unit.INSTANCE;
            default:
                r0.l lVar = (r0.l) obj;
                synchronized (r0.n.f54460c) {
                    j10 = r0.n.f54462e;
                    r0.n.f54462e = 1 + j10;
                }
                return new C4677b(j10, lVar, (Function1) this.f2776b, (Function1) this.f2777c);
        }
    }

    @Override // Gl.InterfaceC0408e
    public void l(Kl.j jVar, I i10) {
        ((C3056n) this.f2777c).resumeWith(Result.m66constructorimpl(i10));
    }
}

package B;

import V3.C0983m;
import android.content.Context;
import android.view.View;
import f.C3227c;
import g.C3325b;
import h0.InterfaceC3475b0;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class N implements h0.H {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1052a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1053b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1054c;

    public /* synthetic */ N(int i10, Object obj, Object obj2) {
        this.f1052a = i10;
        this.f1053b = obj;
        this.f1054c = obj2;
    }

    @Override // h0.H
    public final void dispose() {
        int i10 = this.f1052a;
        Object obj = this.f1054c;
        Object obj2 = this.f1053b;
        switch (i10) {
            case 0:
                ((K) obj2).f1030a.m((G) obj);
                return;
            case 1:
                ((I0) obj2).f1024j.remove((I0) obj);
                return;
            case 2:
                I0 i02 = (I0) obj2;
                i02.getClass();
                A0 a02 = (A0) ((h0.H0) ((B0) obj).f966b).getValue();
                if (a02 != null) {
                    i02.f1023i.remove(a02.f961a);
                    return;
                }
                return;
            case 3:
                ((I0) obj2).f1023i.remove((E0) obj);
                return;
            case 4:
                I.q0 q0Var = (I.q0) obj2;
                View view = (View) obj;
                int i11 = q0Var.f6886t - 1;
                q0Var.f6886t = i11;
                if (i11 == 0) {
                    WeakHashMap weakHashMap = R1.W.f13115a;
                    R1.N.c(view, null);
                    R1.m0.a(view, null);
                    view.removeOnAttachStateChangeListener(q0Var.u);
                    return;
                }
                return;
            case 5:
                ((L.G) obj2).f9416c.j(obj);
                return;
            case 6:
                InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) obj2;
                G.l lVar = (G.l) interfaceC3475b0.getValue();
                if (lVar != null) {
                    G.k kVar = new G.k(lVar);
                    G.j jVar = (G.j) obj;
                    if (jVar != null) {
                        jVar.b(kVar);
                    }
                    interfaceC3475b0.setValue(null);
                    return;
                }
                return;
            case 7:
                ((P.A0) obj2).f11595c.remove((Function1) obj);
                return;
            case 8:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((T0.Q) obj);
                return;
            case 9:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((T0.S) obj);
                return;
            case 10:
                ((C0983m) obj2).f16676h.c((W3.l) obj);
                return;
            case 11:
                Iterator it = ((List) ((h0.O0) obj2).getValue()).iterator();
                while (it.hasNext()) {
                    ((W3.i) obj).b().b((C0983m) it.next());
                }
                return;
            default:
                C3325b c3325b = (C3325b) obj2;
                C3227c c3227c = (C3227c) obj;
                if (c3325b.f44861a != null) {
                    c3227c.f44254b.e();
                    return;
                } else {
                    if (c3325b.f44862b == null) {
                        throw new IllegalStateException("Unreachable");
                    }
                    c3227c.f44253a.remove();
                    return;
                }
        }
    }
}

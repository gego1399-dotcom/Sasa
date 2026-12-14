package dl;

import kl.C4061e;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref;

/* renamed from: dl.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3024A {
    public static final Aj.k a(Aj.k kVar, Aj.k kVar2, boolean z5) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) kVar.fold(bool, new Aj.h(1))).booleanValue();
        boolean booleanValue2 = ((Boolean) kVar2.fold(bool, new Aj.h(1))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return kVar.plus(kVar2);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f50892a = kVar2;
        Aj.h hVar = new Aj.h(2);
        Aj.l lVar = Aj.l.f841a;
        Aj.k kVar3 = (Aj.k) kVar.fold(lVar, hVar);
        if (booleanValue2) {
            objectRef.f50892a = ((Aj.k) objectRef.f50892a).fold(lVar, new Aj.h(3));
        }
        return kVar3.plus((Aj.k) objectRef.f50892a);
    }

    public static final Aj.k b(G g8, Aj.k kVar) {
        Aj.k a2 = a(g8.getCoroutineContext(), kVar, true);
        C4061e c4061e = W.f42970a;
        return (a2 == c4061e || a2.get(Aj.f.f839a) != null) ? a2 : a2.plus(c4061e);
    }

    public static final P0 c(Continuation continuation, Aj.k kVar, Object obj) {
        P0 p02 = null;
        if ((continuation instanceof Cj.d) && kVar.get(Q0.f42964a) != null) {
            Cj.d dVar = (Cj.d) continuation;
            while (true) {
                if ((dVar instanceof S) || (dVar = dVar.getCallerFrame()) == null) {
                    break;
                }
                if (dVar instanceof P0) {
                    p02 = (P0) dVar;
                    break;
                }
            }
            if (p02 != null) {
                p02.n0(kVar, obj);
            }
        }
        return p02;
    }
}

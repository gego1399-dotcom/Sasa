package M;

import A.F;
import B.I0;
import B5.A;
import Bj.h;
import Cj.i;
import D.C0229b;
import M0.C0585d;
import V3.C0983m;
import V3.L;
import androidx.compose.ui.node.NodeCoordinator;
import dl.G;
import dl.J;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.O0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f9926j = 1;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f9927k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f9928l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f9929o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(I0 i02, L l10, Map map, O0 o02, W3.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f9927k = i02;
        this.f9928l = l10;
        this.m = map;
        this.n = o02;
        this.f9929o = iVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f9926j) {
            case 0:
                e eVar = new e((f) this.f9928l, (NodeCoordinator) this.m, (C0585d) this.n, (A) this.f9929o, continuation);
                eVar.f9927k = obj;
                return eVar;
            default:
                return new e((I0) this.f9927k, (L) this.f9928l, (Map) this.m, (O0) this.n, (W3.i) this.f9929o, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        G g8 = (G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f9926j) {
        }
        return ((e) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f9926j) {
            case 0:
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                G g8 = (G) this.f9927k;
                f fVar = (f) this.f9928l;
                Continuation continuation = null;
                J.x(g8, null, null, new F(fVar, (NodeCoordinator) this.m, (C0585d) this.n, continuation, 12), 3);
                return J.x(g8, null, null, new C0229b(fVar, (A) this.f9929o, continuation, 8), 3);
            default:
                Map map = (Map) this.m;
                L l10 = (L) this.f9928l;
                h.getCOROUTINE_SUSPENDED();
                ResultKt.a(obj);
                I0 i02 = (I0) this.f9927k;
                Object C22 = i02.f1015a.C2();
                InterfaceC3475b0 interfaceC3475b0 = i02.f1018d;
                if (Intrinsics.areEqual(C22, ((H0) interfaceC3475b0).getValue()) && (((C0983m) l10.f16718g.x()) == null || Intrinsics.areEqual(((H0) interfaceC3475b0).getValue(), (C0983m) l10.f16718g.x()))) {
                    List list = (List) ((O0) this.n).getValue();
                    W3.i iVar = (W3.i) this.f9929o;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        iVar.b().b((C0983m) it.next());
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : map.entrySet()) {
                        if (!Intrinsics.areEqual(entry.getKey(), ((C0983m) ((H0) interfaceC3475b0).getValue()).f16674f)) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    Iterator it2 = linkedHashMap.entrySet().iterator();
                    while (it2.hasNext()) {
                        map.remove(((Map.Entry) it2.next()).getKey());
                    }
                }
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, NodeCoordinator nodeCoordinator, C0585d c0585d, A a2, Continuation continuation) {
        super(2, continuation);
        this.f9928l = fVar;
        this.m = nodeCoordinator;
        this.n = c0585d;
        this.f9929o = a2;
    }
}

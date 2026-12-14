package F9;

import L6.E;
import Rh.C;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.data.PrimitiveStateRepository;
import dl.AbstractC3026C;
import dl.W;
import il.o;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p9.C4567a;
import yl.k;
import z9.C5408e;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final E f5016a;

    /* renamed from: b, reason: collision with root package name */
    public final k f5017b;

    /* renamed from: c, reason: collision with root package name */
    public final C4567a f5018c;

    /* renamed from: d, reason: collision with root package name */
    public final PrimitiveStateFlowRepository f5019d;

    /* renamed from: e, reason: collision with root package name */
    public final String f5020e;

    /* renamed from: f, reason: collision with root package name */
    public final PrimitiveStateFlowRepository f5021f;

    /* renamed from: g, reason: collision with root package name */
    public final PrimitiveStateFlowRepository f5022g;

    /* renamed from: h, reason: collision with root package name */
    public final AbstractC3026C f5023h;

    /* renamed from: i, reason: collision with root package name */
    public final AbstractC3026C f5024i;

    /* renamed from: j, reason: collision with root package name */
    public final L8.a f5025j;

    /* renamed from: k, reason: collision with root package name */
    public final Function1 f5026k;

    /* renamed from: l, reason: collision with root package name */
    public final Function1 f5027l;
    public final K8.a m;
    public final Function2 n;

    /* renamed from: o, reason: collision with root package name */
    public final N9.a f5028o;

    /* renamed from: p, reason: collision with root package name */
    public final K8.c f5029p;

    /* renamed from: q, reason: collision with root package name */
    public final PrimitiveStateRepository f5030q;

    /* renamed from: r, reason: collision with root package name */
    public final Function1 f5031r;

    /* renamed from: s, reason: collision with root package name */
    public final C5408e f5032s;

    public g(E e10, k kVar, C4567a c4567a, PrimitiveStateFlowRepository primitiveStateFlowRepository, String str, PrimitiveStateFlowRepository primitiveStateFlowRepository2, PrimitiveStateFlowRepository primitiveStateFlowRepository3, L8.a aVar, Function1 function1, Function1 function12, K8.a aVar2, Function2 function2, N9.a aVar3, K8.c cVar, PrimitiveStateRepository primitiveStateRepository, Function1 function13, C5408e c5408e) {
        C4061e c4061e = W.f42970a;
        ExecutorC4060d dispatcher = ExecutorC4060d.f50774b;
        el.c mainDispatcher = o.f47249a;
        Intrinsics.d(dispatcher, "dispatcher");
        Intrinsics.d(mainDispatcher, "mainDispatcher");
        this.f5016a = e10;
        this.f5017b = kVar;
        this.f5018c = c4567a;
        this.f5019d = primitiveStateFlowRepository;
        this.f5020e = str;
        this.f5021f = primitiveStateFlowRepository2;
        this.f5022g = primitiveStateFlowRepository3;
        this.f5023h = dispatcher;
        this.f5024i = mainDispatcher;
        this.f5025j = aVar;
        this.f5026k = function1;
        this.f5027l = function12;
        this.m = aVar2;
        this.n = function2;
        this.f5028o = aVar3;
        this.f5029p = cVar;
        this.f5030q = primitiveStateRepository;
        this.f5031r = function13;
        this.f5032s = c5408e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.f5016a, gVar.f5016a) && Intrinsics.areEqual(this.f5017b, gVar.f5017b) && Intrinsics.areEqual(this.f5018c, gVar.f5018c) && Intrinsics.areEqual(this.f5019d, gVar.f5019d) && Intrinsics.areEqual(this.f5020e, gVar.f5020e) && Intrinsics.areEqual(this.f5021f, gVar.f5021f) && Intrinsics.areEqual(this.f5022g, gVar.f5022g) && Intrinsics.areEqual(this.f5023h, gVar.f5023h) && Intrinsics.areEqual(this.f5024i, gVar.f5024i) && Intrinsics.areEqual(this.f5025j, gVar.f5025j) && Intrinsics.areEqual(this.f5026k, gVar.f5026k) && Intrinsics.areEqual(this.f5027l, gVar.f5027l) && Intrinsics.areEqual(this.m, gVar.m) && Intrinsics.areEqual(this.n, gVar.n) && Intrinsics.areEqual(this.f5028o, gVar.f5028o) && Intrinsics.areEqual(this.f5029p, gVar.f5029p) && Intrinsics.areEqual(this.f5030q, gVar.f5030q) && Intrinsics.areEqual(this.f5031r, gVar.f5031r) && Intrinsics.areEqual(this.f5032s, gVar.f5032s);
    }

    public final int hashCode() {
        int hashCode = (this.f5026k.hashCode() + ((this.f5025j.hashCode() + ((this.f5024i.hashCode() + ((this.f5023h.hashCode() + ((this.f5022g.hashCode() + ((this.f5021f.hashCode() + C.e((this.f5019d.hashCode() + ((this.f5018c.hashCode() + ((this.f5017b.hashCode() + (this.f5016a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.f5020e)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Function1 function1 = this.f5027l;
        int hashCode2 = (this.m.hashCode() + ((hashCode + (function1 == null ? 0 : function1.hashCode())) * 31)) * 31;
        Function2 function2 = this.n;
        int hashCode3 = (this.f5030q.hashCode() + ((this.f5029p.hashCode() + ((this.f5028o.hashCode() + ((hashCode2 + (function2 == null ? 0 : function2.hashCode())) * 31)) * 31)) * 31)) * 31;
        Function1 function12 = this.f5031r;
        return this.f5032s.hashCode() + ((hashCode3 + (function12 != null ? function12.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "SubmitSavedCardUseCaseRequest(jwtDecoder=" + this.f5016a + ", consumerRepository=" + this.f5017b + ", cvvComponents=" + this.f5018c + ", jwtTokenRepository=" + this.f5019d + ", publicKey=" + this.f5020e + ", walletRepository=" + this.f5021f + ", walletScreenViewStateRepository=" + this.f5022g + ", dispatcher=" + this.f5023h + ", mainDispatcher=" + this.f5024i + ", tokenMapper=" + this.f5025j + ", onPayRememberMe=" + this.f5026k + ", onError=" + this.f5027l + ", logDetails=" + this.m + ", onTokenized=" + this.n + ", rmStateManager=" + this.f5028o + ", logger=" + this.f5029p + ", cardMetadataRepository=" + this.f5030q + ", handlePayButtonTap=" + this.f5031r + ", paymentStateRepository=" + this.f5032s + ")";
    }
}

package Km;

import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class i extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f9367j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ k f9368k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f9369l;
    public final /* synthetic */ k m;
    public final /* synthetic */ Lm.d n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f9370o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, String str, k kVar2, Lm.d dVar, long j10, Continuation continuation) {
        super(2, continuation);
        this.f9368k = kVar;
        this.f9369l = str;
        this.m = kVar2;
        this.n = dVar;
        this.f9370o = j10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        i iVar = new i(this.f9368k, this.f9369l, this.m, this.n, this.f9370o, continuation);
        iVar.f9367j = obj;
        return iVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((i) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        G g8 = (G) this.f9367j;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        k kVar = this.f9368k;
        m mVar = kVar.f9374a;
        StringBuilder sb2 = new StringBuilder("Now loading ");
        String str = this.f9369l;
        sb2.append(str);
        mVar.g(sb2.toString());
        int load = kVar.f9380g.f9382a.load(str, 1);
        kVar.f9380g.f9383b.put(new Integer(load), this.m);
        kVar.f9377d = new Integer(load);
        kVar.f9374a.g("time to call load() for " + this.n + ": " + (System.currentTimeMillis() - this.f9370o) + " player=" + g8);
        return Unit.INSTANCE;
    }
}

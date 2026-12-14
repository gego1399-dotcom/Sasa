package k9;

import I.C;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import p9.C4575i;
import p9.InterfaceC4576j;

/* loaded from: classes3.dex */
public final class p extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f50625j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ b f50626k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(b bVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f50625j = i10;
        this.f50626k = bVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f50625j) {
            case 0:
                return new p(this.f50626k, continuation, 0);
            default:
                return new p(this.f50626k, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.f50625j) {
            case 0:
                return new p(this.f50626k, continuation, 0).invokeSuspend(Unit.INSTANCE);
            default:
                return new p(this.f50626k, continuation, 1).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f50625j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                W7.f fVar = this.f50626k.f50554a.f50598r;
                if (fVar != null) {
                    fVar.invoke();
                }
                break;
            default:
                ResultKt.a(obj);
                j jVar = this.f50626k.f50554a;
                C c2 = jVar.f50601v;
                if (!c2.f6713b) {
                    c2.f6713b = true;
                    InterfaceC4576j q5 = jVar.f50584b.q();
                    C4575i c4575i = q5 instanceof C4575i ? (C4575i) q5 : null;
                    if (c4575i != null) {
                        jVar.b(false, c4575i.f53946a);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

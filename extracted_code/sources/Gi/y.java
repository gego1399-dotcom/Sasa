package gi;

import f2.C3252b;
import f2.C3255e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class y extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45455j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C3255e f45456k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f45457l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(C3255e c3255e, boolean z5, Continuation continuation) {
        super(2, continuation);
        this.f45456k = c3255e;
        this.f45457l = z5;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        y yVar = new y(this.f45456k, this.f45457l, continuation);
        yVar.f45455j = obj;
        return yVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((y) create((C3252b) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C3252b c3252b = (C3252b) this.f45455j;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        c3252b.f(this.f45456k, Boolean.valueOf(this.f45457l));
        return Unit.INSTANCE;
    }
}

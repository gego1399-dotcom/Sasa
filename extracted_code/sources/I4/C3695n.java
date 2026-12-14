package i4;

import Rd.A0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import q4.InterfaceC4645c;

/* renamed from: i4.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3695n extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C3697p f46901j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ String f46902k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Function1 f46903l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3695n(C3697p c3697p, String str, Function1 function1, Continuation continuation) {
        super(1, continuation);
        this.f46901j = c3697p;
        this.f46902k = str;
        this.f46903l = function1;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new C3695n(this.f46901j, this.f46902k, this.f46903l, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C3695n) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        InterfaceC4645c p22 = this.f46901j.f46908b.p2(this.f46902k);
        try {
            Object invoke = this.f46903l.invoke(p22);
            A0.n(p22, null);
            return invoke;
        } finally {
        }
    }
}

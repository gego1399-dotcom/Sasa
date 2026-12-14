package gi;

import f2.C3252b;
import f2.C3255e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: gi.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3393i extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45403j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C3255e f45404k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f45405l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3393i(C3255e c3255e, String str, Continuation continuation) {
        super(2, continuation);
        this.f45404k = c3255e;
        this.f45405l = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C3393i c3393i = new C3393i(this.f45404k, this.f45405l, continuation);
        c3393i.f45403j = obj;
        return c3393i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3393i) create((C3252b) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C3252b c3252b = (C3252b) this.f45403j;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        c3252b.f(this.f45404k, this.f45405l);
        return Unit.INSTANCE;
    }
}

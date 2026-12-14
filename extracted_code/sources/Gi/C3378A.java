package gi;

import f2.C3252b;
import f2.C3255e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: gi.A, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3378A extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f45367j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C3255e f45368k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ double f45369l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3378A(C3255e c3255e, double d7, Continuation continuation) {
        super(2, continuation);
        this.f45368k = c3255e;
        this.f45369l = d7;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C3378A c3378a = new C3378A(this.f45368k, this.f45369l, continuation);
        c3378a.f45367j = obj;
        return c3378a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3378A) create((C3252b) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C3252b c3252b = (C3252b) this.f45367j;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        c3252b.f(this.f45368k, new Double(this.f45369l));
        return Unit.INSTANCE;
    }
}

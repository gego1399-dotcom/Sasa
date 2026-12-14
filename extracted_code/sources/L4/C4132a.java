package l4;

import androidx.room.P;
import f2.C3252b;
import i4.InterfaceC3681F;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: l4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4132a extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f51236j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f51237k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Function1 f51238l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4132a(int i10, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.f51236j = i10;
        this.f51238l = function1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f51236j) {
            case 0:
                C4132a c4132a = new C4132a(0, continuation, this.f51238l);
                c4132a.f51237k = obj;
                return c4132a;
            case 1:
                C4132a c4132a2 = new C4132a(1, continuation, this.f51238l);
                c4132a2.f51237k = obj;
                return c4132a2;
            default:
                C4132a c4132a3 = new C4132a(this.f51238l, continuation);
                c4132a3.f51237k = obj;
                return c4132a3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f51236j) {
            case 0:
                return ((C4132a) create((P) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((C4132a) create((P) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((C4132a) create((C3252b) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f51236j;
        Bj.h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                P p10 = (P) this.f51237k;
                Intrinsics.b(p10, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return this.f51238l.invoke(((InterfaceC3681F) p10).c());
            case 1:
                ResultKt.a(obj);
                P p11 = (P) this.f51237k;
                Intrinsics.b(p11, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return this.f51238l.invoke(((InterfaceC3681F) p11).c());
            default:
                ResultKt.a(obj);
                this.f51238l.invoke((C3252b) this.f51237k);
                return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4132a(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f51236j = 2;
        this.f51238l = function1;
    }
}

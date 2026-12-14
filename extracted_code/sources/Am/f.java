package am;

import java.io.InputStream;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public final class f extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public Function1 f20129j;

    /* renamed from: k, reason: collision with root package name */
    public int f20130k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Function1 f20131l;
    public final /* synthetic */ t m;
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Function1 function1, t tVar, String str, Continuation continuation) {
        super(1, continuation);
        this.f20131l = function1;
        this.m = tVar;
        this.n = str;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new f(this.f20131l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((f) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f20130k;
        if (i10 == 0) {
            ResultKt.a(obj);
            Function1 function12 = this.f20131l;
            this.f20129j = function12;
            this.f20130k = 1;
            InputStream a2 = this.m.a(this.n);
            try {
                Object R5 = A2.k.R(a2);
                a2.close();
                if (R5 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function1 = function12;
                obj = R5;
            } finally {
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = this.f20129j;
            ResultKt.a(obj);
        }
        return function1.invoke(obj);
    }
}

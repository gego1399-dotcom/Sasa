package V7;

import com.checkout.components.card.CardComponent;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class F extends Cj.i implements Kj.o {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f16790j;

    /* renamed from: k, reason: collision with root package name */
    public int f16791k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ String f16792l;
    public /* synthetic */ boolean m;
    public /* synthetic */ Function0 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f16793o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F(Object obj, Continuation continuation, int i10) {
        super(4, continuation);
        this.f16790j = i10;
        this.f16793o = obj;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i10 = this.f16790j;
        String str = (String) obj;
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        Function0 function0 = (Function0) obj3;
        Continuation continuation = (Continuation) obj4;
        switch (i10) {
            case 0:
                F f6 = new F((n8.k) this.f16793o, continuation, 0);
                f6.f16792l = str;
                f6.m = booleanValue;
                f6.n = function0;
                return f6.invokeSuspend(Unit.INSTANCE);
            default:
                F f10 = new F((m7.i) this.f16793o, continuation, 1);
                f10.f16792l = str;
                f10.m = booleanValue;
                f10.n = function0;
                return f10.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f16790j) {
            case 0:
                String str = this.f16792l;
                boolean z5 = this.m;
                Function0<Unit> function0 = this.n;
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f16791k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    CardComponent b7 = ((n8.k) this.f16793o).b();
                    if (b7 != null) {
                        this.f16792l = null;
                        this.n = null;
                        this.m = z5;
                        this.f16791k = 1;
                        if (b7.submitWithRememberMe(str, z5, function0, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                String str2 = this.f16792l;
                boolean z6 = this.m;
                Function0<Unit> function02 = this.n;
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f16791k;
                if (i11 == 0) {
                    ResultKt.a(obj);
                    CardComponent cardComponent = ((m7.i) this.f16793o).f51662b;
                    this.f16792l = null;
                    this.n = null;
                    this.m = z6;
                    this.f16791k = 1;
                    if (cardComponent.submitWithRememberMe(str2, z6, function02, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }
}

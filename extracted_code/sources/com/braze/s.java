package com.braze;

import Rh.C;
import com.braze.support.BrazeLogger;
import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class s extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f25122a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f25123b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f25124c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Braze f25125d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f25126e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function2 f25127f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f25128g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(boolean z5, Braze braze, Object obj, Function2 function2, Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f25124c = z5;
        this.f25125d = braze;
        this.f25126e = obj;
        this.f25127f = function2;
        this.f25128g = function0;
    }

    public static final String a(Function0 function0) {
        return C.m(function0.invoke(), "Early returning because the Braze instance isn't fully initialized. Always use Braze.getInstance(context) to get the latest Braze instance. Please report to Braze if the issue continues. > ");
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        s sVar = new s(this.f25124c, this.f25125d, this.f25126e, this.f25127f, this.f25128g, continuation);
        sVar.f25123b = obj;
        return sVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((s) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f25122a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        G g8 = (G) this.f25123b;
        if (this.f25124c && this.f25125d.udm == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g8, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new B5.b0(0, this.f25128g), 6, (Object) null);
            return this.f25126e;
        }
        Function2 function2 = this.f25127f;
        this.f25122a = 1;
        Object invoke = function2.invoke(g8, this);
        return invoke == coroutine_suspended ? coroutine_suspended : invoke;
    }
}

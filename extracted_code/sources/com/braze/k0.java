package com.braze;

import A.B;
import B5.Z;
import com.braze.storage.w2;
import com.braze.support.BrazeLogger;
import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class k0 extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f24579a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BrazeUser f24580b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24581c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(BrazeUser brazeUser, String str, Continuation continuation) {
        super(2, continuation);
        this.f24580b = brazeUser;
        this.f24581c = str;
    }

    public static final String a(String str) {
        return B.m("Successfully set LINE ID: ", str, ".");
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        k0 k0Var = new k0(this.f24580b, this.f24581c, continuation);
        k0Var.f24579a = obj;
        return k0Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((k0) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        w2 w2Var;
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        G g8 = (G) this.f24579a;
        w2Var = this.f24580b.userCache;
        String str = this.f24581c;
        synchronized (w2Var) {
            w2Var.c("native_line_id", str);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g8, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new Z(this.f24581c, 7), 6, (Object) null);
        return Unit.INSTANCE;
    }
}

package com.braze.communication.dust;

import B5.T;
import com.braze.support.BrazeLogger;
import dl.G;
import dl.J;
import fl.v;
import fl.w;
import java.io.BufferedReader;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class d extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f24329a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f24330b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BufferedReader f24331c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f24332d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(BufferedReader bufferedReader, w wVar, Continuation continuation) {
        super(2, continuation);
        this.f24331c = bufferedReader;
        this.f24332d = wVar;
    }

    public static final String a() {
        return "Caught unexpected exception in dust stream producer";
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.f24331c, this.f24332d, continuation);
        dVar.f24330b = obj;
        return dVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [dl.G, int] */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        ?? r12 = this.f24329a;
        try {
            if (r12 == 0) {
                ResultKt.a(obj);
                G g8 = (G) this.f24330b;
                String readLine = this.f24331c.readLine();
                if (readLine == null) {
                    return Unit.INSTANCE;
                }
                w wVar = this.f24332d;
                this.f24330b = g8;
                this.f24329a = 1;
                if (((v) wVar).f44847d.t(readLine, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (r12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
        } catch (Exception e10) {
            if (J.v(r12)) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f24348b, BrazeLogger.Priority.f25325D, (Throwable) e10, false, (Function0) new T(28), 8, (Object) null);
            } else {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, i.f24348b, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new E5.a(0, e10), 14, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final String a(Exception exc) {
        return "Stream producer job cancelled " + exc;
    }
}

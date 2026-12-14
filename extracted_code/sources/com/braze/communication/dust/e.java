package com.braze.communication.dust;

import dl.J;
import dl.W;
import fl.w;
import java.io.BufferedReader;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class e extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f24333a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f24334b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BufferedReader f24335c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(BufferedReader bufferedReader, Continuation continuation) {
        super(2, continuation);
        this.f24335c = bufferedReader;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.f24335c, continuation);
        eVar.f24334b = obj;
        return eVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        e eVar = new e(this.f24335c, (Continuation) obj2);
        eVar.f24334b = (w) obj;
        return eVar.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        w wVar;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f24333a;
        if (i10 == 0) {
            ResultKt.a(obj);
            wVar = (w) this.f24334b;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wVar = (w) this.f24334b;
            ResultKt.a(obj);
        }
        while (J.v(wVar)) {
            C4061e c4061e = W.f42970a;
            ExecutorC4060d executorC4060d = ExecutorC4060d.f50774b;
            d dVar = new d(this.f24335c, wVar, null);
            this.f24334b = wVar;
            this.f24333a = 1;
            if (J.C(executorC4060d, dVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

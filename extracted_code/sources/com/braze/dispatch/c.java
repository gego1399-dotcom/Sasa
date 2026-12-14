package com.braze.dispatch;

import Cj.i;
import android.content.BroadcastReceiver;
import android.content.Intent;
import com.braze.events.internal.o;
import com.braze.support.BrazeLogger;
import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class c extends i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f24385a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f24386b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Intent f24387c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BroadcastReceiver.PendingResult f24388d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, Intent intent, BroadcastReceiver.PendingResult pendingResult, Continuation continuation) {
        super(2, continuation);
        this.f24386b = fVar;
        this.f24387c = intent;
        this.f24388d = pendingResult;
    }

    public static final String a() {
        return "Retrieving connectivity event data in background";
    }

    public static final String b() {
        return "Failed to process connectivity event.";
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f24386b, this.f24387c, this.f24388d, continuation);
        cVar.f24385a = obj;
        return cVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        G g8 = (G) this.f24385a;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g8, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new E5.c(26), 6, (Object) null);
        try {
            f fVar = this.f24386b;
            com.braze.enums.e eVar = fVar.f24404j;
            fVar.f24404j = com.braze.support.c.a(this.f24387c, fVar.f24403i);
            f fVar2 = this.f24386b;
            com.braze.enums.e eVar2 = fVar2.f24404j;
            if (eVar != eVar2) {
                fVar2.f24396b.b(new o(eVar, eVar2), o.class);
            }
            this.f24386b.b();
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g8, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new E5.c(27), 4, (Object) null);
            f fVar3 = this.f24386b;
            fVar3.a(fVar3.f24396b, e10);
        }
        this.f24388d.finish();
        return Unit.INSTANCE;
    }
}

package com.braze;

import Rh.C;
import com.braze.support.BrazeLogger;
import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class p extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f24969a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f24970b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f24971c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f24972d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Braze f24973e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f24974f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f24975g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(boolean z5, boolean z6, boolean z10, Braze braze, Function0 function0, Function0 function02, Continuation continuation) {
        super(2, continuation);
        this.f24970b = z5;
        this.f24971c = z6;
        this.f24972d = z10;
        this.f24973e = braze;
        this.f24974f = function0;
        this.f24975g = function02;
    }

    public static final String a(Function0 function0) {
        return C.m(function0.invoke(), "Early returning because the Braze instance isn't fully initialized. Always use Braze.getInstance(context) to get the latest Braze instance. Please report to Braze if the issue continues. > ");
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        p pVar = new p(this.f24970b, this.f24971c, this.f24972d, this.f24973e, this.f24974f, this.f24975g, continuation);
        pVar.f24969a = obj;
        return pVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((p) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        G g8 = (G) this.f24969a;
        if (this.f24970b && Braze.INSTANCE.isDisabled()) {
            return Unit.INSTANCE;
        }
        if (this.f24971c && Braze.INSTANCE.isDelayedInitializationEnabled()) {
            return Unit.INSTANCE;
        }
        if (this.f24972d && this.f24973e.udm == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g8, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new B5.a0(0, this.f24975g), 6, (Object) null);
            return Unit.INSTANCE;
        }
        this.f24974f.invoke();
        return Unit.INSTANCE;
    }
}

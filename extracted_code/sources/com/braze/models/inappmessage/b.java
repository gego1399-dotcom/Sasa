package com.braze.models.inappmessage;

import M5.m;
import Rh.C;
import com.braze.managers.m0;
import com.braze.managers.r;
import com.braze.support.BrazeLogger;
import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class b extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f24836a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24837b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24838c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f24839d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, String str2, m0 m0Var, Continuation continuation) {
        super(2, continuation);
        this.f24837b = str;
        this.f24838c = str2;
        this.f24839d = m0Var;
    }

    public static final String a() {
        return "Logging click on in-app message";
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        b bVar = new b(this.f24837b, this.f24838c, this.f24839d, continuation);
        bVar.f24836a = obj;
        return bVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        G g8 = (G) this.f24836a;
        String str = this.f24837b;
        if (str == null || StringsKt.G1(str)) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g8, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new Q5.a(5), 6, (Object) null);
            com.braze.models.k k10 = com.braze.models.outgoing.event.b.f24849g.k(this.f24838c);
            if (k10 != null) {
                ((r) this.f24839d).a(k10);
            }
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g8, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new m(this.f24837b, 16), 6, (Object) null);
            com.braze.models.k i10 = com.braze.models.outgoing.event.b.f24849g.i(this.f24838c, this.f24837b);
            if (i10 != null) {
                ((r) this.f24839d).a(i10);
            }
        }
        return Unit.INSTANCE;
    }

    public static final String a(String str) {
        return C.p("Logging click on in-app message with button id: ", str);
    }
}

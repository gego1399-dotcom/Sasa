package com.braze;

import B5.T;
import com.braze.managers.j1;
import com.braze.support.BrazeLogger;
import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class d extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f24379a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Braze f24380b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f24381c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Braze braze, JSONObject jSONObject, Continuation continuation) {
        super(2, continuation);
        this.f24380b = braze;
        this.f24381c = jSONObject;
    }

    public static final String a() {
        return "Content Cards are disabled. Not deserializing json. Returning null.";
    }

    public static final String b() {
        return "Cannot deserialize null content card json. Returning null.";
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        d dVar = new d(this.f24380b, this.f24381c, continuation);
        dVar.f24379a = obj;
        return dVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((d) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        G g8 = (G) this.f24379a;
        if (!((j1) this.f24380b.getUdm$android_sdk_base_release()).f24709o.D()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g8, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(14), 6, (Object) null);
            return null;
        }
        if (this.f24381c == null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) g8, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new T(15), 6, (Object) null);
            return null;
        }
        com.braze.storage.p pVar = ((j1) this.f24380b.getUdm$android_sdk_base_release()).f24693D;
        JSONObject cardJson = this.f24381c;
        pVar.getClass();
        Intrinsics.d(cardJson, "cardJson");
        return com.braze.models.h.a(cardJson, pVar.f25239b, pVar, pVar.f25247j);
    }
}

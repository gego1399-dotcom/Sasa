package lh;

import dl.G;
import io.flutter.plugin.common.MethodCall;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: lh.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4161b extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f51450j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ MethodCall f51451k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ j f51452l;
    public final /* synthetic */ io.flutter.plugin.common.a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4161b(MethodCall methodCall, j jVar, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f51451k = methodCall;
        this.f51452l = jVar;
        this.m = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4161b(this.f51451k, this.f51452l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4161b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Integer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [org.json.JSONObject] */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        io.flutter.plugin.common.a aVar;
        io.flutter.plugin.common.a aVar2;
        MethodCall methodCall = this.f51451k;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f51450j;
        io.flutter.plugin.common.a aVar3 = this.m;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                String str = (String) methodCall.a("accessToken");
                String str2 = (String) methodCall.a("refreshToken");
                Long l10 = (Long) methodCall.a("createdAtMilliseconds");
                Integer num = (Integer) methodCall.a("expiresIn");
                String str3 = (String) methodCall.a("tokenType");
                aVar2 = aVar3;
                try {
                    ?? r11 = (Integer) methodCall.a("timeDifference");
                    String str4 = (String) methodCall.a("scope");
                    ?? jSONObject = new JSONObject();
                    jSONObject.put("accessToken", str);
                    jSONObject.put("refreshToken", str2);
                    jSONObject.put("createdAtMilliseconds", l10);
                    jSONObject.put("expiresIn", num);
                    jSONObject.put("tokenType", str3);
                    jSONObject.put("timeDifference", r11);
                    jSONObject.put("scope", str4);
                    j jVar = this.f51452l;
                    String jSONObject2 = jSONObject.toString();
                    this.f51450j = 1;
                    aVar3 = r11;
                    if (j.b(jVar, "tknkey", jSONObject2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception e10) {
                    e = e10;
                    aVar = aVar2;
                    aVar.error("(Save Error) -> (Access Token)", "Access token can't be saved properly to the EncryptedSharedPreferences", e.toString());
                    return Unit.INSTANCE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
                aVar2 = aVar3;
                aVar3 = aVar3;
            }
            aVar = aVar2;
            try {
                aVar.success(null);
            } catch (Exception e11) {
                e = e11;
                aVar.error("(Save Error) -> (Access Token)", "Access token can't be saved properly to the EncryptedSharedPreferences", e.toString());
                return Unit.INSTANCE;
            }
        } catch (Exception e12) {
            e = e12;
            aVar = aVar3;
        }
        return Unit.INSTANCE;
    }
}

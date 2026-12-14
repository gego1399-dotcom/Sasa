package lh;

import dl.G;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.y;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: lh.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4160a extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f51447j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j f51448k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f51449l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4160a(j jVar, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f51448k = jVar;
        this.f51449l = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4160a(this.f51448k, this.f51449l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4160a) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object a2;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f51447j;
        io.flutter.plugin.common.a aVar = this.f51449l;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                j jVar = this.f51448k;
                this.f51447j = 1;
                a2 = j.a(jVar, "tknkey", this);
                if (a2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
                a2 = obj;
            }
            String str = (String) a2;
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                LinkedHashMap s6 = y.s(new Pair("accessToken", jSONObject.getString("accessToken")), new Pair("refreshToken", jSONObject.getString("refreshToken")), new Pair("expiresIn", new Long(jSONObject.getLong("expiresIn"))), new Pair("tokenType", jSONObject.getString("tokenType")), new Pair("timeDifference", new Integer(jSONObject.getInt("timeDifference"))), new Pair("scope", jSONObject.getString("scope")));
                if (jSONObject.has("createdAtMilliseconds")) {
                    s6.put("createdAtMilliseconds", new Long(jSONObject.getLong("createdAtMilliseconds")));
                }
                aVar.success(s6);
            } else {
                aVar.success(null);
            }
        } catch (Exception e10) {
            aVar.error("(Fetch Error) -> (Access Token)", "Access token can't be fetched properly from EncryptedSharedPreferences ", e10.toString());
        }
        return Unit.INSTANCE;
    }
}

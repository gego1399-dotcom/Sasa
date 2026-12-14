package lh;

import dl.G;
import io.flutter.plugin.common.MethodCall;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class h extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f51468j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ MethodCall f51469k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ j f51470l;
    public final /* synthetic */ io.flutter.plugin.common.a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(MethodCall methodCall, j jVar, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f51469k = methodCall;
        this.f51470l = jVar;
        this.m = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f51469k, this.f51470l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        MethodCall methodCall = this.f51469k;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f51468j;
        io.flutter.plugin.common.a aVar = this.m;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                String str = (String) methodCall.a("segmentToken");
                String str2 = (String) methodCall.a("segment_token_expires_at");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("segmentToken", str);
                jSONObject.put("segment_token_expires_at", str2);
                j jVar = this.f51470l;
                String jSONObject2 = jSONObject.toString();
                this.f51468j = 1;
                if (j.b(jVar, "segment_token", jSONObject2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            aVar.success(null);
        } catch (Exception e10) {
            aVar.error("(Save Error) -> (Segment Token)", "Segment token can't be saved properly to the EncryptedSharedPreferences", e10.toString());
        }
        return Unit.INSTANCE;
    }
}

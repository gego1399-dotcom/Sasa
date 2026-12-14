package lh;

import dl.G;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.y;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class g extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f51465j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j f51466k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f51467l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f51466k = jVar;
        this.f51467l = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f51466k, this.f51467l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f51465j;
        io.flutter.plugin.common.a aVar = this.f51467l;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                j jVar = this.f51466k;
                this.f51465j = 1;
                obj = j.a(jVar, "segment_token", this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            String str = (String) obj;
            if (str != null) {
                JSONObject jSONObject = new JSONObject(str);
                aVar.success(y.s(new Pair("segmentToken", jSONObject.getString("segmentToken")), new Pair("segment_token_expires_at", jSONObject.getString("segment_token_expires_at"))));
            } else {
                aVar.success(null);
            }
        } catch (Exception e10) {
            aVar.error("(Fetch Error) -> (Segment Token)", "Segment token can't be fetched properly from EncryptedSharedPreferences", e10.toString());
        }
        return Unit.INSTANCE;
    }
}

package lh;

import com.huawei.hms.push.constant.RemoteMessageConst;
import dl.G;
import io.flutter.plugin.common.MethodCall;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: lh.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4162c extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f51453j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ MethodCall f51454k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ j f51455l;
    public final /* synthetic */ io.flutter.plugin.common.a m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4162c(MethodCall methodCall, j jVar, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f51454k = methodCall;
        this.f51455l = jVar;
        this.m = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C4162c(this.f51454k, this.f51455l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C4162c) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f51453j;
        io.flutter.plugin.common.a aVar = this.m;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                String str = (String) this.f51454k.a(RemoteMessageConst.DEVICE_TOKEN);
                j jVar = this.f51455l;
                this.f51453j = 1;
                if (j.b(jVar, "deviceIdkey", str, this) == coroutine_suspended) {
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
            aVar.error("(Save Error) -> (Device Token)", "Device token can't be saved properly to the EncryptedSharedPreferences", e10.toString());
        }
        return Unit.INSTANCE;
    }
}

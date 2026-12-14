package Me;

import Bj.h;
import Cj.i;
import android.app.Application;
import com.google.android.recaptcha.internal.D3;
import com.google.android.recaptcha.internal.I3;
import com.google.android.recaptcha.internal.P;
import com.google.android.recaptcha.internal.S3;
import dl.G;
import fd.C3303e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class b extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public d f10252j;

    /* renamed from: k, reason: collision with root package name */
    public int f10253k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ d f10254l;
    public final /* synthetic */ Application m;
    public final /* synthetic */ String n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f10255o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, Application application, String str, io.flutter.plugin.common.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f10254l = dVar;
        this.m = application;
        this.n = str;
        this.f10255o = aVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f10254l, this.m, this.n, this.f10255o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        d dVar;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.f10253k;
        io.flutter.plugin.common.a aVar = this.f10255o;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                d dVar2 = this.f10254l;
                Application application = this.m;
                String str = this.n;
                this.f10252j = dVar2;
                this.f10253k = 1;
                Object a2 = D3.a(P.f31903i.k(application, I3.a(application)), str, 0L, this, 2);
                if (a2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dVar = dVar2;
                obj = a2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = this.f10252j;
                ResultKt.a(obj);
            }
            dVar.f10262b = (S3) obj;
            aVar.success(Boolean.TRUE);
        } catch (C3303e e10) {
            aVar.error(String.valueOf(e10.f44674a.f44672a), e10.f44675b, null);
        }
        return Unit.INSTANCE;
    }
}

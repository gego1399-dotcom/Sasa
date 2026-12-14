package P4;

import android.content.Context;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class n extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ boolean f12306j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Context f12307k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, Continuation continuation) {
        super(2, continuation);
        this.f12307k = context;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        n nVar = new n(this.f12307k, continuation);
        nVar.f12306j = ((Boolean) obj).booleanValue();
        return nVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        return ((n) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        X4.i.a(this.f12307k, RescheduleReceiver.class, this.f12306j);
        return Unit.INSTANCE;
    }
}

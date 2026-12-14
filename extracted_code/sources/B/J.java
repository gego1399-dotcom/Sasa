package B;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class J extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public /* synthetic */ float f1027j;

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        J j10 = new J(2, continuation);
        j10.f1027j = ((Number) obj).floatValue();
        return j10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((J) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        return Boolean.valueOf(this.f1027j > BitmapDescriptorFactory.HUE_RED);
    }
}

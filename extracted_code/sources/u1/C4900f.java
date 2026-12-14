package u1;

import Q0.InterfaceC0716w;
import T0.RunnableC0934w;
import android.os.Handler;
import android.os.Looper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: u1.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4900f extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55318c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f55319d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4900f(r rVar, int i10) {
        super(1);
        this.f55318c = i10;
        this.f55319d = rVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f55318c) {
            case 0:
                InterfaceC0716w M8 = ((InterfaceC0716w) obj).M();
                Intrinsics.checkNotNull(M8);
                this.f55319d.m(M8);
                break;
            case 1:
                q1.r rVar = new q1.r(((q1.r) obj).f54258a);
                r rVar2 = this.f55319d;
                rVar2.m82setPopupContentSizefhxjrPA(rVar);
                rVar2.n();
                break;
            default:
                Function0 function0 = (Function0) obj;
                r rVar3 = this.f55319d;
                Handler handler = rVar3.getHandler();
                if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                    function0.invoke();
                } else {
                    Handler handler2 = rVar3.getHandler();
                    if (handler2 != null) {
                        handler2.post(new RunnableC0934w(5, function0));
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

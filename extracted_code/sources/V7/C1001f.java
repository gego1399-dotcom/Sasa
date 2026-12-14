package V7;

import com.checkout.components.interfaces.model.PaymentState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C4079a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: V7.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1001f extends C4079a implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16841a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1001f(int i10, Object obj, Class cls, String str, String str2, int i11, int i12) {
        super(i10, i11, cls, obj, str, str2);
        this.f16841a = i12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f16841a) {
            case 0:
                PaymentState p02 = (PaymentState) obj;
                Intrinsics.d(p02, "p0");
                ((W7.k) this.receiver).u(p02, null);
                break;
            case 1:
                ((j0.e) this.receiver).b((Z0.h) obj);
                break;
            default:
                Object c2 = ((Pi.f) this.receiver).c((Continuation) obj);
                if (c2 != Bj.h.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}

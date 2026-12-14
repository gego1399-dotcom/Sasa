package V7;

import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.model.PayRequestPayload;
import kotlin.coroutines.Continuation;

/* renamed from: V7.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1004i extends kotlin.jvm.internal.i implements Kj.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16844a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1004i(int i10, Object obj, Class cls, String str, String str2, int i11, int i12) {
        super(i10, i11, cls, obj, str, str2);
        this.f16844a = i12;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f16844a) {
            case 0:
                return ((W7.k) this.receiver).t((PaymentMethodComponent) obj, (G8.o) obj2, (PayRequestPayload) obj3, (Continuation) obj4);
            default:
                return ((W7.k) this.receiver).t((PaymentMethodComponent) obj, (G8.o) obj2, (PayRequestPayload) obj3, (Continuation) obj4);
        }
    }
}

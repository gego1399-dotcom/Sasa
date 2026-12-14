package V7;

import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.component.ApmChangeHandler;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: V7.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1003h implements ApmChangeHandler, kotlin.jvm.internal.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f16843a;

    public C1003h(Function1 function) {
        Intrinsics.d(function, "function");
        this.f16843a = function;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ApmChangeHandler) || !(obj instanceof kotlin.jvm.internal.f)) {
            return false;
        }
        return Intrinsics.areEqual(this.f16843a, ((kotlin.jvm.internal.f) obj).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.f
    public final kotlin.e getFunctionDelegate() {
        return this.f16843a;
    }

    public final int hashCode() {
        return this.f16843a.hashCode();
    }

    @Override // com.checkout.components.interfaces.component.ApmChangeHandler
    public final /* synthetic */ void onChange(PaymentMethodComponent paymentMethodComponent) {
        this.f16843a.invoke(paymentMethodComponent);
    }
}

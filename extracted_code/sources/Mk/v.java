package Mk;

import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.PaymentMethodName;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import zk.C5432c;

/* loaded from: classes4.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10427a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10428b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f10429c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f10430d;

    public /* synthetic */ v(Object obj, Object obj2, Object obj3, int i10) {
        this.f10427a = i10;
        this.f10428b = obj;
        this.f10429c = obj2;
        this.f10430d = obj3;
    }

    public abstract C5432c a();

    public List b() {
        ComponentName componentName = (ComponentName) ((Function0) this.f10430d).invoke();
        PaymentMethodName.Companion companion = PaymentMethodName.INSTANCE;
        return Intrinsics.areEqual(componentName, companion.getCard()) ? (List) this.f10428b : Intrinsics.areEqual(componentName, companion.getRememberMe()) ? (List) this.f10429c : CollectionsKt.emptyList();
    }

    public String toString() {
        switch (this.f10427a) {
            case 0:
                return getClass().getSimpleName() + ": " + a();
            default:
                return super.toString();
        }
    }
}

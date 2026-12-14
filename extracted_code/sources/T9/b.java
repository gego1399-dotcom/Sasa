package T9;

import com.checkout.address.model.State;
import com.checkout.components.interfaces.model.contact.Country;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class b implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15701a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f15702b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f15703c;

    public /* synthetic */ b(Function1 function1, Function0 function0, int i10) {
        this.f15701a = i10;
        this.f15702b = function1;
        this.f15703c = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f15701a) {
            case 0:
                Country it = (Country) obj;
                Intrinsics.d(it, "it");
                this.f15702b.invoke(it);
                this.f15703c.invoke();
                break;
            default:
                State it2 = (State) obj;
                Intrinsics.d(it2, "it");
                this.f15702b.invoke(it2);
                this.f15703c.invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}

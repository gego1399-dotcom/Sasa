package l7;

import com.checkout.components.ui.model.CountryPickerType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class i implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51310a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f51311b;

    public /* synthetic */ i(int i10, Function1 function1) {
        this.f51310a = i10;
        this.f51311b = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f51310a) {
            case 0:
                this.f51311b.invoke(CountryPickerType.Phone);
                break;
            default:
                this.f51311b.invoke(CountryPickerType.Address);
                break;
        }
        return Unit.INSTANCE;
    }
}

package J9;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class s implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8385a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f8386b;

    public /* synthetic */ s(int i10, Function1 function1) {
        this.f8385a = i10;
        this.f8386b = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f8385a) {
            case 0:
                this.f8386b.invoke("https://www.checkout.com/for-consumers/legal?tab=terms-of-service");
                break;
            case 1:
                this.f8386b.invoke("https://www.checkout.com/for-consumers/legal?tab=privacy-policy");
                break;
            case 2:
                this.f8386b.invoke(b9.z.f22959c);
                break;
            case 3:
                this.f8386b.invoke(b9.z.f22958b);
                break;
            default:
                this.f8386b.invoke(b9.z.f22957a);
                break;
        }
        return Unit.INSTANCE;
    }
}

package B5;

import android.content.Context;
import com.braze.Braze;
import com.braze.managers.g0;
import com.deliveryhero.adtechsdk.presentation.AdObstructionState;
import com.deliveryhero.adtechsdk.presentation.AdObstructionViewKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: B5.z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0199z implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1616a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f1617b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1618c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1619d;

    public /* synthetic */ C0199z(int i10, Object obj, Object obj2, boolean z5) {
        this.f1616a = i10;
        this.f1619d = obj;
        this.f1618c = obj2;
        this.f1617b = z5;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit googleAdvertisingId$lambda$155;
        Unit AdObstructionView$lambda$3$lambda$2;
        switch (this.f1616a) {
            case 0:
                googleAdvertisingId$lambda$155 = Braze.setGoogleAdvertisingId$lambda$155((Braze) this.f1619d, (String) this.f1618c, this.f1617b);
                return googleAdvertisingId$lambda$155;
            case 1:
                return g0.a(this.f1617b, (String) this.f1618c, (String) this.f1619d);
            case 2:
                return com.braze.models.outgoing.event.a.b((Throwable) this.f1619d, (com.braze.models.q) this.f1618c, this.f1617b);
            case 3:
                AdObstructionView$lambda$3$lambda$2 = AdObstructionViewKt.AdObstructionView$lambda$3$lambda$2((AdObstructionState) this.f1619d, (Context) this.f1618c, this.f1617b);
                return AdObstructionView$lambda$3$lambda$2;
            default:
                Function1 function1 = (Function1) this.f1619d;
                Function0 function0 = (Function0) this.f1618c;
                if (this.f1617b) {
                    function1.invoke(function0);
                } else {
                    function0.invoke();
                }
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ C0199z(String str, String str2, boolean z5) {
        this.f1616a = 1;
        this.f1617b = z5;
        this.f1618c = str;
        this.f1619d = str2;
    }

    public /* synthetic */ C0199z(boolean z5, Function1 function1, Function0 function0) {
        this.f1616a = 4;
        this.f1617b = z5;
        this.f1619d = function1;
        this.f1618c = function0;
    }
}

package D9;

import Cm.l;
import J9.u;
import W9.p;
import aa.C1135a;
import aa.C1136b;
import aa.C1137c;
import androidx.lifecycle.InterfaceC1349x;
import com.checkout.components.interfaces.model.PaymentState;
import com.deliveryhero.adtechsdk.presentation.DisplayAdViewKt;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.k;
import t0.InterfaceC4837r;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3432a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.e f3433b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3434c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f3436e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f3437f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3438g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3439h;

    public /* synthetic */ e(int i10, W9.e eVar, W9.e eVar2, String str, Function2 function2, Function0 function0, int i11) {
        this.f3432a = 6;
        this.f3434c = i10;
        this.f3436e = eVar;
        this.f3437f = eVar2;
        this.f3438g = str;
        this.f3439h = function2;
        this.f3433b = function0;
        this.f3435d = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit ComposeLifecycle$lambda$17;
        switch (this.f3432a) {
            case 0:
                ((Integer) obj2).getClass();
                f.a((InterfaceC4837r) this.f3436e, (p) this.f3437f, (Function0) this.f3433b, (Function0) this.f3438g, (Function0) this.f3439h, (InterfaceC3500o) obj, C3474b.t(this.f3434c | 1), this.f3435d);
                break;
            case 1:
                ((Integer) obj2).getClass();
                im.c.c((u) this.f3436e, (F9.d) this.f3437f, (Function0) this.f3433b, (String) this.f3438g, (String) this.f3439h, (InterfaceC3500o) obj, C3474b.t(this.f3434c | 1), this.f3435d);
                break;
            case 2:
                int intValue = ((Integer) obj2).intValue();
                ComposeLifecycle$lambda$17 = DisplayAdViewKt.ComposeLifecycle$lambda$17((InterfaceC1349x) this.f3436e, (Function0) this.f3433b, (Function0) this.f3438g, (Function0) this.f3439h, (Function0) this.f3437f, this.f3434c, this.f3435d, (InterfaceC3500o) obj, intValue);
                break;
            case 3:
                ((Integer) obj2).getClass();
                k.e((C1135a) this.f3436e, (Y9.a) this.f3437f, (Function1) this.f3433b, (Function1) this.f3438g, (String) this.f3439h, (InterfaceC3500o) obj, C3474b.t(this.f3434c | 1), this.f3435d);
                break;
            case 4:
                ((Integer) obj2).getClass();
                za.i.c((C1136b) this.f3436e, (Y9.b) this.f3437f, (Function1) this.f3433b, (Function1) this.f3438g, (String) this.f3439h, (InterfaceC3500o) obj, C3474b.t(this.f3434c | 1), this.f3435d);
                break;
            case 5:
                ((Integer) obj2).getClass();
                l.e((C1137c) this.f3436e, (Y9.c) this.f3437f, (PaymentState) this.f3438g, (Function0) this.f3433b, (String) this.f3439h, (InterfaceC3500o) obj, C3474b.t(this.f3434c | 1), this.f3435d);
                break;
            default:
                ((Integer) obj2).getClass();
                AbstractC5192a.g(this.f3434c, (W9.e) this.f3436e, (W9.e) this.f3437f, (String) this.f3438g, (Function2) this.f3439h, (Function0) this.f3433b, (InterfaceC3500o) obj, C3474b.t(this.f3435d | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ e(C1137c c1137c, Y9.c cVar, PaymentState paymentState, Function0 function0, String str, int i10, int i11) {
        this.f3432a = 5;
        this.f3436e = c1137c;
        this.f3437f = cVar;
        this.f3438g = paymentState;
        this.f3433b = function0;
        this.f3439h = str;
        this.f3434c = i10;
        this.f3435d = i11;
    }

    public /* synthetic */ e(InterfaceC1349x interfaceC1349x, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i10, int i11) {
        this.f3432a = 2;
        this.f3436e = interfaceC1349x;
        this.f3433b = function0;
        this.f3438g = function02;
        this.f3439h = function03;
        this.f3437f = function04;
        this.f3434c = i10;
        this.f3435d = i11;
    }

    public /* synthetic */ e(Object obj, Object obj2, kotlin.e eVar, Object obj3, Object obj4, int i10, int i11, int i12) {
        this.f3432a = i12;
        this.f3436e = obj;
        this.f3437f = obj2;
        this.f3433b = eVar;
        this.f3438g = obj3;
        this.f3439h = obj4;
        this.f3434c = i10;
        this.f3435d = i11;
    }
}

package i7;

import W9.p;
import com.checkout.address.model.State;
import com.checkout.address.model.StatePickerViewState;
import com.checkout.address.ui.view.AddressButtonViewKt;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.model.AddressComponentConfig;
import com.checkout.components.interfaces.model.rememberme.HintItem;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.google.android.gms.internal.auth.AbstractC2083t;
import h0.C3474b;
import h0.InterfaceC3500o;
import j7.b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import q1.o;

/* renamed from: i7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3704a implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46973a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f46974b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f46975c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f46976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f46977e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f46978f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f46979g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f46980h;

    public /* synthetic */ C3704a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i10, int i11) {
        this.f46973a = i11;
        this.f46975c = obj;
        this.f46976d = obj2;
        this.f46977e = obj3;
        this.f46978f = obj4;
        this.f46979g = obj5;
        this.f46980h = obj6;
        this.f46974b = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f46973a) {
            case 0:
                ((Integer) obj2).intValue();
                AddressButtonViewKt.AddressButtonView((AddressComponentConfig) this.f46975c, (L8.a) this.f46976d, (L8.a) this.f46977e, (b) this.f46978f, (PrimitiveStateFlowRepository) this.f46979g, (p) this.f46980h, (InterfaceC3500o) obj, C3474b.t(this.f46974b | 1));
                break;
            case 1:
                ((Integer) obj2).intValue();
                AbstractC2083t.f((State) this.f46975c, (List) this.f46976d, (Function1) this.f46977e, (Function1) this.f46978f, (Function0) this.f46979g, (StatePickerViewState) this.f46980h, (InterfaceC3500o) obj, C3474b.t(this.f46974b | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                o.a((DesignTokens) this.f46975c, (G9.b) this.f46976d, (HintItem) this.f46977e, (HintItem) this.f46978f, (HintItem) this.f46979g, (Function1) this.f46980h, (InterfaceC3500o) obj, C3474b.t(this.f46974b | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}

package B;

import A0.C0070n;
import V3.AbstractC0990u;
import aa.C1135a;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.model.CountryPickerType;
import com.google.android.gms.internal.auth.AbstractC2083t;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class L0 implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1040a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1041b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1042c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1044e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1045f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1046g;

    public /* synthetic */ L0(B9.c cVar, C0070n c0070n, int i10, String str, String str2, InterfaceC4837r interfaceC4837r, int i11) {
        this.f1040a = 3;
        this.f1042c = cVar;
        this.f1043d = c0070n;
        this.f1041b = i10;
        this.f1044e = str;
        this.f1045f = str2;
        this.f1046g = interfaceC4837r;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1040a) {
            case 0:
                ((Integer) obj2).intValue();
                N0.a((I0) this.f1042c, (E0) this.f1043d, this.f1044e, this.f1045f, (A) this.f1046g, (InterfaceC3500o) obj, C3474b.t(this.f1041b | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                E.g.c((String) this.f1042c, (E.c) this.f1043d, (InterfaceC4837r) this.f1044e, (Kj.n) this.f1045f, (Function0) this.f1046g, (InterfaceC3500o) obj, C3474b.t(this.f1041b | 1));
                break;
            case 2:
                ((Integer) obj2).intValue();
                AbstractC2083t.b((P8.a) this.f1042c, (PrimitiveStateFlowRepository) this.f1043d, (J9.v) this.f1044e, (Function0) this.f1045f, (Function0) this.f1046g, (InterfaceC3500o) obj, C3474b.t(this.f1041b | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                int t9 = C3474b.t(196609);
                M9.b.a((B9.c) this.f1042c, (C0070n) this.f1043d, this.f1041b, (String) this.f1044e, (String) this.f1045f, (InterfaceC4837r) this.f1046g, (InterfaceC3500o) obj, t9);
                break;
            case 4:
                ((Integer) obj2).getClass();
                M9.e.a((B9.c) this.f1042c, (O8.a) this.f1043d, (DesignTokens) this.f1044e, (Function0) this.f1045f, (InterfaceC4837r) this.f1046g, (InterfaceC3500o) obj, C3474b.t(this.f1041b | 1));
                break;
            case 5:
                ((Integer) obj2).intValue();
                Qb.a.c((DesignTokens) this.f1042c, (W9.p) this.f1043d, (W9.p) this.f1044e, (Z9.c) this.f1045f, (Function0) this.f1046g, (InterfaceC3500o) obj, C3474b.t(this.f1041b | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                Ol.d.a((T9.d) this.f1042c, (AbstractC0990u) this.f1043d, (CountryPickerType) this.f1044e, (Country) this.f1045f, (Function1) this.f1046g, (InterfaceC3500o) obj, C3474b.t(this.f1041b | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                kotlin.jvm.internal.k.d((Y9.a) this.f1042c, (C1135a) this.f1043d, (Function0) this.f1044e, (String) this.f1045f, (CountryPickerType) this.f1046g, (InterfaceC3500o) obj, C3474b.t(this.f1041b | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ L0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i10, int i11) {
        this.f1040a = i11;
        this.f1042c = obj;
        this.f1043d = obj2;
        this.f1044e = obj3;
        this.f1045f = obj4;
        this.f1046g = obj5;
        this.f1041b = i10;
    }
}

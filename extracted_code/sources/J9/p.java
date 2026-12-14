package J9;

import com.checkout.address.model.AddressEditScreenStyle;
import com.checkout.address.model.ButtonViewItem;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import d9.C2876h;
import d9.EnumC2872d;
import h0.C3474b;
import h0.InterfaceC3500o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final /* synthetic */ class p implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8355a = 2;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8356b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f8357c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8358d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f8359e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f8360f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f8361g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f8362h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f8363i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f8364j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f8365k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f8366l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    public /* synthetic */ p(W9.p pVar, ButtonViewItem buttonViewItem, Function0 function0, Function1 function1, Function0 function02, boolean z5, boolean z6, List list, Function2 function2, Function0 function03, AddressEditScreenStyle addressEditScreenStyle, int i10, int i11) {
        this.m = pVar;
        this.f8363i = buttonViewItem;
        this.f8359e = function0;
        this.f8360f = function1;
        this.f8361g = function02;
        this.f8356b = z5;
        this.f8357c = z6;
        this.f8364j = list;
        this.f8365k = function2;
        this.f8366l = function03;
        this.n = addressEditScreenStyle;
        this.f8358d = i10;
        this.f8362h = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f8355a) {
            case 0:
                ((Integer) obj2).getClass();
                int t9 = C3474b.t(this.f8358d | 1);
                int t10 = C3474b.t(this.f8362h);
                kc.d.k((DesignTokens) this.f8363i, (P8.a) this.f8364j, (v) this.f8365k, this.f8359e, this.f8360f, this.f8356b, (CheckoutKMPRememberMe) this.f8366l, (W9.p) this.m, (W9.p) this.n, this.f8357c, this.f8361g, (InterfaceC3500o) obj, t9, t10);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int t11 = C3474b.t(49);
                int t12 = C3474b.t(this.f8362h);
                kc.d.h((C2876h) this.f8363i, (c9.c) this.f8364j, (String) this.f8365k, (List) this.f8366l, (EnumC2872d) this.m, this.f8356b, this.f8357c, this.f8358d, this.f8359e, (Function2) this.n, this.f8360f, this.f8361g, (InterfaceC3500o) obj, t11, t12);
                break;
            default:
                ((Integer) obj2).intValue();
                int t13 = C3474b.t(this.f8358d | 1);
                int t14 = C3474b.t(this.f8362h);
                l7.l.b((W9.p) this.m, (ButtonViewItem) this.f8363i, this.f8359e, this.f8360f, this.f8361g, this.f8356b, this.f8357c, (List) this.f8364j, (Function2) this.f8365k, (Function0) this.f8366l, (AddressEditScreenStyle) this.n, (InterfaceC3500o) obj, t13, t14);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ p(DesignTokens designTokens, P8.a aVar, v vVar, Function0 function0, Function1 function1, boolean z5, CheckoutKMPRememberMe checkoutKMPRememberMe, W9.p pVar, W9.p pVar2, boolean z6, Function0 function02, int i10, int i11) {
        this.f8363i = designTokens;
        this.f8364j = aVar;
        this.f8365k = vVar;
        this.f8359e = function0;
        this.f8360f = function1;
        this.f8356b = z5;
        this.f8366l = checkoutKMPRememberMe;
        this.m = pVar;
        this.n = pVar2;
        this.f8357c = z6;
        this.f8361g = function02;
        this.f8358d = i10;
        this.f8362h = i11;
    }

    public /* synthetic */ p(C2876h c2876h, c9.c cVar, String str, List list, EnumC2872d enumC2872d, boolean z5, boolean z6, int i10, Function0 function0, Function2 function2, Function1 function1, Function0 function02, int i11, int i12) {
        this.f8363i = c2876h;
        this.f8364j = cVar;
        this.f8365k = str;
        this.f8366l = list;
        this.m = enumC2872d;
        this.f8356b = z5;
        this.f8357c = z6;
        this.f8358d = i10;
        this.f8359e = function0;
        this.n = function2;
        this.f8360f = function1;
        this.f8361g = function02;
        this.f8362h = i12;
    }
}

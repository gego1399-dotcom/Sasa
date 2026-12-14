package K;

import D.C0240m;
import F.C0343l;
import I.InterfaceC0464g;
import I.b0;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p0.C4557b;
import t0.C4828i;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8663a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8664b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8665c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8666d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8667e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f8668f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f8669g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f8670h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f8671i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ kotlin.e f8672j;

    public /* synthetic */ c(InterfaceC4837r interfaceC4837r, s sVar, b0 b0Var, InterfaceC0464g interfaceC0464g, C4828i c4828i, C0343l c0343l, boolean z5, C0240m c0240m, Function1 function1, int i10) {
        this.f8665c = interfaceC4837r;
        this.f8666d = sVar;
        this.f8667e = b0Var;
        this.f8668f = interfaceC0464g;
        this.f8669g = c4828i;
        this.f8670h = c0343l;
        this.f8664b = z5;
        this.f8671i = c0240m;
        this.f8672j = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DesignTokens designTokens;
        C4557b c4557b;
        switch (this.f8663a) {
            case 0:
                ((Integer) obj2).getClass();
                Qb.a.b((InterfaceC4837r) this.f8665c, (s) this.f8666d, (b0) this.f8667e, (InterfaceC0464g) this.f8668f, (C4828i) this.f8669g, (C0343l) this.f8670h, this.f8664b, (C0240m) this.f8671i, (Function1) this.f8672j, (InterfaceC3500o) obj, C3474b.t(196609));
                break;
            default:
                DesignTokens designTokens2 = (DesignTokens) this.f8665c;
                SavedCardRowItem savedCardRowItem = (SavedCardRowItem) this.f8666d;
                Function2 function2 = (Function2) this.f8667e;
                Function2 function22 = (Function2) this.f8668f;
                m9.l lVar = (m9.l) this.f8669g;
                PaymentState paymentState = (PaymentState) this.f8670h;
                Function0 function0 = (Function0) this.f8671i;
                Function0 function02 = (Function0) this.f8672j;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Integer) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    if (this.f8664b) {
                        c3507s.W(-372208633);
                        designTokens = designTokens2;
                        c4557b = p0.h.d(1779940875, new G7.a(lVar, designTokens, paymentState, function0, 7), c3507s);
                        c3507s.p(false);
                    } else {
                        designTokens = designTokens2;
                        c3507s.W(-371901733);
                        c3507s.p(false);
                        c4557b = null;
                    }
                    kc.d.l(designTokens, savedCardRowItem, true, function2, null, false, null, null, "stored_card_default_row", c4557b, function22, false, false, p0.h.d(1333741586, new Aj.b(20, lVar, function02), c3507s), c3507s, DesignTokens.$stable | 100663680 | (SavedCardRowItem.$stable << 3), 3504, 240);
                } else {
                    c3507s.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ c(boolean z5, DesignTokens designTokens, SavedCardRowItem savedCardRowItem, Function2 function2, Function2 function22, m9.l lVar, PaymentState paymentState, Function0 function0, Function0 function02) {
        this.f8664b = z5;
        this.f8665c = designTokens;
        this.f8666d = savedCardRowItem;
        this.f8667e = function2;
        this.f8668f = function22;
        this.f8669g = lVar;
        this.f8670h = paymentState;
        this.f8671i = function0;
        this.f8672j = function02;
    }
}

package I;

import V3.AbstractC0990u;
import androidx.lifecycle.InterfaceC1349x;
import com.checkout.address.model.State;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.google.android.gms.internal.auth.AbstractC2083t;
import h0.C3474b;
import h0.InterfaceC3500o;
import h7.C3553a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p0.C4557b;
import r2.AbstractC4689c;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class E implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6723a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6724b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6725c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6727e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6728f;

    public /* synthetic */ E(DesignTokens designTokens, W9.p pVar, Function0 function0, InterfaceC4837r interfaceC4837r, int i10) {
        this.f6723a = 1;
        this.f6726d = designTokens;
        this.f6727e = pVar;
        this.f6728f = function0;
        this.f6724b = interfaceC4837r;
        this.f6725c = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f6723a;
        Object obj3 = this.f6726d;
        int i11 = this.f6725c;
        Object obj4 = this.f6727e;
        Object obj5 = this.f6724b;
        Object obj6 = this.f6728f;
        switch (i10) {
            case 0:
                C0460c c0460c = AbstractC0467j.f6825a;
                ((Integer) obj2).getClass();
                G.b((InterfaceC4837r) obj5, (InterfaceC0464g) obj3, (M) obj4, (C4557b) obj6, (InterfaceC3500o) obj, C3474b.t(i11 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                com.bumptech.glide.c.a((DesignTokens) obj3, (W9.p) obj4, (Function0) obj6, (InterfaceC4837r) obj5, (InterfaceC3500o) obj, C3474b.t(i11 | 1));
                break;
            case 2:
                int intValue = ((Integer) obj2).intValue();
                break;
            case 3:
                ((Integer) obj2).getClass();
                com.bumptech.glide.c.d((String) obj3, (c9.c) obj4, (InterfaceC4837r) obj5, (Function0) obj6, (InterfaceC3500o) obj, C3474b.t(i11 | 1));
                break;
            case 4:
                ((Integer) obj2).intValue();
                AbstractC2083t.i((m9.l) obj5, (DesignTokens) obj3, (PaymentState) obj4, (Function0) obj6, (InterfaceC3500o) obj, C3474b.t(i11 | 1));
                break;
            case 5:
                ((Integer) obj2).intValue();
                com.bumptech.glide.d.e((C3553a) obj5, (AbstractC0990u) obj3, (State) obj4, (Function1) obj6, (InterfaceC3500o) obj, C3474b.t(i11 | 1));
                break;
            case 6:
                ((Integer) obj2).intValue();
                ((C4557b) obj6).e(this.f6724b, this.f6726d, this.f6727e, (InterfaceC3500o) obj, C3474b.t(i11) | 1);
                break;
            case 7:
                ((Integer) obj2).getClass();
                io.sentry.config.a.n((InterfaceC4837r) obj5, (String) obj3, (Function2) obj4, (C4557b) obj6, (InterfaceC3500o) obj, C3474b.t(i11 | 1));
                break;
            case 8:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                ((Integer) obj2).getClass();
                int t9 = C3474b.t(i11 | 1);
                AbstractC4689c.a((Boolean) obj5, this.f6726d, (InterfaceC1349x) obj4, (Function1) obj6, interfaceC3500o, t9);
                break;
            default:
                ((Integer) obj2).intValue();
                q8.c.b((G9.j) obj5, (G9.b) obj3, (DesignTokens) obj4, (Function0) obj6, (InterfaceC3500o) obj, C3474b.t(i11 | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ E(Object obj, Object obj2, Object obj3, Object obj4, int i10, int i11) {
        this.f6723a = i11;
        this.f6724b = obj;
        this.f6726d = obj2;
        this.f6727e = obj3;
        this.f6728f = obj4;
        this.f6725c = i10;
    }

    public /* synthetic */ E(String str, c9.c cVar, InterfaceC4837r interfaceC4837r, Function0 function0, int i10) {
        this.f6723a = 3;
        this.f6726d = str;
        this.f6727e = cVar;
        this.f6724b = interfaceC4837r;
        this.f6728f = function0;
        this.f6725c = i10;
    }

    public /* synthetic */ E(C4557b c4557b, Object obj, Object obj2, Object obj3, int i10) {
        this.f6723a = 6;
        this.f6728f = c4557b;
        this.f6724b = obj;
        this.f6726d = obj2;
        this.f6727e = obj3;
        this.f6725c = i10;
    }

    public /* synthetic */ E(InterfaceC4837r interfaceC4837r, InterfaceC0464g interfaceC0464g, M m, C4557b c4557b, int i10) {
        this.f6723a = 0;
        C0460c c0460c = AbstractC0467j.f6825a;
        this.f6724b = interfaceC4837r;
        this.f6726d = interfaceC0464g;
        this.f6727e = m;
        this.f6728f = c4557b;
        this.f6725c = i10;
    }
}

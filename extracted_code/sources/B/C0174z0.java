package B;

import P.AbstractC0664h;
import a0.C1067V;
import aa.C1138d;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.rememberme.model.CustomerInfo;
import com.checkout.components.wallet.GooglePayMediator;
import com.checkout.components.wallet.ui.WalletComponentViewRenderer;
import com.google.android.gms.internal.auth.AbstractC2083t;
import d1.C2836g;
import f7.C3280a;
import h0.C3474b;
import h0.InterfaceC3500o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oi.C4529e;
import p0.C4557b;
import t0.InterfaceC4837r;

/* renamed from: B.z0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0174z0 implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1323a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1324b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1325c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1326d;

    public /* synthetic */ C0174z0(K.j jVar, int i10, Object obj, int i11) {
        this.f1323a = 3;
        this.f1325c = jVar;
        this.f1324b = i10;
        this.f1326d = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit a2;
        switch (this.f1323a) {
            case 0:
                ((Integer) obj2).intValue();
                int t9 = C3474b.t(this.f1324b | 1);
                ((I0) this.f1325c).a(this.f1326d, (InterfaceC3500o) obj, t9);
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((I9.r) this.f1325c).a((CustomerInfo) this.f1326d, (InterfaceC3500o) obj, C3474b.t(this.f1324b | 1));
                break;
            case 2:
                ((Integer) obj2).intValue();
                AbstractC2083t.a((DiComponent) this.f1325c, (Function0) this.f1326d, (InterfaceC3500o) obj, C3474b.t(this.f1324b | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                int t10 = C3474b.t(1);
                ((K.j) this.f1325c).a(this.f1324b, this.f1326d, (InterfaceC3500o) obj, t10);
                break;
            case 4:
                ((Integer) obj2).getClass();
                com.bumptech.glide.d.b((DesignTokens) this.f1325c, (InterfaceC4837r) this.f1326d, (InterfaceC3500o) obj, C3474b.t(this.f1324b | 1));
                break;
            case 5:
                ((Integer) obj2).intValue();
                kotlin.jvm.internal.k.c((W9.p) this.f1325c, (Function0) this.f1326d, (InterfaceC3500o) obj, C3474b.t(this.f1324b | 1));
                break;
            case 6:
                ((Integer) obj2).intValue();
                AbstractC0664h.a((C2836g) this.f1325c, (List) this.f1326d, (InterfaceC3500o) obj, C3474b.t(this.f1324b | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                P.W.f((C1067V) this.f1325c, (C4557b) this.f1326d, (InterfaceC3500o) obj, C3474b.t(this.f1324b | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                io.sentry.config.a.a((String) this.f1325c, (C4557b) this.f1326d, (InterfaceC3500o) obj, C3474b.t(this.f1324b | 1));
                break;
            case 9:
                ((Integer) obj2).intValue();
                Ol.d.c((C1138d) this.f1325c, (Y9.d) this.f1326d, (InterfaceC3500o) obj, C3474b.t(this.f1324b | 1));
                break;
            case 10:
                ((Integer) obj2).intValue();
                C3474b.a((C4529e) this.f1325c, (Function2) this.f1326d, (InterfaceC3500o) obj, C3474b.t(this.f1324b | 1));
                break;
            case 11:
                ((Integer) obj2).intValue();
                C3474b.b((C4529e[]) this.f1325c, (Function2) this.f1326d, (InterfaceC3500o) obj, C3474b.t(this.f1324b | 1));
                break;
            case 12:
                int intValue = ((Integer) obj2).intValue();
                a2 = WalletComponentViewRenderer.a((WalletComponentViewRenderer) this.f1325c, (GooglePayMediator) this.f1326d, this.f1324b, (InterfaceC3500o) obj, intValue);
                break;
            case 13:
                ((Integer) obj2).intValue();
                ((k9.b) this.f1325c).b((PaymentState) this.f1326d, (InterfaceC3500o) obj, C3474b.t(this.f1324b | 1));
                break;
            case 14:
                ((Integer) obj2).intValue();
                l7.l.a((V3.L) this.f1325c, (C3280a) this.f1326d, (InterfaceC3500o) obj, C3474b.t(this.f1324b | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                int t11 = C3474b.t(this.f1324b) | 1;
                ((C4557b) this.f1325c).b(this.f1326d, (InterfaceC3500o) obj, t11);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ C0174z0(Object obj, Object obj2, int i10, int i11) {
        this.f1323a = i11;
        this.f1325c = obj;
        this.f1326d = obj2;
        this.f1324b = i10;
    }
}

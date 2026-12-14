package a0;

import A.s0;
import A0.C0064h;
import A0.C0070n;
import T0.C0929t0;
import com.braze.BrazeUser;
import com.braze.ui.UserJavascriptInterfaceBase;
import com.deliveryhero.adtechsdk.DisplayAd;
import com.deliveryhero.adtechsdk.domain.model.PresentationMode;
import com.deliveryhero.adtechsdk.presentation.DisplayAdViewKt;
import com.deliveryhero.adtechsdk.presentation.DisplayAdViewState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: a0.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1078g implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19545a = 2;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19546b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19547c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19548d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f19549e;

    public /* synthetic */ C1078g(UserJavascriptInterfaceBase userJavascriptInterfaceBase, String str, String str2, boolean z5) {
        this.f19547c = userJavascriptInterfaceBase;
        this.f19548d = str;
        this.f19549e = str2;
        this.f19546b = z5;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit DisplayAdView$lambda$11$lambda$10;
        Unit customUserAttributeJSON$lambda$18;
        switch (this.f19545a) {
            case 0:
                Function0 function0 = (Function0) this.f19547c;
                C0064h c0064h = (C0064h) this.f19548d;
                C0070n c0070n = (C0070n) this.f19549e;
                S0.M m = (S0.M) obj;
                m.a();
                C0.b bVar = m.f14674a;
                if (!((Boolean) function0.invoke()).booleanValue()) {
                    return Unit.INSTANCE;
                }
                if (this.f19546b) {
                    long o02 = bVar.o0();
                    com.google.android.gms.auth.api.signin.internal.i iVar = bVar.f2201b;
                    long G5 = iVar.G();
                    iVar.v().k();
                    try {
                        ((s0) iVar.f28677b).H(-1.0f, 1.0f, o02);
                        bVar.c(c0064h, c0070n);
                    } finally {
                        iVar.v().i();
                        iVar.O(G5);
                    }
                } else {
                    bVar.c(c0064h, c0070n);
                }
                return Unit.INSTANCE;
            case 1:
                DisplayAdView$lambda$11$lambda$10 = DisplayAdViewKt.DisplayAdView$lambda$11$lambda$10((DisplayAdViewState) this.f19547c, (DisplayAd) this.f19548d, this.f19546b, (PresentationMode) this.f19549e, (C0929t0) obj);
                return DisplayAdView$lambda$11$lambda$10;
            default:
                customUserAttributeJSON$lambda$18 = UserJavascriptInterfaceBase.setCustomUserAttributeJSON$lambda$18((UserJavascriptInterfaceBase) this.f19547c, (String) this.f19548d, (String) this.f19549e, this.f19546b, (BrazeUser) obj);
                return customUserAttributeJSON$lambda$18;
        }
    }

    public /* synthetic */ C1078g(DisplayAdViewState displayAdViewState, DisplayAd displayAd, boolean z5, PresentationMode presentationMode) {
        this.f19547c = displayAdViewState;
        this.f19548d = displayAd;
        this.f19546b = z5;
        this.f19549e = presentationMode;
    }

    public /* synthetic */ C1078g(Function0 function0, boolean z5, C0064h c0064h, C0070n c0070n) {
        this.f19547c = function0;
        this.f19546b = z5;
        this.f19548d = c0064h;
        this.f19549e = c0070n;
    }
}

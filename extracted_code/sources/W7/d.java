package W7;

import D.C0230c;
import D.I;
import android.content.Context;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.checkout.components.interfaces.uicustomisation.designtoken.ColorTokens;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import gl.l0;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p9.C4574h;
import q9.C4651b;
import r9.C4711i;
import t8.AbstractC4864c;
import u8.C4910c;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17632a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f17633b;

    public /* synthetic */ d(k kVar, int i10) {
        this.f17632a = i10;
        this.f17633b = kVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object value;
        ColorTokens colorTokens;
        int i10 = this.f17632a;
        k kVar = this.f17633b;
        switch (i10) {
            case 0:
                return (Map) ((Lazy) kVar.f17691y.f17631c).getValue();
            case 1:
                if (kVar.f17669V) {
                    return kVar.f17692z.invoke();
                }
                return null;
            case 2:
                return (PaymentMethodComponent) kotlin.collections.y.o(PaymentMethodName.INSTANCE.getStoredCard(), kVar.f17649B);
            case 3:
                k9.b l10 = kVar.l();
                if (l10 != null) {
                    l10.f50554a.e();
                }
                return Unit.INSTANCE;
            case 4:
                k9.b l11 = kVar.l();
                if (l11 != null) {
                    k9.j jVar = l11.f50554a;
                    l0 l0Var = jVar.m;
                    do {
                        value = l0Var.getValue();
                        k9.h hVar = k9.h.f50578a;
                    } while (!l0Var.h(value, k9.k.a((k9.k) value, null, 6)));
                    if (!jVar.f50602w) {
                        jVar.c(C4574h.f53945a);
                    }
                }
                return Unit.INSTANCE;
            case 5:
                k9.b l12 = kVar.l();
                if (l12 != null) {
                    return l12.f50554a.f();
                }
                return null;
            case 6:
                Context context = kVar.f17670a.f5615a;
                Object obj = AbstractC4864c.f55144a;
                Intrinsics.d(context, "<this>");
                boolean z5 = false;
                try {
                    if (Q8.b.a(context) != null) {
                        if (v.h.d(context, CollectionsKt.emptyList(), false) != null) {
                            z5 = true;
                        }
                    }
                } catch (Exception unused) {
                }
                return Boolean.valueOf(z5);
            case 7:
                return kVar.f17670a.f5615a.getPackageName();
            default:
                k kVar2 = this.f17633b;
                C4651b c4651b = kVar2.f17679j;
                I i11 = new I(0, kVar2.f17664Q, J8.a.class, "current", "current()Landroid/app/Activity;", 0, 4);
                C4910c logger = kVar2.f17675f;
                C0230c c0230c = new C0230c(1, kVar2, k.class, "buildRedirectOutcomeHandler", "buildRedirectOutcomeHandler$core_standardRelease(Lcom/checkout/components/redirecthandler/RedirectOutcome;)V", 0, 8);
                C4711i c4711i = kVar2.f17663P;
                DesignTokens designTokens = kVar2.f17670a.f5620f;
                long colorFormBackground = (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? 4294967295L : colorTokens.getColorFormBackground();
                boolean booleanValue = ((Boolean) kVar2.f17656I.getValue()).booleanValue();
                c4651b.getClass();
                Intrinsics.d(logger, "logger");
                return new q9.d(i11, logger, c0230c, c4711i, (int) colorFormBackground, booleanValue);
        }
    }
}

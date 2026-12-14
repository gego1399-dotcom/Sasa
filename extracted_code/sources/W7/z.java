package W7;

import D.C0230c;
import V7.C1004i;
import com.checkout.components.interfaces.component.PaymentButtonAction;
import de.C2959j;
import dl.AbstractC3026C;
import dl.G;
import dl.W;
import kl.C4061e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import u8.C4910c;

/* loaded from: classes3.dex */
public final class z implements Kj.o {

    /* renamed from: a, reason: collision with root package name */
    public final C4910c f17750a;

    /* renamed from: b, reason: collision with root package name */
    public final G f17751b;

    /* renamed from: c, reason: collision with root package name */
    public final C2959j f17752c;

    /* renamed from: d, reason: collision with root package name */
    public final String f17753d;

    /* renamed from: e, reason: collision with root package name */
    public final C1004i f17754e;

    /* renamed from: f, reason: collision with root package name */
    public final C0230c f17755f;

    /* renamed from: g, reason: collision with root package name */
    public final W2.o f17756g;

    /* renamed from: h, reason: collision with root package name */
    public final AbstractC3026C f17757h;

    public z(C0230c c0230c, C1004i c1004i, W2.o oVar, C2959j c2959j, G g8, String str, C4910c c4910c) {
        C4061e c4061e = W.f42970a;
        el.c callbackDispatcher = il.o.f47249a;
        Intrinsics.d(callbackDispatcher, "callbackDispatcher");
        this.f17750a = c4910c;
        this.f17751b = g8;
        this.f17752c = c2959j;
        this.f17753d = str;
        this.f17754e = c1004i;
        this.f17755f = c0230c;
        this.f17756g = oVar;
        this.f17757h = callbackDispatcher;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        G8.o componentCallback = (G8.o) obj;
        PaymentButtonAction paymentButtonAction = (PaymentButtonAction) obj2;
        Function0 getComponent = (Function0) obj3;
        Function0 getNewCardComponent = (Function0) obj4;
        Intrinsics.d(componentCallback, "componentCallback");
        Intrinsics.d(paymentButtonAction, "paymentButtonAction");
        Intrinsics.d(getComponent, "getComponent");
        Intrinsics.d(getNewCardComponent, "getNewCardComponent");
        return new Km.f(getComponent, this, componentCallback, getNewCardComponent, paymentButtonAction, 5);
    }
}

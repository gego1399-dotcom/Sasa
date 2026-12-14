package W7;

import A.B;
import Qk.C;
import Qk.M;
import Qk.Q;
import Qk.a0;
import ak.InterfaceC1201t;
import com.checkout.components.interfaces.component.ComponentProvider;
import com.checkout.components.interfaces.component.PaymentMethodComponentFactory;
import com.checkout.components.ui.model.CardScheme;
import dk.AbstractC3012h;
import dk.AbstractC3018n;
import dk.AbstractC3023t;
import dk.C3010f;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import u8.C4910c;

/* loaded from: classes3.dex */
public final class c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17629a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f17630b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f17631c;

    public /* synthetic */ c(AbstractC3018n abstractC3018n, Object obj, int i10) {
        this.f17629a = i10;
        this.f17631c = abstractC3018n;
        this.f17630b = obj;
    }

    public void a(ComponentProvider componentProvider, LinkedHashMap linkedHashMap) {
        C4910c c4910c = (C4910c) this.f17630b;
        String componentName = componentProvider.getComponentName();
        PaymentMethodComponentFactory paymentMethodComponentFactory = (PaymentMethodComponentFactory) linkedHashMap.get(componentProvider.getComponentName());
        K8.c.c(c4910c, "component_already_registered", "ServiceLoaderError", B.q(j0.f.p("Duplicate ComponentProvider for '", componentName, "': ", paymentMethodComponentFactory != null ? paymentMethodComponentFactory.getClass().getName() : null, " is being overridden by "), componentProvider.getClass().getName(), "."), null, 8);
    }

    public void b(Throwable th2) {
        Throwable cause = th2.getCause();
        String B10 = cause != null ? B.B(" | caused by ", cause.getClass().getName(), ": ", cause.getMessage()) : null;
        if (B10 == null) {
            B10 = "";
        }
        C4910c c4910c = (C4910c) this.f17630b;
        String simpleName = th2.getClass().getSimpleName();
        String message = th2.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        StringBuilder p10 = j0.f.p("[", simpleName, "] ", message, ". Cause info: ");
        p10.append(B10);
        K8.c.c(c4910c, "component_failed_to_load", "ServiceLoaderError", p10.toString(), kotlin.jvm.internal.k.X(th2), 16);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f17629a) {
            case 0:
                return (Map) ((Lazy) this.f17631c).getValue();
            case 1:
                M.f12994b.getClass();
                M m = M.f12995c;
                Q v10 = ((AbstractC3012h) this.f17631c).v();
                List list = Collections.EMPTY_LIST;
                C3010f c3010f = new C3010f(0, this);
                Pk.b NO_LOCKS = Pk.l.f12504e;
                Intrinsics.c(NO_LOCKS, "NO_LOCKS");
                return C.d(new Jk.k(NO_LOCKS, c3010f), m, v10, list, false);
            case 2:
                Zk.l lVar = new Zk.l();
                Iterator it = ((AbstractC3023t) this.f17631c).k().iterator();
                while (it.hasNext()) {
                    lVar.add(((InterfaceC1201t) it.next()).c((a0) this.f17630b));
                }
                return lVar;
            default:
                ((Function1) this.f17630b).invoke((CardScheme) this.f17631c);
                return Unit.INSTANCE;
        }
    }

    public c(Function1 function1, CardScheme cardScheme) {
        this.f17629a = 3;
        this.f17630b = function1;
        this.f17631c = cardScheme;
    }

    public c(C4910c c4910c) {
        this.f17629a = 0;
        this.f17630b = c4910c;
        this.f17631c = LazyKt.lazy(new U.m(10, this));
    }
}

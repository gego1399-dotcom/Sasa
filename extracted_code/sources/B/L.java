package B;

import D.C0230c;
import O4.C0647n;
import P4.C0686e;
import V3.AbstractC0990u;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.foreground.SystemForegroundService;
import com.braze.Braze;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.model.CardMetadata;
import com.checkout.components.interfaces.model.ComponentName;
import com.checkout.components.interfaces.model.PaymentMethodName;
import com.deliveryhero.adtechsdk.data.repository.OpenMeasurementRepositoryImpl;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import e0.t1;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p9.C4573g;
import p9.InterfaceC4576j;

/* loaded from: classes3.dex */
public final /* synthetic */ class L implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1035a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1036b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1037c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1038d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1039e;

    public /* synthetic */ L(Number number, G g8, Number number2, E e10) {
        this.f1035a = 0;
        this.f1036b = number;
        this.f1038d = g8;
        this.f1037c = number2;
        this.f1039e = e10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit logPushNotificationActionClicked$lambda$67;
        AdtechResult.Success createSession$lambda$1;
        Function0 function0;
        CardMetadata cardMetadata;
        Function1 function1;
        switch (this.f1035a) {
            case 0:
                Number number = (Number) this.f1036b;
                G g8 = (G) this.f1038d;
                Number number2 = (Number) this.f1037c;
                E e10 = (E) this.f1039e;
                if (!Intrinsics.areEqual(number, g8.f995a) || !Intrinsics.areEqual(number2, g8.f996b)) {
                    g8.f995a = number;
                    g8.f996b = number2;
                    g8.f999e = new C0170x0(e10, g8.f997c, number, number2, null);
                    ((h0.H0) g8.f1003i.f1031b).setValue(Boolean.TRUE);
                    g8.f1000f = false;
                    g8.f1001g = true;
                }
                return Unit.INSTANCE;
            case 1:
                logPushNotificationActionClicked$lambda$67 = Braze.logPushNotificationActionClicked$lambda$67((String) this.f1036b, (Braze) this.f1037c, (String) this.f1038d, (String) this.f1039e);
                return logPushNotificationActionClicked$lambda$67;
            case 2:
                return com.braze.managers.g0.a((String) this.f1036b, (String) this.f1037c, (String) this.f1038d, (com.braze.managers.g0) this.f1039e);
            case 3:
                X4.p pVar = (X4.p) this.f1036b;
                UUID uuid = (UUID) this.f1037c;
                C0647n c0647n = (C0647n) this.f1038d;
                Context context = (Context) this.f1039e;
                String uuid2 = uuid.toString();
                W4.o c2 = pVar.f18295c.c(uuid2);
                if (c2 == null || c2.f17584b.a()) {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                C0686e c0686e = (C0686e) pVar.f18294b;
                synchronized (c0686e.f12287k) {
                    try {
                        O4.y.c().getClass();
                        P4.K k10 = (P4.K) c0686e.f12283g.remove(uuid2);
                        if (k10 != null) {
                            if (c0686e.f12277a == null) {
                                PowerManager.WakeLock a2 = X4.m.a(c0686e.f12278b);
                                c0686e.f12277a = a2;
                                a2.acquire();
                            }
                            c0686e.f12282f.put(uuid2, k10);
                            c0686e.f12278b.startForegroundService(V4.b.b(c0686e.f12278b, Vb.c.v(k10.f12246a), c0647n));
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                W4.i v10 = Vb.c.v(c2);
                String str = V4.b.f16744j;
                Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                intent.setAction("ACTION_NOTIFY");
                intent.putExtra("KEY_NOTIFICATION_ID", c0647n.f11140a);
                intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c0647n.f11141b);
                intent.putExtra("KEY_NOTIFICATION", c0647n.f11142c);
                intent.putExtra("KEY_WORKSPEC_ID", v10.f17570a);
                intent.putExtra("KEY_GENERATION", v10.f17571b);
                context.startService(intent);
                return null;
            case 4:
                dl.J.x((dl.G) this.f1036b, null, null, new A.F((t1) this.f1037c, (AbstractC0990u) this.f1038d, (Function0) this.f1039e, null, 20), 3);
                return Unit.INSTANCE;
            case 5:
                createSession$lambda$1 = OpenMeasurementRepositoryImpl.createSession$lambda$1((OpenMeasurementRepositoryImpl) this.f1036b, (String) this.f1037c, (Creative) this.f1038d, (AdtechSDKSettings) this.f1039e);
                return createSession$lambda$1;
            default:
                n8.f fVar = (n8.f) this.f1036b;
                ComponentName methodName = (ComponentName) this.f1037c;
                C0230c c0230c = (C0230c) this.f1038d;
                PaymentMethodComponent paymentMethodComponent = (PaymentMethodComponent) this.f1039e;
                Intrinsics.d(methodName, "methodName");
                PaymentMethodName.Companion companion = PaymentMethodName.INSTANCE;
                if (Intrinsics.areEqual(methodName, companion.getCard())) {
                    InterfaceC4576j q5 = fVar.f52204y.q();
                    C4573g c4573g = q5 instanceof C4573g ? (C4573g) q5 : null;
                    if (!Intrinsics.areEqual(c4573g != null ? c4573g.f53944a : null, companion.getCard()) && (function0 = fVar.f52205z) != null && (cardMetadata = (CardMetadata) function0.invoke()) != null && (function1 = fVar.f52203A) != null) {
                    }
                }
                c0230c.invoke(paymentMethodComponent);
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ L(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f1035a = i10;
        this.f1036b = obj;
        this.f1037c = obj2;
        this.f1038d = obj3;
        this.f1039e = obj4;
    }
}

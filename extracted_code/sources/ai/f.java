package ai;

import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import de.C2950a;
import de.J;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f implements Sh.i {

    /* renamed from: a, reason: collision with root package name */
    public final A6.c f19954a;

    /* renamed from: b, reason: collision with root package name */
    public final W2.o f19955b;

    /* renamed from: c, reason: collision with root package name */
    public C1154a f19956c;

    /* renamed from: d, reason: collision with root package name */
    public C1154a f19957d;

    public f(A6.c cVar, W2.o oVar) {
        this.f19954a = cVar;
        this.f19955b = oVar;
    }

    @Override // Sh.i
    public final void onCancel(Object obj) {
        A6.c cVar = this.f19954a;
        de.p pVar = (de.p) cVar.f655b;
        try {
            C1154a c1154a = this.f19956c;
            if (c1154a != null) {
                cVar.D(new J(pVar, c1154a, cVar.v()));
                this.f19956c = null;
            }
            C1154a c1154a2 = this.f19957d;
            if (c1154a2 != null) {
                cVar.D(new C2950a(pVar, c1154a2, cVar.v()));
                this.f19957d = null;
            }
            ((Sh.j) this.f19955b.f17407b).a(null);
        } catch (Exception e10) {
            Log.w("EventStreamHandler", "Error during cleanup: " + e10.getMessage());
        }
    }

    @Override // Sh.i
    public final void onListen(Object obj, Sh.g gVar) {
        A6.c cVar = this.f19954a;
        de.p pVar = (de.p) cVar.f655b;
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
        Object obj2 = ((Map) obj).get("eventType");
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj2;
        if (Intrinsics.areEqual(AppMeasurementSdk.ConditionalUserProperty.VALUE, str)) {
            C1154a c1154a = new C1154a((Sh.h) gVar, AppMeasurementSdk.ConditionalUserProperty.VALUE);
            this.f19956c = c1154a;
            Intrinsics.checkNotNull(c1154a);
            cVar.b(new J(pVar, c1154a, cVar.v()));
            return;
        }
        C1154a c1154a2 = new C1154a((Sh.h) gVar, str);
        this.f19957d = c1154a2;
        Intrinsics.checkNotNull(c1154a2);
        cVar.b(new C2950a(pVar, c1154a2, cVar.v()));
    }
}

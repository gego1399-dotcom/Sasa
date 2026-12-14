package oi;

import A.B;
import G0.C0398g;
import Gl.L;
import Mi.f;
import android.os.SystemClock;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import dl.C3064r0;
import dl.E0;
import dl.G0;
import dl.Y;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.k;
import kotlinx.serialization.descriptors.SerialDescriptor;
import q0.C4621d;
import q0.InterfaceC4623f;
import q1.AbstractC4630b;
import r0.s;
import r0.t;
import r9.C4708f;
import r9.C4712j;
import r9.C4715m;
import sl.C4818d;
import u8.C4910c;
import ug.n0;
import ui.AbstractC4976t;
import ui.C4969l;
import ui.E;
import ui.InterfaceC4975s;
import ul.C5007a;
import ul.i;
import v9.y;
import wl.C5129B;
import wl.y0;
import wl.z0;
import xi.EnumC5214e;
import y.C5247E;
import yi.C5351c;

/* renamed from: oi.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C4528d implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53554a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f53555b;

    public /* synthetic */ C4528d(int i10, Object obj) {
        this.f53554a = i10;
        this.f53555b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = null;
        switch (this.f53554a) {
            case 0:
                InterfaceC4975s interfaceC4975s = (InterfaceC4975s) this.f53555b;
                C4526b scope = (C4526b) obj;
                Intrinsics.d(scope, "scope");
                f fVar = (f) scope.f53548h.a(AbstractC4976t.f55935a, new o6.a(1));
                Object obj2 = ((LinkedHashMap) scope.f53550j.f53560e).get(interfaceC4975s.getKey());
                Intrinsics.checkNotNull(obj2);
                Object o3 = interfaceC4975s.o((Function1) obj2);
                interfaceC4975s.e(o3, scope);
                fVar.f(interfaceC4975s.getKey(), o3);
                return Unit.INSTANCE;
            case 1:
                InterfaceC4623f interfaceC4623f = ((C4621d) this.f53555b).f54232c;
                return Boolean.valueOf(interfaceC4623f != null ? interfaceC4623f.d(obj) : true);
            case 2:
                t tVar = (t) this.f53555b;
                synchronized (tVar.f54489g) {
                    s sVar = tVar.f54491i;
                    Intrinsics.checkNotNull(sVar);
                    Object obj3 = sVar.f54472b;
                    Intrinsics.checkNotNull(obj3);
                    int i10 = sVar.f54474d;
                    C5247E c5247e = sVar.f54473c;
                    if (c5247e == null) {
                        c5247e = new C5247E();
                        sVar.f54473c = c5247e;
                        sVar.f54476f.m(obj3, c5247e);
                        Unit unit = Unit.INSTANCE;
                    }
                    sVar.c(obj, i10, obj3, c5247e);
                }
                return Unit.INSTANCE;
            case 3:
                C4715m c4715m = (C4715m) this.f53555b;
                String reason = (String) obj;
                Intrinsics.d(reason, "reason");
                C4712j c4712j = c4715m.f54572h;
                C0398g c0398g = new C0398g(12, (byte) 0);
                c0398g.h(c4712j.f54559h, "presentation");
                c0398g.h("redirect_dropped", "type");
                c0398g.h(reason, Param.REASON);
                c0398g.h(c4712j.f54555d, "domain");
                c0398g.h(Boolean.valueOf(c4712j.f54556e), "warmup_active");
                long j10 = c4712j.f54554c;
                c0398g.h(Long.valueOf(j10 > 0 ? SystemClock.elapsedRealtime() - j10 : 0L), "time_since_redirect_started_ms");
                c0398g.h(Boolean.valueOf(c4712j.f54557f), "navigation_failed");
                c0398g.h(Boolean.valueOf(c4712j.f54558g), "navigation_finished");
                ((C4910c) c4712j.f54552a).h("Redirect Custom Tab error", c4712j.f54553b, B.B("type=redirect_dropped|reason=", reason, "|domain=", c4712j.f54555d), CollectionsKt.T(c0398g.f5385b, HiAnalyticsConstant.REPORT_VAL_SEPARATOR, null, null, null, 62));
                C4708f c4708f = c4715m.f54576l;
                if (c4708f != null) {
                    c4708f.f54538a.getApplication().unregisterActivityLifecycleCallbacks(c4708f);
                }
                c4715m.f54576l = null;
                c4715m.f54567c.invoke(c4712j.a("dismissed", "redirect_dropped", null));
                c4715m.c();
                return Unit.INSTANCE;
            case 4:
                C4526b c4526b = (C4526b) this.f53555b;
                if (((Throwable) obj) != null) {
                    c4526b.f53549i.a(Di.a.f3567e);
                }
                return Unit.INSTANCE;
            case 5:
                L l10 = (L) this.f53555b;
                if (l10 != null) {
                    l10.close();
                }
                return Unit.INSTANCE;
            case 6:
                C4818d c4818d = (C4818d) this.f53555b;
                C5007a buildSerialDescriptor = (C5007a) obj;
                Intrinsics.d(buildSerialDescriptor, "$this$buildSerialDescriptor");
                C5007a.a(buildSerialDescriptor, "type", y0.f57263b);
                C5007a.a(buildSerialDescriptor, AppMeasurementSdk.ConditionalUserProperty.VALUE, AbstractC4630b.g("kotlinx.serialization.Polymorphic<" + c4818d.f54951a.v() + '>', i.f56471k, new SerialDescriptor[0]));
                List list = c4818d.f54952b;
                Intrinsics.d(list, "<set-?>");
                buildSerialDescriptor.f56443b = list;
                return Unit.INSTANCE;
            case 7:
                C4529e c4529e = (C4529e) this.f53555b;
                C4969l HttpResponseValidator = (C4969l) obj;
                Intrinsics.d(HttpResponseValidator, "$this$HttpResponseValidator");
                HttpResponseValidator.f55918c = c4529e.f53558c;
                HttpResponseValidator.f55916a.add(new Mi.b(2, continuation));
                return Unit.INSTANCE;
            case 8:
                ((C3064r0) this.f53555b).h0();
                return Unit.INSTANCE;
            case 9:
                G0 g02 = (G0) this.f53555b;
                Throwable th2 = (Throwable) obj;
                Am.b bVar = E.f55855a;
                if (th2 != null) {
                    bVar.r("Cancelling request because engine Job failed with error: " + th2);
                    g02.b(k.a("Engine failed", th2));
                } else {
                    bVar.r("Cancelling request because engine Job completed");
                    g02.h0();
                }
                return Unit.INSTANCE;
            case 10:
                ((Y) this.f53555b).dispose();
                return Unit.INSTANCE;
            case 11:
                ((E0) this.f53555b).b(null);
                return Unit.INSTANCE;
            case 12:
                C5129B c5129b = (C5129B) this.f53555b;
                C5007a buildSerialDescriptor2 = (C5007a) obj;
                Intrinsics.d(buildSerialDescriptor2, "$this$buildSerialDescriptor");
                List list2 = (List) c5129b.f57132c;
                Intrinsics.d(list2, "<set-?>");
                buildSerialDescriptor2.f56443b = list2;
                return Unit.INSTANCE;
            case 13:
                z0 z0Var = (z0) this.f53555b;
                C5007a buildClassSerialDescriptor = (C5007a) obj;
                Intrinsics.d(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
                C5007a.a(buildClassSerialDescriptor, "first", z0Var.f57269a.getDescriptor());
                C5007a.a(buildClassSerialDescriptor, "second", z0Var.f57270b.getDescriptor());
                C5007a.a(buildClassSerialDescriptor, "third", z0Var.f57271c.getDescriptor());
                return Unit.INSTANCE;
            default:
                EnumC5214e enumC5214e = (EnumC5214e) this.f53555b;
                C5351c prepare = (C5351c) obj;
                Intrinsics.d(prepare, "$this$prepare");
                prepare.f58536b = new n0(19);
                prepare.f58535a = new y(enumC5214e, continuation, 8);
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ C4528d(C4526b c4526b, Ci.c cVar) {
        this.f53554a = 4;
        this.f53555b = c4526b;
    }
}

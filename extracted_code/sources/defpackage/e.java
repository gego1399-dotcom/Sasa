package defpackage;

import Ah.a;
import Ah.c;
import Em.X;
import Rh.C;
import Rh.J;
import Sh.b;
import Sh.f;
import Sh.n;
import android.app.Activity;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ e f43049a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f43050b = LazyKt.lazy(new c(0));

    public static void a(e eVar, f binaryMessenger, final c cVar) {
        eVar.getClass();
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        String concat = "".length() > 0 ? ".".concat("") : "";
        String p10 = C.p("dev.flutter.pigeon.wakelock_plus_platform_interface.WakelockPlusApi.toggle", concat);
        Lazy lazy = f43050b;
        Object obj = null;
        X x10 = new X(binaryMessenger, p10, (n) lazy.getValue(), obj, 3);
        if (cVar != null) {
            final int i10 = 0;
            x10.q(new b() { // from class: d
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List j11;
                    List j12;
                    Activity activity;
                    switch (i10) {
                        case 0:
                            f fVar = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type <root>.ToggleMessage");
                            try {
                                ((c) fVar).a((b) obj3);
                                j11 = o.h(null);
                            } catch (Throwable th2) {
                                j11 = Zl.b.j(th2);
                            }
                            j10.k(j11);
                            return;
                        default:
                            try {
                                Ah.b bVar = ((c) cVar).f830a;
                                Intrinsics.checkNotNull(bVar);
                                activity = bVar.f829a;
                            } catch (Throwable th3) {
                                j12 = Zl.b.j(th3);
                            }
                            if (activity == null) {
                                throw new a();
                            }
                            Intrinsics.checkNotNull(activity);
                            j12 = o.h(new a(Boolean.valueOf((activity.getWindow().getAttributes().flags & 128) != 0)));
                            j10.k(j12);
                            return;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, C.p("dev.flutter.pigeon.wakelock_plus_platform_interface.WakelockPlusApi.isEnabled", concat), (n) lazy.getValue(), obj, 3);
        if (cVar == null) {
            x11.q(null);
        } else {
            final int i11 = 1;
            x11.q(new b() { // from class: d
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List j11;
                    List j12;
                    Activity activity;
                    switch (i11) {
                        case 0:
                            f fVar = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type <root>.ToggleMessage");
                            try {
                                ((c) fVar).a((b) obj3);
                                j11 = o.h(null);
                            } catch (Throwable th2) {
                                j11 = Zl.b.j(th2);
                            }
                            j10.k(j11);
                            return;
                        default:
                            try {
                                Ah.b bVar = ((c) cVar).f830a;
                                Intrinsics.checkNotNull(bVar);
                                activity = bVar.f829a;
                            } catch (Throwable th3) {
                                j12 = Zl.b.j(th3);
                            }
                            if (activity == null) {
                                throw new a();
                            }
                            Intrinsics.checkNotNull(activity);
                            j12 = o.h(new a(Boolean.valueOf((activity.getWindow().getAttributes().flags & 128) != 0)));
                            j10.k(j12);
                            return;
                    }
                }
            });
        }
    }
}

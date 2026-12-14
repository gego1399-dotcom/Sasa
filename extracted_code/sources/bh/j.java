package bh;

import Em.X;
import Rh.C;
import Rh.J;
import Sh.n;
import eh.InterfaceC3213a;
import io.sentry.Sentry;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ j f23147a = new j();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f23148b = LazyKt.lazy(new b6.l(20));

    public static void a(j jVar, Sh.f binaryMessenger, final k kVar) {
        jVar.getClass();
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        String concat = "".length() > 0 ? ".".concat("") : "";
        String p10 = C.p("dev.flutter.pigeon.com.talabat.performance.kit.StabilityApi.isCrashedLastRun", concat);
        Lazy lazy = f23148b;
        Object obj = null;
        X x10 = new X(binaryMessenger, p10, (n) lazy.getValue(), obj, 3);
        if (kVar != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: bh.i
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List v02;
                    List v03;
                    List v04;
                    switch (i10) {
                        case 0:
                            try {
                                ((X) kVar).getClass();
                                Boolean isCrashedLastRun = Sentry.isCrashedLastRun();
                                v02 = o.h(Boolean.valueOf(isCrashedLastRun != null ? isCrashedLastRun.booleanValue() : false));
                            } catch (Throwable th2) {
                                v02 = za.i.v0(th2);
                            }
                            j10.k(v02);
                            break;
                        case 1:
                            k kVar2 = kVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((X) kVar2).r(((Long) obj3).longValue());
                                v03 = o.h(null);
                            } catch (Throwable th3) {
                                v03 = za.i.v0(th3);
                            }
                            j10.k(v03);
                            break;
                        default:
                            try {
                                X x11 = (X) kVar;
                                InterfaceC3213a interfaceC3213a = (InterfaceC3213a) x11.f4421e;
                                if (interfaceC3213a != null) {
                                    interfaceC3213a.stop();
                                }
                                x11.f4421e = null;
                                v04 = o.h(null);
                            } catch (Throwable th4) {
                                v04 = za.i.v0(th4);
                            }
                            j10.k(v04);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, C.p("dev.flutter.pigeon.com.talabat.performance.kit.StabilityApi.startWatchdog", concat), (n) lazy.getValue(), obj, 3);
        if (kVar != null) {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: bh.i
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List v02;
                    List v03;
                    List v04;
                    switch (i11) {
                        case 0:
                            try {
                                ((X) kVar).getClass();
                                Boolean isCrashedLastRun = Sentry.isCrashedLastRun();
                                v02 = o.h(Boolean.valueOf(isCrashedLastRun != null ? isCrashedLastRun.booleanValue() : false));
                            } catch (Throwable th2) {
                                v02 = za.i.v0(th2);
                            }
                            j10.k(v02);
                            break;
                        case 1:
                            k kVar2 = kVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((X) kVar2).r(((Long) obj3).longValue());
                                v03 = o.h(null);
                            } catch (Throwable th3) {
                                v03 = za.i.v0(th3);
                            }
                            j10.k(v03);
                            break;
                        default:
                            try {
                                X x112 = (X) kVar;
                                InterfaceC3213a interfaceC3213a = (InterfaceC3213a) x112.f4421e;
                                if (interfaceC3213a != null) {
                                    interfaceC3213a.stop();
                                }
                                x112.f4421e = null;
                                v04 = o.h(null);
                            } catch (Throwable th4) {
                                v04 = za.i.v0(th4);
                            }
                            j10.k(v04);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, C.p("dev.flutter.pigeon.com.talabat.performance.kit.StabilityApi.stopWatchdog", concat), (n) lazy.getValue(), obj, 3);
        if (kVar == null) {
            x12.q(null);
        } else {
            final int i12 = 2;
            x12.q(new Sh.b() { // from class: bh.i
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List v02;
                    List v03;
                    List v04;
                    switch (i12) {
                        case 0:
                            try {
                                ((X) kVar).getClass();
                                Boolean isCrashedLastRun = Sentry.isCrashedLastRun();
                                v02 = o.h(Boolean.valueOf(isCrashedLastRun != null ? isCrashedLastRun.booleanValue() : false));
                            } catch (Throwable th2) {
                                v02 = za.i.v0(th2);
                            }
                            j10.k(v02);
                            break;
                        case 1:
                            k kVar2 = kVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((X) kVar2).r(((Long) obj3).longValue());
                                v03 = o.h(null);
                            } catch (Throwable th3) {
                                v03 = za.i.v0(th3);
                            }
                            j10.k(v03);
                            break;
                        default:
                            try {
                                X x112 = (X) kVar;
                                InterfaceC3213a interfaceC3213a = (InterfaceC3213a) x112.f4421e;
                                if (interfaceC3213a != null) {
                                    interfaceC3213a.stop();
                                }
                                x112.f4421e = null;
                                v04 = o.h(null);
                            } catch (Throwable th4) {
                                v04 = za.i.v0(th4);
                            }
                            j10.k(v04);
                            break;
                    }
                }
            });
        }
    }
}

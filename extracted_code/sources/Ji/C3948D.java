package ji;

import Em.X;
import I2.I;
import Rh.J;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import z2.H;

/* renamed from: ji.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3948D {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C3948D f50077a = new C3948D();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f50078b = LazyKt.lazy(new com.deliveryhero.perseus.di.a(24));

    public static Sh.n a() {
        return (Sh.n) f50078b.getValue();
    }

    public static void b(Sh.f binaryMessenger, final AbstractC3945A abstractC3945A, String messageChannelSuffix) {
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        Intrinsics.d(messageChannelSuffix, "messageChannelSuffix");
        String concat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
        Object obj = null;
        X x10 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setLooping", concat), a(), obj, 3);
        if (abstractC3945A != null) {
            final int i10 = 1;
            x10.q(new Sh.b() { // from class: ji.C
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    List l06;
                    List l07;
                    List l08;
                    List l09;
                    List l010;
                    List l011;
                    switch (i10) {
                        case 0:
                            InterfaceC3949E interfaceC3949E = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((AbstractC3945A) interfaceC3949E).d(longValue, ((Long) obj4).longValue());
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            break;
                        case 1:
                            InterfaceC3949E interfaceC3949E2 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((I) ((AbstractC3945A) interfaceC3949E2).f50072e).a0(booleanValue ? 2 : 0);
                                l03 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            break;
                        case 2:
                            InterfaceC3949E interfaceC3949E3 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A2 = (AbstractC3945A) interfaceC3949E3;
                                abstractC3945A2.getClass();
                                ((I) abstractC3945A2.f50072e).g0((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                l04 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            break;
                        case 3:
                            InterfaceC3949E interfaceC3949E4 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A3 = (AbstractC3945A) interfaceC3949E4;
                                abstractC3945A3.getClass();
                                ((I) abstractC3945A3.f50072e).Z(new H((float) doubleValue2));
                                l05 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            j10.k(l05);
                            break;
                        case 4:
                            try {
                                y yVar = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar.getClass();
                                I i11 = (I) yVar;
                                i11.m0();
                                i11.j0(1, true);
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            break;
                        case 5:
                            try {
                                y yVar2 = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar2.getClass();
                                I i12 = (I) yVar2;
                                i12.m0();
                                i12.j0(1, false);
                                l07 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            break;
                        case 6:
                            InterfaceC3949E interfaceC3949E5 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((y) ((AbstractC3945A) interfaceC3949E5).f50072e).w(5, ((Long) obj8).longValue());
                                l08 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l08 = kotlin.jvm.internal.j.l0(th8);
                            }
                            j10.k(l08);
                            break;
                        case 7:
                            try {
                                l09 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).getCurrentPosition()));
                            } catch (Throwable th9) {
                                l09 = kotlin.jvm.internal.j.l0(th9);
                            }
                            j10.k(l09);
                            break;
                        case 8:
                            try {
                                l010 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).F()));
                            } catch (Throwable th10) {
                                l010 = kotlin.jvm.internal.j.l0(th10);
                            }
                            j10.k(l010);
                            break;
                        default:
                            try {
                                l011 = kotlin.collections.o.h(((AbstractC3945A) abstractC3945A).c());
                            } catch (Throwable th11) {
                                l011 = kotlin.jvm.internal.j.l0(th11);
                            }
                            j10.k(l011);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setVolume", concat), a(), obj, 3);
        if (abstractC3945A != null) {
            final int i11 = 2;
            x11.q(new Sh.b() { // from class: ji.C
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    List l06;
                    List l07;
                    List l08;
                    List l09;
                    List l010;
                    List l011;
                    switch (i11) {
                        case 0:
                            InterfaceC3949E interfaceC3949E = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((AbstractC3945A) interfaceC3949E).d(longValue, ((Long) obj4).longValue());
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            break;
                        case 1:
                            InterfaceC3949E interfaceC3949E2 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((I) ((AbstractC3945A) interfaceC3949E2).f50072e).a0(booleanValue ? 2 : 0);
                                l03 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            break;
                        case 2:
                            InterfaceC3949E interfaceC3949E3 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A2 = (AbstractC3945A) interfaceC3949E3;
                                abstractC3945A2.getClass();
                                ((I) abstractC3945A2.f50072e).g0((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                l04 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            break;
                        case 3:
                            InterfaceC3949E interfaceC3949E4 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A3 = (AbstractC3945A) interfaceC3949E4;
                                abstractC3945A3.getClass();
                                ((I) abstractC3945A3.f50072e).Z(new H((float) doubleValue2));
                                l05 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            j10.k(l05);
                            break;
                        case 4:
                            try {
                                y yVar = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar.getClass();
                                I i112 = (I) yVar;
                                i112.m0();
                                i112.j0(1, true);
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            break;
                        case 5:
                            try {
                                y yVar2 = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar2.getClass();
                                I i12 = (I) yVar2;
                                i12.m0();
                                i12.j0(1, false);
                                l07 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            break;
                        case 6:
                            InterfaceC3949E interfaceC3949E5 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((y) ((AbstractC3945A) interfaceC3949E5).f50072e).w(5, ((Long) obj8).longValue());
                                l08 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l08 = kotlin.jvm.internal.j.l0(th8);
                            }
                            j10.k(l08);
                            break;
                        case 7:
                            try {
                                l09 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).getCurrentPosition()));
                            } catch (Throwable th9) {
                                l09 = kotlin.jvm.internal.j.l0(th9);
                            }
                            j10.k(l09);
                            break;
                        case 8:
                            try {
                                l010 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).F()));
                            } catch (Throwable th10) {
                                l010 = kotlin.jvm.internal.j.l0(th10);
                            }
                            j10.k(l010);
                            break;
                        default:
                            try {
                                l011 = kotlin.collections.o.h(((AbstractC3945A) abstractC3945A).c());
                            } catch (Throwable th11) {
                                l011 = kotlin.jvm.internal.j.l0(th11);
                            }
                            j10.k(l011);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.setPlaybackSpeed", concat), a(), obj, 3);
        if (abstractC3945A != null) {
            final int i12 = 3;
            x12.q(new Sh.b() { // from class: ji.C
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    List l06;
                    List l07;
                    List l08;
                    List l09;
                    List l010;
                    List l011;
                    switch (i12) {
                        case 0:
                            InterfaceC3949E interfaceC3949E = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((AbstractC3945A) interfaceC3949E).d(longValue, ((Long) obj4).longValue());
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            break;
                        case 1:
                            InterfaceC3949E interfaceC3949E2 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((I) ((AbstractC3945A) interfaceC3949E2).f50072e).a0(booleanValue ? 2 : 0);
                                l03 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            break;
                        case 2:
                            InterfaceC3949E interfaceC3949E3 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A2 = (AbstractC3945A) interfaceC3949E3;
                                abstractC3945A2.getClass();
                                ((I) abstractC3945A2.f50072e).g0((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                l04 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            break;
                        case 3:
                            InterfaceC3949E interfaceC3949E4 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A3 = (AbstractC3945A) interfaceC3949E4;
                                abstractC3945A3.getClass();
                                ((I) abstractC3945A3.f50072e).Z(new H((float) doubleValue2));
                                l05 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            j10.k(l05);
                            break;
                        case 4:
                            try {
                                y yVar = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar.getClass();
                                I i112 = (I) yVar;
                                i112.m0();
                                i112.j0(1, true);
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            break;
                        case 5:
                            try {
                                y yVar2 = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar2.getClass();
                                I i122 = (I) yVar2;
                                i122.m0();
                                i122.j0(1, false);
                                l07 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            break;
                        case 6:
                            InterfaceC3949E interfaceC3949E5 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((y) ((AbstractC3945A) interfaceC3949E5).f50072e).w(5, ((Long) obj8).longValue());
                                l08 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l08 = kotlin.jvm.internal.j.l0(th8);
                            }
                            j10.k(l08);
                            break;
                        case 7:
                            try {
                                l09 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).getCurrentPosition()));
                            } catch (Throwable th9) {
                                l09 = kotlin.jvm.internal.j.l0(th9);
                            }
                            j10.k(l09);
                            break;
                        case 8:
                            try {
                                l010 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).F()));
                            } catch (Throwable th10) {
                                l010 = kotlin.jvm.internal.j.l0(th10);
                            }
                            j10.k(l010);
                            break;
                        default:
                            try {
                                l011 = kotlin.collections.o.h(((AbstractC3945A) abstractC3945A).c());
                            } catch (Throwable th11) {
                                l011 = kotlin.jvm.internal.j.l0(th11);
                            }
                            j10.k(l011);
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.play", concat), a(), obj, 3);
        if (abstractC3945A != null) {
            final int i13 = 4;
            x13.q(new Sh.b() { // from class: ji.C
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    List l06;
                    List l07;
                    List l08;
                    List l09;
                    List l010;
                    List l011;
                    switch (i13) {
                        case 0:
                            InterfaceC3949E interfaceC3949E = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((AbstractC3945A) interfaceC3949E).d(longValue, ((Long) obj4).longValue());
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            break;
                        case 1:
                            InterfaceC3949E interfaceC3949E2 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((I) ((AbstractC3945A) interfaceC3949E2).f50072e).a0(booleanValue ? 2 : 0);
                                l03 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            break;
                        case 2:
                            InterfaceC3949E interfaceC3949E3 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A2 = (AbstractC3945A) interfaceC3949E3;
                                abstractC3945A2.getClass();
                                ((I) abstractC3945A2.f50072e).g0((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                l04 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            break;
                        case 3:
                            InterfaceC3949E interfaceC3949E4 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A3 = (AbstractC3945A) interfaceC3949E4;
                                abstractC3945A3.getClass();
                                ((I) abstractC3945A3.f50072e).Z(new H((float) doubleValue2));
                                l05 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            j10.k(l05);
                            break;
                        case 4:
                            try {
                                y yVar = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar.getClass();
                                I i112 = (I) yVar;
                                i112.m0();
                                i112.j0(1, true);
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            break;
                        case 5:
                            try {
                                y yVar2 = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar2.getClass();
                                I i122 = (I) yVar2;
                                i122.m0();
                                i122.j0(1, false);
                                l07 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            break;
                        case 6:
                            InterfaceC3949E interfaceC3949E5 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((y) ((AbstractC3945A) interfaceC3949E5).f50072e).w(5, ((Long) obj8).longValue());
                                l08 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l08 = kotlin.jvm.internal.j.l0(th8);
                            }
                            j10.k(l08);
                            break;
                        case 7:
                            try {
                                l09 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).getCurrentPosition()));
                            } catch (Throwable th9) {
                                l09 = kotlin.jvm.internal.j.l0(th9);
                            }
                            j10.k(l09);
                            break;
                        case 8:
                            try {
                                l010 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).F()));
                            } catch (Throwable th10) {
                                l010 = kotlin.jvm.internal.j.l0(th10);
                            }
                            j10.k(l010);
                            break;
                        default:
                            try {
                                l011 = kotlin.collections.o.h(((AbstractC3945A) abstractC3945A).c());
                            } catch (Throwable th11) {
                                l011 = kotlin.jvm.internal.j.l0(th11);
                            }
                            j10.k(l011);
                            break;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.pause", concat), a(), obj, 3);
        if (abstractC3945A != null) {
            final int i14 = 5;
            x14.q(new Sh.b() { // from class: ji.C
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    List l06;
                    List l07;
                    List l08;
                    List l09;
                    List l010;
                    List l011;
                    switch (i14) {
                        case 0:
                            InterfaceC3949E interfaceC3949E = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((AbstractC3945A) interfaceC3949E).d(longValue, ((Long) obj4).longValue());
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            break;
                        case 1:
                            InterfaceC3949E interfaceC3949E2 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((I) ((AbstractC3945A) interfaceC3949E2).f50072e).a0(booleanValue ? 2 : 0);
                                l03 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            break;
                        case 2:
                            InterfaceC3949E interfaceC3949E3 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A2 = (AbstractC3945A) interfaceC3949E3;
                                abstractC3945A2.getClass();
                                ((I) abstractC3945A2.f50072e).g0((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                l04 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            break;
                        case 3:
                            InterfaceC3949E interfaceC3949E4 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A3 = (AbstractC3945A) interfaceC3949E4;
                                abstractC3945A3.getClass();
                                ((I) abstractC3945A3.f50072e).Z(new H((float) doubleValue2));
                                l05 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            j10.k(l05);
                            break;
                        case 4:
                            try {
                                y yVar = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar.getClass();
                                I i112 = (I) yVar;
                                i112.m0();
                                i112.j0(1, true);
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            break;
                        case 5:
                            try {
                                y yVar2 = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar2.getClass();
                                I i122 = (I) yVar2;
                                i122.m0();
                                i122.j0(1, false);
                                l07 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            break;
                        case 6:
                            InterfaceC3949E interfaceC3949E5 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((y) ((AbstractC3945A) interfaceC3949E5).f50072e).w(5, ((Long) obj8).longValue());
                                l08 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l08 = kotlin.jvm.internal.j.l0(th8);
                            }
                            j10.k(l08);
                            break;
                        case 7:
                            try {
                                l09 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).getCurrentPosition()));
                            } catch (Throwable th9) {
                                l09 = kotlin.jvm.internal.j.l0(th9);
                            }
                            j10.k(l09);
                            break;
                        case 8:
                            try {
                                l010 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).F()));
                            } catch (Throwable th10) {
                                l010 = kotlin.jvm.internal.j.l0(th10);
                            }
                            j10.k(l010);
                            break;
                        default:
                            try {
                                l011 = kotlin.collections.o.h(((AbstractC3945A) abstractC3945A).c());
                            } catch (Throwable th11) {
                                l011 = kotlin.jvm.internal.j.l0(th11);
                            }
                            j10.k(l011);
                            break;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        X x15 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.seekTo", concat), a(), obj, 3);
        if (abstractC3945A != null) {
            final int i15 = 6;
            x15.q(new Sh.b() { // from class: ji.C
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    List l06;
                    List l07;
                    List l08;
                    List l09;
                    List l010;
                    List l011;
                    switch (i15) {
                        case 0:
                            InterfaceC3949E interfaceC3949E = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((AbstractC3945A) interfaceC3949E).d(longValue, ((Long) obj4).longValue());
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            break;
                        case 1:
                            InterfaceC3949E interfaceC3949E2 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((I) ((AbstractC3945A) interfaceC3949E2).f50072e).a0(booleanValue ? 2 : 0);
                                l03 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            break;
                        case 2:
                            InterfaceC3949E interfaceC3949E3 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A2 = (AbstractC3945A) interfaceC3949E3;
                                abstractC3945A2.getClass();
                                ((I) abstractC3945A2.f50072e).g0((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                l04 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            break;
                        case 3:
                            InterfaceC3949E interfaceC3949E4 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A3 = (AbstractC3945A) interfaceC3949E4;
                                abstractC3945A3.getClass();
                                ((I) abstractC3945A3.f50072e).Z(new H((float) doubleValue2));
                                l05 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            j10.k(l05);
                            break;
                        case 4:
                            try {
                                y yVar = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar.getClass();
                                I i112 = (I) yVar;
                                i112.m0();
                                i112.j0(1, true);
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            break;
                        case 5:
                            try {
                                y yVar2 = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar2.getClass();
                                I i122 = (I) yVar2;
                                i122.m0();
                                i122.j0(1, false);
                                l07 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            break;
                        case 6:
                            InterfaceC3949E interfaceC3949E5 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((y) ((AbstractC3945A) interfaceC3949E5).f50072e).w(5, ((Long) obj8).longValue());
                                l08 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l08 = kotlin.jvm.internal.j.l0(th8);
                            }
                            j10.k(l08);
                            break;
                        case 7:
                            try {
                                l09 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).getCurrentPosition()));
                            } catch (Throwable th9) {
                                l09 = kotlin.jvm.internal.j.l0(th9);
                            }
                            j10.k(l09);
                            break;
                        case 8:
                            try {
                                l010 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).F()));
                            } catch (Throwable th10) {
                                l010 = kotlin.jvm.internal.j.l0(th10);
                            }
                            j10.k(l010);
                            break;
                        default:
                            try {
                                l011 = kotlin.collections.o.h(((AbstractC3945A) abstractC3945A).c());
                            } catch (Throwable th11) {
                                l011 = kotlin.jvm.internal.j.l0(th11);
                            }
                            j10.k(l011);
                            break;
                    }
                }
            });
        } else {
            x15.q(null);
        }
        X x16 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getCurrentPosition", concat), a(), obj, 3);
        if (abstractC3945A != null) {
            final int i16 = 7;
            x16.q(new Sh.b() { // from class: ji.C
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    List l06;
                    List l07;
                    List l08;
                    List l09;
                    List l010;
                    List l011;
                    switch (i16) {
                        case 0:
                            InterfaceC3949E interfaceC3949E = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((AbstractC3945A) interfaceC3949E).d(longValue, ((Long) obj4).longValue());
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            break;
                        case 1:
                            InterfaceC3949E interfaceC3949E2 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((I) ((AbstractC3945A) interfaceC3949E2).f50072e).a0(booleanValue ? 2 : 0);
                                l03 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            break;
                        case 2:
                            InterfaceC3949E interfaceC3949E3 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A2 = (AbstractC3945A) interfaceC3949E3;
                                abstractC3945A2.getClass();
                                ((I) abstractC3945A2.f50072e).g0((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                l04 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            break;
                        case 3:
                            InterfaceC3949E interfaceC3949E4 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A3 = (AbstractC3945A) interfaceC3949E4;
                                abstractC3945A3.getClass();
                                ((I) abstractC3945A3.f50072e).Z(new H((float) doubleValue2));
                                l05 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            j10.k(l05);
                            break;
                        case 4:
                            try {
                                y yVar = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar.getClass();
                                I i112 = (I) yVar;
                                i112.m0();
                                i112.j0(1, true);
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            break;
                        case 5:
                            try {
                                y yVar2 = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar2.getClass();
                                I i122 = (I) yVar2;
                                i122.m0();
                                i122.j0(1, false);
                                l07 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            break;
                        case 6:
                            InterfaceC3949E interfaceC3949E5 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((y) ((AbstractC3945A) interfaceC3949E5).f50072e).w(5, ((Long) obj8).longValue());
                                l08 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l08 = kotlin.jvm.internal.j.l0(th8);
                            }
                            j10.k(l08);
                            break;
                        case 7:
                            try {
                                l09 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).getCurrentPosition()));
                            } catch (Throwable th9) {
                                l09 = kotlin.jvm.internal.j.l0(th9);
                            }
                            j10.k(l09);
                            break;
                        case 8:
                            try {
                                l010 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).F()));
                            } catch (Throwable th10) {
                                l010 = kotlin.jvm.internal.j.l0(th10);
                            }
                            j10.k(l010);
                            break;
                        default:
                            try {
                                l011 = kotlin.collections.o.h(((AbstractC3945A) abstractC3945A).c());
                            } catch (Throwable th11) {
                                l011 = kotlin.jvm.internal.j.l0(th11);
                            }
                            j10.k(l011);
                            break;
                    }
                }
            });
        } else {
            x16.q(null);
        }
        X x17 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getBufferedPosition", concat), a(), obj, 3);
        if (abstractC3945A != null) {
            final int i17 = 8;
            x17.q(new Sh.b() { // from class: ji.C
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    List l06;
                    List l07;
                    List l08;
                    List l09;
                    List l010;
                    List l011;
                    switch (i17) {
                        case 0:
                            InterfaceC3949E interfaceC3949E = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((AbstractC3945A) interfaceC3949E).d(longValue, ((Long) obj4).longValue());
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            break;
                        case 1:
                            InterfaceC3949E interfaceC3949E2 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((I) ((AbstractC3945A) interfaceC3949E2).f50072e).a0(booleanValue ? 2 : 0);
                                l03 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            break;
                        case 2:
                            InterfaceC3949E interfaceC3949E3 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A2 = (AbstractC3945A) interfaceC3949E3;
                                abstractC3945A2.getClass();
                                ((I) abstractC3945A2.f50072e).g0((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                l04 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            break;
                        case 3:
                            InterfaceC3949E interfaceC3949E4 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A3 = (AbstractC3945A) interfaceC3949E4;
                                abstractC3945A3.getClass();
                                ((I) abstractC3945A3.f50072e).Z(new H((float) doubleValue2));
                                l05 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            j10.k(l05);
                            break;
                        case 4:
                            try {
                                y yVar = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar.getClass();
                                I i112 = (I) yVar;
                                i112.m0();
                                i112.j0(1, true);
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            break;
                        case 5:
                            try {
                                y yVar2 = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar2.getClass();
                                I i122 = (I) yVar2;
                                i122.m0();
                                i122.j0(1, false);
                                l07 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            break;
                        case 6:
                            InterfaceC3949E interfaceC3949E5 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((y) ((AbstractC3945A) interfaceC3949E5).f50072e).w(5, ((Long) obj8).longValue());
                                l08 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l08 = kotlin.jvm.internal.j.l0(th8);
                            }
                            j10.k(l08);
                            break;
                        case 7:
                            try {
                                l09 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).getCurrentPosition()));
                            } catch (Throwable th9) {
                                l09 = kotlin.jvm.internal.j.l0(th9);
                            }
                            j10.k(l09);
                            break;
                        case 8:
                            try {
                                l010 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).F()));
                            } catch (Throwable th10) {
                                l010 = kotlin.jvm.internal.j.l0(th10);
                            }
                            j10.k(l010);
                            break;
                        default:
                            try {
                                l011 = kotlin.collections.o.h(((AbstractC3945A) abstractC3945A).c());
                            } catch (Throwable th11) {
                                l011 = kotlin.jvm.internal.j.l0(th11);
                            }
                            j10.k(l011);
                            break;
                    }
                }
            });
        } else {
            x17.q(null);
        }
        X x18 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.getAudioTracks", concat), a(), obj, 3);
        if (abstractC3945A != null) {
            final int i18 = 9;
            x18.q(new Sh.b() { // from class: ji.C
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    List l06;
                    List l07;
                    List l08;
                    List l09;
                    List l010;
                    List l011;
                    switch (i18) {
                        case 0:
                            InterfaceC3949E interfaceC3949E = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((AbstractC3945A) interfaceC3949E).d(longValue, ((Long) obj4).longValue());
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            break;
                        case 1:
                            InterfaceC3949E interfaceC3949E2 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((I) ((AbstractC3945A) interfaceC3949E2).f50072e).a0(booleanValue ? 2 : 0);
                                l03 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            break;
                        case 2:
                            InterfaceC3949E interfaceC3949E3 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A2 = (AbstractC3945A) interfaceC3949E3;
                                abstractC3945A2.getClass();
                                ((I) abstractC3945A2.f50072e).g0((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                l04 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            break;
                        case 3:
                            InterfaceC3949E interfaceC3949E4 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A3 = (AbstractC3945A) interfaceC3949E4;
                                abstractC3945A3.getClass();
                                ((I) abstractC3945A3.f50072e).Z(new H((float) doubleValue2));
                                l05 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            j10.k(l05);
                            break;
                        case 4:
                            try {
                                y yVar = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar.getClass();
                                I i112 = (I) yVar;
                                i112.m0();
                                i112.j0(1, true);
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            break;
                        case 5:
                            try {
                                y yVar2 = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar2.getClass();
                                I i122 = (I) yVar2;
                                i122.m0();
                                i122.j0(1, false);
                                l07 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            break;
                        case 6:
                            InterfaceC3949E interfaceC3949E5 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((y) ((AbstractC3945A) interfaceC3949E5).f50072e).w(5, ((Long) obj8).longValue());
                                l08 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l08 = kotlin.jvm.internal.j.l0(th8);
                            }
                            j10.k(l08);
                            break;
                        case 7:
                            try {
                                l09 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).getCurrentPosition()));
                            } catch (Throwable th9) {
                                l09 = kotlin.jvm.internal.j.l0(th9);
                            }
                            j10.k(l09);
                            break;
                        case 8:
                            try {
                                l010 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).F()));
                            } catch (Throwable th10) {
                                l010 = kotlin.jvm.internal.j.l0(th10);
                            }
                            j10.k(l010);
                            break;
                        default:
                            try {
                                l011 = kotlin.collections.o.h(((AbstractC3945A) abstractC3945A).c());
                            } catch (Throwable th11) {
                                l011 = kotlin.jvm.internal.j.l0(th11);
                            }
                            j10.k(l011);
                            break;
                    }
                }
            });
        } else {
            x18.q(null);
        }
        X x19 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.VideoPlayerInstanceApi.selectAudioTrack", concat), a(), obj, 3);
        if (abstractC3945A == null) {
            x19.q(null);
        } else {
            final int i19 = 0;
            x19.q(new Sh.b() { // from class: ji.C
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    List l06;
                    List l07;
                    List l08;
                    List l09;
                    List l010;
                    List l011;
                    switch (i19) {
                        case 0:
                            InterfaceC3949E interfaceC3949E = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((AbstractC3945A) interfaceC3949E).d(longValue, ((Long) obj4).longValue());
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            break;
                        case 1:
                            InterfaceC3949E interfaceC3949E2 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj5).booleanValue();
                            try {
                                ((I) ((AbstractC3945A) interfaceC3949E2).f50072e).a0(booleanValue ? 2 : 0);
                                l03 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            break;
                        case 2:
                            InterfaceC3949E interfaceC3949E3 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj6).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A2 = (AbstractC3945A) interfaceC3949E3;
                                abstractC3945A2.getClass();
                                ((I) abstractC3945A2.f50072e).g0((float) Math.max(0.0d, Math.min(1.0d, doubleValue)));
                                l04 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            break;
                        case 3:
                            InterfaceC3949E interfaceC3949E4 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue2 = ((Double) obj7).doubleValue();
                            try {
                                AbstractC3945A abstractC3945A3 = (AbstractC3945A) interfaceC3949E4;
                                abstractC3945A3.getClass();
                                ((I) abstractC3945A3.f50072e).Z(new H((float) doubleValue2));
                                l05 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            j10.k(l05);
                            break;
                        case 4:
                            try {
                                y yVar = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar.getClass();
                                I i112 = (I) yVar;
                                i112.m0();
                                i112.j0(1, true);
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            break;
                        case 5:
                            try {
                                y yVar2 = (y) ((AbstractC3945A) abstractC3945A).f50072e;
                                yVar2.getClass();
                                I i122 = (I) yVar2;
                                i122.m0();
                                i122.j0(1, false);
                                l07 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            break;
                        case 6:
                            InterfaceC3949E interfaceC3949E5 = abstractC3945A;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((y) ((AbstractC3945A) interfaceC3949E5).f50072e).w(5, ((Long) obj8).longValue());
                                l08 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l08 = kotlin.jvm.internal.j.l0(th8);
                            }
                            j10.k(l08);
                            break;
                        case 7:
                            try {
                                l09 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).getCurrentPosition()));
                            } catch (Throwable th9) {
                                l09 = kotlin.jvm.internal.j.l0(th9);
                            }
                            j10.k(l09);
                            break;
                        case 8:
                            try {
                                l010 = kotlin.collections.o.h(Long.valueOf(((I) ((AbstractC3945A) abstractC3945A).f50072e).F()));
                            } catch (Throwable th10) {
                                l010 = kotlin.jvm.internal.j.l0(th10);
                            }
                            j10.k(l010);
                            break;
                        default:
                            try {
                                l011 = kotlin.collections.o.h(((AbstractC3945A) abstractC3945A).c());
                            } catch (Throwable th11) {
                                l011 = kotlin.jvm.internal.j.l0(th11);
                            }
                            j10.k(l011);
                            break;
                    }
                }
            });
        }
    }
}

package ji;

import Em.X;
import Rh.J;
import android.content.Context;
import android.util.LongSparseArray;
import java.util.List;
import ki.C4050d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ji.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3952b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C3952b f50086a = new C3952b();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f50087b = LazyKt.lazy(new com.deliveryhero.perseus.di.a(23));

    public static Sh.n a() {
        return (Sh.n) f50087b.getValue();
    }

    public static void b(Sh.f binaryMessenger, final C3950F c3950f) {
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        Object obj = null;
        X x10 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.initialize", ""), a(), obj, 3);
        if (c3950f != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: ji.a
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    LongSparseArray longSparseArray;
                    AbstractC3945A abstractC3945A;
                    List l06;
                    List l07;
                    switch (i10) {
                        case 0:
                            try {
                                LongSparseArray longSparseArray2 = ((C3950F) c3950f).f50080a;
                                for (int i11 = 0; i11 < longSparseArray2.size(); i11++) {
                                    ((AbstractC3945A) longSparseArray2.valueAt(i11)).b();
                                }
                                longSparseArray2.clear();
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            return;
                        case 1:
                            InterfaceC3953c interfaceC3953c = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            C3956f c3956f = (C3956f) obj3;
                            try {
                                C3950F c3950f2 = (C3950F) interfaceC3953c;
                                c3950f2.getClass();
                                y b7 = C3950F.b(c3956f);
                                long j11 = c3950f2.f50083d;
                                c3950f2.f50083d = 1 + j11;
                                String l10 = Long.toString(j11);
                                Gl.C c2 = c3950f2.f50081b;
                                C4050d e10 = C4050d.e((Context) c2.f5824b, C3946B.a((Sh.f) c2.f5825c, l10), b7, c3950f2.f50082c);
                                Sh.f fVar = (Sh.f) c3950f2.f50081b.f5825c;
                                String l11 = Long.toString(j11);
                                InterfaceC3949E.f50079a.getClass();
                                C3948D.b(fVar, e10, l11);
                                e10.f50071d = new Ca.c(12, fVar, l11);
                                c3950f2.f50080a.put(j11, e10);
                                l03 = kotlin.collections.o.h(Long.valueOf(j11));
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            return;
                        case 2:
                            InterfaceC3953c interfaceC3953c2 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                l04 = kotlin.collections.o.h(((C3950F) interfaceC3953c2).a((C3956f) obj4));
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            return;
                        case 3:
                            InterfaceC3953c interfaceC3953c3 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj5).longValue();
                            try {
                                longSparseArray = ((C3950F) interfaceC3953c3).f50080a;
                                abstractC3945A = (AbstractC3945A) longSparseArray.get(longValue);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            if (abstractC3945A == null) {
                                String l12 = A.B.l("No player found with playerId <", longValue, ">");
                                if (longSparseArray.size() == 0) {
                                    l12 = j0.f.h(l12, " and no active players created by the plugin.");
                                }
                                throw new IllegalStateException(l12);
                            }
                            abstractC3945A.b();
                            longSparseArray.remove(longValue);
                            l05 = kotlin.collections.o.h(null);
                            j10.k(l05);
                            return;
                        case 4:
                            InterfaceC3953c interfaceC3953c4 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((C3950F) interfaceC3953c4).f50082c.f2317a = ((Boolean) obj6).booleanValue();
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            return;
                        default:
                            InterfaceC3953c interfaceC3953c5 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj7;
                            String str2 = (String) list.get(1);
                            try {
                                C3950F c3950f3 = (C3950F) interfaceC3953c5;
                                l07 = kotlin.collections.o.h(str2 == null ? ((hi.q) c3950f3.f50081b.f5826d).f46421a.b(str) : ((hi.q) c3950f3.f50081b.f5827e).f46421a.c(str, str2));
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            return;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.createForPlatformView", ""), a(), obj, 3);
        if (c3950f != null) {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: ji.a
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    LongSparseArray longSparseArray;
                    AbstractC3945A abstractC3945A;
                    List l06;
                    List l07;
                    switch (i11) {
                        case 0:
                            try {
                                LongSparseArray longSparseArray2 = ((C3950F) c3950f).f50080a;
                                for (int i112 = 0; i112 < longSparseArray2.size(); i112++) {
                                    ((AbstractC3945A) longSparseArray2.valueAt(i112)).b();
                                }
                                longSparseArray2.clear();
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            return;
                        case 1:
                            InterfaceC3953c interfaceC3953c = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            C3956f c3956f = (C3956f) obj3;
                            try {
                                C3950F c3950f2 = (C3950F) interfaceC3953c;
                                c3950f2.getClass();
                                y b7 = C3950F.b(c3956f);
                                long j11 = c3950f2.f50083d;
                                c3950f2.f50083d = 1 + j11;
                                String l10 = Long.toString(j11);
                                Gl.C c2 = c3950f2.f50081b;
                                C4050d e10 = C4050d.e((Context) c2.f5824b, C3946B.a((Sh.f) c2.f5825c, l10), b7, c3950f2.f50082c);
                                Sh.f fVar = (Sh.f) c3950f2.f50081b.f5825c;
                                String l11 = Long.toString(j11);
                                InterfaceC3949E.f50079a.getClass();
                                C3948D.b(fVar, e10, l11);
                                e10.f50071d = new Ca.c(12, fVar, l11);
                                c3950f2.f50080a.put(j11, e10);
                                l03 = kotlin.collections.o.h(Long.valueOf(j11));
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            return;
                        case 2:
                            InterfaceC3953c interfaceC3953c2 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                l04 = kotlin.collections.o.h(((C3950F) interfaceC3953c2).a((C3956f) obj4));
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            return;
                        case 3:
                            InterfaceC3953c interfaceC3953c3 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj5).longValue();
                            try {
                                longSparseArray = ((C3950F) interfaceC3953c3).f50080a;
                                abstractC3945A = (AbstractC3945A) longSparseArray.get(longValue);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            if (abstractC3945A == null) {
                                String l12 = A.B.l("No player found with playerId <", longValue, ">");
                                if (longSparseArray.size() == 0) {
                                    l12 = j0.f.h(l12, " and no active players created by the plugin.");
                                }
                                throw new IllegalStateException(l12);
                            }
                            abstractC3945A.b();
                            longSparseArray.remove(longValue);
                            l05 = kotlin.collections.o.h(null);
                            j10.k(l05);
                            return;
                        case 4:
                            InterfaceC3953c interfaceC3953c4 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((C3950F) interfaceC3953c4).f50082c.f2317a = ((Boolean) obj6).booleanValue();
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            return;
                        default:
                            InterfaceC3953c interfaceC3953c5 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj7;
                            String str2 = (String) list.get(1);
                            try {
                                C3950F c3950f3 = (C3950F) interfaceC3953c5;
                                l07 = kotlin.collections.o.h(str2 == null ? ((hi.q) c3950f3.f50081b.f5826d).f46421a.b(str) : ((hi.q) c3950f3.f50081b.f5827e).f46421a.c(str, str2));
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            return;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.createForTextureView", ""), a(), obj, 3);
        if (c3950f != null) {
            final int i12 = 2;
            x12.q(new Sh.b() { // from class: ji.a
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    LongSparseArray longSparseArray;
                    AbstractC3945A abstractC3945A;
                    List l06;
                    List l07;
                    switch (i12) {
                        case 0:
                            try {
                                LongSparseArray longSparseArray2 = ((C3950F) c3950f).f50080a;
                                for (int i112 = 0; i112 < longSparseArray2.size(); i112++) {
                                    ((AbstractC3945A) longSparseArray2.valueAt(i112)).b();
                                }
                                longSparseArray2.clear();
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            return;
                        case 1:
                            InterfaceC3953c interfaceC3953c = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            C3956f c3956f = (C3956f) obj3;
                            try {
                                C3950F c3950f2 = (C3950F) interfaceC3953c;
                                c3950f2.getClass();
                                y b7 = C3950F.b(c3956f);
                                long j11 = c3950f2.f50083d;
                                c3950f2.f50083d = 1 + j11;
                                String l10 = Long.toString(j11);
                                Gl.C c2 = c3950f2.f50081b;
                                C4050d e10 = C4050d.e((Context) c2.f5824b, C3946B.a((Sh.f) c2.f5825c, l10), b7, c3950f2.f50082c);
                                Sh.f fVar = (Sh.f) c3950f2.f50081b.f5825c;
                                String l11 = Long.toString(j11);
                                InterfaceC3949E.f50079a.getClass();
                                C3948D.b(fVar, e10, l11);
                                e10.f50071d = new Ca.c(12, fVar, l11);
                                c3950f2.f50080a.put(j11, e10);
                                l03 = kotlin.collections.o.h(Long.valueOf(j11));
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            return;
                        case 2:
                            InterfaceC3953c interfaceC3953c2 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                l04 = kotlin.collections.o.h(((C3950F) interfaceC3953c2).a((C3956f) obj4));
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            return;
                        case 3:
                            InterfaceC3953c interfaceC3953c3 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj5).longValue();
                            try {
                                longSparseArray = ((C3950F) interfaceC3953c3).f50080a;
                                abstractC3945A = (AbstractC3945A) longSparseArray.get(longValue);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            if (abstractC3945A == null) {
                                String l12 = A.B.l("No player found with playerId <", longValue, ">");
                                if (longSparseArray.size() == 0) {
                                    l12 = j0.f.h(l12, " and no active players created by the plugin.");
                                }
                                throw new IllegalStateException(l12);
                            }
                            abstractC3945A.b();
                            longSparseArray.remove(longValue);
                            l05 = kotlin.collections.o.h(null);
                            j10.k(l05);
                            return;
                        case 4:
                            InterfaceC3953c interfaceC3953c4 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((C3950F) interfaceC3953c4).f50082c.f2317a = ((Boolean) obj6).booleanValue();
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            return;
                        default:
                            InterfaceC3953c interfaceC3953c5 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj7;
                            String str2 = (String) list.get(1);
                            try {
                                C3950F c3950f3 = (C3950F) interfaceC3953c5;
                                l07 = kotlin.collections.o.h(str2 == null ? ((hi.q) c3950f3.f50081b.f5826d).f46421a.b(str) : ((hi.q) c3950f3.f50081b.f5827e).f46421a.c(str, str2));
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            return;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.dispose", ""), a(), obj, 3);
        if (c3950f != null) {
            final int i13 = 3;
            x13.q(new Sh.b() { // from class: ji.a
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    LongSparseArray longSparseArray;
                    AbstractC3945A abstractC3945A;
                    List l06;
                    List l07;
                    switch (i13) {
                        case 0:
                            try {
                                LongSparseArray longSparseArray2 = ((C3950F) c3950f).f50080a;
                                for (int i112 = 0; i112 < longSparseArray2.size(); i112++) {
                                    ((AbstractC3945A) longSparseArray2.valueAt(i112)).b();
                                }
                                longSparseArray2.clear();
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            return;
                        case 1:
                            InterfaceC3953c interfaceC3953c = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            C3956f c3956f = (C3956f) obj3;
                            try {
                                C3950F c3950f2 = (C3950F) interfaceC3953c;
                                c3950f2.getClass();
                                y b7 = C3950F.b(c3956f);
                                long j11 = c3950f2.f50083d;
                                c3950f2.f50083d = 1 + j11;
                                String l10 = Long.toString(j11);
                                Gl.C c2 = c3950f2.f50081b;
                                C4050d e10 = C4050d.e((Context) c2.f5824b, C3946B.a((Sh.f) c2.f5825c, l10), b7, c3950f2.f50082c);
                                Sh.f fVar = (Sh.f) c3950f2.f50081b.f5825c;
                                String l11 = Long.toString(j11);
                                InterfaceC3949E.f50079a.getClass();
                                C3948D.b(fVar, e10, l11);
                                e10.f50071d = new Ca.c(12, fVar, l11);
                                c3950f2.f50080a.put(j11, e10);
                                l03 = kotlin.collections.o.h(Long.valueOf(j11));
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            return;
                        case 2:
                            InterfaceC3953c interfaceC3953c2 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                l04 = kotlin.collections.o.h(((C3950F) interfaceC3953c2).a((C3956f) obj4));
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            return;
                        case 3:
                            InterfaceC3953c interfaceC3953c3 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj5).longValue();
                            try {
                                longSparseArray = ((C3950F) interfaceC3953c3).f50080a;
                                abstractC3945A = (AbstractC3945A) longSparseArray.get(longValue);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            if (abstractC3945A == null) {
                                String l12 = A.B.l("No player found with playerId <", longValue, ">");
                                if (longSparseArray.size() == 0) {
                                    l12 = j0.f.h(l12, " and no active players created by the plugin.");
                                }
                                throw new IllegalStateException(l12);
                            }
                            abstractC3945A.b();
                            longSparseArray.remove(longValue);
                            l05 = kotlin.collections.o.h(null);
                            j10.k(l05);
                            return;
                        case 4:
                            InterfaceC3953c interfaceC3953c4 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((C3950F) interfaceC3953c4).f50082c.f2317a = ((Boolean) obj6).booleanValue();
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            return;
                        default:
                            InterfaceC3953c interfaceC3953c5 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj7;
                            String str2 = (String) list.get(1);
                            try {
                                C3950F c3950f3 = (C3950F) interfaceC3953c5;
                                l07 = kotlin.collections.o.h(str2 == null ? ((hi.q) c3950f3.f50081b.f5826d).f46421a.b(str) : ((hi.q) c3950f3.f50081b.f5827e).f46421a.c(str, str2));
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            return;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.setMixWithOthers", ""), a(), obj, 3);
        if (c3950f != null) {
            final int i14 = 4;
            x14.q(new Sh.b() { // from class: ji.a
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    LongSparseArray longSparseArray;
                    AbstractC3945A abstractC3945A;
                    List l06;
                    List l07;
                    switch (i14) {
                        case 0:
                            try {
                                LongSparseArray longSparseArray2 = ((C3950F) c3950f).f50080a;
                                for (int i112 = 0; i112 < longSparseArray2.size(); i112++) {
                                    ((AbstractC3945A) longSparseArray2.valueAt(i112)).b();
                                }
                                longSparseArray2.clear();
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            return;
                        case 1:
                            InterfaceC3953c interfaceC3953c = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            C3956f c3956f = (C3956f) obj3;
                            try {
                                C3950F c3950f2 = (C3950F) interfaceC3953c;
                                c3950f2.getClass();
                                y b7 = C3950F.b(c3956f);
                                long j11 = c3950f2.f50083d;
                                c3950f2.f50083d = 1 + j11;
                                String l10 = Long.toString(j11);
                                Gl.C c2 = c3950f2.f50081b;
                                C4050d e10 = C4050d.e((Context) c2.f5824b, C3946B.a((Sh.f) c2.f5825c, l10), b7, c3950f2.f50082c);
                                Sh.f fVar = (Sh.f) c3950f2.f50081b.f5825c;
                                String l11 = Long.toString(j11);
                                InterfaceC3949E.f50079a.getClass();
                                C3948D.b(fVar, e10, l11);
                                e10.f50071d = new Ca.c(12, fVar, l11);
                                c3950f2.f50080a.put(j11, e10);
                                l03 = kotlin.collections.o.h(Long.valueOf(j11));
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            return;
                        case 2:
                            InterfaceC3953c interfaceC3953c2 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                l04 = kotlin.collections.o.h(((C3950F) interfaceC3953c2).a((C3956f) obj4));
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            return;
                        case 3:
                            InterfaceC3953c interfaceC3953c3 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj5).longValue();
                            try {
                                longSparseArray = ((C3950F) interfaceC3953c3).f50080a;
                                abstractC3945A = (AbstractC3945A) longSparseArray.get(longValue);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            if (abstractC3945A == null) {
                                String l12 = A.B.l("No player found with playerId <", longValue, ">");
                                if (longSparseArray.size() == 0) {
                                    l12 = j0.f.h(l12, " and no active players created by the plugin.");
                                }
                                throw new IllegalStateException(l12);
                            }
                            abstractC3945A.b();
                            longSparseArray.remove(longValue);
                            l05 = kotlin.collections.o.h(null);
                            j10.k(l05);
                            return;
                        case 4:
                            InterfaceC3953c interfaceC3953c4 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((C3950F) interfaceC3953c4).f50082c.f2317a = ((Boolean) obj6).booleanValue();
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            return;
                        default:
                            InterfaceC3953c interfaceC3953c5 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj7;
                            String str2 = (String) list.get(1);
                            try {
                                C3950F c3950f3 = (C3950F) interfaceC3953c5;
                                l07 = kotlin.collections.o.h(str2 == null ? ((hi.q) c3950f3.f50081b.f5826d).f46421a.b(str) : ((hi.q) c3950f3.f50081b.f5827e).f46421a.c(str, str2));
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            return;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        X x15 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.video_player_android.AndroidVideoPlayerApi.getLookupKeyForAsset", ""), a(), obj, 3);
        if (c3950f == null) {
            x15.q(null);
        } else {
            final int i15 = 5;
            x15.q(new Sh.b() { // from class: ji.a
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List l02;
                    List l03;
                    List l04;
                    List l05;
                    LongSparseArray longSparseArray;
                    AbstractC3945A abstractC3945A;
                    List l06;
                    List l07;
                    switch (i15) {
                        case 0:
                            try {
                                LongSparseArray longSparseArray2 = ((C3950F) c3950f).f50080a;
                                for (int i112 = 0; i112 < longSparseArray2.size(); i112++) {
                                    ((AbstractC3945A) longSparseArray2.valueAt(i112)).b();
                                }
                                longSparseArray2.clear();
                                l02 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l02 = kotlin.jvm.internal.j.l0(th2);
                            }
                            j10.k(l02);
                            return;
                        case 1:
                            InterfaceC3953c interfaceC3953c = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            C3956f c3956f = (C3956f) obj3;
                            try {
                                C3950F c3950f2 = (C3950F) interfaceC3953c;
                                c3950f2.getClass();
                                y b7 = C3950F.b(c3956f);
                                long j11 = c3950f2.f50083d;
                                c3950f2.f50083d = 1 + j11;
                                String l10 = Long.toString(j11);
                                Gl.C c2 = c3950f2.f50081b;
                                C4050d e10 = C4050d.e((Context) c2.f5824b, C3946B.a((Sh.f) c2.f5825c, l10), b7, c3950f2.f50082c);
                                Sh.f fVar = (Sh.f) c3950f2.f50081b.f5825c;
                                String l11 = Long.toString(j11);
                                InterfaceC3949E.f50079a.getClass();
                                C3948D.b(fVar, e10, l11);
                                e10.f50071d = new Ca.c(12, fVar, l11);
                                c3950f2.f50080a.put(j11, e10);
                                l03 = kotlin.collections.o.h(Long.valueOf(j11));
                            } catch (Throwable th3) {
                                l03 = kotlin.jvm.internal.j.l0(th3);
                            }
                            j10.k(l03);
                            return;
                        case 2:
                            InterfaceC3953c interfaceC3953c2 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.videoplayer.CreationOptions");
                            try {
                                l04 = kotlin.collections.o.h(((C3950F) interfaceC3953c2).a((C3956f) obj4));
                            } catch (Throwable th4) {
                                l04 = kotlin.jvm.internal.j.l0(th4);
                            }
                            j10.k(l04);
                            return;
                        case 3:
                            InterfaceC3953c interfaceC3953c3 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj5).longValue();
                            try {
                                longSparseArray = ((C3950F) interfaceC3953c3).f50080a;
                                abstractC3945A = (AbstractC3945A) longSparseArray.get(longValue);
                            } catch (Throwable th5) {
                                l05 = kotlin.jvm.internal.j.l0(th5);
                            }
                            if (abstractC3945A == null) {
                                String l12 = A.B.l("No player found with playerId <", longValue, ">");
                                if (longSparseArray.size() == 0) {
                                    l12 = j0.f.h(l12, " and no active players created by the plugin.");
                                }
                                throw new IllegalStateException(l12);
                            }
                            abstractC3945A.b();
                            longSparseArray.remove(longValue);
                            l05 = kotlin.collections.o.h(null);
                            j10.k(l05);
                            return;
                        case 4:
                            InterfaceC3953c interfaceC3953c4 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((C3950F) interfaceC3953c4).f50082c.f2317a = ((Boolean) obj6).booleanValue();
                                l06 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                l06 = kotlin.jvm.internal.j.l0(th6);
                            }
                            j10.k(l06);
                            return;
                        default:
                            InterfaceC3953c interfaceC3953c5 = c3950f;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj7;
                            String str2 = (String) list.get(1);
                            try {
                                C3950F c3950f3 = (C3950F) interfaceC3953c5;
                                l07 = kotlin.collections.o.h(str2 == null ? ((hi.q) c3950f3.f50081b.f5826d).f46421a.b(str) : ((hi.q) c3950f3.f50081b.f5827e).f46421a.c(str, str2));
                            } catch (Throwable th7) {
                                l07 = kotlin.jvm.internal.j.l0(th7);
                            }
                            j10.k(l07);
                            return;
                    }
                }
            });
        }
    }
}

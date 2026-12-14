package ci;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import c6.C1595h;
import dc.C2914i0;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.E, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1609E {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C1609E f23754a = new C1609E();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f23755b = LazyKt.lazy(new C1595h(3));

    public static Sh.n a() {
        return (Sh.n) f23755b.getValue();
    }

    public static void b(Sh.f binaryMessenger, final C1632k c1632k, String messageChannelSuffix) {
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        Intrinsics.d(messageChannelSuffix, "messageChannelSuffix");
        String concat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
        Object obj = null;
        Em.X x10 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areBuildingsEnabled", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i10 = 7;
            x10.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i11 = i10;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i11) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i12 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i13 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i14 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i15 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i16 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i17 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i18 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i19 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i20 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i21 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x10.q(null);
        }
        Em.X x11 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areRotateGesturesEnabled", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i11 = 14;
            x11.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i11;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i12 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i13 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i14 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i15 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i16 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i17 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i18 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i19 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i20 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i21 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x11.q(null);
        }
        Em.X x12 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areZoomControlsEnabled", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i12 = 15;
            x12.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i12;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i122 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i13 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i14 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i15 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i16 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i17 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i18 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i19 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i20 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i21 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x12.q(null);
        }
        Em.X x13 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areScrollGesturesEnabled", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i13 = 0;
            x13.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i13;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i122 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i132 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i14 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i15 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i16 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i17 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i18 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i19 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i20 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i21 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x13.q(null);
        }
        Em.X x14 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areTiltGesturesEnabled", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i14 = 1;
            x14.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i14;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i122 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i132 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i142 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i15 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i16 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i17 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i18 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i19 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i20 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i21 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x14.q(null);
        }
        Em.X x15 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.areZoomGesturesEnabled", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i15 = 2;
            x15.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i15;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i122 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i132 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i142 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i152 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i16 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i17 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i18 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i19 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i20 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i21 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x15.q(null);
        }
        Em.X x16 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isCompassEnabled", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i16 = 3;
            x16.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i16;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i122 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i132 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i142 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i152 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i162 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i17 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i18 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i19 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i20 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i21 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x16.q(null);
        }
        Em.X x17 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isLiteModeEnabled", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i17 = 4;
            x17.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i17;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i122 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i132 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i142 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i152 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i162 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i172 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i18 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i19 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i20 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i21 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x17.q(null);
        }
        Em.X x18 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isMapToolbarEnabled", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i18 = 5;
            x18.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i18;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i122 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i132 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i142 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i152 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i162 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i172 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i182 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i19 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i20 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i21 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x18.q(null);
        }
        Em.X x19 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isMyLocationButtonEnabled", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i19 = 6;
            x19.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i19;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i122 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i132 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i142 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i152 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i162 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i172 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i182 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i192 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i20 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i21 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x19.q(null);
        }
        Em.X x20 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.isTrafficEnabled", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i20 = 8;
            x20.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i20;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i122 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i132 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i142 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i152 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i162 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i172 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i182 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i192 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i202 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i21 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x20.q(null);
        }
        Em.X x21 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getTileOverlayInfo", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i21 = 9;
            x21.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i21;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i122 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i132 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i142 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i152 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i162 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i172 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i182 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i192 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i202 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i212 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x21.q(null);
        }
        Em.X x22 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getGroundOverlayInfo", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i22 = 10;
            x22.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i22;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i122 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i132 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i142 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i152 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i162 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i172 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i182 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i192 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i202 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i212 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x22.q(null);
        }
        Em.X x23 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getZoomRange", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i23 = 11;
            x23.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i23;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i122 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i132 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i142 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i152 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i162 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i172 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i182 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i192 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i202 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i212 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x23.q(null);
        }
        Em.X x24 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getClusters", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i24 = 12;
            x24.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i24;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i122 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i132 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i142 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i152 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i162 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i172 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i182 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i192 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i202 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i212 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        } else {
            x24.q(null);
        }
        Em.X x25 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsInspectorApi.getCameraPosition", concat), a(), obj, 3);
        if (c1632k == null) {
            x25.q(null);
        } else {
            final int i25 = 13;
            x25.q(new Sh.b() { // from class: ci.D
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    io.flutter.plugin.platform.y m;
                    List listOf4;
                    io.flutter.plugin.platform.y m6;
                    List listOf5;
                    C2914i0 c2914i0;
                    List listOf6;
                    io.flutter.plugin.platform.y m8;
                    List listOf7;
                    io.flutter.plugin.platform.y m10;
                    List listOf8;
                    List listOf9;
                    C2914i0 c2914i02;
                    List listOf10;
                    io.flutter.plugin.platform.y m11;
                    List listOf11;
                    List listOf12;
                    io.flutter.plugin.platform.y m12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    int i112 = i25;
                    boolean z5 = true;
                    InterfaceC1610F interfaceC1610F = c1632k;
                    switch (i112) {
                        case 0:
                            try {
                                C2914i0 c2914i03 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i03);
                                m11 = c2914i03.m();
                                m11.getClass();
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf10 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            try {
                                kc.c cVar = (kc.c) m11.f47495b;
                                Parcel G02 = cVar.G0(12, cVar.H0());
                                int i122 = ec.r.f44017a;
                                if (G02.readInt() == 0) {
                                    z5 = false;
                                }
                                G02.recycle();
                                listOf10 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf10);
                                return;
                            } catch (RemoteException e10) {
                                throw new lc.i((Throwable) e10);
                            }
                        case 1:
                            try {
                                C2914i0 c2914i04 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i04);
                                m8 = c2914i04.m();
                                m8.getClass();
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            try {
                                kc.c cVar2 = (kc.c) m8.f47495b;
                                Parcel G03 = cVar2.G0(14, cVar2.H0());
                                int i132 = ec.r.f44017a;
                                if (G03.readInt() == 0) {
                                    z5 = false;
                                }
                                G03.recycle();
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf6);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 2:
                            try {
                                C2914i0 c2914i05 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i05);
                                m = c2914i05.m();
                                m.getClass();
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf3 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            try {
                                kc.c cVar3 = (kc.c) m.f47495b;
                                Parcel G04 = cVar3.G0(13, cVar3.H0());
                                int i142 = ec.r.f44017a;
                                if (G04.readInt() == 0) {
                                    z5 = false;
                                }
                                G04.recycle();
                                listOf3 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf3);
                                return;
                            } catch (RemoteException e12) {
                                throw new lc.i((Throwable) e12);
                            }
                        case 3:
                            try {
                                C2914i0 c2914i06 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i06);
                                io.flutter.plugin.platform.y m13 = c2914i06.m();
                                m13.getClass();
                                try {
                                    kc.c cVar4 = (kc.c) m13.f47495b;
                                    Parcel G05 = cVar4.G0(10, cVar4.H0());
                                    int i152 = ec.r.f44017a;
                                    if (G05.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G05.recycle();
                                    listOf2 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e13) {
                                    throw new lc.i((Throwable) e13);
                                }
                            } catch (Throwable th5) {
                                if (th5 instanceof C1628i) {
                                    C1628i c1628i4 = th5;
                                    listOf2 = CollectionsKt.listOf(c1628i4.f23928a, c1628i4.f23929b, c1628i4.f23930c);
                                } else {
                                    listOf2 = CollectionsKt.listOf(th5.getClass().getSimpleName(), th5.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th5), th5.getCause()));
                                }
                            }
                            j10.k(listOf2);
                            return;
                        case 4:
                            try {
                                listOf11 = kotlin.collections.o.h(((C1632k) interfaceC1610F).f23951d.f30683k);
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf11 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 5:
                            try {
                                C2914i0 c2914i07 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i07);
                                io.flutter.plugin.platform.y m14 = c2914i07.m();
                                m14.getClass();
                                try {
                                    kc.c cVar5 = (kc.c) m14.f47495b;
                                    Parcel G06 = cVar5.G0(19, cVar5.H0());
                                    int i162 = ec.r.f44017a;
                                    if (G06.readInt() == 0) {
                                        z5 = false;
                                    }
                                    G06.recycle();
                                    listOf = kotlin.collections.o.h(Boolean.valueOf(z5));
                                } catch (RemoteException e14) {
                                    throw new lc.i((Throwable) e14);
                                }
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf);
                            return;
                        case 6:
                            try {
                                C2914i0 c2914i08 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i08);
                                m12 = c2914i08.m();
                                m12.getClass();
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf12 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            try {
                                kc.c cVar6 = (kc.c) m12.f47495b;
                                Parcel G07 = cVar6.G0(11, cVar6.H0());
                                int i172 = ec.r.f44017a;
                                if (G07.readInt() == 0) {
                                    z5 = false;
                                }
                                G07.recycle();
                                listOf12 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf12);
                                return;
                            } catch (RemoteException e15) {
                                throw new lc.i((Throwable) e15);
                            }
                        case 7:
                            try {
                                c2914i02 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i02);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf9 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            try {
                                kc.g gVar = (kc.g) c2914i02.f42131c;
                                Parcel G08 = gVar.G0(40, gVar.H0());
                                int i182 = ec.r.f44017a;
                                if (G08.readInt() == 0) {
                                    z5 = false;
                                }
                                G08.recycle();
                                listOf9 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf9);
                                return;
                            } catch (RemoteException e16) {
                                throw new lc.i((Throwable) e16);
                            }
                        case 8:
                            try {
                                c2914i0 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i0);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf5 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            try {
                                kc.g gVar2 = (kc.g) c2914i0.f42131c;
                                Parcel G09 = gVar2.G0(17, gVar2.H0());
                                int i192 = ec.r.f44017a;
                                if (G09.readInt() == 0) {
                                    z5 = false;
                                }
                                G09.recycle();
                                listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf5);
                                return;
                            } catch (RemoteException e17) {
                                throw new lc.i((Throwable) e17);
                            }
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf14 = kotlin.collections.o.h(((C1632k) interfaceC1610F).p((String) obj3));
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf14 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 10:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf15 = kotlin.collections.o.h(((C1632k) interfaceC1610F).m((String) obj4));
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf15 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 11:
                            try {
                                listOf8 = kotlin.collections.o.h(((C1632k) interfaceC1610F).r());
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf8 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf16 = kotlin.collections.o.h(((C1632k) interfaceC1610F).l((String) obj5));
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf16 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 13:
                            try {
                                C2914i0 c2914i09 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i09);
                                listOf13 = kotlin.collections.o.h(new T(r0.f30694d, AbstractC1626h.n(c2914i09.k().f30691a), r0.f30693c, r0.f30692b));
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf13 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 14:
                            try {
                                C2914i0 c2914i010 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i010);
                                m10 = c2914i010.m();
                                m10.getClass();
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf7 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            try {
                                kc.c cVar7 = (kc.c) m10.f47495b;
                                Parcel G010 = cVar7.G0(15, cVar7.H0());
                                int i202 = ec.r.f44017a;
                                if (G010.readInt() == 0) {
                                    z5 = false;
                                }
                                G010.recycle();
                                listOf7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf7);
                                return;
                            } catch (RemoteException e18) {
                                throw new lc.i((Throwable) e18);
                            }
                        default:
                            try {
                                C2914i0 c2914i011 = ((C1632k) interfaceC1610F).f23953f;
                                Objects.requireNonNull(c2914i011);
                                m6 = c2914i011.m();
                                m6.getClass();
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf4 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            try {
                                kc.c cVar8 = (kc.c) m6.f47495b;
                                Parcel G011 = cVar8.G0(9, cVar8.H0());
                                int i212 = ec.r.f44017a;
                                if (G011.readInt() == 0) {
                                    z5 = false;
                                }
                                G011.recycle();
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(z5));
                                j10.k(listOf4);
                                return;
                            } catch (RemoteException e19) {
                                throw new lc.i((Throwable) e19);
                            }
                    }
                }
            });
        }
    }
}

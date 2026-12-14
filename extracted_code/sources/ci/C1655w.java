package ci;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import c6.C1594g;
import com.google.android.gms.common.internal.Preconditions;
import dc.C2914i0;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1655w {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C1655w f24054a = new C1655w();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f24055b = LazyKt.lazy(new C1594g(2));

    public static Sh.n a() {
        return (Sh.n) f24055b.getValue();
    }

    public static void b(Sh.f binaryMessenger, final C1632k c1632k, String messageChannelSuffix) {
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        Intrinsics.d(messageChannelSuffix, "messageChannelSuffix");
        String concat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
        Object obj = null;
        Em.X x10 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.waitForMap", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i10 = 10;
            x10.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i11 = i10;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i11) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        Em.X x11 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateMapConfiguration", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i11 = 2;
            x11.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i11;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        Em.X x12 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateCircles", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i12 = 7;
            x12.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i12;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        Em.X x13 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateHeatmaps", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i13 = 8;
            x13.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i13;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        Em.X x14 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateClusterManagers", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i14 = 9;
            x14.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i14;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        Em.X x15 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateMarkers", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i15 = 11;
            x15.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i15;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x15.q(null);
        }
        Em.X x16 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updatePolygons", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i16 = 12;
            x16.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i16;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x16.q(null);
        }
        Em.X x17 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updatePolylines", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i17 = 13;
            x17.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i17;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x17.q(null);
        }
        Em.X x18 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateTileOverlays", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i18 = 14;
            x18.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i18;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x18.q(null);
        }
        Em.X x19 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.updateGroundOverlays", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i19 = 15;
            x19.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i19;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x19.q(null);
        }
        Em.X x20 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getScreenCoordinate", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i20 = 16;
            x20.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i20;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x20.q(null);
        }
        Em.X x21 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getLatLng", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i21 = 17;
            x21.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i21;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x21.q(null);
        }
        Em.X x22 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getVisibleRegion", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i22 = 18;
            x22.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i22;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x22.q(null);
        }
        Em.X x23 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.moveCamera", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i23 = 19;
            x23.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i23;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x23.q(null);
        }
        Em.X x24 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.animateCamera", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i24 = 20;
            x24.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i24;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x24.q(null);
        }
        Em.X x25 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.getZoomLevel", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i25 = 21;
            x25.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i25;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x25.q(null);
        }
        Em.X x26 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.showInfoWindow", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i26 = 22;
            x26.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i26;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x26.q(null);
        }
        Em.X x27 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.hideInfoWindow", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i27 = 23;
            x27.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i27;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x27.q(null);
        }
        Em.X x28 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.isInfoWindowShown", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i28 = 0;
            x28.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i28;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x28.q(null);
        }
        Em.X x29 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.setStyle", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i29 = 1;
            x29.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i29;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x29.q(null);
        }
        Em.X x30 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.didLastStyleSucceed", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i30 = 3;
            x30.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i30;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x30.q(null);
        }
        Em.X x31 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.isAdvancedMarkersAvailable", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i31 = 4;
            x31.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i31;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x31.q(null);
        }
        Em.X x32 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.clearTileCache", concat), a(), obj, 3);
        if (c1632k != null) {
            final int i32 = 5;
            x32.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i32;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        } else {
            x32.q(null);
        }
        Em.X x33 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsApi.takeSnapshot", concat), a(), obj, 3);
        if (c1632k == null) {
            x33.q(null);
        } else {
            final int i33 = 6;
            x33.q(new Sh.b() { // from class: ci.v
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List listOf;
                    List listOf2;
                    List listOf3;
                    List listOf4;
                    List listOf5;
                    H h6;
                    List listOf6;
                    List listOf7;
                    List listOf8;
                    List listOf9;
                    List listOf10;
                    List listOf11;
                    List listOf12;
                    List listOf13;
                    List listOf14;
                    List listOf15;
                    List listOf16;
                    List listOf17;
                    List listOf18;
                    List listOf19;
                    List listOf20;
                    List listOf21;
                    H h10;
                    List listOf22;
                    int i112 = i33;
                    boolean z5 = false;
                    InterfaceC1656x interfaceC1656x = c1632k;
                    switch (i112) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h6 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj3);
                            } catch (Throwable th2) {
                                if (th2 instanceof C1628i) {
                                    C1628i c1628i = th2;
                                    listOf5 = CollectionsKt.listOf(c1628i.f23928a, c1628i.f23929b, c1628i.f23930c);
                                } else {
                                    listOf5 = CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th2), th2.getCause()));
                                }
                            }
                            if (h6 == null) {
                                throw new C1628i("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
                            }
                            lc.f fVar = (lc.f) h6.f23789a.get();
                            if (fVar != null) {
                                z5 = fVar.e();
                            }
                            listOf5 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            j10.k(listOf5);
                            return;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            try {
                                listOf6 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).A((String) obj4)));
                            } catch (Throwable th3) {
                                if (th3 instanceof C1628i) {
                                    C1628i c1628i2 = th3;
                                    listOf6 = CollectionsKt.listOf(c1628i2.f23928a, c1628i2.f23929b, c1628i2.f23930c);
                                } else {
                                    listOf6 = CollectionsKt.listOf(th3.getClass().getSimpleName(), th3.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th3), th3.getCause()));
                                }
                            }
                            j10.k(listOf6);
                            return;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
                            C1652u0 c1652u0 = (C1652u0) obj5;
                            try {
                                C1632k c1632k2 = (C1632k) interfaceC1656x;
                                c1632k2.getClass();
                                AbstractC1626h.i(c1652u0, c1632k2);
                                listOf7 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                if (th4 instanceof C1628i) {
                                    C1628i c1628i3 = th4;
                                    listOf7 = CollectionsKt.listOf(c1628i3.f23928a, c1628i3.f23929b, c1628i3.f23930c);
                                } else {
                                    listOf7 = CollectionsKt.listOf(th4.getClass().getSimpleName(), th4.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th4), th4.getCause()));
                                }
                            }
                            j10.k(listOf7);
                            return;
                        case 3:
                            try {
                                listOf2 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).f23946L));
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
                                listOf4 = kotlin.collections.o.h(Boolean.valueOf(((C1632k) interfaceC1656x).t()));
                            } catch (Throwable th6) {
                                if (th6 instanceof C1628i) {
                                    C1628i c1628i5 = th6;
                                    listOf4 = CollectionsKt.listOf(c1628i5.f23928a, c1628i5.f23929b, c1628i5.f23930c);
                                } else {
                                    listOf4 = CollectionsKt.listOf(th6.getClass().getSimpleName(), th6.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th6), th6.getCause()));
                                }
                            }
                            j10.k(listOf4);
                            return;
                        case 5:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            try {
                                T0 t02 = (T0) ((HashMap) ((C1632k) interfaceC1656x).f23969y.f28677b).get((String) obj6);
                                if (t02 != null) {
                                    lc.j jVar = t02.f23863a;
                                    jVar.getClass();
                                    try {
                                        ec.m mVar = (ec.m) jVar.f51375a;
                                        mVar.J0(2, mVar.H0());
                                    } catch (RemoteException e10) {
                                        throw new lc.i((Throwable) e10);
                                    }
                                }
                                listOf8 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                if (th7 instanceof C1628i) {
                                    C1628i c1628i6 = th7;
                                    listOf8 = CollectionsKt.listOf(c1628i6.f23928a, c1628i6.f23929b, c1628i6.f23930c);
                                } else {
                                    listOf8 = CollectionsKt.listOf(th7.getClass().getSimpleName(), th7.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th7), th7.getCause()));
                                }
                            }
                            j10.k(listOf8);
                            return;
                        case 6:
                            ai.i iVar = new ai.i(j10, 2);
                            C2914i0 c2914i0 = ((C1632k) interfaceC1656x).f23953f;
                            if (c2914i0 == null) {
                                S0.a(iVar, new C1628i("GoogleMap uninitialized", "takeSnapshot", null));
                                return;
                            }
                            Va.j jVar2 = new Va.j(12, iVar);
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            Preconditions.checkNotNull(jVar2, "Callback must not be null.");
                            try {
                                kc.g gVar = (kc.g) c2914i0.f42131c;
                                jc.h hVar = new jc.h(c2914i0, jVar2);
                                Parcel H02 = gVar.H0();
                                ec.r.d(H02, hVar);
                                H02.writeStrongBinder(null);
                                gVar.J0(38, H02);
                                return;
                            } catch (RemoteException e11) {
                                throw new lc.i((Throwable) e11);
                            }
                        case 7:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj7 = list.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list2 = (List) obj7;
                            Object obj8 = list.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
                            List list3 = (List) obj8;
                            Object obj9 = list.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).w(list2, list3, (List) obj9);
                                listOf9 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                if (th8 instanceof C1628i) {
                                    C1628i c1628i7 = th8;
                                    listOf9 = CollectionsKt.listOf(c1628i7.f23928a, c1628i7.f23929b, c1628i7.f23930c);
                                } else {
                                    listOf9 = CollectionsKt.listOf(th8.getClass().getSimpleName(), th8.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th8), th8.getCause()));
                                }
                            }
                            j10.k(listOf9);
                            return;
                        case 8:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj10 = list4.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list5 = (List) obj10;
                            Object obj11 = list4.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
                            List list6 = (List) obj11;
                            Object obj12 = list4.get(2);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).z(list5, list6, (List) obj12);
                                listOf10 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                if (th9 instanceof C1628i) {
                                    C1628i c1628i8 = th9;
                                    listOf10 = CollectionsKt.listOf(c1628i8.f23928a, c1628i8.f23929b, c1628i8.f23930c);
                                } else {
                                    listOf10 = CollectionsKt.listOf(th9.getClass().getSimpleName(), th9.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th9), th9.getCause()));
                                }
                            }
                            j10.k(listOf10);
                            return;
                        case 9:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj13 = list7.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
                            List list8 = (List) obj13;
                            Object obj14 = list7.get(1);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).x(list8, (List) obj14);
                                listOf11 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                if (th10 instanceof C1628i) {
                                    C1628i c1628i9 = th10;
                                    listOf11 = CollectionsKt.listOf(c1628i9.f23928a, c1628i9.f23929b, c1628i9.f23930c);
                                } else {
                                    listOf11 = CollectionsKt.listOf(th10.getClass().getSimpleName(), th10.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th10), th10.getCause()));
                                }
                            }
                            j10.k(listOf11);
                            return;
                        case 10:
                            ai.i iVar2 = new ai.i(j10, 3);
                            C1632k c1632k3 = (C1632k) interfaceC1656x;
                            if (c1632k3.f23953f == null) {
                                c1632k3.f23961p = iVar2;
                                return;
                            } else {
                                Result.Companion companion = Result.INSTANCE;
                                iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                                return;
                            }
                        case 11:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj15 = list9.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list10 = (List) obj15;
                            Object obj16 = list9.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
                            List list11 = (List) obj16;
                            Object obj17 = list9.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).B(list10, list11, (List) obj17);
                                listOf12 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                if (th11 instanceof C1628i) {
                                    C1628i c1628i10 = th11;
                                    listOf12 = CollectionsKt.listOf(c1628i10.f23928a, c1628i10.f23929b, c1628i10.f23930c);
                                } else {
                                    listOf12 = CollectionsKt.listOf(th11.getClass().getSimpleName(), th11.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th11), th11.getCause()));
                                }
                            }
                            j10.k(listOf12);
                            return;
                        case 12:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj18 = list12.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list13 = (List) obj18;
                            Object obj19 = list12.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
                            List list14 = (List) obj19;
                            Object obj20 = list12.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).D(list13, list14, (List) obj20);
                                listOf13 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                if (th12 instanceof C1628i) {
                                    C1628i c1628i11 = th12;
                                    listOf13 = CollectionsKt.listOf(c1628i11.f23928a, c1628i11.f23929b, c1628i11.f23930c);
                                } else {
                                    listOf13 = CollectionsKt.listOf(th12.getClass().getSimpleName(), th12.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th12), th12.getCause()));
                                }
                            }
                            j10.k(listOf13);
                            return;
                        case 13:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj2;
                            Object obj21 = list15.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list16 = (List) obj21;
                            Object obj22 = list15.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
                            List list17 = (List) obj22;
                            Object obj23 = list15.get(2);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).E(list16, list17, (List) obj23);
                                listOf14 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                if (th13 instanceof C1628i) {
                                    C1628i c1628i12 = th13;
                                    listOf14 = CollectionsKt.listOf(c1628i12.f23928a, c1628i12.f23929b, c1628i12.f23930c);
                                } else {
                                    listOf14 = CollectionsKt.listOf(th13.getClass().getSimpleName(), th13.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th13), th13.getCause()));
                                }
                            }
                            j10.k(listOf14);
                            return;
                        case 14:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj2;
                            Object obj24 = list18.get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list19 = (List) obj24;
                            Object obj25 = list18.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
                            List list20 = (List) obj25;
                            Object obj26 = list18.get(2);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).F(list19, list20, (List) obj26);
                                listOf15 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                if (th14 instanceof C1628i) {
                                    C1628i c1628i13 = th14;
                                    listOf15 = CollectionsKt.listOf(c1628i13.f23928a, c1628i13.f23929b, c1628i13.f23930c);
                                } else {
                                    listOf15 = CollectionsKt.listOf(th14.getClass().getSimpleName(), th14.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th14), th14.getCause()));
                                }
                            }
                            j10.k(listOf15);
                            return;
                        case 15:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list21 = (List) obj2;
                            Object obj27 = list21.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list22 = (List) obj27;
                            Object obj28 = list21.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
                            List list23 = (List) obj28;
                            Object obj29 = list21.get(2);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((C1632k) interfaceC1656x).y(list22, list23, (List) obj29);
                                listOf16 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                if (th15 instanceof C1628i) {
                                    C1628i c1628i14 = th15;
                                    listOf16 = CollectionsKt.listOf(c1628i14.f23928a, c1628i14.f23929b, c1628i14.f23930c);
                                } else {
                                    listOf16 = CollectionsKt.listOf(th15.getClass().getSimpleName(), th15.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th15), th15.getCause()));
                                }
                            }
                            j10.k(listOf16);
                            return;
                        case 16:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj30 = ((List) obj2).get(0);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
                            try {
                                listOf17 = kotlin.collections.o.h(((C1632k) interfaceC1656x).o((C1646r0) obj30));
                            } catch (Throwable th16) {
                                if (th16 instanceof C1628i) {
                                    C1628i c1628i15 = th16;
                                    listOf17 = CollectionsKt.listOf(c1628i15.f23928a, c1628i15.f23929b, c1628i15.f23930c);
                                } else {
                                    listOf17 = CollectionsKt.listOf(th16.getClass().getSimpleName(), th16.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th16), th16.getCause()));
                                }
                            }
                            j10.k(listOf17);
                            return;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformPoint");
                            try {
                                listOf18 = kotlin.collections.o.h(((C1632k) interfaceC1656x).n((D0) obj31));
                            } catch (Throwable th17) {
                                if (th17 instanceof C1628i) {
                                    C1628i c1628i16 = th17;
                                    listOf18 = CollectionsKt.listOf(c1628i16.f23928a, c1628i16.f23929b, c1628i16.f23930c);
                                } else {
                                    listOf18 = CollectionsKt.listOf(th17.getClass().getSimpleName(), th17.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th17), th17.getCause()));
                                }
                            }
                            j10.k(listOf18);
                            return;
                        case 18:
                            try {
                                listOf3 = kotlin.collections.o.h(((C1632k) interfaceC1656x).q());
                            } catch (Throwable th18) {
                                if (th18 instanceof C1628i) {
                                    C1628i c1628i17 = th18;
                                    listOf3 = CollectionsKt.listOf(c1628i17.f23928a, c1628i17.f23929b, c1628i17.f23930c);
                                } else {
                                    listOf3 = CollectionsKt.listOf(th18.getClass().getSimpleName(), th18.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th18), th18.getCause()));
                                }
                            }
                            j10.k(listOf3);
                            return;
                        case 19:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).u((V) obj32);
                                listOf19 = kotlin.collections.o.h(null);
                            } catch (Throwable th19) {
                                if (th19 instanceof C1628i) {
                                    C1628i c1628i18 = th19;
                                    listOf19 = CollectionsKt.listOf(c1628i18.f23928a, c1628i18.f23929b, c1628i18.f23930c);
                                } else {
                                    listOf19 = CollectionsKt.listOf(th19.getClass().getSimpleName(), th19.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th19), th19.getCause()));
                                }
                            }
                            j10.k(listOf19);
                            return;
                        case 20:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list24 = (List) obj2;
                            Object obj33 = list24.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraUpdate");
                            try {
                                ((C1632k) interfaceC1656x).j((V) obj33, (Long) list24.get(1));
                                listOf20 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                if (th20 instanceof C1628i) {
                                    C1628i c1628i19 = th20;
                                    listOf20 = CollectionsKt.listOf(c1628i19.f23928a, c1628i19.f23929b, c1628i19.f23930c);
                                } else {
                                    listOf20 = CollectionsKt.listOf(th20.getClass().getSimpleName(), th20.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th20), th20.getCause()));
                                }
                            }
                            j10.k(listOf20);
                            return;
                        case 21:
                            try {
                            } catch (Throwable th21) {
                                if (th21 instanceof C1628i) {
                                    C1628i c1628i20 = th21;
                                    listOf = CollectionsKt.listOf(c1628i20.f23928a, c1628i20.f23929b, c1628i20.f23930c);
                                } else {
                                    listOf = CollectionsKt.listOf(th21.getClass().getSimpleName(), th21.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th21), th21.getCause()));
                                }
                            }
                            if (((C1632k) interfaceC1656x).f23953f == null) {
                                throw new C1628i("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
                            }
                            listOf = kotlin.collections.o.h(Double.valueOf(r0.k().f30692b));
                            j10.k(listOf);
                            return;
                        case 22:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj34 = ((List) obj2).get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type kotlin.String");
                            try {
                                h10 = (H) ((C1632k) interfaceC1656x).f23964s.f23800b.get((String) obj34);
                            } catch (Throwable th22) {
                                if (th22 instanceof C1628i) {
                                    C1628i c1628i21 = th22;
                                    listOf21 = CollectionsKt.listOf(c1628i21.f23928a, c1628i21.f23929b, c1628i21.f23930c);
                                } else {
                                    listOf21 = CollectionsKt.listOf(th22.getClass().getSimpleName(), th22.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th22), th22.getCause()));
                                }
                            }
                            if (h10 == null) {
                                throw new C1628i("Invalid markerId", "showInfoWindow called with invalid markerId", null);
                            }
                            lc.f fVar2 = (lc.f) h10.f23789a.get();
                            if (fVar2 != null) {
                                fVar2.k();
                            }
                            listOf21 = kotlin.collections.o.h(null);
                            j10.k(listOf21);
                            return;
                        default:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj35 = ((List) obj2).get(0);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type kotlin.String");
                            try {
                                ((C1632k) interfaceC1656x).s((String) obj35);
                                listOf22 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                if (th23 instanceof C1628i) {
                                    C1628i c1628i22 = th23;
                                    listOf22 = CollectionsKt.listOf(c1628i22.f23928a, c1628i22.f23929b, c1628i22.f23930c);
                                } else {
                                    listOf22 = CollectionsKt.listOf(th23.getClass().getSimpleName(), th23.toString(), Re.j.q("Cause: ", ", Stacktrace: ", Log.getStackTraceString(th23), th23.getCause()));
                                }
                            }
                            j10.k(listOf22);
                            return;
                    }
                }
            });
        }
    }
}

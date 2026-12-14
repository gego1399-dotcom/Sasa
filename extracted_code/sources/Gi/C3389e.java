package gi;

import Em.X;
import Rh.J;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: gi.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3389e {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C3389e f45395a = new C3389e();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f45396b = LazyKt.lazy(new com.deliveryhero.perseus.di.a(16));

    public static Sh.n a() {
        return (Sh.n) f45396b.getValue();
    }

    public static void b(Sh.f binaryMessenger, final InterfaceC3390f interfaceC3390f, String str) {
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        String concat = str.length() > 0 ? ".".concat(str) : "";
        io.sentry.hints.j b7 = binaryMessenger.b();
        X x10 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setBool", concat), a(), b7, 3);
        if (interfaceC3390f != null) {
            final int i10 = 6;
            x10.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i10) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setString", concat), a(), b7, 3);
        if (interfaceC3390f != null) {
            final int i11 = 12;
            x11.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i11) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setInt", concat), a(), b7, 3);
        if (interfaceC3390f != null) {
            final int i12 = 13;
            x12.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i12) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDouble", concat), a(), b7, 3);
        if (interfaceC3390f != null) {
            final int i13 = 14;
            x13.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i13) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setEncodedStringList", concat), a(), b7, 3);
        if (interfaceC3390f != null) {
            final int i14 = 0;
            x14.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i14) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        X x15 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDeprecatedStringList", concat), a(), b7, 3);
        if (interfaceC3390f != null) {
            final int i15 = 1;
            x15.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i15) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        } else {
            x15.q(null);
        }
        X x16 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getString", concat), a(), b7, 3);
        if (interfaceC3390f != null) {
            final int i16 = 2;
            x16.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i16) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        } else {
            x16.q(null);
        }
        X x17 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getBool", concat), a(), b7, 3);
        if (interfaceC3390f != null) {
            final int i17 = 3;
            x17.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i17) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        } else {
            x17.q(null);
        }
        X x18 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getDouble", concat), a(), b7, 3);
        if (interfaceC3390f != null) {
            final int i18 = 4;
            x18.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i18) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        } else {
            x18.q(null);
        }
        X x19 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getInt", concat), a(), b7, 3);
        if (interfaceC3390f != null) {
            final int i19 = 5;
            x19.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i19) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        } else {
            x19.q(null);
        }
        X x20 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getPlatformEncodedStringList", concat), a(), b7, 3);
        if (interfaceC3390f != null) {
            final int i20 = 7;
            x20.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i20) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        } else {
            x20.q(null);
        }
        X x21 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getStringList", concat), a(), b7, 3);
        if (interfaceC3390f != null) {
            final int i21 = 8;
            x21.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i21) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        } else {
            x21.q(null);
        }
        X x22 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.clear", concat), a(), b7, 3);
        if (interfaceC3390f != null) {
            final int i22 = 9;
            x22.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i22) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        } else {
            x22.q(null);
        }
        X x23 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getAll", concat), a(), b7, 3);
        if (interfaceC3390f != null) {
            final int i23 = 10;
            x23.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i23) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        } else {
            x23.q(null);
        }
        X x24 = new X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getKeys", concat), a(), b7, 3);
        if (interfaceC3390f == null) {
            x24.q(null);
        } else {
            final int i24 = 11;
            x24.q(new Sh.b() { // from class: gi.d
                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    List M8;
                    List M10;
                    List M11;
                    List M12;
                    List M13;
                    List M14;
                    List M15;
                    List M16;
                    List M17;
                    List M18;
                    List M19;
                    List M20;
                    List M21;
                    List M22;
                    List M23;
                    switch (i24) {
                        case 0:
                            InterfaceC3390f interfaceC3390f2 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj;
                            Object obj2 = list.get(0);
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj2;
                            Object obj3 = list.get(1);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj3;
                            Object obj4 = list.get(2);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f2.w(str2, str3, (C3391g) obj4);
                                M8 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                M8 = android.support.v4.media.session.a.M(th2);
                            }
                            j10.k(M8);
                            break;
                        case 1:
                            InterfaceC3390f interfaceC3390f3 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj6;
                            Object obj7 = list2.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f3.a(str4, list3, (C3391g) obj7);
                                M10 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                M10 = android.support.v4.media.session.a.M(th3);
                            }
                            j10.k(M10);
                            break;
                        case 2:
                            InterfaceC3390f interfaceC3390f4 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M11 = kotlin.collections.o.h(interfaceC3390f4.h(str5, (C3391g) obj9));
                            } catch (Throwable th4) {
                                M11 = android.support.v4.media.session.a.M(th4);
                            }
                            j10.k(M11);
                            break;
                        case 3:
                            InterfaceC3390f interfaceC3390f5 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj;
                            Object obj10 = list5.get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type kotlin.String");
                            String str6 = (String) obj10;
                            Object obj11 = list5.get(1);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M12 = kotlin.collections.o.h(interfaceC3390f5.n(str6, (C3391g) obj11));
                            } catch (Throwable th5) {
                                M12 = android.support.v4.media.session.a.M(th5);
                            }
                            j10.k(M12);
                            break;
                        case 4:
                            InterfaceC3390f interfaceC3390f6 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj;
                            Object obj12 = list6.get(0);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str7 = (String) obj12;
                            Object obj13 = list6.get(1);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M13 = kotlin.collections.o.h(interfaceC3390f6.b(str7, (C3391g) obj13));
                            } catch (Throwable th6) {
                                M13 = android.support.v4.media.session.a.M(th6);
                            }
                            j10.k(M13);
                            break;
                        case 5:
                            InterfaceC3390f interfaceC3390f7 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj;
                            Object obj14 = list7.get(0);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str8 = (String) obj14;
                            Object obj15 = list7.get(1);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M14 = kotlin.collections.o.h(interfaceC3390f7.i(str8, (C3391g) obj15));
                            } catch (Throwable th7) {
                                M14 = android.support.v4.media.session.a.M(th7);
                            }
                            j10.k(M14);
                            break;
                        case 6:
                            InterfaceC3390f interfaceC3390f8 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj;
                            Object obj16 = list8.get(0);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list8.get(1);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj17).booleanValue();
                            Object obj18 = list8.get(2);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f8.s(str9, booleanValue, (C3391g) obj18);
                                M15 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                M15 = android.support.v4.media.session.a.M(th8);
                            }
                            j10.k(M15);
                            break;
                        case 7:
                            InterfaceC3390f interfaceC3390f9 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj;
                            Object obj19 = list9.get(0);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list9.get(1);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M16 = kotlin.collections.o.h(interfaceC3390f9.k(str10, (C3391g) obj20));
                            } catch (Throwable th9) {
                                M16 = android.support.v4.media.session.a.M(th9);
                            }
                            j10.k(M16);
                            break;
                        case 8:
                            InterfaceC3390f interfaceC3390f10 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj;
                            Object obj21 = list10.get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj21;
                            Object obj22 = list10.get(1);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M17 = kotlin.collections.o.h(interfaceC3390f10.g(str11, (C3391g) obj22));
                            } catch (Throwable th10) {
                                M17 = android.support.v4.media.session.a.M(th10);
                            }
                            j10.k(M17);
                            break;
                        case 9:
                            InterfaceC3390f interfaceC3390f11 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj;
                            List list12 = (List) list11.get(0);
                            Object obj23 = list11.get(1);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f11.u(list12, (C3391g) obj23);
                                M18 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                M18 = android.support.v4.media.session.a.M(th11);
                            }
                            j10.k(M18);
                            break;
                        case 10:
                            InterfaceC3390f interfaceC3390f12 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj;
                            List list14 = (List) list13.get(0);
                            Object obj24 = list13.get(1);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M19 = kotlin.collections.o.h(interfaceC3390f12.l(list14, (C3391g) obj24));
                            } catch (Throwable th12) {
                                M19 = android.support.v4.media.session.a.M(th12);
                            }
                            j10.k(M19);
                            break;
                        case 11:
                            InterfaceC3390f interfaceC3390f13 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list15 = (List) obj;
                            List list16 = (List) list15.get(0);
                            Object obj25 = list15.get(1);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                M20 = kotlin.collections.o.h(interfaceC3390f13.d(list16, (C3391g) obj25));
                            } catch (Throwable th13) {
                                M20 = android.support.v4.media.session.a.M(th13);
                            }
                            j10.k(M20);
                            break;
                        case 12:
                            InterfaceC3390f interfaceC3390f14 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list17 = (List) obj;
                            Object obj26 = list17.get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type kotlin.String");
                            String str12 = (String) obj26;
                            Object obj27 = list17.get(1);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type kotlin.String");
                            String str13 = (String) obj27;
                            Object obj28 = list17.get(2);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f14.o(str12, str13, (C3391g) obj28);
                                M21 = kotlin.collections.o.h(null);
                            } catch (Throwable th14) {
                                M21 = android.support.v4.media.session.a.M(th14);
                            }
                            j10.k(M21);
                            break;
                        case 13:
                            InterfaceC3390f interfaceC3390f15 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list18 = (List) obj;
                            Object obj29 = list18.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type kotlin.String");
                            String str14 = (String) obj29;
                            Object obj30 = list18.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj30).longValue();
                            Object obj31 = list18.get(2);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f15.t(str14, longValue, (C3391g) obj31);
                                M22 = kotlin.collections.o.h(null);
                            } catch (Throwable th15) {
                                M22 = android.support.v4.media.session.a.M(th15);
                            }
                            j10.k(M22);
                            break;
                        default:
                            InterfaceC3390f interfaceC3390f16 = interfaceC3390f;
                            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list19 = (List) obj;
                            Object obj32 = list19.get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.String");
                            String str15 = (String) obj32;
                            Object obj33 = list19.get(1);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type kotlin.Double");
                            double doubleValue = ((Double) obj33).doubleValue();
                            Object obj34 = list19.get(2);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type io.flutter.plugins.sharedpreferences.SharedPreferencesPigeonOptions");
                            try {
                                interfaceC3390f16.j(str15, doubleValue, (C3391g) obj34);
                                M23 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                M23 = android.support.v4.media.session.a.M(th16);
                            }
                            j10.k(M23);
                            break;
                    }
                }
            });
        }
    }
}

package ug;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothGattService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import mi.K0;
import t6.C4860c;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ W f55603a = new W();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f55604b = LazyKt.lazy(new C4860c(14));

    public static Sh.n a() {
        return (Sh.n) f55604b.getValue();
    }

    public static void b(W w6, Sh.f binaryMessenger, final X x10) {
        w6.getClass();
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        String concat = "".length() > 0 ? ".".concat("") : "";
        Object obj = null;
        Em.X x11 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralChannel.getAdvertisingState", concat), a(), obj, 3);
        if (x10 != null) {
            final int i10 = 2;
            x11.q(new Sh.b() { // from class: ug.V
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List l10;
                    List l11;
                    List l12;
                    List l13;
                    Integer num;
                    Long l14;
                    List l15;
                    C c2;
                    List l16;
                    List l17;
                    List l18;
                    List l19;
                    List l20;
                    List l21;
                    switch (i10) {
                        case 0:
                            X x12 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
                            try {
                                ((h0) x12).i((byte[]) obj4, str, (String) list.get(2));
                                l10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l10 = r0.r.l(th2);
                            }
                            j10.k(l10);
                            return;
                        case 1:
                            X x13 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                l11 = kotlin.collections.o.h(((h0) x13).d((String) obj5));
                            } catch (Throwable th3) {
                                l11 = r0.r.l(th3);
                            }
                            j10.k(l11);
                            return;
                        case 2:
                            try {
                                l12 = kotlin.collections.o.h(((h0) x10).f55677l);
                            } catch (Throwable th4) {
                                l12 = r0.r.l(th4);
                            }
                            j10.k(l12);
                            return;
                        case 3:
                            X x14 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            int i11 = 0;
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                h0 h0Var = (h0) x14;
                                h0Var.getClass();
                                synchronized (h0Var.f55675j) {
                                    num = (Integer) h0Var.f55675j.get(str2);
                                }
                                if (num != null) {
                                    int intValue = num.intValue() - 3;
                                    if (intValue >= 0) {
                                        i11 = intValue;
                                    }
                                    l14 = Long.valueOf(i11);
                                } else {
                                    l14 = null;
                                }
                                l13 = kotlin.collections.o.h(l14);
                            } catch (Throwable th5) {
                                l13 = r0.r.l(th5);
                            }
                            j10.k(l13);
                            return;
                        case 4:
                            try {
                                h0 h0Var2 = (h0) x10;
                                BluetoothAdapter adapter = h0Var2.f55668c.getAdapter();
                                if (adapter == null) {
                                    c2 = C.f55517f;
                                } else if (h0Var2.e()) {
                                    try {
                                        c2 = !adapter.isEnabled() ? C.f55515d : adapter.getBluetoothLeAdvertiser() == null ? C.f55517f : C.f55514c;
                                    } catch (SecurityException unused) {
                                        c2 = C.f55516e;
                                    }
                                } else {
                                    c2 = C.f55516e;
                                }
                                l15 = kotlin.collections.o.h(c2);
                            } catch (Throwable th6) {
                                l15 = r0.r.l(th6);
                            }
                            j10.k(l15);
                            return;
                        case 5:
                            try {
                                h0 h0Var3 = (h0) x10;
                                if (h0Var3.f55677l != EnumC4949v.f55775c || h0Var3.f55672g != null) {
                                    EnumC4949v enumC4949v = EnumC4949v.f55778f;
                                    h0Var3.f55677l = enumC4949v;
                                    h0Var3.f55670e.a(enumC4949v, null, new K0(23));
                                    h0Var3.f55671f.post(new Z(h0Var3, 0));
                                }
                                l16 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l16 = r0.r.l(th7);
                            }
                            j10.k(l16);
                            return;
                        case 6:
                            X x15 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type com.navideck.universal_ble.PeripheralService");
                            D d7 = (D) obj7;
                            try {
                                h0 h0Var4 = (h0) x15;
                                h0Var4.getClass();
                                h0Var4.f().addService(Y.e(d7));
                                l17 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l17 = r0.r.l(th8);
                            }
                            j10.k(l17);
                            return;
                        case 7:
                            X x16 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj8;
                            try {
                                h0 h0Var5 = (h0) x16;
                                h0Var5.getClass();
                                BluetoothGattService c4 = Y.c(str3);
                                if (c4 != null) {
                                    h0Var5.f().removeService(c4);
                                }
                                l18 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                l18 = r0.r.l(th9);
                            }
                            j10.k(l18);
                            return;
                        case 8:
                            try {
                                ((h0) x10).f().clearServices();
                                l19 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                l19 = r0.r.l(th10);
                            }
                            j10.k(l19);
                            return;
                        case 9:
                            try {
                                l20 = kotlin.collections.o.h(((h0) x10).c());
                            } catch (Throwable th11) {
                                l20 = r0.r.l(th11);
                            }
                            j10.k(l20);
                            return;
                        default:
                            X x17 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj9 = list2.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((h0) x17).h((List) obj9, (String) list2.get(1), (Long) list2.get(2), (y0) list2.get(3), (C4925A) list2.get(4));
                                l21 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                l21 = r0.r.l(th12);
                            }
                            j10.k(l21);
                            return;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        Em.X x12 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralChannel.getReadinessState", concat), a(), obj, 3);
        if (x10 != null) {
            final int i11 = 4;
            x12.q(new Sh.b() { // from class: ug.V
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List l10;
                    List l11;
                    List l12;
                    List l13;
                    Integer num;
                    Long l14;
                    List l15;
                    C c2;
                    List l16;
                    List l17;
                    List l18;
                    List l19;
                    List l20;
                    List l21;
                    switch (i11) {
                        case 0:
                            X x122 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
                            try {
                                ((h0) x122).i((byte[]) obj4, str, (String) list.get(2));
                                l10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l10 = r0.r.l(th2);
                            }
                            j10.k(l10);
                            return;
                        case 1:
                            X x13 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                l11 = kotlin.collections.o.h(((h0) x13).d((String) obj5));
                            } catch (Throwable th3) {
                                l11 = r0.r.l(th3);
                            }
                            j10.k(l11);
                            return;
                        case 2:
                            try {
                                l12 = kotlin.collections.o.h(((h0) x10).f55677l);
                            } catch (Throwable th4) {
                                l12 = r0.r.l(th4);
                            }
                            j10.k(l12);
                            return;
                        case 3:
                            X x14 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            int i112 = 0;
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                h0 h0Var = (h0) x14;
                                h0Var.getClass();
                                synchronized (h0Var.f55675j) {
                                    num = (Integer) h0Var.f55675j.get(str2);
                                }
                                if (num != null) {
                                    int intValue = num.intValue() - 3;
                                    if (intValue >= 0) {
                                        i112 = intValue;
                                    }
                                    l14 = Long.valueOf(i112);
                                } else {
                                    l14 = null;
                                }
                                l13 = kotlin.collections.o.h(l14);
                            } catch (Throwable th5) {
                                l13 = r0.r.l(th5);
                            }
                            j10.k(l13);
                            return;
                        case 4:
                            try {
                                h0 h0Var2 = (h0) x10;
                                BluetoothAdapter adapter = h0Var2.f55668c.getAdapter();
                                if (adapter == null) {
                                    c2 = C.f55517f;
                                } else if (h0Var2.e()) {
                                    try {
                                        c2 = !adapter.isEnabled() ? C.f55515d : adapter.getBluetoothLeAdvertiser() == null ? C.f55517f : C.f55514c;
                                    } catch (SecurityException unused) {
                                        c2 = C.f55516e;
                                    }
                                } else {
                                    c2 = C.f55516e;
                                }
                                l15 = kotlin.collections.o.h(c2);
                            } catch (Throwable th6) {
                                l15 = r0.r.l(th6);
                            }
                            j10.k(l15);
                            return;
                        case 5:
                            try {
                                h0 h0Var3 = (h0) x10;
                                if (h0Var3.f55677l != EnumC4949v.f55775c || h0Var3.f55672g != null) {
                                    EnumC4949v enumC4949v = EnumC4949v.f55778f;
                                    h0Var3.f55677l = enumC4949v;
                                    h0Var3.f55670e.a(enumC4949v, null, new K0(23));
                                    h0Var3.f55671f.post(new Z(h0Var3, 0));
                                }
                                l16 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l16 = r0.r.l(th7);
                            }
                            j10.k(l16);
                            return;
                        case 6:
                            X x15 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type com.navideck.universal_ble.PeripheralService");
                            D d7 = (D) obj7;
                            try {
                                h0 h0Var4 = (h0) x15;
                                h0Var4.getClass();
                                h0Var4.f().addService(Y.e(d7));
                                l17 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l17 = r0.r.l(th8);
                            }
                            j10.k(l17);
                            return;
                        case 7:
                            X x16 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj8;
                            try {
                                h0 h0Var5 = (h0) x16;
                                h0Var5.getClass();
                                BluetoothGattService c4 = Y.c(str3);
                                if (c4 != null) {
                                    h0Var5.f().removeService(c4);
                                }
                                l18 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                l18 = r0.r.l(th9);
                            }
                            j10.k(l18);
                            return;
                        case 8:
                            try {
                                ((h0) x10).f().clearServices();
                                l19 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                l19 = r0.r.l(th10);
                            }
                            j10.k(l19);
                            return;
                        case 9:
                            try {
                                l20 = kotlin.collections.o.h(((h0) x10).c());
                            } catch (Throwable th11) {
                                l20 = r0.r.l(th11);
                            }
                            j10.k(l20);
                            return;
                        default:
                            X x17 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj9 = list2.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((h0) x17).h((List) obj9, (String) list2.get(1), (Long) list2.get(2), (y0) list2.get(3), (C4925A) list2.get(4));
                                l21 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                l21 = r0.r.l(th12);
                            }
                            j10.k(l21);
                            return;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        Em.X x13 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralChannel.stopAdvertising", concat), a(), obj, 3);
        if (x10 != null) {
            final int i12 = 5;
            x13.q(new Sh.b() { // from class: ug.V
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List l10;
                    List l11;
                    List l12;
                    List l13;
                    Integer num;
                    Long l14;
                    List l15;
                    C c2;
                    List l16;
                    List l17;
                    List l18;
                    List l19;
                    List l20;
                    List l21;
                    switch (i12) {
                        case 0:
                            X x122 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
                            try {
                                ((h0) x122).i((byte[]) obj4, str, (String) list.get(2));
                                l10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l10 = r0.r.l(th2);
                            }
                            j10.k(l10);
                            return;
                        case 1:
                            X x132 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                l11 = kotlin.collections.o.h(((h0) x132).d((String) obj5));
                            } catch (Throwable th3) {
                                l11 = r0.r.l(th3);
                            }
                            j10.k(l11);
                            return;
                        case 2:
                            try {
                                l12 = kotlin.collections.o.h(((h0) x10).f55677l);
                            } catch (Throwable th4) {
                                l12 = r0.r.l(th4);
                            }
                            j10.k(l12);
                            return;
                        case 3:
                            X x14 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            int i112 = 0;
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                h0 h0Var = (h0) x14;
                                h0Var.getClass();
                                synchronized (h0Var.f55675j) {
                                    num = (Integer) h0Var.f55675j.get(str2);
                                }
                                if (num != null) {
                                    int intValue = num.intValue() - 3;
                                    if (intValue >= 0) {
                                        i112 = intValue;
                                    }
                                    l14 = Long.valueOf(i112);
                                } else {
                                    l14 = null;
                                }
                                l13 = kotlin.collections.o.h(l14);
                            } catch (Throwable th5) {
                                l13 = r0.r.l(th5);
                            }
                            j10.k(l13);
                            return;
                        case 4:
                            try {
                                h0 h0Var2 = (h0) x10;
                                BluetoothAdapter adapter = h0Var2.f55668c.getAdapter();
                                if (adapter == null) {
                                    c2 = C.f55517f;
                                } else if (h0Var2.e()) {
                                    try {
                                        c2 = !adapter.isEnabled() ? C.f55515d : adapter.getBluetoothLeAdvertiser() == null ? C.f55517f : C.f55514c;
                                    } catch (SecurityException unused) {
                                        c2 = C.f55516e;
                                    }
                                } else {
                                    c2 = C.f55516e;
                                }
                                l15 = kotlin.collections.o.h(c2);
                            } catch (Throwable th6) {
                                l15 = r0.r.l(th6);
                            }
                            j10.k(l15);
                            return;
                        case 5:
                            try {
                                h0 h0Var3 = (h0) x10;
                                if (h0Var3.f55677l != EnumC4949v.f55775c || h0Var3.f55672g != null) {
                                    EnumC4949v enumC4949v = EnumC4949v.f55778f;
                                    h0Var3.f55677l = enumC4949v;
                                    h0Var3.f55670e.a(enumC4949v, null, new K0(23));
                                    h0Var3.f55671f.post(new Z(h0Var3, 0));
                                }
                                l16 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l16 = r0.r.l(th7);
                            }
                            j10.k(l16);
                            return;
                        case 6:
                            X x15 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type com.navideck.universal_ble.PeripheralService");
                            D d7 = (D) obj7;
                            try {
                                h0 h0Var4 = (h0) x15;
                                h0Var4.getClass();
                                h0Var4.f().addService(Y.e(d7));
                                l17 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l17 = r0.r.l(th8);
                            }
                            j10.k(l17);
                            return;
                        case 7:
                            X x16 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj8;
                            try {
                                h0 h0Var5 = (h0) x16;
                                h0Var5.getClass();
                                BluetoothGattService c4 = Y.c(str3);
                                if (c4 != null) {
                                    h0Var5.f().removeService(c4);
                                }
                                l18 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                l18 = r0.r.l(th9);
                            }
                            j10.k(l18);
                            return;
                        case 8:
                            try {
                                ((h0) x10).f().clearServices();
                                l19 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                l19 = r0.r.l(th10);
                            }
                            j10.k(l19);
                            return;
                        case 9:
                            try {
                                l20 = kotlin.collections.o.h(((h0) x10).c());
                            } catch (Throwable th11) {
                                l20 = r0.r.l(th11);
                            }
                            j10.k(l20);
                            return;
                        default:
                            X x17 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj9 = list2.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((h0) x17).h((List) obj9, (String) list2.get(1), (Long) list2.get(2), (y0) list2.get(3), (C4925A) list2.get(4));
                                l21 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                l21 = r0.r.l(th12);
                            }
                            j10.k(l21);
                            return;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        Em.X x14 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralChannel.addService", concat), a(), obj, 3);
        if (x10 != null) {
            final int i13 = 6;
            x14.q(new Sh.b() { // from class: ug.V
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List l10;
                    List l11;
                    List l12;
                    List l13;
                    Integer num;
                    Long l14;
                    List l15;
                    C c2;
                    List l16;
                    List l17;
                    List l18;
                    List l19;
                    List l20;
                    List l21;
                    switch (i13) {
                        case 0:
                            X x122 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
                            try {
                                ((h0) x122).i((byte[]) obj4, str, (String) list.get(2));
                                l10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l10 = r0.r.l(th2);
                            }
                            j10.k(l10);
                            return;
                        case 1:
                            X x132 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                l11 = kotlin.collections.o.h(((h0) x132).d((String) obj5));
                            } catch (Throwable th3) {
                                l11 = r0.r.l(th3);
                            }
                            j10.k(l11);
                            return;
                        case 2:
                            try {
                                l12 = kotlin.collections.o.h(((h0) x10).f55677l);
                            } catch (Throwable th4) {
                                l12 = r0.r.l(th4);
                            }
                            j10.k(l12);
                            return;
                        case 3:
                            X x142 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            int i112 = 0;
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                h0 h0Var = (h0) x142;
                                h0Var.getClass();
                                synchronized (h0Var.f55675j) {
                                    num = (Integer) h0Var.f55675j.get(str2);
                                }
                                if (num != null) {
                                    int intValue = num.intValue() - 3;
                                    if (intValue >= 0) {
                                        i112 = intValue;
                                    }
                                    l14 = Long.valueOf(i112);
                                } else {
                                    l14 = null;
                                }
                                l13 = kotlin.collections.o.h(l14);
                            } catch (Throwable th5) {
                                l13 = r0.r.l(th5);
                            }
                            j10.k(l13);
                            return;
                        case 4:
                            try {
                                h0 h0Var2 = (h0) x10;
                                BluetoothAdapter adapter = h0Var2.f55668c.getAdapter();
                                if (adapter == null) {
                                    c2 = C.f55517f;
                                } else if (h0Var2.e()) {
                                    try {
                                        c2 = !adapter.isEnabled() ? C.f55515d : adapter.getBluetoothLeAdvertiser() == null ? C.f55517f : C.f55514c;
                                    } catch (SecurityException unused) {
                                        c2 = C.f55516e;
                                    }
                                } else {
                                    c2 = C.f55516e;
                                }
                                l15 = kotlin.collections.o.h(c2);
                            } catch (Throwable th6) {
                                l15 = r0.r.l(th6);
                            }
                            j10.k(l15);
                            return;
                        case 5:
                            try {
                                h0 h0Var3 = (h0) x10;
                                if (h0Var3.f55677l != EnumC4949v.f55775c || h0Var3.f55672g != null) {
                                    EnumC4949v enumC4949v = EnumC4949v.f55778f;
                                    h0Var3.f55677l = enumC4949v;
                                    h0Var3.f55670e.a(enumC4949v, null, new K0(23));
                                    h0Var3.f55671f.post(new Z(h0Var3, 0));
                                }
                                l16 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l16 = r0.r.l(th7);
                            }
                            j10.k(l16);
                            return;
                        case 6:
                            X x15 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type com.navideck.universal_ble.PeripheralService");
                            D d7 = (D) obj7;
                            try {
                                h0 h0Var4 = (h0) x15;
                                h0Var4.getClass();
                                h0Var4.f().addService(Y.e(d7));
                                l17 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l17 = r0.r.l(th8);
                            }
                            j10.k(l17);
                            return;
                        case 7:
                            X x16 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj8;
                            try {
                                h0 h0Var5 = (h0) x16;
                                h0Var5.getClass();
                                BluetoothGattService c4 = Y.c(str3);
                                if (c4 != null) {
                                    h0Var5.f().removeService(c4);
                                }
                                l18 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                l18 = r0.r.l(th9);
                            }
                            j10.k(l18);
                            return;
                        case 8:
                            try {
                                ((h0) x10).f().clearServices();
                                l19 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                l19 = r0.r.l(th10);
                            }
                            j10.k(l19);
                            return;
                        case 9:
                            try {
                                l20 = kotlin.collections.o.h(((h0) x10).c());
                            } catch (Throwable th11) {
                                l20 = r0.r.l(th11);
                            }
                            j10.k(l20);
                            return;
                        default:
                            X x17 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj9 = list2.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((h0) x17).h((List) obj9, (String) list2.get(1), (Long) list2.get(2), (y0) list2.get(3), (C4925A) list2.get(4));
                                l21 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                l21 = r0.r.l(th12);
                            }
                            j10.k(l21);
                            return;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        Em.X x15 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralChannel.removeService", concat), a(), obj, 3);
        if (x10 != null) {
            final int i14 = 7;
            x15.q(new Sh.b() { // from class: ug.V
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List l10;
                    List l11;
                    List l12;
                    List l13;
                    Integer num;
                    Long l14;
                    List l15;
                    C c2;
                    List l16;
                    List l17;
                    List l18;
                    List l19;
                    List l20;
                    List l21;
                    switch (i14) {
                        case 0:
                            X x122 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
                            try {
                                ((h0) x122).i((byte[]) obj4, str, (String) list.get(2));
                                l10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l10 = r0.r.l(th2);
                            }
                            j10.k(l10);
                            return;
                        case 1:
                            X x132 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                l11 = kotlin.collections.o.h(((h0) x132).d((String) obj5));
                            } catch (Throwable th3) {
                                l11 = r0.r.l(th3);
                            }
                            j10.k(l11);
                            return;
                        case 2:
                            try {
                                l12 = kotlin.collections.o.h(((h0) x10).f55677l);
                            } catch (Throwable th4) {
                                l12 = r0.r.l(th4);
                            }
                            j10.k(l12);
                            return;
                        case 3:
                            X x142 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            int i112 = 0;
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                h0 h0Var = (h0) x142;
                                h0Var.getClass();
                                synchronized (h0Var.f55675j) {
                                    num = (Integer) h0Var.f55675j.get(str2);
                                }
                                if (num != null) {
                                    int intValue = num.intValue() - 3;
                                    if (intValue >= 0) {
                                        i112 = intValue;
                                    }
                                    l14 = Long.valueOf(i112);
                                } else {
                                    l14 = null;
                                }
                                l13 = kotlin.collections.o.h(l14);
                            } catch (Throwable th5) {
                                l13 = r0.r.l(th5);
                            }
                            j10.k(l13);
                            return;
                        case 4:
                            try {
                                h0 h0Var2 = (h0) x10;
                                BluetoothAdapter adapter = h0Var2.f55668c.getAdapter();
                                if (adapter == null) {
                                    c2 = C.f55517f;
                                } else if (h0Var2.e()) {
                                    try {
                                        c2 = !adapter.isEnabled() ? C.f55515d : adapter.getBluetoothLeAdvertiser() == null ? C.f55517f : C.f55514c;
                                    } catch (SecurityException unused) {
                                        c2 = C.f55516e;
                                    }
                                } else {
                                    c2 = C.f55516e;
                                }
                                l15 = kotlin.collections.o.h(c2);
                            } catch (Throwable th6) {
                                l15 = r0.r.l(th6);
                            }
                            j10.k(l15);
                            return;
                        case 5:
                            try {
                                h0 h0Var3 = (h0) x10;
                                if (h0Var3.f55677l != EnumC4949v.f55775c || h0Var3.f55672g != null) {
                                    EnumC4949v enumC4949v = EnumC4949v.f55778f;
                                    h0Var3.f55677l = enumC4949v;
                                    h0Var3.f55670e.a(enumC4949v, null, new K0(23));
                                    h0Var3.f55671f.post(new Z(h0Var3, 0));
                                }
                                l16 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l16 = r0.r.l(th7);
                            }
                            j10.k(l16);
                            return;
                        case 6:
                            X x152 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type com.navideck.universal_ble.PeripheralService");
                            D d7 = (D) obj7;
                            try {
                                h0 h0Var4 = (h0) x152;
                                h0Var4.getClass();
                                h0Var4.f().addService(Y.e(d7));
                                l17 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l17 = r0.r.l(th8);
                            }
                            j10.k(l17);
                            return;
                        case 7:
                            X x16 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj8;
                            try {
                                h0 h0Var5 = (h0) x16;
                                h0Var5.getClass();
                                BluetoothGattService c4 = Y.c(str3);
                                if (c4 != null) {
                                    h0Var5.f().removeService(c4);
                                }
                                l18 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                l18 = r0.r.l(th9);
                            }
                            j10.k(l18);
                            return;
                        case 8:
                            try {
                                ((h0) x10).f().clearServices();
                                l19 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                l19 = r0.r.l(th10);
                            }
                            j10.k(l19);
                            return;
                        case 9:
                            try {
                                l20 = kotlin.collections.o.h(((h0) x10).c());
                            } catch (Throwable th11) {
                                l20 = r0.r.l(th11);
                            }
                            j10.k(l20);
                            return;
                        default:
                            X x17 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj9 = list2.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((h0) x17).h((List) obj9, (String) list2.get(1), (Long) list2.get(2), (y0) list2.get(3), (C4925A) list2.get(4));
                                l21 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                l21 = r0.r.l(th12);
                            }
                            j10.k(l21);
                            return;
                    }
                }
            });
        } else {
            x15.q(null);
        }
        Em.X x16 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralChannel.clearServices", concat), a(), obj, 3);
        if (x10 != null) {
            final int i15 = 8;
            x16.q(new Sh.b() { // from class: ug.V
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List l10;
                    List l11;
                    List l12;
                    List l13;
                    Integer num;
                    Long l14;
                    List l15;
                    C c2;
                    List l16;
                    List l17;
                    List l18;
                    List l19;
                    List l20;
                    List l21;
                    switch (i15) {
                        case 0:
                            X x122 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
                            try {
                                ((h0) x122).i((byte[]) obj4, str, (String) list.get(2));
                                l10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l10 = r0.r.l(th2);
                            }
                            j10.k(l10);
                            return;
                        case 1:
                            X x132 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                l11 = kotlin.collections.o.h(((h0) x132).d((String) obj5));
                            } catch (Throwable th3) {
                                l11 = r0.r.l(th3);
                            }
                            j10.k(l11);
                            return;
                        case 2:
                            try {
                                l12 = kotlin.collections.o.h(((h0) x10).f55677l);
                            } catch (Throwable th4) {
                                l12 = r0.r.l(th4);
                            }
                            j10.k(l12);
                            return;
                        case 3:
                            X x142 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            int i112 = 0;
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                h0 h0Var = (h0) x142;
                                h0Var.getClass();
                                synchronized (h0Var.f55675j) {
                                    num = (Integer) h0Var.f55675j.get(str2);
                                }
                                if (num != null) {
                                    int intValue = num.intValue() - 3;
                                    if (intValue >= 0) {
                                        i112 = intValue;
                                    }
                                    l14 = Long.valueOf(i112);
                                } else {
                                    l14 = null;
                                }
                                l13 = kotlin.collections.o.h(l14);
                            } catch (Throwable th5) {
                                l13 = r0.r.l(th5);
                            }
                            j10.k(l13);
                            return;
                        case 4:
                            try {
                                h0 h0Var2 = (h0) x10;
                                BluetoothAdapter adapter = h0Var2.f55668c.getAdapter();
                                if (adapter == null) {
                                    c2 = C.f55517f;
                                } else if (h0Var2.e()) {
                                    try {
                                        c2 = !adapter.isEnabled() ? C.f55515d : adapter.getBluetoothLeAdvertiser() == null ? C.f55517f : C.f55514c;
                                    } catch (SecurityException unused) {
                                        c2 = C.f55516e;
                                    }
                                } else {
                                    c2 = C.f55516e;
                                }
                                l15 = kotlin.collections.o.h(c2);
                            } catch (Throwable th6) {
                                l15 = r0.r.l(th6);
                            }
                            j10.k(l15);
                            return;
                        case 5:
                            try {
                                h0 h0Var3 = (h0) x10;
                                if (h0Var3.f55677l != EnumC4949v.f55775c || h0Var3.f55672g != null) {
                                    EnumC4949v enumC4949v = EnumC4949v.f55778f;
                                    h0Var3.f55677l = enumC4949v;
                                    h0Var3.f55670e.a(enumC4949v, null, new K0(23));
                                    h0Var3.f55671f.post(new Z(h0Var3, 0));
                                }
                                l16 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l16 = r0.r.l(th7);
                            }
                            j10.k(l16);
                            return;
                        case 6:
                            X x152 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type com.navideck.universal_ble.PeripheralService");
                            D d7 = (D) obj7;
                            try {
                                h0 h0Var4 = (h0) x152;
                                h0Var4.getClass();
                                h0Var4.f().addService(Y.e(d7));
                                l17 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l17 = r0.r.l(th8);
                            }
                            j10.k(l17);
                            return;
                        case 7:
                            X x162 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj8;
                            try {
                                h0 h0Var5 = (h0) x162;
                                h0Var5.getClass();
                                BluetoothGattService c4 = Y.c(str3);
                                if (c4 != null) {
                                    h0Var5.f().removeService(c4);
                                }
                                l18 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                l18 = r0.r.l(th9);
                            }
                            j10.k(l18);
                            return;
                        case 8:
                            try {
                                ((h0) x10).f().clearServices();
                                l19 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                l19 = r0.r.l(th10);
                            }
                            j10.k(l19);
                            return;
                        case 9:
                            try {
                                l20 = kotlin.collections.o.h(((h0) x10).c());
                            } catch (Throwable th11) {
                                l20 = r0.r.l(th11);
                            }
                            j10.k(l20);
                            return;
                        default:
                            X x17 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj9 = list2.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((h0) x17).h((List) obj9, (String) list2.get(1), (Long) list2.get(2), (y0) list2.get(3), (C4925A) list2.get(4));
                                l21 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                l21 = r0.r.l(th12);
                            }
                            j10.k(l21);
                            return;
                    }
                }
            });
        } else {
            x16.q(null);
        }
        Em.X x17 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralChannel.getServices", concat), a(), obj, 3);
        if (x10 != null) {
            final int i16 = 9;
            x17.q(new Sh.b() { // from class: ug.V
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List l10;
                    List l11;
                    List l12;
                    List l13;
                    Integer num;
                    Long l14;
                    List l15;
                    C c2;
                    List l16;
                    List l17;
                    List l18;
                    List l19;
                    List l20;
                    List l21;
                    switch (i16) {
                        case 0:
                            X x122 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
                            try {
                                ((h0) x122).i((byte[]) obj4, str, (String) list.get(2));
                                l10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l10 = r0.r.l(th2);
                            }
                            j10.k(l10);
                            return;
                        case 1:
                            X x132 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                l11 = kotlin.collections.o.h(((h0) x132).d((String) obj5));
                            } catch (Throwable th3) {
                                l11 = r0.r.l(th3);
                            }
                            j10.k(l11);
                            return;
                        case 2:
                            try {
                                l12 = kotlin.collections.o.h(((h0) x10).f55677l);
                            } catch (Throwable th4) {
                                l12 = r0.r.l(th4);
                            }
                            j10.k(l12);
                            return;
                        case 3:
                            X x142 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            int i112 = 0;
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                h0 h0Var = (h0) x142;
                                h0Var.getClass();
                                synchronized (h0Var.f55675j) {
                                    num = (Integer) h0Var.f55675j.get(str2);
                                }
                                if (num != null) {
                                    int intValue = num.intValue() - 3;
                                    if (intValue >= 0) {
                                        i112 = intValue;
                                    }
                                    l14 = Long.valueOf(i112);
                                } else {
                                    l14 = null;
                                }
                                l13 = kotlin.collections.o.h(l14);
                            } catch (Throwable th5) {
                                l13 = r0.r.l(th5);
                            }
                            j10.k(l13);
                            return;
                        case 4:
                            try {
                                h0 h0Var2 = (h0) x10;
                                BluetoothAdapter adapter = h0Var2.f55668c.getAdapter();
                                if (adapter == null) {
                                    c2 = C.f55517f;
                                } else if (h0Var2.e()) {
                                    try {
                                        c2 = !adapter.isEnabled() ? C.f55515d : adapter.getBluetoothLeAdvertiser() == null ? C.f55517f : C.f55514c;
                                    } catch (SecurityException unused) {
                                        c2 = C.f55516e;
                                    }
                                } else {
                                    c2 = C.f55516e;
                                }
                                l15 = kotlin.collections.o.h(c2);
                            } catch (Throwable th6) {
                                l15 = r0.r.l(th6);
                            }
                            j10.k(l15);
                            return;
                        case 5:
                            try {
                                h0 h0Var3 = (h0) x10;
                                if (h0Var3.f55677l != EnumC4949v.f55775c || h0Var3.f55672g != null) {
                                    EnumC4949v enumC4949v = EnumC4949v.f55778f;
                                    h0Var3.f55677l = enumC4949v;
                                    h0Var3.f55670e.a(enumC4949v, null, new K0(23));
                                    h0Var3.f55671f.post(new Z(h0Var3, 0));
                                }
                                l16 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l16 = r0.r.l(th7);
                            }
                            j10.k(l16);
                            return;
                        case 6:
                            X x152 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type com.navideck.universal_ble.PeripheralService");
                            D d7 = (D) obj7;
                            try {
                                h0 h0Var4 = (h0) x152;
                                h0Var4.getClass();
                                h0Var4.f().addService(Y.e(d7));
                                l17 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l17 = r0.r.l(th8);
                            }
                            j10.k(l17);
                            return;
                        case 7:
                            X x162 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj8;
                            try {
                                h0 h0Var5 = (h0) x162;
                                h0Var5.getClass();
                                BluetoothGattService c4 = Y.c(str3);
                                if (c4 != null) {
                                    h0Var5.f().removeService(c4);
                                }
                                l18 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                l18 = r0.r.l(th9);
                            }
                            j10.k(l18);
                            return;
                        case 8:
                            try {
                                ((h0) x10).f().clearServices();
                                l19 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                l19 = r0.r.l(th10);
                            }
                            j10.k(l19);
                            return;
                        case 9:
                            try {
                                l20 = kotlin.collections.o.h(((h0) x10).c());
                            } catch (Throwable th11) {
                                l20 = r0.r.l(th11);
                            }
                            j10.k(l20);
                            return;
                        default:
                            X x172 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj9 = list2.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((h0) x172).h((List) obj9, (String) list2.get(1), (Long) list2.get(2), (y0) list2.get(3), (C4925A) list2.get(4));
                                l21 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                l21 = r0.r.l(th12);
                            }
                            j10.k(l21);
                            return;
                    }
                }
            });
        } else {
            x17.q(null);
        }
        Em.X x18 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralChannel.startAdvertising", concat), a(), obj, 3);
        if (x10 != null) {
            final int i17 = 10;
            x18.q(new Sh.b() { // from class: ug.V
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List l10;
                    List l11;
                    List l12;
                    List l13;
                    Integer num;
                    Long l14;
                    List l15;
                    C c2;
                    List l16;
                    List l17;
                    List l18;
                    List l19;
                    List l20;
                    List l21;
                    switch (i17) {
                        case 0:
                            X x122 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
                            try {
                                ((h0) x122).i((byte[]) obj4, str, (String) list.get(2));
                                l10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l10 = r0.r.l(th2);
                            }
                            j10.k(l10);
                            return;
                        case 1:
                            X x132 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                l11 = kotlin.collections.o.h(((h0) x132).d((String) obj5));
                            } catch (Throwable th3) {
                                l11 = r0.r.l(th3);
                            }
                            j10.k(l11);
                            return;
                        case 2:
                            try {
                                l12 = kotlin.collections.o.h(((h0) x10).f55677l);
                            } catch (Throwable th4) {
                                l12 = r0.r.l(th4);
                            }
                            j10.k(l12);
                            return;
                        case 3:
                            X x142 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            int i112 = 0;
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                h0 h0Var = (h0) x142;
                                h0Var.getClass();
                                synchronized (h0Var.f55675j) {
                                    num = (Integer) h0Var.f55675j.get(str2);
                                }
                                if (num != null) {
                                    int intValue = num.intValue() - 3;
                                    if (intValue >= 0) {
                                        i112 = intValue;
                                    }
                                    l14 = Long.valueOf(i112);
                                } else {
                                    l14 = null;
                                }
                                l13 = kotlin.collections.o.h(l14);
                            } catch (Throwable th5) {
                                l13 = r0.r.l(th5);
                            }
                            j10.k(l13);
                            return;
                        case 4:
                            try {
                                h0 h0Var2 = (h0) x10;
                                BluetoothAdapter adapter = h0Var2.f55668c.getAdapter();
                                if (adapter == null) {
                                    c2 = C.f55517f;
                                } else if (h0Var2.e()) {
                                    try {
                                        c2 = !adapter.isEnabled() ? C.f55515d : adapter.getBluetoothLeAdvertiser() == null ? C.f55517f : C.f55514c;
                                    } catch (SecurityException unused) {
                                        c2 = C.f55516e;
                                    }
                                } else {
                                    c2 = C.f55516e;
                                }
                                l15 = kotlin.collections.o.h(c2);
                            } catch (Throwable th6) {
                                l15 = r0.r.l(th6);
                            }
                            j10.k(l15);
                            return;
                        case 5:
                            try {
                                h0 h0Var3 = (h0) x10;
                                if (h0Var3.f55677l != EnumC4949v.f55775c || h0Var3.f55672g != null) {
                                    EnumC4949v enumC4949v = EnumC4949v.f55778f;
                                    h0Var3.f55677l = enumC4949v;
                                    h0Var3.f55670e.a(enumC4949v, null, new K0(23));
                                    h0Var3.f55671f.post(new Z(h0Var3, 0));
                                }
                                l16 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l16 = r0.r.l(th7);
                            }
                            j10.k(l16);
                            return;
                        case 6:
                            X x152 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type com.navideck.universal_ble.PeripheralService");
                            D d7 = (D) obj7;
                            try {
                                h0 h0Var4 = (h0) x152;
                                h0Var4.getClass();
                                h0Var4.f().addService(Y.e(d7));
                                l17 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l17 = r0.r.l(th8);
                            }
                            j10.k(l17);
                            return;
                        case 7:
                            X x162 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj8;
                            try {
                                h0 h0Var5 = (h0) x162;
                                h0Var5.getClass();
                                BluetoothGattService c4 = Y.c(str3);
                                if (c4 != null) {
                                    h0Var5.f().removeService(c4);
                                }
                                l18 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                l18 = r0.r.l(th9);
                            }
                            j10.k(l18);
                            return;
                        case 8:
                            try {
                                ((h0) x10).f().clearServices();
                                l19 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                l19 = r0.r.l(th10);
                            }
                            j10.k(l19);
                            return;
                        case 9:
                            try {
                                l20 = kotlin.collections.o.h(((h0) x10).c());
                            } catch (Throwable th11) {
                                l20 = r0.r.l(th11);
                            }
                            j10.k(l20);
                            return;
                        default:
                            X x172 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj9 = list2.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((h0) x172).h((List) obj9, (String) list2.get(1), (Long) list2.get(2), (y0) list2.get(3), (C4925A) list2.get(4));
                                l21 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                l21 = r0.r.l(th12);
                            }
                            j10.k(l21);
                            return;
                    }
                }
            });
        } else {
            x18.q(null);
        }
        Em.X x19 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralChannel.updateCharacteristic", concat), a(), obj, 3);
        if (x10 != null) {
            final int i18 = 0;
            x19.q(new Sh.b() { // from class: ug.V
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List l10;
                    List l11;
                    List l12;
                    List l13;
                    Integer num;
                    Long l14;
                    List l15;
                    C c2;
                    List l16;
                    List l17;
                    List l18;
                    List l19;
                    List l20;
                    List l21;
                    switch (i18) {
                        case 0:
                            X x122 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
                            try {
                                ((h0) x122).i((byte[]) obj4, str, (String) list.get(2));
                                l10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l10 = r0.r.l(th2);
                            }
                            j10.k(l10);
                            return;
                        case 1:
                            X x132 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                l11 = kotlin.collections.o.h(((h0) x132).d((String) obj5));
                            } catch (Throwable th3) {
                                l11 = r0.r.l(th3);
                            }
                            j10.k(l11);
                            return;
                        case 2:
                            try {
                                l12 = kotlin.collections.o.h(((h0) x10).f55677l);
                            } catch (Throwable th4) {
                                l12 = r0.r.l(th4);
                            }
                            j10.k(l12);
                            return;
                        case 3:
                            X x142 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            int i112 = 0;
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                h0 h0Var = (h0) x142;
                                h0Var.getClass();
                                synchronized (h0Var.f55675j) {
                                    num = (Integer) h0Var.f55675j.get(str2);
                                }
                                if (num != null) {
                                    int intValue = num.intValue() - 3;
                                    if (intValue >= 0) {
                                        i112 = intValue;
                                    }
                                    l14 = Long.valueOf(i112);
                                } else {
                                    l14 = null;
                                }
                                l13 = kotlin.collections.o.h(l14);
                            } catch (Throwable th5) {
                                l13 = r0.r.l(th5);
                            }
                            j10.k(l13);
                            return;
                        case 4:
                            try {
                                h0 h0Var2 = (h0) x10;
                                BluetoothAdapter adapter = h0Var2.f55668c.getAdapter();
                                if (adapter == null) {
                                    c2 = C.f55517f;
                                } else if (h0Var2.e()) {
                                    try {
                                        c2 = !adapter.isEnabled() ? C.f55515d : adapter.getBluetoothLeAdvertiser() == null ? C.f55517f : C.f55514c;
                                    } catch (SecurityException unused) {
                                        c2 = C.f55516e;
                                    }
                                } else {
                                    c2 = C.f55516e;
                                }
                                l15 = kotlin.collections.o.h(c2);
                            } catch (Throwable th6) {
                                l15 = r0.r.l(th6);
                            }
                            j10.k(l15);
                            return;
                        case 5:
                            try {
                                h0 h0Var3 = (h0) x10;
                                if (h0Var3.f55677l != EnumC4949v.f55775c || h0Var3.f55672g != null) {
                                    EnumC4949v enumC4949v = EnumC4949v.f55778f;
                                    h0Var3.f55677l = enumC4949v;
                                    h0Var3.f55670e.a(enumC4949v, null, new K0(23));
                                    h0Var3.f55671f.post(new Z(h0Var3, 0));
                                }
                                l16 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l16 = r0.r.l(th7);
                            }
                            j10.k(l16);
                            return;
                        case 6:
                            X x152 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type com.navideck.universal_ble.PeripheralService");
                            D d7 = (D) obj7;
                            try {
                                h0 h0Var4 = (h0) x152;
                                h0Var4.getClass();
                                h0Var4.f().addService(Y.e(d7));
                                l17 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l17 = r0.r.l(th8);
                            }
                            j10.k(l17);
                            return;
                        case 7:
                            X x162 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj8;
                            try {
                                h0 h0Var5 = (h0) x162;
                                h0Var5.getClass();
                                BluetoothGattService c4 = Y.c(str3);
                                if (c4 != null) {
                                    h0Var5.f().removeService(c4);
                                }
                                l18 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                l18 = r0.r.l(th9);
                            }
                            j10.k(l18);
                            return;
                        case 8:
                            try {
                                ((h0) x10).f().clearServices();
                                l19 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                l19 = r0.r.l(th10);
                            }
                            j10.k(l19);
                            return;
                        case 9:
                            try {
                                l20 = kotlin.collections.o.h(((h0) x10).c());
                            } catch (Throwable th11) {
                                l20 = r0.r.l(th11);
                            }
                            j10.k(l20);
                            return;
                        default:
                            X x172 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj9 = list2.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((h0) x172).h((List) obj9, (String) list2.get(1), (Long) list2.get(2), (y0) list2.get(3), (C4925A) list2.get(4));
                                l21 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                l21 = r0.r.l(th12);
                            }
                            j10.k(l21);
                            return;
                    }
                }
            });
        } else {
            x19.q(null);
        }
        Em.X x20 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralChannel.getSubscribedClients", concat), a(), obj, 3);
        if (x10 != null) {
            final int i19 = 1;
            x20.q(new Sh.b() { // from class: ug.V
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List l10;
                    List l11;
                    List l12;
                    List l13;
                    Integer num;
                    Long l14;
                    List l15;
                    C c2;
                    List l16;
                    List l17;
                    List l18;
                    List l19;
                    List l20;
                    List l21;
                    switch (i19) {
                        case 0:
                            X x122 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
                            try {
                                ((h0) x122).i((byte[]) obj4, str, (String) list.get(2));
                                l10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l10 = r0.r.l(th2);
                            }
                            j10.k(l10);
                            return;
                        case 1:
                            X x132 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                l11 = kotlin.collections.o.h(((h0) x132).d((String) obj5));
                            } catch (Throwable th3) {
                                l11 = r0.r.l(th3);
                            }
                            j10.k(l11);
                            return;
                        case 2:
                            try {
                                l12 = kotlin.collections.o.h(((h0) x10).f55677l);
                            } catch (Throwable th4) {
                                l12 = r0.r.l(th4);
                            }
                            j10.k(l12);
                            return;
                        case 3:
                            X x142 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            int i112 = 0;
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                h0 h0Var = (h0) x142;
                                h0Var.getClass();
                                synchronized (h0Var.f55675j) {
                                    num = (Integer) h0Var.f55675j.get(str2);
                                }
                                if (num != null) {
                                    int intValue = num.intValue() - 3;
                                    if (intValue >= 0) {
                                        i112 = intValue;
                                    }
                                    l14 = Long.valueOf(i112);
                                } else {
                                    l14 = null;
                                }
                                l13 = kotlin.collections.o.h(l14);
                            } catch (Throwable th5) {
                                l13 = r0.r.l(th5);
                            }
                            j10.k(l13);
                            return;
                        case 4:
                            try {
                                h0 h0Var2 = (h0) x10;
                                BluetoothAdapter adapter = h0Var2.f55668c.getAdapter();
                                if (adapter == null) {
                                    c2 = C.f55517f;
                                } else if (h0Var2.e()) {
                                    try {
                                        c2 = !adapter.isEnabled() ? C.f55515d : adapter.getBluetoothLeAdvertiser() == null ? C.f55517f : C.f55514c;
                                    } catch (SecurityException unused) {
                                        c2 = C.f55516e;
                                    }
                                } else {
                                    c2 = C.f55516e;
                                }
                                l15 = kotlin.collections.o.h(c2);
                            } catch (Throwable th6) {
                                l15 = r0.r.l(th6);
                            }
                            j10.k(l15);
                            return;
                        case 5:
                            try {
                                h0 h0Var3 = (h0) x10;
                                if (h0Var3.f55677l != EnumC4949v.f55775c || h0Var3.f55672g != null) {
                                    EnumC4949v enumC4949v = EnumC4949v.f55778f;
                                    h0Var3.f55677l = enumC4949v;
                                    h0Var3.f55670e.a(enumC4949v, null, new K0(23));
                                    h0Var3.f55671f.post(new Z(h0Var3, 0));
                                }
                                l16 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l16 = r0.r.l(th7);
                            }
                            j10.k(l16);
                            return;
                        case 6:
                            X x152 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type com.navideck.universal_ble.PeripheralService");
                            D d7 = (D) obj7;
                            try {
                                h0 h0Var4 = (h0) x152;
                                h0Var4.getClass();
                                h0Var4.f().addService(Y.e(d7));
                                l17 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l17 = r0.r.l(th8);
                            }
                            j10.k(l17);
                            return;
                        case 7:
                            X x162 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj8;
                            try {
                                h0 h0Var5 = (h0) x162;
                                h0Var5.getClass();
                                BluetoothGattService c4 = Y.c(str3);
                                if (c4 != null) {
                                    h0Var5.f().removeService(c4);
                                }
                                l18 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                l18 = r0.r.l(th9);
                            }
                            j10.k(l18);
                            return;
                        case 8:
                            try {
                                ((h0) x10).f().clearServices();
                                l19 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                l19 = r0.r.l(th10);
                            }
                            j10.k(l19);
                            return;
                        case 9:
                            try {
                                l20 = kotlin.collections.o.h(((h0) x10).c());
                            } catch (Throwable th11) {
                                l20 = r0.r.l(th11);
                            }
                            j10.k(l20);
                            return;
                        default:
                            X x172 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj9 = list2.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((h0) x172).h((List) obj9, (String) list2.get(1), (Long) list2.get(2), (y0) list2.get(3), (C4925A) list2.get(4));
                                l21 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                l21 = r0.r.l(th12);
                            }
                            j10.k(l21);
                            return;
                    }
                }
            });
        } else {
            x20.q(null);
        }
        Em.X x21 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralChannel.getMaximumNotifyLength", concat), a(), obj, 3);
        if (x10 == null) {
            x21.q(null);
        } else {
            final int i20 = 3;
            x21.q(new Sh.b() { // from class: ug.V
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List l10;
                    List l11;
                    List l12;
                    List l13;
                    Integer num;
                    Long l14;
                    List l15;
                    C c2;
                    List l16;
                    List l17;
                    List l18;
                    List l19;
                    List l20;
                    List l21;
                    switch (i20) {
                        case 0:
                            X x122 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.ByteArray");
                            try {
                                ((h0) x122).i((byte[]) obj4, str, (String) list.get(2));
                                l10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                l10 = r0.r.l(th2);
                            }
                            j10.k(l10);
                            return;
                        case 1:
                            X x132 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                            try {
                                l11 = kotlin.collections.o.h(((h0) x132).d((String) obj5));
                            } catch (Throwable th3) {
                                l11 = r0.r.l(th3);
                            }
                            j10.k(l11);
                            return;
                        case 2:
                            try {
                                l12 = kotlin.collections.o.h(((h0) x10).f55677l);
                            } catch (Throwable th4) {
                                l12 = r0.r.l(th4);
                            }
                            j10.k(l12);
                            return;
                        case 3:
                            X x142 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            int i112 = 0;
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                h0 h0Var = (h0) x142;
                                h0Var.getClass();
                                synchronized (h0Var.f55675j) {
                                    num = (Integer) h0Var.f55675j.get(str2);
                                }
                                if (num != null) {
                                    int intValue = num.intValue() - 3;
                                    if (intValue >= 0) {
                                        i112 = intValue;
                                    }
                                    l14 = Long.valueOf(i112);
                                } else {
                                    l14 = null;
                                }
                                l13 = kotlin.collections.o.h(l14);
                            } catch (Throwable th5) {
                                l13 = r0.r.l(th5);
                            }
                            j10.k(l13);
                            return;
                        case 4:
                            try {
                                h0 h0Var2 = (h0) x10;
                                BluetoothAdapter adapter = h0Var2.f55668c.getAdapter();
                                if (adapter == null) {
                                    c2 = C.f55517f;
                                } else if (h0Var2.e()) {
                                    try {
                                        c2 = !adapter.isEnabled() ? C.f55515d : adapter.getBluetoothLeAdvertiser() == null ? C.f55517f : C.f55514c;
                                    } catch (SecurityException unused) {
                                        c2 = C.f55516e;
                                    }
                                } else {
                                    c2 = C.f55516e;
                                }
                                l15 = kotlin.collections.o.h(c2);
                            } catch (Throwable th6) {
                                l15 = r0.r.l(th6);
                            }
                            j10.k(l15);
                            return;
                        case 5:
                            try {
                                h0 h0Var3 = (h0) x10;
                                if (h0Var3.f55677l != EnumC4949v.f55775c || h0Var3.f55672g != null) {
                                    EnumC4949v enumC4949v = EnumC4949v.f55778f;
                                    h0Var3.f55677l = enumC4949v;
                                    h0Var3.f55670e.a(enumC4949v, null, new K0(23));
                                    h0Var3.f55671f.post(new Z(h0Var3, 0));
                                }
                                l16 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                l16 = r0.r.l(th7);
                            }
                            j10.k(l16);
                            return;
                        case 6:
                            X x152 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type com.navideck.universal_ble.PeripheralService");
                            D d7 = (D) obj7;
                            try {
                                h0 h0Var4 = (h0) x152;
                                h0Var4.getClass();
                                h0Var4.f().addService(Y.e(d7));
                                l17 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                l17 = r0.r.l(th8);
                            }
                            j10.k(l17);
                            return;
                        case 7:
                            X x162 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj8 = ((List) obj2).get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj8;
                            try {
                                h0 h0Var5 = (h0) x162;
                                h0Var5.getClass();
                                BluetoothGattService c4 = Y.c(str3);
                                if (c4 != null) {
                                    h0Var5.f().removeService(c4);
                                }
                                l18 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                l18 = r0.r.l(th9);
                            }
                            j10.k(l18);
                            return;
                        case 8:
                            try {
                                ((h0) x10).f().clearServices();
                                l19 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                l19 = r0.r.l(th10);
                            }
                            j10.k(l19);
                            return;
                        case 9:
                            try {
                                l20 = kotlin.collections.o.h(((h0) x10).c());
                            } catch (Throwable th11) {
                                l20 = r0.r.l(th11);
                            }
                            j10.k(l20);
                            return;
                        default:
                            X x172 = x10;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj9 = list2.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            try {
                                ((h0) x172).h((List) obj9, (String) list2.get(1), (Long) list2.get(2), (y0) list2.get(3), (C4925A) list2.get(4));
                                l21 = kotlin.collections.o.h(null);
                            } catch (Throwable th12) {
                                l21 = r0.r.l(th12);
                            }
                            j10.k(l21);
                            return;
                    }
                }
            });
        }
    }
}

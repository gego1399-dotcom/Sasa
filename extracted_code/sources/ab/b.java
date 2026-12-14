package ab;

import Em.X;
import O4.C0640g;
import Rh.C;
import Rh.J;
import Sh.n;
import db.C2881a;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ b f19892a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f19893b = LazyKt.lazy(new defpackage.c(15));

    public static void a(b bVar, Sh.f binaryMessenger, final c cVar) {
        bVar.getClass();
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        String concat = "".length() > 0 ? ".".concat("") : "";
        String p10 = C.p("dev.flutter.pigeon.flutter_custom_tabs_android.CustomTabsApi.launch", concat);
        Lazy lazy = f19893b;
        Object obj = null;
        X x10 = new X(binaryMessenger, p10, (n) lazy.getValue(), obj, 3);
        if (cVar != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: ab.a
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List S6;
                    List S10;
                    List S11;
                    List S12;
                    List S13;
                    switch (i10) {
                        case 0:
                            c cVar2 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((d) cVar2).b(str, (Map) list.get(2), ((Boolean) obj4).booleanValue());
                                S6 = o.h(null);
                            } catch (Throwable th2) {
                                S6 = com.bumptech.glide.c.S(th2);
                            }
                            j10.k(S6);
                            break;
                        case 1:
                            try {
                                ((d) cVar).a();
                                S10 = o.h(null);
                            } catch (Throwable th3) {
                                S10 = com.bumptech.glide.c.S(th3);
                            }
                            j10.k(S10);
                            break;
                        case 2:
                            c cVar3 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            try {
                                S11 = o.h(((d) cVar3).d((Map) ((List) obj2).get(0)));
                            } catch (Throwable th4) {
                                S11 = com.bumptech.glide.c.S(th4);
                            }
                            j10.k(S11);
                            break;
                        case 3:
                            c cVar4 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                d dVar = (d) cVar4;
                                dVar.getClass();
                                C0640g c0640g = dVar.f19896c;
                                c0640g.getClass();
                                C2881a c2881a = (C2881a) c0640g.f11127a.get(str2);
                                if (c2881a != null) {
                                    c2881a.d(list3);
                                }
                                S12 = o.h(null);
                            } catch (Throwable th5) {
                                S12 = com.bumptech.glide.c.S(th5);
                            }
                            j10.k(S12);
                            break;
                        default:
                            c cVar5 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj7;
                            try {
                                d dVar2 = (d) cVar5;
                                dVar2.getClass();
                                C0640g c0640g2 = dVar2.f19896c;
                                c0640g2.getClass();
                                LinkedHashMap linkedHashMap = c0640g2.f11127a;
                                C2881a c2881a2 = (C2881a) linkedHashMap.get(str3);
                                if (c2881a2 != null) {
                                    c2881a2.e();
                                    linkedHashMap.remove(str3);
                                }
                                S13 = o.h(null);
                            } catch (Throwable th6) {
                                S13 = com.bumptech.glide.c.S(th6);
                            }
                            j10.k(S13);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, C.p("dev.flutter.pigeon.flutter_custom_tabs_android.CustomTabsApi.closeAllIfPossible", concat), (n) lazy.getValue(), obj, 3);
        if (cVar != null) {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: ab.a
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List S6;
                    List S10;
                    List S11;
                    List S12;
                    List S13;
                    switch (i11) {
                        case 0:
                            c cVar2 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((d) cVar2).b(str, (Map) list.get(2), ((Boolean) obj4).booleanValue());
                                S6 = o.h(null);
                            } catch (Throwable th2) {
                                S6 = com.bumptech.glide.c.S(th2);
                            }
                            j10.k(S6);
                            break;
                        case 1:
                            try {
                                ((d) cVar).a();
                                S10 = o.h(null);
                            } catch (Throwable th3) {
                                S10 = com.bumptech.glide.c.S(th3);
                            }
                            j10.k(S10);
                            break;
                        case 2:
                            c cVar3 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            try {
                                S11 = o.h(((d) cVar3).d((Map) ((List) obj2).get(0)));
                            } catch (Throwable th4) {
                                S11 = com.bumptech.glide.c.S(th4);
                            }
                            j10.k(S11);
                            break;
                        case 3:
                            c cVar4 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                d dVar = (d) cVar4;
                                dVar.getClass();
                                C0640g c0640g = dVar.f19896c;
                                c0640g.getClass();
                                C2881a c2881a = (C2881a) c0640g.f11127a.get(str2);
                                if (c2881a != null) {
                                    c2881a.d(list3);
                                }
                                S12 = o.h(null);
                            } catch (Throwable th5) {
                                S12 = com.bumptech.glide.c.S(th5);
                            }
                            j10.k(S12);
                            break;
                        default:
                            c cVar5 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj7;
                            try {
                                d dVar2 = (d) cVar5;
                                dVar2.getClass();
                                C0640g c0640g2 = dVar2.f19896c;
                                c0640g2.getClass();
                                LinkedHashMap linkedHashMap = c0640g2.f11127a;
                                C2881a c2881a2 = (C2881a) linkedHashMap.get(str3);
                                if (c2881a2 != null) {
                                    c2881a2.e();
                                    linkedHashMap.remove(str3);
                                }
                                S13 = o.h(null);
                            } catch (Throwable th6) {
                                S13 = com.bumptech.glide.c.S(th6);
                            }
                            j10.k(S13);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, C.p("dev.flutter.pigeon.flutter_custom_tabs_android.CustomTabsApi.warmup", concat), (n) lazy.getValue(), obj, 3);
        if (cVar != null) {
            final int i12 = 2;
            x12.q(new Sh.b() { // from class: ab.a
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List S6;
                    List S10;
                    List S11;
                    List S12;
                    List S13;
                    switch (i12) {
                        case 0:
                            c cVar2 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((d) cVar2).b(str, (Map) list.get(2), ((Boolean) obj4).booleanValue());
                                S6 = o.h(null);
                            } catch (Throwable th2) {
                                S6 = com.bumptech.glide.c.S(th2);
                            }
                            j10.k(S6);
                            break;
                        case 1:
                            try {
                                ((d) cVar).a();
                                S10 = o.h(null);
                            } catch (Throwable th3) {
                                S10 = com.bumptech.glide.c.S(th3);
                            }
                            j10.k(S10);
                            break;
                        case 2:
                            c cVar3 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            try {
                                S11 = o.h(((d) cVar3).d((Map) ((List) obj2).get(0)));
                            } catch (Throwable th4) {
                                S11 = com.bumptech.glide.c.S(th4);
                            }
                            j10.k(S11);
                            break;
                        case 3:
                            c cVar4 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                d dVar = (d) cVar4;
                                dVar.getClass();
                                C0640g c0640g = dVar.f19896c;
                                c0640g.getClass();
                                C2881a c2881a = (C2881a) c0640g.f11127a.get(str2);
                                if (c2881a != null) {
                                    c2881a.d(list3);
                                }
                                S12 = o.h(null);
                            } catch (Throwable th5) {
                                S12 = com.bumptech.glide.c.S(th5);
                            }
                            j10.k(S12);
                            break;
                        default:
                            c cVar5 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj7;
                            try {
                                d dVar2 = (d) cVar5;
                                dVar2.getClass();
                                C0640g c0640g2 = dVar2.f19896c;
                                c0640g2.getClass();
                                LinkedHashMap linkedHashMap = c0640g2.f11127a;
                                C2881a c2881a2 = (C2881a) linkedHashMap.get(str3);
                                if (c2881a2 != null) {
                                    c2881a2.e();
                                    linkedHashMap.remove(str3);
                                }
                                S13 = o.h(null);
                            } catch (Throwable th6) {
                                S13 = com.bumptech.glide.c.S(th6);
                            }
                            j10.k(S13);
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(binaryMessenger, C.p("dev.flutter.pigeon.flutter_custom_tabs_android.CustomTabsApi.mayLaunch", concat), (n) lazy.getValue(), obj, 3);
        if (cVar != null) {
            final int i13 = 3;
            x13.q(new Sh.b() { // from class: ab.a
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List S6;
                    List S10;
                    List S11;
                    List S12;
                    List S13;
                    switch (i13) {
                        case 0:
                            c cVar2 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((d) cVar2).b(str, (Map) list.get(2), ((Boolean) obj4).booleanValue());
                                S6 = o.h(null);
                            } catch (Throwable th2) {
                                S6 = com.bumptech.glide.c.S(th2);
                            }
                            j10.k(S6);
                            break;
                        case 1:
                            try {
                                ((d) cVar).a();
                                S10 = o.h(null);
                            } catch (Throwable th3) {
                                S10 = com.bumptech.glide.c.S(th3);
                            }
                            j10.k(S10);
                            break;
                        case 2:
                            c cVar3 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            try {
                                S11 = o.h(((d) cVar3).d((Map) ((List) obj2).get(0)));
                            } catch (Throwable th4) {
                                S11 = com.bumptech.glide.c.S(th4);
                            }
                            j10.k(S11);
                            break;
                        case 3:
                            c cVar4 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                d dVar = (d) cVar4;
                                dVar.getClass();
                                C0640g c0640g = dVar.f19896c;
                                c0640g.getClass();
                                C2881a c2881a = (C2881a) c0640g.f11127a.get(str2);
                                if (c2881a != null) {
                                    c2881a.d(list3);
                                }
                                S12 = o.h(null);
                            } catch (Throwable th5) {
                                S12 = com.bumptech.glide.c.S(th5);
                            }
                            j10.k(S12);
                            break;
                        default:
                            c cVar5 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj7;
                            try {
                                d dVar2 = (d) cVar5;
                                dVar2.getClass();
                                C0640g c0640g2 = dVar2.f19896c;
                                c0640g2.getClass();
                                LinkedHashMap linkedHashMap = c0640g2.f11127a;
                                C2881a c2881a2 = (C2881a) linkedHashMap.get(str3);
                                if (c2881a2 != null) {
                                    c2881a2.e();
                                    linkedHashMap.remove(str3);
                                }
                                S13 = o.h(null);
                            } catch (Throwable th6) {
                                S13 = com.bumptech.glide.c.S(th6);
                            }
                            j10.k(S13);
                            break;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(binaryMessenger, C.p("dev.flutter.pigeon.flutter_custom_tabs_android.CustomTabsApi.invalidate", concat), (n) lazy.getValue(), obj, 3);
        if (cVar == null) {
            x14.q(null);
        } else {
            final int i14 = 4;
            x14.q(new Sh.b() { // from class: ab.a
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List S6;
                    List S10;
                    List S11;
                    List S12;
                    List S13;
                    switch (i14) {
                        case 0:
                            c cVar2 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                            try {
                                ((d) cVar2).b(str, (Map) list.get(2), ((Boolean) obj4).booleanValue());
                                S6 = o.h(null);
                            } catch (Throwable th2) {
                                S6 = com.bumptech.glide.c.S(th2);
                            }
                            j10.k(S6);
                            break;
                        case 1:
                            try {
                                ((d) cVar).a();
                                S10 = o.h(null);
                            } catch (Throwable th3) {
                                S10 = com.bumptech.glide.c.S(th3);
                            }
                            j10.k(S10);
                            break;
                        case 2:
                            c cVar3 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            try {
                                S11 = o.h(((d) cVar3).d((Map) ((List) obj2).get(0)));
                            } catch (Throwable th4) {
                                S11 = com.bumptech.glide.c.S(th4);
                            }
                            j10.k(S11);
                            break;
                        case 3:
                            c cVar4 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                            List list3 = (List) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj6;
                            try {
                                d dVar = (d) cVar4;
                                dVar.getClass();
                                C0640g c0640g = dVar.f19896c;
                                c0640g.getClass();
                                C2881a c2881a = (C2881a) c0640g.f11127a.get(str2);
                                if (c2881a != null) {
                                    c2881a.d(list3);
                                }
                                S12 = o.h(null);
                            } catch (Throwable th5) {
                                S12 = com.bumptech.glide.c.S(th5);
                            }
                            j10.k(S12);
                            break;
                        default:
                            c cVar5 = cVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj7;
                            try {
                                d dVar2 = (d) cVar5;
                                dVar2.getClass();
                                C0640g c0640g2 = dVar2.f19896c;
                                c0640g2.getClass();
                                LinkedHashMap linkedHashMap = c0640g2.f11127a;
                                C2881a c2881a2 = (C2881a) linkedHashMap.get(str3);
                                if (c2881a2 != null) {
                                    c2881a2.e();
                                    linkedHashMap.remove(str3);
                                }
                                S13 = o.h(null);
                            } catch (Throwable th6) {
                                S13 = com.bumptech.glide.c.S(th6);
                            }
                            j10.k(S13);
                            break;
                    }
                }
            });
        }
    }
}

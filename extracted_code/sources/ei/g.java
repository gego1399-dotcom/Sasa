package ei;

import D4.AbstractC0258f;
import E1.AbstractC0262b;
import Em.X;
import Rh.C;
import Rh.J;
import android.app.Activity;
import android.content.Intent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ g f44138a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f44139b = LazyKt.lazy(new com.deliveryhero.perseus.di.a(8));

    public static void a(Sh.f binaryMessenger, final p pVar) {
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        io.sentry.hints.j b7 = binaryMessenger.b();
        String p10 = C.p("dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickImages", "");
        Lazy lazy = f44139b;
        X x10 = new X(binaryMessenger, p10, (Sh.n) lazy.getValue(), b7, 3);
        Object obj = null;
        if (pVar != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: ei.f
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    Intent intent;
                    Intent intent2;
                    Intent intent3;
                    Intent intent4;
                    Intent intent5;
                    List T7;
                    switch (i10) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar = (u) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.ImageSelectionOptions");
                            q qVar = (q) obj4;
                            Object obj5 = list.get(2);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar = (e) obj5;
                            ai.i iVar = new ai.i(j10, 5);
                            Ud.c cVar = ((p) pVar).f44168b;
                            n nVar = (cVar == null || ((Activity) cVar.f16224c) == null) ? null : (n) cVar.f16225d;
                            if (nVar != null) {
                                Ah.b bVar = nVar.f44157e;
                                Activity activity = nVar.f44154b;
                                t a2 = uVar.a();
                                if (a2 != null) {
                                    nVar.f44161i = a2.ordinal() != 1 ? 1 : 2;
                                }
                                boolean a10 = eVar.a();
                                j.g gVar = j.g.f49723a;
                                if (!a10) {
                                    int ordinal = uVar.b().ordinal();
                                    if (ordinal == 0) {
                                        if (!nVar.k(qVar, null, iVar)) {
                                            n.b(iVar);
                                            break;
                                        } else {
                                            if (bVar == null ? false : AbstractC0258f.k(bVar.f829a)) {
                                                if (!(F1.b.c(bVar.f829a, "android.permission.CAMERA") == 0)) {
                                                    AbstractC0262b.k(bVar.f829a, new String[]{"android.permission.CAMERA"}, 2345);
                                                    break;
                                                }
                                            }
                                            nVar.i();
                                            break;
                                        }
                                    } else if (ordinal == 1) {
                                        boolean b8 = eVar.b();
                                        if (!nVar.k(qVar, null, iVar)) {
                                            n.b(iVar);
                                            break;
                                        } else {
                                            if (b8) {
                                                j.c cVar2 = new j.c(1);
                                                E6.m mVar = new E6.m(15, false);
                                                mVar.n(gVar);
                                                intent = cVar2.a(activity, mVar.e());
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            activity.startActivityForResult(intent, 2342);
                                            break;
                                        }
                                    }
                                } else {
                                    int d7 = AbstractC0258f.d(eVar);
                                    boolean b10 = eVar.b();
                                    if (!nVar.k(qVar, null, iVar)) {
                                        n.b(iVar);
                                        break;
                                    } else {
                                        if (b10) {
                                            j.d dVar = new j.d(d7);
                                            E6.m mVar2 = new E6.m(15, false);
                                            mVar2.n(gVar);
                                            intent2 = dVar.a(activity, mVar2.e());
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity.startActivityForResult(intent2, 2346);
                                        break;
                                    }
                                }
                            } else {
                                s.a(iVar, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar2 = (u) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.VideoSelectionOptions");
                            w wVar = (w) obj7;
                            Object obj8 = list2.get(2);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar2 = (e) obj8;
                            ai.i iVar2 = new ai.i(j10, 7);
                            Ud.c cVar3 = ((p) pVar).f44168b;
                            n nVar2 = (cVar3 == null || ((Activity) cVar3.f16224c) == null) ? null : (n) cVar3.f16225d;
                            if (nVar2 != null) {
                                Ah.b bVar2 = nVar2.f44157e;
                                Activity activity2 = nVar2.f44154b;
                                t a11 = uVar2.a();
                                if (a11 != null) {
                                    nVar2.f44161i = a11.ordinal() != 1 ? 1 : 2;
                                }
                                boolean a12 = eVar2.a();
                                j.h hVar = j.h.f49724a;
                                if (!a12) {
                                    int ordinal2 = uVar2.b().ordinal();
                                    if (ordinal2 == 0) {
                                        if (!nVar2.k(null, wVar, iVar2)) {
                                            n.b(iVar2);
                                            break;
                                        } else {
                                            if (bVar2 == null ? false : AbstractC0258f.k(bVar2.f829a)) {
                                                if (!(F1.b.c(bVar2.f829a, "android.permission.CAMERA") == 0)) {
                                                    AbstractC0262b.k(bVar2.f829a, new String[]{"android.permission.CAMERA"}, 2355);
                                                    break;
                                                }
                                            }
                                            nVar2.j();
                                            break;
                                        }
                                    } else if (ordinal2 == 1) {
                                        boolean b11 = eVar2.b();
                                        if (!nVar2.k(null, wVar, iVar2)) {
                                            n.b(iVar2);
                                            break;
                                        } else {
                                            if (b11) {
                                                j.c cVar4 = new j.c(1);
                                                E6.m mVar3 = new E6.m(15, false);
                                                mVar3.n(hVar);
                                                intent3 = cVar4.a(activity2, mVar3.e());
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            activity2.startActivityForResult(intent3, 2352);
                                            break;
                                        }
                                    }
                                } else {
                                    int d8 = AbstractC0258f.d(eVar2);
                                    boolean b12 = eVar2.b();
                                    if (!nVar2.k(null, wVar, iVar2)) {
                                        n.b(iVar2);
                                        break;
                                    } else {
                                        if (b12) {
                                            j.d dVar2 = new j.d(d8);
                                            E6.m mVar4 = new E6.m(15, false);
                                            mVar4.n(hVar);
                                            intent4 = dVar2.a(activity2, mVar4.e());
                                        } else {
                                            intent4 = new Intent("android.intent.action.GET_CONTENT");
                                            intent4.setType("video/*");
                                            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity2.startActivityForResult(intent4, 2348);
                                        break;
                                    }
                                }
                            } else {
                                s.a(iVar2, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj9 = list3.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.MediaSelectionOptions");
                            r rVar = (r) obj9;
                            Object obj10 = list3.get(1);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar3 = (e) obj10;
                            ai.i iVar3 = new ai.i(j10, 6);
                            Ud.c cVar5 = ((p) pVar).f44168b;
                            n nVar3 = (cVar5 == null || ((Activity) cVar5.f16224c) == null) ? null : (n) cVar5.f16225d;
                            if (nVar3 != null) {
                                if (!nVar3.k(rVar.a(), null, iVar3)) {
                                    n.b(iVar3);
                                    break;
                                } else {
                                    Activity activity3 = nVar3.f44154b;
                                    if (eVar3.b()) {
                                        boolean a13 = eVar3.a();
                                        j.f fVar = j.f.f49722a;
                                        if (a13) {
                                            j.d dVar3 = new j.d(AbstractC0258f.d(eVar3));
                                            E6.m mVar5 = new E6.m(15, false);
                                            mVar5.n(fVar);
                                            intent5 = dVar3.a(activity3, mVar5.e());
                                        } else {
                                            j.c cVar6 = new j.c(1);
                                            E6.m mVar6 = new E6.m(15, false);
                                            mVar6.n(fVar);
                                            intent5 = cVar6.a(activity3, mVar6.e());
                                        }
                                    } else {
                                        Intent intent6 = new Intent("android.intent.action.GET_CONTENT");
                                        intent6.setType("*/*");
                                        intent6.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                        intent6.putExtra("android.intent.extra.ALLOW_MULTIPLE", eVar3.a());
                                        intent5 = intent6;
                                    }
                                    activity3.startActivityForResult(intent5, 2347);
                                    break;
                                }
                            } else {
                                s.a(iVar3, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        default:
                            try {
                                T7 = kotlin.collections.o.h(((p) pVar).a());
                            } catch (Throwable th2) {
                                T7 = com.bumptech.glide.c.T(th2);
                            }
                            j10.k(T7);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, C.p("dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickVideos", ""), (Sh.n) lazy.getValue(), b7, 3);
        if (pVar != null) {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: ei.f
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    Intent intent;
                    Intent intent2;
                    Intent intent3;
                    Intent intent4;
                    Intent intent5;
                    List T7;
                    switch (i11) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar = (u) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.ImageSelectionOptions");
                            q qVar = (q) obj4;
                            Object obj5 = list.get(2);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar = (e) obj5;
                            ai.i iVar = new ai.i(j10, 5);
                            Ud.c cVar = ((p) pVar).f44168b;
                            n nVar = (cVar == null || ((Activity) cVar.f16224c) == null) ? null : (n) cVar.f16225d;
                            if (nVar != null) {
                                Ah.b bVar = nVar.f44157e;
                                Activity activity = nVar.f44154b;
                                t a2 = uVar.a();
                                if (a2 != null) {
                                    nVar.f44161i = a2.ordinal() != 1 ? 1 : 2;
                                }
                                boolean a10 = eVar.a();
                                j.g gVar = j.g.f49723a;
                                if (!a10) {
                                    int ordinal = uVar.b().ordinal();
                                    if (ordinal == 0) {
                                        if (!nVar.k(qVar, null, iVar)) {
                                            n.b(iVar);
                                            break;
                                        } else {
                                            if (bVar == null ? false : AbstractC0258f.k(bVar.f829a)) {
                                                if (!(F1.b.c(bVar.f829a, "android.permission.CAMERA") == 0)) {
                                                    AbstractC0262b.k(bVar.f829a, new String[]{"android.permission.CAMERA"}, 2345);
                                                    break;
                                                }
                                            }
                                            nVar.i();
                                            break;
                                        }
                                    } else if (ordinal == 1) {
                                        boolean b8 = eVar.b();
                                        if (!nVar.k(qVar, null, iVar)) {
                                            n.b(iVar);
                                            break;
                                        } else {
                                            if (b8) {
                                                j.c cVar2 = new j.c(1);
                                                E6.m mVar = new E6.m(15, false);
                                                mVar.n(gVar);
                                                intent = cVar2.a(activity, mVar.e());
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            activity.startActivityForResult(intent, 2342);
                                            break;
                                        }
                                    }
                                } else {
                                    int d7 = AbstractC0258f.d(eVar);
                                    boolean b10 = eVar.b();
                                    if (!nVar.k(qVar, null, iVar)) {
                                        n.b(iVar);
                                        break;
                                    } else {
                                        if (b10) {
                                            j.d dVar = new j.d(d7);
                                            E6.m mVar2 = new E6.m(15, false);
                                            mVar2.n(gVar);
                                            intent2 = dVar.a(activity, mVar2.e());
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity.startActivityForResult(intent2, 2346);
                                        break;
                                    }
                                }
                            } else {
                                s.a(iVar, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar2 = (u) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.VideoSelectionOptions");
                            w wVar = (w) obj7;
                            Object obj8 = list2.get(2);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar2 = (e) obj8;
                            ai.i iVar2 = new ai.i(j10, 7);
                            Ud.c cVar3 = ((p) pVar).f44168b;
                            n nVar2 = (cVar3 == null || ((Activity) cVar3.f16224c) == null) ? null : (n) cVar3.f16225d;
                            if (nVar2 != null) {
                                Ah.b bVar2 = nVar2.f44157e;
                                Activity activity2 = nVar2.f44154b;
                                t a11 = uVar2.a();
                                if (a11 != null) {
                                    nVar2.f44161i = a11.ordinal() != 1 ? 1 : 2;
                                }
                                boolean a12 = eVar2.a();
                                j.h hVar = j.h.f49724a;
                                if (!a12) {
                                    int ordinal2 = uVar2.b().ordinal();
                                    if (ordinal2 == 0) {
                                        if (!nVar2.k(null, wVar, iVar2)) {
                                            n.b(iVar2);
                                            break;
                                        } else {
                                            if (bVar2 == null ? false : AbstractC0258f.k(bVar2.f829a)) {
                                                if (!(F1.b.c(bVar2.f829a, "android.permission.CAMERA") == 0)) {
                                                    AbstractC0262b.k(bVar2.f829a, new String[]{"android.permission.CAMERA"}, 2355);
                                                    break;
                                                }
                                            }
                                            nVar2.j();
                                            break;
                                        }
                                    } else if (ordinal2 == 1) {
                                        boolean b11 = eVar2.b();
                                        if (!nVar2.k(null, wVar, iVar2)) {
                                            n.b(iVar2);
                                            break;
                                        } else {
                                            if (b11) {
                                                j.c cVar4 = new j.c(1);
                                                E6.m mVar3 = new E6.m(15, false);
                                                mVar3.n(hVar);
                                                intent3 = cVar4.a(activity2, mVar3.e());
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            activity2.startActivityForResult(intent3, 2352);
                                            break;
                                        }
                                    }
                                } else {
                                    int d8 = AbstractC0258f.d(eVar2);
                                    boolean b12 = eVar2.b();
                                    if (!nVar2.k(null, wVar, iVar2)) {
                                        n.b(iVar2);
                                        break;
                                    } else {
                                        if (b12) {
                                            j.d dVar2 = new j.d(d8);
                                            E6.m mVar4 = new E6.m(15, false);
                                            mVar4.n(hVar);
                                            intent4 = dVar2.a(activity2, mVar4.e());
                                        } else {
                                            intent4 = new Intent("android.intent.action.GET_CONTENT");
                                            intent4.setType("video/*");
                                            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity2.startActivityForResult(intent4, 2348);
                                        break;
                                    }
                                }
                            } else {
                                s.a(iVar2, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj9 = list3.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.MediaSelectionOptions");
                            r rVar = (r) obj9;
                            Object obj10 = list3.get(1);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar3 = (e) obj10;
                            ai.i iVar3 = new ai.i(j10, 6);
                            Ud.c cVar5 = ((p) pVar).f44168b;
                            n nVar3 = (cVar5 == null || ((Activity) cVar5.f16224c) == null) ? null : (n) cVar5.f16225d;
                            if (nVar3 != null) {
                                if (!nVar3.k(rVar.a(), null, iVar3)) {
                                    n.b(iVar3);
                                    break;
                                } else {
                                    Activity activity3 = nVar3.f44154b;
                                    if (eVar3.b()) {
                                        boolean a13 = eVar3.a();
                                        j.f fVar = j.f.f49722a;
                                        if (a13) {
                                            j.d dVar3 = new j.d(AbstractC0258f.d(eVar3));
                                            E6.m mVar5 = new E6.m(15, false);
                                            mVar5.n(fVar);
                                            intent5 = dVar3.a(activity3, mVar5.e());
                                        } else {
                                            j.c cVar6 = new j.c(1);
                                            E6.m mVar6 = new E6.m(15, false);
                                            mVar6.n(fVar);
                                            intent5 = cVar6.a(activity3, mVar6.e());
                                        }
                                    } else {
                                        Intent intent6 = new Intent("android.intent.action.GET_CONTENT");
                                        intent6.setType("*/*");
                                        intent6.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                        intent6.putExtra("android.intent.extra.ALLOW_MULTIPLE", eVar3.a());
                                        intent5 = intent6;
                                    }
                                    activity3.startActivityForResult(intent5, 2347);
                                    break;
                                }
                            } else {
                                s.a(iVar3, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        default:
                            try {
                                T7 = kotlin.collections.o.h(((p) pVar).a());
                            } catch (Throwable th2) {
                                T7 = com.bumptech.glide.c.T(th2);
                            }
                            j10.k(T7);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, C.p("dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickMedia", ""), (Sh.n) lazy.getValue(), obj, 3);
        if (pVar != null) {
            final int i12 = 2;
            x12.q(new Sh.b() { // from class: ei.f
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    Intent intent;
                    Intent intent2;
                    Intent intent3;
                    Intent intent4;
                    Intent intent5;
                    List T7;
                    switch (i12) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar = (u) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.ImageSelectionOptions");
                            q qVar = (q) obj4;
                            Object obj5 = list.get(2);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar = (e) obj5;
                            ai.i iVar = new ai.i(j10, 5);
                            Ud.c cVar = ((p) pVar).f44168b;
                            n nVar = (cVar == null || ((Activity) cVar.f16224c) == null) ? null : (n) cVar.f16225d;
                            if (nVar != null) {
                                Ah.b bVar = nVar.f44157e;
                                Activity activity = nVar.f44154b;
                                t a2 = uVar.a();
                                if (a2 != null) {
                                    nVar.f44161i = a2.ordinal() != 1 ? 1 : 2;
                                }
                                boolean a10 = eVar.a();
                                j.g gVar = j.g.f49723a;
                                if (!a10) {
                                    int ordinal = uVar.b().ordinal();
                                    if (ordinal == 0) {
                                        if (!nVar.k(qVar, null, iVar)) {
                                            n.b(iVar);
                                            break;
                                        } else {
                                            if (bVar == null ? false : AbstractC0258f.k(bVar.f829a)) {
                                                if (!(F1.b.c(bVar.f829a, "android.permission.CAMERA") == 0)) {
                                                    AbstractC0262b.k(bVar.f829a, new String[]{"android.permission.CAMERA"}, 2345);
                                                    break;
                                                }
                                            }
                                            nVar.i();
                                            break;
                                        }
                                    } else if (ordinal == 1) {
                                        boolean b8 = eVar.b();
                                        if (!nVar.k(qVar, null, iVar)) {
                                            n.b(iVar);
                                            break;
                                        } else {
                                            if (b8) {
                                                j.c cVar2 = new j.c(1);
                                                E6.m mVar = new E6.m(15, false);
                                                mVar.n(gVar);
                                                intent = cVar2.a(activity, mVar.e());
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            activity.startActivityForResult(intent, 2342);
                                            break;
                                        }
                                    }
                                } else {
                                    int d7 = AbstractC0258f.d(eVar);
                                    boolean b10 = eVar.b();
                                    if (!nVar.k(qVar, null, iVar)) {
                                        n.b(iVar);
                                        break;
                                    } else {
                                        if (b10) {
                                            j.d dVar = new j.d(d7);
                                            E6.m mVar2 = new E6.m(15, false);
                                            mVar2.n(gVar);
                                            intent2 = dVar.a(activity, mVar2.e());
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity.startActivityForResult(intent2, 2346);
                                        break;
                                    }
                                }
                            } else {
                                s.a(iVar, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar2 = (u) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.VideoSelectionOptions");
                            w wVar = (w) obj7;
                            Object obj8 = list2.get(2);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar2 = (e) obj8;
                            ai.i iVar2 = new ai.i(j10, 7);
                            Ud.c cVar3 = ((p) pVar).f44168b;
                            n nVar2 = (cVar3 == null || ((Activity) cVar3.f16224c) == null) ? null : (n) cVar3.f16225d;
                            if (nVar2 != null) {
                                Ah.b bVar2 = nVar2.f44157e;
                                Activity activity2 = nVar2.f44154b;
                                t a11 = uVar2.a();
                                if (a11 != null) {
                                    nVar2.f44161i = a11.ordinal() != 1 ? 1 : 2;
                                }
                                boolean a12 = eVar2.a();
                                j.h hVar = j.h.f49724a;
                                if (!a12) {
                                    int ordinal2 = uVar2.b().ordinal();
                                    if (ordinal2 == 0) {
                                        if (!nVar2.k(null, wVar, iVar2)) {
                                            n.b(iVar2);
                                            break;
                                        } else {
                                            if (bVar2 == null ? false : AbstractC0258f.k(bVar2.f829a)) {
                                                if (!(F1.b.c(bVar2.f829a, "android.permission.CAMERA") == 0)) {
                                                    AbstractC0262b.k(bVar2.f829a, new String[]{"android.permission.CAMERA"}, 2355);
                                                    break;
                                                }
                                            }
                                            nVar2.j();
                                            break;
                                        }
                                    } else if (ordinal2 == 1) {
                                        boolean b11 = eVar2.b();
                                        if (!nVar2.k(null, wVar, iVar2)) {
                                            n.b(iVar2);
                                            break;
                                        } else {
                                            if (b11) {
                                                j.c cVar4 = new j.c(1);
                                                E6.m mVar3 = new E6.m(15, false);
                                                mVar3.n(hVar);
                                                intent3 = cVar4.a(activity2, mVar3.e());
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            activity2.startActivityForResult(intent3, 2352);
                                            break;
                                        }
                                    }
                                } else {
                                    int d8 = AbstractC0258f.d(eVar2);
                                    boolean b12 = eVar2.b();
                                    if (!nVar2.k(null, wVar, iVar2)) {
                                        n.b(iVar2);
                                        break;
                                    } else {
                                        if (b12) {
                                            j.d dVar2 = new j.d(d8);
                                            E6.m mVar4 = new E6.m(15, false);
                                            mVar4.n(hVar);
                                            intent4 = dVar2.a(activity2, mVar4.e());
                                        } else {
                                            intent4 = new Intent("android.intent.action.GET_CONTENT");
                                            intent4.setType("video/*");
                                            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity2.startActivityForResult(intent4, 2348);
                                        break;
                                    }
                                }
                            } else {
                                s.a(iVar2, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj9 = list3.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.MediaSelectionOptions");
                            r rVar = (r) obj9;
                            Object obj10 = list3.get(1);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar3 = (e) obj10;
                            ai.i iVar3 = new ai.i(j10, 6);
                            Ud.c cVar5 = ((p) pVar).f44168b;
                            n nVar3 = (cVar5 == null || ((Activity) cVar5.f16224c) == null) ? null : (n) cVar5.f16225d;
                            if (nVar3 != null) {
                                if (!nVar3.k(rVar.a(), null, iVar3)) {
                                    n.b(iVar3);
                                    break;
                                } else {
                                    Activity activity3 = nVar3.f44154b;
                                    if (eVar3.b()) {
                                        boolean a13 = eVar3.a();
                                        j.f fVar = j.f.f49722a;
                                        if (a13) {
                                            j.d dVar3 = new j.d(AbstractC0258f.d(eVar3));
                                            E6.m mVar5 = new E6.m(15, false);
                                            mVar5.n(fVar);
                                            intent5 = dVar3.a(activity3, mVar5.e());
                                        } else {
                                            j.c cVar6 = new j.c(1);
                                            E6.m mVar6 = new E6.m(15, false);
                                            mVar6.n(fVar);
                                            intent5 = cVar6.a(activity3, mVar6.e());
                                        }
                                    } else {
                                        Intent intent6 = new Intent("android.intent.action.GET_CONTENT");
                                        intent6.setType("*/*");
                                        intent6.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                        intent6.putExtra("android.intent.extra.ALLOW_MULTIPLE", eVar3.a());
                                        intent5 = intent6;
                                    }
                                    activity3.startActivityForResult(intent5, 2347);
                                    break;
                                }
                            } else {
                                s.a(iVar3, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        default:
                            try {
                                T7 = kotlin.collections.o.h(((p) pVar).a());
                            } catch (Throwable th2) {
                                T7 = com.bumptech.glide.c.T(th2);
                            }
                            j10.k(T7);
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(binaryMessenger, C.p("dev.flutter.pigeon.image_picker_android.ImagePickerApi.retrieveLostResults", ""), (Sh.n) lazy.getValue(), b7, 3);
        if (pVar == null) {
            x13.q(null);
        } else {
            final int i13 = 3;
            x13.q(new Sh.b() { // from class: ei.f
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    Intent intent;
                    Intent intent2;
                    Intent intent3;
                    Intent intent4;
                    Intent intent5;
                    List T7;
                    switch (i13) {
                        case 0:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj3 = list.get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar = (u) obj3;
                            Object obj4 = list.get(1);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.ImageSelectionOptions");
                            q qVar = (q) obj4;
                            Object obj5 = list.get(2);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar = (e) obj5;
                            ai.i iVar = new ai.i(j10, 5);
                            Ud.c cVar = ((p) pVar).f44168b;
                            n nVar = (cVar == null || ((Activity) cVar.f16224c) == null) ? null : (n) cVar.f16225d;
                            if (nVar != null) {
                                Ah.b bVar = nVar.f44157e;
                                Activity activity = nVar.f44154b;
                                t a2 = uVar.a();
                                if (a2 != null) {
                                    nVar.f44161i = a2.ordinal() != 1 ? 1 : 2;
                                }
                                boolean a10 = eVar.a();
                                j.g gVar = j.g.f49723a;
                                if (!a10) {
                                    int ordinal = uVar.b().ordinal();
                                    if (ordinal == 0) {
                                        if (!nVar.k(qVar, null, iVar)) {
                                            n.b(iVar);
                                            break;
                                        } else {
                                            if (bVar == null ? false : AbstractC0258f.k(bVar.f829a)) {
                                                if (!(F1.b.c(bVar.f829a, "android.permission.CAMERA") == 0)) {
                                                    AbstractC0262b.k(bVar.f829a, new String[]{"android.permission.CAMERA"}, 2345);
                                                    break;
                                                }
                                            }
                                            nVar.i();
                                            break;
                                        }
                                    } else if (ordinal == 1) {
                                        boolean b8 = eVar.b();
                                        if (!nVar.k(qVar, null, iVar)) {
                                            n.b(iVar);
                                            break;
                                        } else {
                                            if (b8) {
                                                j.c cVar2 = new j.c(1);
                                                E6.m mVar = new E6.m(15, false);
                                                mVar.n(gVar);
                                                intent = cVar2.a(activity, mVar.e());
                                            } else {
                                                intent = new Intent("android.intent.action.GET_CONTENT");
                                                intent.setType("image/*");
                                            }
                                            activity.startActivityForResult(intent, 2342);
                                            break;
                                        }
                                    }
                                } else {
                                    int d7 = AbstractC0258f.d(eVar);
                                    boolean b10 = eVar.b();
                                    if (!nVar.k(qVar, null, iVar)) {
                                        n.b(iVar);
                                        break;
                                    } else {
                                        if (b10) {
                                            j.d dVar = new j.d(d7);
                                            E6.m mVar2 = new E6.m(15, false);
                                            mVar2.n(gVar);
                                            intent2 = dVar.a(activity, mVar2.e());
                                        } else {
                                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                                            intent2.setType("image/*");
                                            intent2.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity.startActivityForResult(intent2, 2346);
                                        break;
                                    }
                                }
                            } else {
                                s.a(iVar, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 1:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj6 = list2.get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.SourceSpecification");
                            u uVar2 = (u) obj6;
                            Object obj7 = list2.get(1);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.VideoSelectionOptions");
                            w wVar = (w) obj7;
                            Object obj8 = list2.get(2);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar2 = (e) obj8;
                            ai.i iVar2 = new ai.i(j10, 7);
                            Ud.c cVar3 = ((p) pVar).f44168b;
                            n nVar2 = (cVar3 == null || ((Activity) cVar3.f16224c) == null) ? null : (n) cVar3.f16225d;
                            if (nVar2 != null) {
                                Ah.b bVar2 = nVar2.f44157e;
                                Activity activity2 = nVar2.f44154b;
                                t a11 = uVar2.a();
                                if (a11 != null) {
                                    nVar2.f44161i = a11.ordinal() != 1 ? 1 : 2;
                                }
                                boolean a12 = eVar2.a();
                                j.h hVar = j.h.f49724a;
                                if (!a12) {
                                    int ordinal2 = uVar2.b().ordinal();
                                    if (ordinal2 == 0) {
                                        if (!nVar2.k(null, wVar, iVar2)) {
                                            n.b(iVar2);
                                            break;
                                        } else {
                                            if (bVar2 == null ? false : AbstractC0258f.k(bVar2.f829a)) {
                                                if (!(F1.b.c(bVar2.f829a, "android.permission.CAMERA") == 0)) {
                                                    AbstractC0262b.k(bVar2.f829a, new String[]{"android.permission.CAMERA"}, 2355);
                                                    break;
                                                }
                                            }
                                            nVar2.j();
                                            break;
                                        }
                                    } else if (ordinal2 == 1) {
                                        boolean b11 = eVar2.b();
                                        if (!nVar2.k(null, wVar, iVar2)) {
                                            n.b(iVar2);
                                            break;
                                        } else {
                                            if (b11) {
                                                j.c cVar4 = new j.c(1);
                                                E6.m mVar3 = new E6.m(15, false);
                                                mVar3.n(hVar);
                                                intent3 = cVar4.a(activity2, mVar3.e());
                                            } else {
                                                intent3 = new Intent("android.intent.action.GET_CONTENT");
                                                intent3.setType("video/*");
                                            }
                                            activity2.startActivityForResult(intent3, 2352);
                                            break;
                                        }
                                    }
                                } else {
                                    int d8 = AbstractC0258f.d(eVar2);
                                    boolean b12 = eVar2.b();
                                    if (!nVar2.k(null, wVar, iVar2)) {
                                        n.b(iVar2);
                                        break;
                                    } else {
                                        if (b12) {
                                            j.d dVar2 = new j.d(d8);
                                            E6.m mVar4 = new E6.m(15, false);
                                            mVar4.n(hVar);
                                            intent4 = dVar2.a(activity2, mVar4.e());
                                        } else {
                                            intent4 = new Intent("android.intent.action.GET_CONTENT");
                                            intent4.setType("video/*");
                                            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                                        }
                                        activity2.startActivityForResult(intent4, 2348);
                                        break;
                                    }
                                }
                            } else {
                                s.a(iVar2, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        case 2:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj9 = list3.get(0);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.MediaSelectionOptions");
                            r rVar = (r) obj9;
                            Object obj10 = list3.get(1);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.imagepicker.GeneralOptions");
                            e eVar3 = (e) obj10;
                            ai.i iVar3 = new ai.i(j10, 6);
                            Ud.c cVar5 = ((p) pVar).f44168b;
                            n nVar3 = (cVar5 == null || ((Activity) cVar5.f16224c) == null) ? null : (n) cVar5.f16225d;
                            if (nVar3 != null) {
                                if (!nVar3.k(rVar.a(), null, iVar3)) {
                                    n.b(iVar3);
                                    break;
                                } else {
                                    Activity activity3 = nVar3.f44154b;
                                    if (eVar3.b()) {
                                        boolean a13 = eVar3.a();
                                        j.f fVar = j.f.f49722a;
                                        if (a13) {
                                            j.d dVar3 = new j.d(AbstractC0258f.d(eVar3));
                                            E6.m mVar5 = new E6.m(15, false);
                                            mVar5.n(fVar);
                                            intent5 = dVar3.a(activity3, mVar5.e());
                                        } else {
                                            j.c cVar6 = new j.c(1);
                                            E6.m mVar6 = new E6.m(15, false);
                                            mVar6.n(fVar);
                                            intent5 = cVar6.a(activity3, mVar6.e());
                                        }
                                    } else {
                                        Intent intent6 = new Intent("android.intent.action.GET_CONTENT");
                                        intent6.setType("*/*");
                                        intent6.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                                        intent6.putExtra("android.intent.extra.ALLOW_MULTIPLE", eVar3.a());
                                        intent5 = intent6;
                                    }
                                    activity3.startActivityForResult(intent5, 2347);
                                    break;
                                }
                            } else {
                                s.a(iVar3, new d("no_activity", "image_picker plugin requires a foreground activity."));
                                break;
                            }
                            break;
                        default:
                            try {
                                T7 = kotlin.collections.o.h(((p) pVar).a());
                            } catch (Throwable th2) {
                                T7 = com.bumptech.glide.c.T(th2);
                            }
                            j10.k(T7);
                            break;
                    }
                }
            });
        }
    }
}

package Yh;

import Em.X;
import Rh.J;
import T2.p;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.firebase.FirebaseApp;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import java.util.ArrayList;
import java.util.HashMap;
import tc.C4874j;

/* loaded from: classes.dex */
public interface i {
    static void a(Sh.f fVar, final c cVar) {
        l lVar = l.f18939a;
        Object obj = null;
        X x10 = new X(fVar, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseAppHostApi.setAutomaticDataCollectionEnabled", lVar, obj, 3);
        if (cVar != null) {
            final int i10 = 0;
            x10.q(new Sh.b(cVar) { // from class: Yh.f

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f18930b;

                {
                    this.f18930b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i10) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            final String str = (String) arrayList2.get(0);
                            final Boolean bool = (Boolean) arrayList2.get(1);
                            g gVar = new g(arrayList, j10, 0);
                            ((c) this.f18930b).getClass();
                            final C4874j c4874j = new C4874j();
                            final int i11 = 1;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: Yh.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i12 = i11;
                                    C4874j c4874j2 = c4874j;
                                    Boolean bool2 = bool;
                                    String str2 = str;
                                    switch (i12) {
                                        case 0:
                                            HashMap hashMap = c.f18910c;
                                            try {
                                                FirebaseApp e10 = FirebaseApp.e(str2);
                                                boolean booleanValue = bool2.booleanValue();
                                                e10.a();
                                                if (e10.f32994e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean isInBackground = BackgroundDetector.getInstance().isInBackground();
                                                    if (booleanValue && isInBackground) {
                                                        e10.i(true);
                                                    } else if (!booleanValue && isInBackground) {
                                                        e10.i(false);
                                                    }
                                                }
                                                c4874j2.b(null);
                                                break;
                                            } catch (Exception e11) {
                                                c4874j2.a(e11);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = c.f18910c;
                                            try {
                                                FirebaseApp.e(str2).setDataCollectionDefaultEnabled(bool2);
                                                c4874j2.b(null);
                                                break;
                                            } catch (Exception e12) {
                                                c4874j2.a(e12);
                                            }
                                    }
                                }
                            });
                            c4874j.f55147a.c(new Va.j(5, gVar));
                            break;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            final String str2 = (String) arrayList4.get(0);
                            final Boolean bool2 = (Boolean) arrayList4.get(1);
                            h hVar = new h(arrayList3, j10, 0);
                            ((c) this.f18930b).getClass();
                            final C4874j c4874j2 = new C4874j();
                            final int i12 = 0;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: Yh.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i122 = i12;
                                    C4874j c4874j22 = c4874j2;
                                    Boolean bool22 = bool2;
                                    String str22 = str2;
                                    switch (i122) {
                                        case 0:
                                            HashMap hashMap = c.f18910c;
                                            try {
                                                FirebaseApp e10 = FirebaseApp.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e10.a();
                                                if (e10.f32994e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean isInBackground = BackgroundDetector.getInstance().isInBackground();
                                                    if (booleanValue && isInBackground) {
                                                        e10.i(true);
                                                    } else if (!booleanValue && isInBackground) {
                                                        e10.i(false);
                                                    }
                                                }
                                                c4874j22.b(null);
                                                break;
                                            } catch (Exception e11) {
                                                c4874j22.a(e11);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = c.f18910c;
                                            try {
                                                FirebaseApp.e(str22).setDataCollectionDefaultEnabled(bool22);
                                                c4874j22.b(null);
                                                break;
                                            } catch (Exception e12) {
                                                c4874j22.a(e12);
                                            }
                                    }
                                }
                            });
                            c4874j2.f55147a.c(new Va.j(5, hVar));
                            break;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            String str3 = (String) ((ArrayList) obj2).get(0);
                            g gVar2 = new g(arrayList5, j10, 1);
                            ((c) this.f18930b).getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new p(11, str3, c4874j3));
                            c4874j3.f55147a.c(new Va.j(5, gVar2));
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(fVar, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseAppHostApi.setAutomaticResourceManagementEnabled", lVar, obj, 3);
        if (cVar != null) {
            final int i11 = 1;
            x11.q(new Sh.b(cVar) { // from class: Yh.f

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f18930b;

                {
                    this.f18930b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i11) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            final String str = (String) arrayList2.get(0);
                            final Boolean bool = (Boolean) arrayList2.get(1);
                            g gVar = new g(arrayList, j10, 0);
                            ((c) this.f18930b).getClass();
                            final C4874j c4874j = new C4874j();
                            final int i112 = 1;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: Yh.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i122 = i112;
                                    C4874j c4874j22 = c4874j;
                                    Boolean bool22 = bool;
                                    String str22 = str;
                                    switch (i122) {
                                        case 0:
                                            HashMap hashMap = c.f18910c;
                                            try {
                                                FirebaseApp e10 = FirebaseApp.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e10.a();
                                                if (e10.f32994e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean isInBackground = BackgroundDetector.getInstance().isInBackground();
                                                    if (booleanValue && isInBackground) {
                                                        e10.i(true);
                                                    } else if (!booleanValue && isInBackground) {
                                                        e10.i(false);
                                                    }
                                                }
                                                c4874j22.b(null);
                                                break;
                                            } catch (Exception e11) {
                                                c4874j22.a(e11);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = c.f18910c;
                                            try {
                                                FirebaseApp.e(str22).setDataCollectionDefaultEnabled(bool22);
                                                c4874j22.b(null);
                                                break;
                                            } catch (Exception e12) {
                                                c4874j22.a(e12);
                                            }
                                    }
                                }
                            });
                            c4874j.f55147a.c(new Va.j(5, gVar));
                            break;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            final String str2 = (String) arrayList4.get(0);
                            final Boolean bool2 = (Boolean) arrayList4.get(1);
                            h hVar = new h(arrayList3, j10, 0);
                            ((c) this.f18930b).getClass();
                            final C4874j c4874j2 = new C4874j();
                            final int i12 = 0;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: Yh.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i122 = i12;
                                    C4874j c4874j22 = c4874j2;
                                    Boolean bool22 = bool2;
                                    String str22 = str2;
                                    switch (i122) {
                                        case 0:
                                            HashMap hashMap = c.f18910c;
                                            try {
                                                FirebaseApp e10 = FirebaseApp.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e10.a();
                                                if (e10.f32994e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean isInBackground = BackgroundDetector.getInstance().isInBackground();
                                                    if (booleanValue && isInBackground) {
                                                        e10.i(true);
                                                    } else if (!booleanValue && isInBackground) {
                                                        e10.i(false);
                                                    }
                                                }
                                                c4874j22.b(null);
                                                break;
                                            } catch (Exception e11) {
                                                c4874j22.a(e11);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = c.f18910c;
                                            try {
                                                FirebaseApp.e(str22).setDataCollectionDefaultEnabled(bool22);
                                                c4874j22.b(null);
                                                break;
                                            } catch (Exception e12) {
                                                c4874j22.a(e12);
                                            }
                                    }
                                }
                            });
                            c4874j2.f55147a.c(new Va.j(5, hVar));
                            break;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            String str3 = (String) ((ArrayList) obj2).get(0);
                            g gVar2 = new g(arrayList5, j10, 1);
                            ((c) this.f18930b).getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new p(11, str3, c4874j3));
                            c4874j3.f55147a.c(new Va.j(5, gVar2));
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(fVar, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseAppHostApi.delete", lVar, obj, 3);
        if (cVar == null) {
            x12.q(null);
        } else {
            final int i12 = 2;
            x12.q(new Sh.b(cVar) { // from class: Yh.f

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ i f18930b;

                {
                    this.f18930b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i12) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            final String str = (String) arrayList2.get(0);
                            final Boolean bool = (Boolean) arrayList2.get(1);
                            g gVar = new g(arrayList, j10, 0);
                            ((c) this.f18930b).getClass();
                            final C4874j c4874j = new C4874j();
                            final int i112 = 1;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: Yh.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i122 = i112;
                                    C4874j c4874j22 = c4874j;
                                    Boolean bool22 = bool;
                                    String str22 = str;
                                    switch (i122) {
                                        case 0:
                                            HashMap hashMap = c.f18910c;
                                            try {
                                                FirebaseApp e10 = FirebaseApp.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e10.a();
                                                if (e10.f32994e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean isInBackground = BackgroundDetector.getInstance().isInBackground();
                                                    if (booleanValue && isInBackground) {
                                                        e10.i(true);
                                                    } else if (!booleanValue && isInBackground) {
                                                        e10.i(false);
                                                    }
                                                }
                                                c4874j22.b(null);
                                                break;
                                            } catch (Exception e11) {
                                                c4874j22.a(e11);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = c.f18910c;
                                            try {
                                                FirebaseApp.e(str22).setDataCollectionDefaultEnabled(bool22);
                                                c4874j22.b(null);
                                                break;
                                            } catch (Exception e12) {
                                                c4874j22.a(e12);
                                            }
                                    }
                                }
                            });
                            c4874j.f55147a.c(new Va.j(5, gVar));
                            break;
                        case 1:
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = (ArrayList) obj2;
                            final String str2 = (String) arrayList4.get(0);
                            final Boolean bool2 = (Boolean) arrayList4.get(1);
                            h hVar = new h(arrayList3, j10, 0);
                            ((c) this.f18930b).getClass();
                            final C4874j c4874j2 = new C4874j();
                            final int i122 = 0;
                            FlutterFirebasePlugin.cachedThreadPool.execute(new Runnable() { // from class: Yh.a
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i1222 = i122;
                                    C4874j c4874j22 = c4874j2;
                                    Boolean bool22 = bool2;
                                    String str22 = str2;
                                    switch (i1222) {
                                        case 0:
                                            HashMap hashMap = c.f18910c;
                                            try {
                                                FirebaseApp e10 = FirebaseApp.e(str22);
                                                boolean booleanValue = bool22.booleanValue();
                                                e10.a();
                                                if (e10.f32994e.compareAndSet(!booleanValue, booleanValue)) {
                                                    boolean isInBackground = BackgroundDetector.getInstance().isInBackground();
                                                    if (booleanValue && isInBackground) {
                                                        e10.i(true);
                                                    } else if (!booleanValue && isInBackground) {
                                                        e10.i(false);
                                                    }
                                                }
                                                c4874j22.b(null);
                                                break;
                                            } catch (Exception e11) {
                                                c4874j22.a(e11);
                                                return;
                                            }
                                        default:
                                            HashMap hashMap2 = c.f18910c;
                                            try {
                                                FirebaseApp.e(str22).setDataCollectionDefaultEnabled(bool22);
                                                c4874j22.b(null);
                                                break;
                                            } catch (Exception e12) {
                                                c4874j22.a(e12);
                                            }
                                    }
                                }
                            });
                            c4874j2.f55147a.c(new Va.j(5, hVar));
                            break;
                        default:
                            ArrayList arrayList5 = new ArrayList();
                            String str3 = (String) ((ArrayList) obj2).get(0);
                            g gVar2 = new g(arrayList5, j10, 1);
                            ((c) this.f18930b).getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new p(11, str3, c4874j3));
                            c4874j3.f55147a.c(new Va.j(5, gVar2));
                            break;
                    }
                }
            });
        }
    }
}

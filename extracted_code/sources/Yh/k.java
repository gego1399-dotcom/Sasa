package Yh;

import B5.K;
import Em.X;
import Rh.J;
import T2.p;
import io.flutter.plugins.firebase.core.FlutterFirebasePlugin;
import java.util.ArrayList;
import tc.C4874j;

/* loaded from: classes.dex */
public interface k {
    static void b(Sh.f fVar, final c cVar) {
        l lVar = l.f18939a;
        Object obj = null;
        X x10 = new X(fVar, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseCoreHostApi.initializeApp", lVar, obj, 3);
        if (cVar != null) {
            final int i10 = 0;
            x10.q(new Sh.b(cVar) { // from class: Yh.j

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ k f18938b;

                {
                    this.f18938b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i10) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            String str = (String) arrayList2.get(0);
                            d dVar = (d) arrayList2.get(1);
                            h hVar = new h(arrayList, j10, 1);
                            c cVar2 = (c) this.f18938b;
                            cVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) cVar2, (Object) dVar, str, (Object) c4874j, 6));
                            c4874j.f55147a.c(new K(12, hVar));
                            break;
                        case 1:
                            J j11 = new J(6, new ArrayList(), j10, false);
                            c cVar3 = (c) this.f18938b;
                            cVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new A2.j(18, cVar3, c4874j2));
                            c4874j2.f55147a.c(new K(12, j11));
                            break;
                        default:
                            g gVar = new g(new ArrayList(), j10, 2);
                            c cVar4 = (c) this.f18938b;
                            cVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new p(10, cVar4, c4874j3));
                            c4874j3.f55147a.c(new K(12, gVar));
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(fVar, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseCoreHostApi.initializeCore", lVar, obj, 3);
        if (cVar != null) {
            final int i11 = 1;
            x11.q(new Sh.b(cVar) { // from class: Yh.j

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ k f18938b;

                {
                    this.f18938b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i11) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            String str = (String) arrayList2.get(0);
                            d dVar = (d) arrayList2.get(1);
                            h hVar = new h(arrayList, j10, 1);
                            c cVar2 = (c) this.f18938b;
                            cVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) cVar2, (Object) dVar, str, (Object) c4874j, 6));
                            c4874j.f55147a.c(new K(12, hVar));
                            break;
                        case 1:
                            J j11 = new J(6, new ArrayList(), j10, false);
                            c cVar3 = (c) this.f18938b;
                            cVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new A2.j(18, cVar3, c4874j2));
                            c4874j2.f55147a.c(new K(12, j11));
                            break;
                        default:
                            g gVar = new g(new ArrayList(), j10, 2);
                            c cVar4 = (c) this.f18938b;
                            cVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new p(10, cVar4, c4874j3));
                            c4874j3.f55147a.c(new K(12, gVar));
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(fVar, "dev.flutter.pigeon.firebase_core_platform_interface.FirebaseCoreHostApi.optionsFromResource", lVar, obj, 3);
        if (cVar == null) {
            x12.q(null);
        } else {
            final int i12 = 2;
            x12.q(new Sh.b(cVar) { // from class: Yh.j

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ k f18938b;

                {
                    this.f18938b = cVar;
                }

                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    switch (i12) {
                        case 0:
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = (ArrayList) obj2;
                            String str = (String) arrayList2.get(0);
                            d dVar = (d) arrayList2.get(1);
                            h hVar = new h(arrayList, j10, 1);
                            c cVar2 = (c) this.f18938b;
                            cVar2.getClass();
                            C4874j c4874j = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new La.e((Object) cVar2, (Object) dVar, str, (Object) c4874j, 6));
                            c4874j.f55147a.c(new K(12, hVar));
                            break;
                        case 1:
                            J j11 = new J(6, new ArrayList(), j10, false);
                            c cVar3 = (c) this.f18938b;
                            cVar3.getClass();
                            C4874j c4874j2 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new A2.j(18, cVar3, c4874j2));
                            c4874j2.f55147a.c(new K(12, j11));
                            break;
                        default:
                            g gVar = new g(new ArrayList(), j10, 2);
                            c cVar4 = (c) this.f18938b;
                            cVar4.getClass();
                            C4874j c4874j3 = new C4874j();
                            FlutterFirebasePlugin.cachedThreadPool.execute(new p(10, cVar4, c4874j3));
                            c4874j3.f55147a.c(new K(12, gVar));
                            break;
                    }
                }
            });
        }
    }
}

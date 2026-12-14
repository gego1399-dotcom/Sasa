package hi;

import Em.X;
import Gl.C;
import Rh.J;
import android.content.Context;
import android.util.Log;
import android.util.LongSparseArray;
import com.google.android.gms.internal.identity.C2111q;
import dc.C2912h0;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public class r implements Oh.b {

    /* renamed from: b, reason: collision with root package name */
    public ExecutorService f46423b;

    /* renamed from: c, reason: collision with root package name */
    public C f46424c;

    /* renamed from: a, reason: collision with root package name */
    public final LongSparseArray f46422a = new LongSparseArray();

    /* renamed from: d, reason: collision with root package name */
    public final Eh.c f46425d = new Eh.c(3);

    public static void b(Sh.f fVar, final r rVar) {
        l lVar = l.f46412a;
        X x10 = new X(fVar, "dev.flutter.pigeon.TlbAndroidVideoPlayerApi.initialize", lVar, null, 3);
        if (rVar != null) {
            final int i10 = 0;
            x10.q(new Sh.b(rVar) { // from class: hi.k

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ r f46411b;

                {
                    this.f46411b = rVar;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    Long valueOf;
                    switch (i10) {
                        case 0:
                            r rVar2 = this.f46411b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = rVar2.f46422a;
                                for (int i11 = 0; i11 < longSparseArray.size(); i11++) {
                                    ((t) longSparseArray.valueAt(i11)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = Hf.c.W(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            r rVar3 = this.f46411b;
                            ArrayList arrayList2 = new ArrayList();
                            j jVar = (j) ((ArrayList) obj).get(0);
                            try {
                                t tVar = (t) rVar3.f46422a.get(jVar.b().longValue());
                                C2912h0 c2912h0 = new C2912h0(8, false);
                                c2912h0.x(Long.valueOf(tVar.c()));
                                c2912h0.A(jVar.b());
                                i q5 = c2912h0.q();
                                tVar.g();
                                arrayList2.add(0, q5);
                            } catch (Throwable th3) {
                                arrayList2 = Hf.c.W(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            r rVar4 = this.f46411b;
                            ArrayList arrayList3 = new ArrayList();
                            i iVar = (i) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar4.f46422a.get(iVar.c().longValue())).f(iVar.b().intValue());
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = Hf.c.W(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            r rVar5 = this.f46411b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                ((t) rVar5.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).d();
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = Hf.c.W(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            r rVar6 = this.f46411b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                rVar6.f46425d.f4287b = ((C3607g) ((ArrayList) obj).get(0)).b().booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = Hf.c.W(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            r rVar7 = this.f46411b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, rVar7.a((C3605e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList6 = Hf.c.W(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            r rVar8 = this.f46411b;
                            ArrayList arrayList7 = new ArrayList();
                            j jVar2 = (j) ((ArrayList) obj).get(0);
                            try {
                                LongSparseArray longSparseArray2 = rVar8.f46422a;
                                ((t) longSparseArray2.get(jVar2.b().longValue())).b();
                                longSparseArray2.remove(jVar2.b().longValue());
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = Hf.c.W(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            r rVar9 = this.f46411b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Number number = (Number) arrayList9.get(1);
                            if (number == null) {
                                valueOf = null;
                            } else {
                                try {
                                    valueOf = Long.valueOf(number.longValue());
                                } catch (Throwable th9) {
                                    arrayList8 = Hf.c.W(th9);
                                }
                            }
                            ExecutorService executorService = rVar9.f46423b;
                            if (executorService != null && !executorService.isShutdown()) {
                                rVar9.f46423b.submit(new Ch.b(rVar9, str, valueOf, 20));
                            }
                            arrayList8.add(0, null);
                            j10.k(arrayList8);
                            break;
                        case 8:
                            r rVar10 = this.f46411b;
                            ArrayList arrayList10 = new ArrayList();
                            C3606f c3606f = (C3606f) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar10.f46422a.get(c3606f.c().longValue())).h(c3606f.b().booleanValue());
                                arrayList10.add(0, null);
                            } catch (Throwable th10) {
                                arrayList10 = Hf.c.W(th10);
                            }
                            j10.k(arrayList10);
                            break;
                        case 9:
                            r rVar11 = this.f46411b;
                            ArrayList arrayList11 = new ArrayList();
                            m mVar = (m) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar11.f46422a.get(mVar.b().longValue())).j(mVar.c().doubleValue());
                                arrayList11.add(0, null);
                            } catch (Throwable th11) {
                                arrayList11 = Hf.c.W(th11);
                            }
                            j10.k(arrayList11);
                            break;
                        case 10:
                            r rVar12 = this.f46411b;
                            ArrayList arrayList12 = new ArrayList();
                            C3608h c3608h = (C3608h) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar12.f46422a.get(c3608h.c().longValue())).i(c3608h.b().doubleValue());
                                arrayList12.add(0, null);
                            } catch (Throwable th12) {
                                arrayList12 = Hf.c.W(th12);
                            }
                            j10.k(arrayList12);
                            break;
                        default:
                            r rVar13 = this.f46411b;
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                ((t) rVar13.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).e();
                                arrayList13.add(0, null);
                            } catch (Throwable th13) {
                                arrayList13 = Hf.c.W(th13);
                            }
                            j10.k(arrayList13);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(fVar, "dev.flutter.pigeon.TlbAndroidVideoPlayerApi.create", lVar, null, 3);
        if (rVar != null) {
            final int i11 = 5;
            x11.q(new Sh.b(rVar) { // from class: hi.k

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ r f46411b;

                {
                    this.f46411b = rVar;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    Long valueOf;
                    switch (i11) {
                        case 0:
                            r rVar2 = this.f46411b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = rVar2.f46422a;
                                for (int i112 = 0; i112 < longSparseArray.size(); i112++) {
                                    ((t) longSparseArray.valueAt(i112)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = Hf.c.W(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            r rVar3 = this.f46411b;
                            ArrayList arrayList2 = new ArrayList();
                            j jVar = (j) ((ArrayList) obj).get(0);
                            try {
                                t tVar = (t) rVar3.f46422a.get(jVar.b().longValue());
                                C2912h0 c2912h0 = new C2912h0(8, false);
                                c2912h0.x(Long.valueOf(tVar.c()));
                                c2912h0.A(jVar.b());
                                i q5 = c2912h0.q();
                                tVar.g();
                                arrayList2.add(0, q5);
                            } catch (Throwable th3) {
                                arrayList2 = Hf.c.W(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            r rVar4 = this.f46411b;
                            ArrayList arrayList3 = new ArrayList();
                            i iVar = (i) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar4.f46422a.get(iVar.c().longValue())).f(iVar.b().intValue());
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = Hf.c.W(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            r rVar5 = this.f46411b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                ((t) rVar5.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).d();
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = Hf.c.W(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            r rVar6 = this.f46411b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                rVar6.f46425d.f4287b = ((C3607g) ((ArrayList) obj).get(0)).b().booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = Hf.c.W(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            r rVar7 = this.f46411b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, rVar7.a((C3605e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList6 = Hf.c.W(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            r rVar8 = this.f46411b;
                            ArrayList arrayList7 = new ArrayList();
                            j jVar2 = (j) ((ArrayList) obj).get(0);
                            try {
                                LongSparseArray longSparseArray2 = rVar8.f46422a;
                                ((t) longSparseArray2.get(jVar2.b().longValue())).b();
                                longSparseArray2.remove(jVar2.b().longValue());
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = Hf.c.W(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            r rVar9 = this.f46411b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Number number = (Number) arrayList9.get(1);
                            if (number == null) {
                                valueOf = null;
                            } else {
                                try {
                                    valueOf = Long.valueOf(number.longValue());
                                } catch (Throwable th9) {
                                    arrayList8 = Hf.c.W(th9);
                                }
                            }
                            ExecutorService executorService = rVar9.f46423b;
                            if (executorService != null && !executorService.isShutdown()) {
                                rVar9.f46423b.submit(new Ch.b(rVar9, str, valueOf, 20));
                            }
                            arrayList8.add(0, null);
                            j10.k(arrayList8);
                            break;
                        case 8:
                            r rVar10 = this.f46411b;
                            ArrayList arrayList10 = new ArrayList();
                            C3606f c3606f = (C3606f) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar10.f46422a.get(c3606f.c().longValue())).h(c3606f.b().booleanValue());
                                arrayList10.add(0, null);
                            } catch (Throwable th10) {
                                arrayList10 = Hf.c.W(th10);
                            }
                            j10.k(arrayList10);
                            break;
                        case 9:
                            r rVar11 = this.f46411b;
                            ArrayList arrayList11 = new ArrayList();
                            m mVar = (m) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar11.f46422a.get(mVar.b().longValue())).j(mVar.c().doubleValue());
                                arrayList11.add(0, null);
                            } catch (Throwable th11) {
                                arrayList11 = Hf.c.W(th11);
                            }
                            j10.k(arrayList11);
                            break;
                        case 10:
                            r rVar12 = this.f46411b;
                            ArrayList arrayList12 = new ArrayList();
                            C3608h c3608h = (C3608h) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar12.f46422a.get(c3608h.c().longValue())).i(c3608h.b().doubleValue());
                                arrayList12.add(0, null);
                            } catch (Throwable th12) {
                                arrayList12 = Hf.c.W(th12);
                            }
                            j10.k(arrayList12);
                            break;
                        default:
                            r rVar13 = this.f46411b;
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                ((t) rVar13.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).e();
                                arrayList13.add(0, null);
                            } catch (Throwable th13) {
                                arrayList13 = Hf.c.W(th13);
                            }
                            j10.k(arrayList13);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(fVar, "dev.flutter.pigeon.TlbAndroidVideoPlayerApi.dispose", lVar, null, 3);
        if (rVar != null) {
            final int i12 = 6;
            x12.q(new Sh.b(rVar) { // from class: hi.k

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ r f46411b;

                {
                    this.f46411b = rVar;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    Long valueOf;
                    switch (i12) {
                        case 0:
                            r rVar2 = this.f46411b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = rVar2.f46422a;
                                for (int i112 = 0; i112 < longSparseArray.size(); i112++) {
                                    ((t) longSparseArray.valueAt(i112)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = Hf.c.W(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            r rVar3 = this.f46411b;
                            ArrayList arrayList2 = new ArrayList();
                            j jVar = (j) ((ArrayList) obj).get(0);
                            try {
                                t tVar = (t) rVar3.f46422a.get(jVar.b().longValue());
                                C2912h0 c2912h0 = new C2912h0(8, false);
                                c2912h0.x(Long.valueOf(tVar.c()));
                                c2912h0.A(jVar.b());
                                i q5 = c2912h0.q();
                                tVar.g();
                                arrayList2.add(0, q5);
                            } catch (Throwable th3) {
                                arrayList2 = Hf.c.W(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            r rVar4 = this.f46411b;
                            ArrayList arrayList3 = new ArrayList();
                            i iVar = (i) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar4.f46422a.get(iVar.c().longValue())).f(iVar.b().intValue());
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = Hf.c.W(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            r rVar5 = this.f46411b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                ((t) rVar5.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).d();
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = Hf.c.W(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            r rVar6 = this.f46411b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                rVar6.f46425d.f4287b = ((C3607g) ((ArrayList) obj).get(0)).b().booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = Hf.c.W(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            r rVar7 = this.f46411b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, rVar7.a((C3605e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList6 = Hf.c.W(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            r rVar8 = this.f46411b;
                            ArrayList arrayList7 = new ArrayList();
                            j jVar2 = (j) ((ArrayList) obj).get(0);
                            try {
                                LongSparseArray longSparseArray2 = rVar8.f46422a;
                                ((t) longSparseArray2.get(jVar2.b().longValue())).b();
                                longSparseArray2.remove(jVar2.b().longValue());
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = Hf.c.W(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            r rVar9 = this.f46411b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Number number = (Number) arrayList9.get(1);
                            if (number == null) {
                                valueOf = null;
                            } else {
                                try {
                                    valueOf = Long.valueOf(number.longValue());
                                } catch (Throwable th9) {
                                    arrayList8 = Hf.c.W(th9);
                                }
                            }
                            ExecutorService executorService = rVar9.f46423b;
                            if (executorService != null && !executorService.isShutdown()) {
                                rVar9.f46423b.submit(new Ch.b(rVar9, str, valueOf, 20));
                            }
                            arrayList8.add(0, null);
                            j10.k(arrayList8);
                            break;
                        case 8:
                            r rVar10 = this.f46411b;
                            ArrayList arrayList10 = new ArrayList();
                            C3606f c3606f = (C3606f) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar10.f46422a.get(c3606f.c().longValue())).h(c3606f.b().booleanValue());
                                arrayList10.add(0, null);
                            } catch (Throwable th10) {
                                arrayList10 = Hf.c.W(th10);
                            }
                            j10.k(arrayList10);
                            break;
                        case 9:
                            r rVar11 = this.f46411b;
                            ArrayList arrayList11 = new ArrayList();
                            m mVar = (m) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar11.f46422a.get(mVar.b().longValue())).j(mVar.c().doubleValue());
                                arrayList11.add(0, null);
                            } catch (Throwable th11) {
                                arrayList11 = Hf.c.W(th11);
                            }
                            j10.k(arrayList11);
                            break;
                        case 10:
                            r rVar12 = this.f46411b;
                            ArrayList arrayList12 = new ArrayList();
                            C3608h c3608h = (C3608h) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar12.f46422a.get(c3608h.c().longValue())).i(c3608h.b().doubleValue());
                                arrayList12.add(0, null);
                            } catch (Throwable th12) {
                                arrayList12 = Hf.c.W(th12);
                            }
                            j10.k(arrayList12);
                            break;
                        default:
                            r rVar13 = this.f46411b;
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                ((t) rVar13.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).e();
                                arrayList13.add(0, null);
                            } catch (Throwable th13) {
                                arrayList13 = Hf.c.W(th13);
                            }
                            j10.k(arrayList13);
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(fVar, "dev.flutter.pigeon.TlbAndroidVideoPlayerApi.precache", lVar, null, 3);
        if (rVar != null) {
            final int i13 = 7;
            x13.q(new Sh.b(rVar) { // from class: hi.k

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ r f46411b;

                {
                    this.f46411b = rVar;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    Long valueOf;
                    switch (i13) {
                        case 0:
                            r rVar2 = this.f46411b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = rVar2.f46422a;
                                for (int i112 = 0; i112 < longSparseArray.size(); i112++) {
                                    ((t) longSparseArray.valueAt(i112)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = Hf.c.W(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            r rVar3 = this.f46411b;
                            ArrayList arrayList2 = new ArrayList();
                            j jVar = (j) ((ArrayList) obj).get(0);
                            try {
                                t tVar = (t) rVar3.f46422a.get(jVar.b().longValue());
                                C2912h0 c2912h0 = new C2912h0(8, false);
                                c2912h0.x(Long.valueOf(tVar.c()));
                                c2912h0.A(jVar.b());
                                i q5 = c2912h0.q();
                                tVar.g();
                                arrayList2.add(0, q5);
                            } catch (Throwable th3) {
                                arrayList2 = Hf.c.W(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            r rVar4 = this.f46411b;
                            ArrayList arrayList3 = new ArrayList();
                            i iVar = (i) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar4.f46422a.get(iVar.c().longValue())).f(iVar.b().intValue());
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = Hf.c.W(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            r rVar5 = this.f46411b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                ((t) rVar5.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).d();
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = Hf.c.W(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            r rVar6 = this.f46411b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                rVar6.f46425d.f4287b = ((C3607g) ((ArrayList) obj).get(0)).b().booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = Hf.c.W(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            r rVar7 = this.f46411b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, rVar7.a((C3605e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList6 = Hf.c.W(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            r rVar8 = this.f46411b;
                            ArrayList arrayList7 = new ArrayList();
                            j jVar2 = (j) ((ArrayList) obj).get(0);
                            try {
                                LongSparseArray longSparseArray2 = rVar8.f46422a;
                                ((t) longSparseArray2.get(jVar2.b().longValue())).b();
                                longSparseArray2.remove(jVar2.b().longValue());
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = Hf.c.W(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            r rVar9 = this.f46411b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Number number = (Number) arrayList9.get(1);
                            if (number == null) {
                                valueOf = null;
                            } else {
                                try {
                                    valueOf = Long.valueOf(number.longValue());
                                } catch (Throwable th9) {
                                    arrayList8 = Hf.c.W(th9);
                                }
                            }
                            ExecutorService executorService = rVar9.f46423b;
                            if (executorService != null && !executorService.isShutdown()) {
                                rVar9.f46423b.submit(new Ch.b(rVar9, str, valueOf, 20));
                            }
                            arrayList8.add(0, null);
                            j10.k(arrayList8);
                            break;
                        case 8:
                            r rVar10 = this.f46411b;
                            ArrayList arrayList10 = new ArrayList();
                            C3606f c3606f = (C3606f) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar10.f46422a.get(c3606f.c().longValue())).h(c3606f.b().booleanValue());
                                arrayList10.add(0, null);
                            } catch (Throwable th10) {
                                arrayList10 = Hf.c.W(th10);
                            }
                            j10.k(arrayList10);
                            break;
                        case 9:
                            r rVar11 = this.f46411b;
                            ArrayList arrayList11 = new ArrayList();
                            m mVar = (m) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar11.f46422a.get(mVar.b().longValue())).j(mVar.c().doubleValue());
                                arrayList11.add(0, null);
                            } catch (Throwable th11) {
                                arrayList11 = Hf.c.W(th11);
                            }
                            j10.k(arrayList11);
                            break;
                        case 10:
                            r rVar12 = this.f46411b;
                            ArrayList arrayList12 = new ArrayList();
                            C3608h c3608h = (C3608h) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar12.f46422a.get(c3608h.c().longValue())).i(c3608h.b().doubleValue());
                                arrayList12.add(0, null);
                            } catch (Throwable th12) {
                                arrayList12 = Hf.c.W(th12);
                            }
                            j10.k(arrayList12);
                            break;
                        default:
                            r rVar13 = this.f46411b;
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                ((t) rVar13.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).e();
                                arrayList13.add(0, null);
                            } catch (Throwable th13) {
                                arrayList13 = Hf.c.W(th13);
                            }
                            j10.k(arrayList13);
                            break;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(fVar, "dev.flutter.pigeon.TlbAndroidVideoPlayerApi.setLooping", lVar, null, 3);
        if (rVar != null) {
            final int i14 = 8;
            x14.q(new Sh.b(rVar) { // from class: hi.k

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ r f46411b;

                {
                    this.f46411b = rVar;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    Long valueOf;
                    switch (i14) {
                        case 0:
                            r rVar2 = this.f46411b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = rVar2.f46422a;
                                for (int i112 = 0; i112 < longSparseArray.size(); i112++) {
                                    ((t) longSparseArray.valueAt(i112)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = Hf.c.W(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            r rVar3 = this.f46411b;
                            ArrayList arrayList2 = new ArrayList();
                            j jVar = (j) ((ArrayList) obj).get(0);
                            try {
                                t tVar = (t) rVar3.f46422a.get(jVar.b().longValue());
                                C2912h0 c2912h0 = new C2912h0(8, false);
                                c2912h0.x(Long.valueOf(tVar.c()));
                                c2912h0.A(jVar.b());
                                i q5 = c2912h0.q();
                                tVar.g();
                                arrayList2.add(0, q5);
                            } catch (Throwable th3) {
                                arrayList2 = Hf.c.W(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            r rVar4 = this.f46411b;
                            ArrayList arrayList3 = new ArrayList();
                            i iVar = (i) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar4.f46422a.get(iVar.c().longValue())).f(iVar.b().intValue());
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = Hf.c.W(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            r rVar5 = this.f46411b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                ((t) rVar5.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).d();
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = Hf.c.W(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            r rVar6 = this.f46411b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                rVar6.f46425d.f4287b = ((C3607g) ((ArrayList) obj).get(0)).b().booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = Hf.c.W(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            r rVar7 = this.f46411b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, rVar7.a((C3605e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList6 = Hf.c.W(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            r rVar8 = this.f46411b;
                            ArrayList arrayList7 = new ArrayList();
                            j jVar2 = (j) ((ArrayList) obj).get(0);
                            try {
                                LongSparseArray longSparseArray2 = rVar8.f46422a;
                                ((t) longSparseArray2.get(jVar2.b().longValue())).b();
                                longSparseArray2.remove(jVar2.b().longValue());
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = Hf.c.W(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            r rVar9 = this.f46411b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Number number = (Number) arrayList9.get(1);
                            if (number == null) {
                                valueOf = null;
                            } else {
                                try {
                                    valueOf = Long.valueOf(number.longValue());
                                } catch (Throwable th9) {
                                    arrayList8 = Hf.c.W(th9);
                                }
                            }
                            ExecutorService executorService = rVar9.f46423b;
                            if (executorService != null && !executorService.isShutdown()) {
                                rVar9.f46423b.submit(new Ch.b(rVar9, str, valueOf, 20));
                            }
                            arrayList8.add(0, null);
                            j10.k(arrayList8);
                            break;
                        case 8:
                            r rVar10 = this.f46411b;
                            ArrayList arrayList10 = new ArrayList();
                            C3606f c3606f = (C3606f) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar10.f46422a.get(c3606f.c().longValue())).h(c3606f.b().booleanValue());
                                arrayList10.add(0, null);
                            } catch (Throwable th10) {
                                arrayList10 = Hf.c.W(th10);
                            }
                            j10.k(arrayList10);
                            break;
                        case 9:
                            r rVar11 = this.f46411b;
                            ArrayList arrayList11 = new ArrayList();
                            m mVar = (m) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar11.f46422a.get(mVar.b().longValue())).j(mVar.c().doubleValue());
                                arrayList11.add(0, null);
                            } catch (Throwable th11) {
                                arrayList11 = Hf.c.W(th11);
                            }
                            j10.k(arrayList11);
                            break;
                        case 10:
                            r rVar12 = this.f46411b;
                            ArrayList arrayList12 = new ArrayList();
                            C3608h c3608h = (C3608h) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar12.f46422a.get(c3608h.c().longValue())).i(c3608h.b().doubleValue());
                                arrayList12.add(0, null);
                            } catch (Throwable th12) {
                                arrayList12 = Hf.c.W(th12);
                            }
                            j10.k(arrayList12);
                            break;
                        default:
                            r rVar13 = this.f46411b;
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                ((t) rVar13.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).e();
                                arrayList13.add(0, null);
                            } catch (Throwable th13) {
                                arrayList13 = Hf.c.W(th13);
                            }
                            j10.k(arrayList13);
                            break;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        X x15 = new X(fVar, "dev.flutter.pigeon.TlbAndroidVideoPlayerApi.setVolume", lVar, null, 3);
        if (rVar != null) {
            final int i15 = 9;
            x15.q(new Sh.b(rVar) { // from class: hi.k

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ r f46411b;

                {
                    this.f46411b = rVar;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    Long valueOf;
                    switch (i15) {
                        case 0:
                            r rVar2 = this.f46411b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = rVar2.f46422a;
                                for (int i112 = 0; i112 < longSparseArray.size(); i112++) {
                                    ((t) longSparseArray.valueAt(i112)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = Hf.c.W(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            r rVar3 = this.f46411b;
                            ArrayList arrayList2 = new ArrayList();
                            j jVar = (j) ((ArrayList) obj).get(0);
                            try {
                                t tVar = (t) rVar3.f46422a.get(jVar.b().longValue());
                                C2912h0 c2912h0 = new C2912h0(8, false);
                                c2912h0.x(Long.valueOf(tVar.c()));
                                c2912h0.A(jVar.b());
                                i q5 = c2912h0.q();
                                tVar.g();
                                arrayList2.add(0, q5);
                            } catch (Throwable th3) {
                                arrayList2 = Hf.c.W(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            r rVar4 = this.f46411b;
                            ArrayList arrayList3 = new ArrayList();
                            i iVar = (i) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar4.f46422a.get(iVar.c().longValue())).f(iVar.b().intValue());
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = Hf.c.W(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            r rVar5 = this.f46411b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                ((t) rVar5.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).d();
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = Hf.c.W(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            r rVar6 = this.f46411b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                rVar6.f46425d.f4287b = ((C3607g) ((ArrayList) obj).get(0)).b().booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = Hf.c.W(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            r rVar7 = this.f46411b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, rVar7.a((C3605e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList6 = Hf.c.W(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            r rVar8 = this.f46411b;
                            ArrayList arrayList7 = new ArrayList();
                            j jVar2 = (j) ((ArrayList) obj).get(0);
                            try {
                                LongSparseArray longSparseArray2 = rVar8.f46422a;
                                ((t) longSparseArray2.get(jVar2.b().longValue())).b();
                                longSparseArray2.remove(jVar2.b().longValue());
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = Hf.c.W(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            r rVar9 = this.f46411b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Number number = (Number) arrayList9.get(1);
                            if (number == null) {
                                valueOf = null;
                            } else {
                                try {
                                    valueOf = Long.valueOf(number.longValue());
                                } catch (Throwable th9) {
                                    arrayList8 = Hf.c.W(th9);
                                }
                            }
                            ExecutorService executorService = rVar9.f46423b;
                            if (executorService != null && !executorService.isShutdown()) {
                                rVar9.f46423b.submit(new Ch.b(rVar9, str, valueOf, 20));
                            }
                            arrayList8.add(0, null);
                            j10.k(arrayList8);
                            break;
                        case 8:
                            r rVar10 = this.f46411b;
                            ArrayList arrayList10 = new ArrayList();
                            C3606f c3606f = (C3606f) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar10.f46422a.get(c3606f.c().longValue())).h(c3606f.b().booleanValue());
                                arrayList10.add(0, null);
                            } catch (Throwable th10) {
                                arrayList10 = Hf.c.W(th10);
                            }
                            j10.k(arrayList10);
                            break;
                        case 9:
                            r rVar11 = this.f46411b;
                            ArrayList arrayList11 = new ArrayList();
                            m mVar = (m) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar11.f46422a.get(mVar.b().longValue())).j(mVar.c().doubleValue());
                                arrayList11.add(0, null);
                            } catch (Throwable th11) {
                                arrayList11 = Hf.c.W(th11);
                            }
                            j10.k(arrayList11);
                            break;
                        case 10:
                            r rVar12 = this.f46411b;
                            ArrayList arrayList12 = new ArrayList();
                            C3608h c3608h = (C3608h) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar12.f46422a.get(c3608h.c().longValue())).i(c3608h.b().doubleValue());
                                arrayList12.add(0, null);
                            } catch (Throwable th12) {
                                arrayList12 = Hf.c.W(th12);
                            }
                            j10.k(arrayList12);
                            break;
                        default:
                            r rVar13 = this.f46411b;
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                ((t) rVar13.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).e();
                                arrayList13.add(0, null);
                            } catch (Throwable th13) {
                                arrayList13 = Hf.c.W(th13);
                            }
                            j10.k(arrayList13);
                            break;
                    }
                }
            });
        } else {
            x15.q(null);
        }
        X x16 = new X(fVar, "dev.flutter.pigeon.TlbAndroidVideoPlayerApi.setPlaybackSpeed", lVar, null, 3);
        if (rVar != null) {
            final int i16 = 10;
            x16.q(new Sh.b(rVar) { // from class: hi.k

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ r f46411b;

                {
                    this.f46411b = rVar;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    Long valueOf;
                    switch (i16) {
                        case 0:
                            r rVar2 = this.f46411b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = rVar2.f46422a;
                                for (int i112 = 0; i112 < longSparseArray.size(); i112++) {
                                    ((t) longSparseArray.valueAt(i112)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = Hf.c.W(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            r rVar3 = this.f46411b;
                            ArrayList arrayList2 = new ArrayList();
                            j jVar = (j) ((ArrayList) obj).get(0);
                            try {
                                t tVar = (t) rVar3.f46422a.get(jVar.b().longValue());
                                C2912h0 c2912h0 = new C2912h0(8, false);
                                c2912h0.x(Long.valueOf(tVar.c()));
                                c2912h0.A(jVar.b());
                                i q5 = c2912h0.q();
                                tVar.g();
                                arrayList2.add(0, q5);
                            } catch (Throwable th3) {
                                arrayList2 = Hf.c.W(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            r rVar4 = this.f46411b;
                            ArrayList arrayList3 = new ArrayList();
                            i iVar = (i) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar4.f46422a.get(iVar.c().longValue())).f(iVar.b().intValue());
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = Hf.c.W(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            r rVar5 = this.f46411b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                ((t) rVar5.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).d();
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = Hf.c.W(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            r rVar6 = this.f46411b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                rVar6.f46425d.f4287b = ((C3607g) ((ArrayList) obj).get(0)).b().booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = Hf.c.W(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            r rVar7 = this.f46411b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, rVar7.a((C3605e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList6 = Hf.c.W(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            r rVar8 = this.f46411b;
                            ArrayList arrayList7 = new ArrayList();
                            j jVar2 = (j) ((ArrayList) obj).get(0);
                            try {
                                LongSparseArray longSparseArray2 = rVar8.f46422a;
                                ((t) longSparseArray2.get(jVar2.b().longValue())).b();
                                longSparseArray2.remove(jVar2.b().longValue());
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = Hf.c.W(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            r rVar9 = this.f46411b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Number number = (Number) arrayList9.get(1);
                            if (number == null) {
                                valueOf = null;
                            } else {
                                try {
                                    valueOf = Long.valueOf(number.longValue());
                                } catch (Throwable th9) {
                                    arrayList8 = Hf.c.W(th9);
                                }
                            }
                            ExecutorService executorService = rVar9.f46423b;
                            if (executorService != null && !executorService.isShutdown()) {
                                rVar9.f46423b.submit(new Ch.b(rVar9, str, valueOf, 20));
                            }
                            arrayList8.add(0, null);
                            j10.k(arrayList8);
                            break;
                        case 8:
                            r rVar10 = this.f46411b;
                            ArrayList arrayList10 = new ArrayList();
                            C3606f c3606f = (C3606f) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar10.f46422a.get(c3606f.c().longValue())).h(c3606f.b().booleanValue());
                                arrayList10.add(0, null);
                            } catch (Throwable th10) {
                                arrayList10 = Hf.c.W(th10);
                            }
                            j10.k(arrayList10);
                            break;
                        case 9:
                            r rVar11 = this.f46411b;
                            ArrayList arrayList11 = new ArrayList();
                            m mVar = (m) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar11.f46422a.get(mVar.b().longValue())).j(mVar.c().doubleValue());
                                arrayList11.add(0, null);
                            } catch (Throwable th11) {
                                arrayList11 = Hf.c.W(th11);
                            }
                            j10.k(arrayList11);
                            break;
                        case 10:
                            r rVar12 = this.f46411b;
                            ArrayList arrayList12 = new ArrayList();
                            C3608h c3608h = (C3608h) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar12.f46422a.get(c3608h.c().longValue())).i(c3608h.b().doubleValue());
                                arrayList12.add(0, null);
                            } catch (Throwable th12) {
                                arrayList12 = Hf.c.W(th12);
                            }
                            j10.k(arrayList12);
                            break;
                        default:
                            r rVar13 = this.f46411b;
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                ((t) rVar13.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).e();
                                arrayList13.add(0, null);
                            } catch (Throwable th13) {
                                arrayList13 = Hf.c.W(th13);
                            }
                            j10.k(arrayList13);
                            break;
                    }
                }
            });
        } else {
            x16.q(null);
        }
        X x17 = new X(fVar, "dev.flutter.pigeon.TlbAndroidVideoPlayerApi.play", lVar, null, 3);
        if (rVar != null) {
            final int i17 = 11;
            x17.q(new Sh.b(rVar) { // from class: hi.k

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ r f46411b;

                {
                    this.f46411b = rVar;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    Long valueOf;
                    switch (i17) {
                        case 0:
                            r rVar2 = this.f46411b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = rVar2.f46422a;
                                for (int i112 = 0; i112 < longSparseArray.size(); i112++) {
                                    ((t) longSparseArray.valueAt(i112)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = Hf.c.W(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            r rVar3 = this.f46411b;
                            ArrayList arrayList2 = new ArrayList();
                            j jVar = (j) ((ArrayList) obj).get(0);
                            try {
                                t tVar = (t) rVar3.f46422a.get(jVar.b().longValue());
                                C2912h0 c2912h0 = new C2912h0(8, false);
                                c2912h0.x(Long.valueOf(tVar.c()));
                                c2912h0.A(jVar.b());
                                i q5 = c2912h0.q();
                                tVar.g();
                                arrayList2.add(0, q5);
                            } catch (Throwable th3) {
                                arrayList2 = Hf.c.W(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            r rVar4 = this.f46411b;
                            ArrayList arrayList3 = new ArrayList();
                            i iVar = (i) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar4.f46422a.get(iVar.c().longValue())).f(iVar.b().intValue());
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = Hf.c.W(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            r rVar5 = this.f46411b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                ((t) rVar5.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).d();
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = Hf.c.W(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            r rVar6 = this.f46411b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                rVar6.f46425d.f4287b = ((C3607g) ((ArrayList) obj).get(0)).b().booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = Hf.c.W(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            r rVar7 = this.f46411b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, rVar7.a((C3605e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList6 = Hf.c.W(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            r rVar8 = this.f46411b;
                            ArrayList arrayList7 = new ArrayList();
                            j jVar2 = (j) ((ArrayList) obj).get(0);
                            try {
                                LongSparseArray longSparseArray2 = rVar8.f46422a;
                                ((t) longSparseArray2.get(jVar2.b().longValue())).b();
                                longSparseArray2.remove(jVar2.b().longValue());
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = Hf.c.W(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            r rVar9 = this.f46411b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Number number = (Number) arrayList9.get(1);
                            if (number == null) {
                                valueOf = null;
                            } else {
                                try {
                                    valueOf = Long.valueOf(number.longValue());
                                } catch (Throwable th9) {
                                    arrayList8 = Hf.c.W(th9);
                                }
                            }
                            ExecutorService executorService = rVar9.f46423b;
                            if (executorService != null && !executorService.isShutdown()) {
                                rVar9.f46423b.submit(new Ch.b(rVar9, str, valueOf, 20));
                            }
                            arrayList8.add(0, null);
                            j10.k(arrayList8);
                            break;
                        case 8:
                            r rVar10 = this.f46411b;
                            ArrayList arrayList10 = new ArrayList();
                            C3606f c3606f = (C3606f) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar10.f46422a.get(c3606f.c().longValue())).h(c3606f.b().booleanValue());
                                arrayList10.add(0, null);
                            } catch (Throwable th10) {
                                arrayList10 = Hf.c.W(th10);
                            }
                            j10.k(arrayList10);
                            break;
                        case 9:
                            r rVar11 = this.f46411b;
                            ArrayList arrayList11 = new ArrayList();
                            m mVar = (m) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar11.f46422a.get(mVar.b().longValue())).j(mVar.c().doubleValue());
                                arrayList11.add(0, null);
                            } catch (Throwable th11) {
                                arrayList11 = Hf.c.W(th11);
                            }
                            j10.k(arrayList11);
                            break;
                        case 10:
                            r rVar12 = this.f46411b;
                            ArrayList arrayList12 = new ArrayList();
                            C3608h c3608h = (C3608h) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar12.f46422a.get(c3608h.c().longValue())).i(c3608h.b().doubleValue());
                                arrayList12.add(0, null);
                            } catch (Throwable th12) {
                                arrayList12 = Hf.c.W(th12);
                            }
                            j10.k(arrayList12);
                            break;
                        default:
                            r rVar13 = this.f46411b;
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                ((t) rVar13.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).e();
                                arrayList13.add(0, null);
                            } catch (Throwable th13) {
                                arrayList13 = Hf.c.W(th13);
                            }
                            j10.k(arrayList13);
                            break;
                    }
                }
            });
        } else {
            x17.q(null);
        }
        X x18 = new X(fVar, "dev.flutter.pigeon.TlbAndroidVideoPlayerApi.position", lVar, null, 3);
        if (rVar != null) {
            final int i18 = 1;
            x18.q(new Sh.b(rVar) { // from class: hi.k

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ r f46411b;

                {
                    this.f46411b = rVar;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    Long valueOf;
                    switch (i18) {
                        case 0:
                            r rVar2 = this.f46411b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = rVar2.f46422a;
                                for (int i112 = 0; i112 < longSparseArray.size(); i112++) {
                                    ((t) longSparseArray.valueAt(i112)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = Hf.c.W(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            r rVar3 = this.f46411b;
                            ArrayList arrayList2 = new ArrayList();
                            j jVar = (j) ((ArrayList) obj).get(0);
                            try {
                                t tVar = (t) rVar3.f46422a.get(jVar.b().longValue());
                                C2912h0 c2912h0 = new C2912h0(8, false);
                                c2912h0.x(Long.valueOf(tVar.c()));
                                c2912h0.A(jVar.b());
                                i q5 = c2912h0.q();
                                tVar.g();
                                arrayList2.add(0, q5);
                            } catch (Throwable th3) {
                                arrayList2 = Hf.c.W(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            r rVar4 = this.f46411b;
                            ArrayList arrayList3 = new ArrayList();
                            i iVar = (i) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar4.f46422a.get(iVar.c().longValue())).f(iVar.b().intValue());
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = Hf.c.W(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            r rVar5 = this.f46411b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                ((t) rVar5.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).d();
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = Hf.c.W(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            r rVar6 = this.f46411b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                rVar6.f46425d.f4287b = ((C3607g) ((ArrayList) obj).get(0)).b().booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = Hf.c.W(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            r rVar7 = this.f46411b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, rVar7.a((C3605e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList6 = Hf.c.W(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            r rVar8 = this.f46411b;
                            ArrayList arrayList7 = new ArrayList();
                            j jVar2 = (j) ((ArrayList) obj).get(0);
                            try {
                                LongSparseArray longSparseArray2 = rVar8.f46422a;
                                ((t) longSparseArray2.get(jVar2.b().longValue())).b();
                                longSparseArray2.remove(jVar2.b().longValue());
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = Hf.c.W(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            r rVar9 = this.f46411b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Number number = (Number) arrayList9.get(1);
                            if (number == null) {
                                valueOf = null;
                            } else {
                                try {
                                    valueOf = Long.valueOf(number.longValue());
                                } catch (Throwable th9) {
                                    arrayList8 = Hf.c.W(th9);
                                }
                            }
                            ExecutorService executorService = rVar9.f46423b;
                            if (executorService != null && !executorService.isShutdown()) {
                                rVar9.f46423b.submit(new Ch.b(rVar9, str, valueOf, 20));
                            }
                            arrayList8.add(0, null);
                            j10.k(arrayList8);
                            break;
                        case 8:
                            r rVar10 = this.f46411b;
                            ArrayList arrayList10 = new ArrayList();
                            C3606f c3606f = (C3606f) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar10.f46422a.get(c3606f.c().longValue())).h(c3606f.b().booleanValue());
                                arrayList10.add(0, null);
                            } catch (Throwable th10) {
                                arrayList10 = Hf.c.W(th10);
                            }
                            j10.k(arrayList10);
                            break;
                        case 9:
                            r rVar11 = this.f46411b;
                            ArrayList arrayList11 = new ArrayList();
                            m mVar = (m) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar11.f46422a.get(mVar.b().longValue())).j(mVar.c().doubleValue());
                                arrayList11.add(0, null);
                            } catch (Throwable th11) {
                                arrayList11 = Hf.c.W(th11);
                            }
                            j10.k(arrayList11);
                            break;
                        case 10:
                            r rVar12 = this.f46411b;
                            ArrayList arrayList12 = new ArrayList();
                            C3608h c3608h = (C3608h) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar12.f46422a.get(c3608h.c().longValue())).i(c3608h.b().doubleValue());
                                arrayList12.add(0, null);
                            } catch (Throwable th12) {
                                arrayList12 = Hf.c.W(th12);
                            }
                            j10.k(arrayList12);
                            break;
                        default:
                            r rVar13 = this.f46411b;
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                ((t) rVar13.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).e();
                                arrayList13.add(0, null);
                            } catch (Throwable th13) {
                                arrayList13 = Hf.c.W(th13);
                            }
                            j10.k(arrayList13);
                            break;
                    }
                }
            });
        } else {
            x18.q(null);
        }
        X x19 = new X(fVar, "dev.flutter.pigeon.TlbAndroidVideoPlayerApi.seekTo", lVar, null, 3);
        if (rVar != null) {
            final int i19 = 2;
            x19.q(new Sh.b(rVar) { // from class: hi.k

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ r f46411b;

                {
                    this.f46411b = rVar;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    Long valueOf;
                    switch (i19) {
                        case 0:
                            r rVar2 = this.f46411b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = rVar2.f46422a;
                                for (int i112 = 0; i112 < longSparseArray.size(); i112++) {
                                    ((t) longSparseArray.valueAt(i112)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = Hf.c.W(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            r rVar3 = this.f46411b;
                            ArrayList arrayList2 = new ArrayList();
                            j jVar = (j) ((ArrayList) obj).get(0);
                            try {
                                t tVar = (t) rVar3.f46422a.get(jVar.b().longValue());
                                C2912h0 c2912h0 = new C2912h0(8, false);
                                c2912h0.x(Long.valueOf(tVar.c()));
                                c2912h0.A(jVar.b());
                                i q5 = c2912h0.q();
                                tVar.g();
                                arrayList2.add(0, q5);
                            } catch (Throwable th3) {
                                arrayList2 = Hf.c.W(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            r rVar4 = this.f46411b;
                            ArrayList arrayList3 = new ArrayList();
                            i iVar = (i) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar4.f46422a.get(iVar.c().longValue())).f(iVar.b().intValue());
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = Hf.c.W(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            r rVar5 = this.f46411b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                ((t) rVar5.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).d();
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = Hf.c.W(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            r rVar6 = this.f46411b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                rVar6.f46425d.f4287b = ((C3607g) ((ArrayList) obj).get(0)).b().booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = Hf.c.W(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            r rVar7 = this.f46411b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, rVar7.a((C3605e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList6 = Hf.c.W(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            r rVar8 = this.f46411b;
                            ArrayList arrayList7 = new ArrayList();
                            j jVar2 = (j) ((ArrayList) obj).get(0);
                            try {
                                LongSparseArray longSparseArray2 = rVar8.f46422a;
                                ((t) longSparseArray2.get(jVar2.b().longValue())).b();
                                longSparseArray2.remove(jVar2.b().longValue());
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = Hf.c.W(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            r rVar9 = this.f46411b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Number number = (Number) arrayList9.get(1);
                            if (number == null) {
                                valueOf = null;
                            } else {
                                try {
                                    valueOf = Long.valueOf(number.longValue());
                                } catch (Throwable th9) {
                                    arrayList8 = Hf.c.W(th9);
                                }
                            }
                            ExecutorService executorService = rVar9.f46423b;
                            if (executorService != null && !executorService.isShutdown()) {
                                rVar9.f46423b.submit(new Ch.b(rVar9, str, valueOf, 20));
                            }
                            arrayList8.add(0, null);
                            j10.k(arrayList8);
                            break;
                        case 8:
                            r rVar10 = this.f46411b;
                            ArrayList arrayList10 = new ArrayList();
                            C3606f c3606f = (C3606f) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar10.f46422a.get(c3606f.c().longValue())).h(c3606f.b().booleanValue());
                                arrayList10.add(0, null);
                            } catch (Throwable th10) {
                                arrayList10 = Hf.c.W(th10);
                            }
                            j10.k(arrayList10);
                            break;
                        case 9:
                            r rVar11 = this.f46411b;
                            ArrayList arrayList11 = new ArrayList();
                            m mVar = (m) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar11.f46422a.get(mVar.b().longValue())).j(mVar.c().doubleValue());
                                arrayList11.add(0, null);
                            } catch (Throwable th11) {
                                arrayList11 = Hf.c.W(th11);
                            }
                            j10.k(arrayList11);
                            break;
                        case 10:
                            r rVar12 = this.f46411b;
                            ArrayList arrayList12 = new ArrayList();
                            C3608h c3608h = (C3608h) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar12.f46422a.get(c3608h.c().longValue())).i(c3608h.b().doubleValue());
                                arrayList12.add(0, null);
                            } catch (Throwable th12) {
                                arrayList12 = Hf.c.W(th12);
                            }
                            j10.k(arrayList12);
                            break;
                        default:
                            r rVar13 = this.f46411b;
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                ((t) rVar13.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).e();
                                arrayList13.add(0, null);
                            } catch (Throwable th13) {
                                arrayList13 = Hf.c.W(th13);
                            }
                            j10.k(arrayList13);
                            break;
                    }
                }
            });
        } else {
            x19.q(null);
        }
        X x20 = new X(fVar, "dev.flutter.pigeon.TlbAndroidVideoPlayerApi.pause", lVar, null, 3);
        if (rVar != null) {
            final int i20 = 3;
            x20.q(new Sh.b(rVar) { // from class: hi.k

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ r f46411b;

                {
                    this.f46411b = rVar;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    Long valueOf;
                    switch (i20) {
                        case 0:
                            r rVar2 = this.f46411b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = rVar2.f46422a;
                                for (int i112 = 0; i112 < longSparseArray.size(); i112++) {
                                    ((t) longSparseArray.valueAt(i112)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = Hf.c.W(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            r rVar3 = this.f46411b;
                            ArrayList arrayList2 = new ArrayList();
                            j jVar = (j) ((ArrayList) obj).get(0);
                            try {
                                t tVar = (t) rVar3.f46422a.get(jVar.b().longValue());
                                C2912h0 c2912h0 = new C2912h0(8, false);
                                c2912h0.x(Long.valueOf(tVar.c()));
                                c2912h0.A(jVar.b());
                                i q5 = c2912h0.q();
                                tVar.g();
                                arrayList2.add(0, q5);
                            } catch (Throwable th3) {
                                arrayList2 = Hf.c.W(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            r rVar4 = this.f46411b;
                            ArrayList arrayList3 = new ArrayList();
                            i iVar = (i) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar4.f46422a.get(iVar.c().longValue())).f(iVar.b().intValue());
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = Hf.c.W(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            r rVar5 = this.f46411b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                ((t) rVar5.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).d();
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = Hf.c.W(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            r rVar6 = this.f46411b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                rVar6.f46425d.f4287b = ((C3607g) ((ArrayList) obj).get(0)).b().booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = Hf.c.W(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            r rVar7 = this.f46411b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, rVar7.a((C3605e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList6 = Hf.c.W(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            r rVar8 = this.f46411b;
                            ArrayList arrayList7 = new ArrayList();
                            j jVar2 = (j) ((ArrayList) obj).get(0);
                            try {
                                LongSparseArray longSparseArray2 = rVar8.f46422a;
                                ((t) longSparseArray2.get(jVar2.b().longValue())).b();
                                longSparseArray2.remove(jVar2.b().longValue());
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = Hf.c.W(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            r rVar9 = this.f46411b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Number number = (Number) arrayList9.get(1);
                            if (number == null) {
                                valueOf = null;
                            } else {
                                try {
                                    valueOf = Long.valueOf(number.longValue());
                                } catch (Throwable th9) {
                                    arrayList8 = Hf.c.W(th9);
                                }
                            }
                            ExecutorService executorService = rVar9.f46423b;
                            if (executorService != null && !executorService.isShutdown()) {
                                rVar9.f46423b.submit(new Ch.b(rVar9, str, valueOf, 20));
                            }
                            arrayList8.add(0, null);
                            j10.k(arrayList8);
                            break;
                        case 8:
                            r rVar10 = this.f46411b;
                            ArrayList arrayList10 = new ArrayList();
                            C3606f c3606f = (C3606f) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar10.f46422a.get(c3606f.c().longValue())).h(c3606f.b().booleanValue());
                                arrayList10.add(0, null);
                            } catch (Throwable th10) {
                                arrayList10 = Hf.c.W(th10);
                            }
                            j10.k(arrayList10);
                            break;
                        case 9:
                            r rVar11 = this.f46411b;
                            ArrayList arrayList11 = new ArrayList();
                            m mVar = (m) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar11.f46422a.get(mVar.b().longValue())).j(mVar.c().doubleValue());
                                arrayList11.add(0, null);
                            } catch (Throwable th11) {
                                arrayList11 = Hf.c.W(th11);
                            }
                            j10.k(arrayList11);
                            break;
                        case 10:
                            r rVar12 = this.f46411b;
                            ArrayList arrayList12 = new ArrayList();
                            C3608h c3608h = (C3608h) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar12.f46422a.get(c3608h.c().longValue())).i(c3608h.b().doubleValue());
                                arrayList12.add(0, null);
                            } catch (Throwable th12) {
                                arrayList12 = Hf.c.W(th12);
                            }
                            j10.k(arrayList12);
                            break;
                        default:
                            r rVar13 = this.f46411b;
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                ((t) rVar13.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).e();
                                arrayList13.add(0, null);
                            } catch (Throwable th13) {
                                arrayList13 = Hf.c.W(th13);
                            }
                            j10.k(arrayList13);
                            break;
                    }
                }
            });
        } else {
            x20.q(null);
        }
        X x21 = new X(fVar, "dev.flutter.pigeon.TlbAndroidVideoPlayerApi.setMixWithOthers", lVar, null, 3);
        if (rVar == null) {
            x21.q(null);
        } else {
            final int i21 = 4;
            x21.q(new Sh.b(rVar) { // from class: hi.k

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ r f46411b;

                {
                    this.f46411b = rVar;
                }

                @Override // Sh.b
                public final void d(Object obj, J j10) {
                    Long valueOf;
                    switch (i21) {
                        case 0:
                            r rVar2 = this.f46411b;
                            ArrayList arrayList = new ArrayList();
                            try {
                                LongSparseArray longSparseArray = rVar2.f46422a;
                                for (int i112 = 0; i112 < longSparseArray.size(); i112++) {
                                    ((t) longSparseArray.valueAt(i112)).b();
                                }
                                longSparseArray.clear();
                                arrayList.add(0, null);
                            } catch (Throwable th2) {
                                arrayList = Hf.c.W(th2);
                            }
                            j10.k(arrayList);
                            break;
                        case 1:
                            r rVar3 = this.f46411b;
                            ArrayList arrayList2 = new ArrayList();
                            j jVar = (j) ((ArrayList) obj).get(0);
                            try {
                                t tVar = (t) rVar3.f46422a.get(jVar.b().longValue());
                                C2912h0 c2912h0 = new C2912h0(8, false);
                                c2912h0.x(Long.valueOf(tVar.c()));
                                c2912h0.A(jVar.b());
                                i q5 = c2912h0.q();
                                tVar.g();
                                arrayList2.add(0, q5);
                            } catch (Throwable th3) {
                                arrayList2 = Hf.c.W(th3);
                            }
                            j10.k(arrayList2);
                            break;
                        case 2:
                            r rVar4 = this.f46411b;
                            ArrayList arrayList3 = new ArrayList();
                            i iVar = (i) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar4.f46422a.get(iVar.c().longValue())).f(iVar.b().intValue());
                                arrayList3.add(0, null);
                            } catch (Throwable th4) {
                                arrayList3 = Hf.c.W(th4);
                            }
                            j10.k(arrayList3);
                            break;
                        case 3:
                            r rVar5 = this.f46411b;
                            ArrayList arrayList4 = new ArrayList();
                            try {
                                ((t) rVar5.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).d();
                                arrayList4.add(0, null);
                            } catch (Throwable th5) {
                                arrayList4 = Hf.c.W(th5);
                            }
                            j10.k(arrayList4);
                            break;
                        case 4:
                            r rVar6 = this.f46411b;
                            ArrayList arrayList5 = new ArrayList();
                            try {
                                rVar6.f46425d.f4287b = ((C3607g) ((ArrayList) obj).get(0)).b().booleanValue();
                                arrayList5.add(0, null);
                            } catch (Throwable th6) {
                                arrayList5 = Hf.c.W(th6);
                            }
                            j10.k(arrayList5);
                            break;
                        case 5:
                            r rVar7 = this.f46411b;
                            ArrayList arrayList6 = new ArrayList();
                            try {
                                arrayList6.add(0, rVar7.a((C3605e) ((ArrayList) obj).get(0)));
                            } catch (Throwable th7) {
                                arrayList6 = Hf.c.W(th7);
                            }
                            j10.k(arrayList6);
                            break;
                        case 6:
                            r rVar8 = this.f46411b;
                            ArrayList arrayList7 = new ArrayList();
                            j jVar2 = (j) ((ArrayList) obj).get(0);
                            try {
                                LongSparseArray longSparseArray2 = rVar8.f46422a;
                                ((t) longSparseArray2.get(jVar2.b().longValue())).b();
                                longSparseArray2.remove(jVar2.b().longValue());
                                arrayList7.add(0, null);
                            } catch (Throwable th8) {
                                arrayList7 = Hf.c.W(th8);
                            }
                            j10.k(arrayList7);
                            break;
                        case 7:
                            r rVar9 = this.f46411b;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = (ArrayList) obj;
                            String str = (String) arrayList9.get(0);
                            Number number = (Number) arrayList9.get(1);
                            if (number == null) {
                                valueOf = null;
                            } else {
                                try {
                                    valueOf = Long.valueOf(number.longValue());
                                } catch (Throwable th9) {
                                    arrayList8 = Hf.c.W(th9);
                                }
                            }
                            ExecutorService executorService = rVar9.f46423b;
                            if (executorService != null && !executorService.isShutdown()) {
                                rVar9.f46423b.submit(new Ch.b(rVar9, str, valueOf, 20));
                            }
                            arrayList8.add(0, null);
                            j10.k(arrayList8);
                            break;
                        case 8:
                            r rVar10 = this.f46411b;
                            ArrayList arrayList10 = new ArrayList();
                            C3606f c3606f = (C3606f) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar10.f46422a.get(c3606f.c().longValue())).h(c3606f.b().booleanValue());
                                arrayList10.add(0, null);
                            } catch (Throwable th10) {
                                arrayList10 = Hf.c.W(th10);
                            }
                            j10.k(arrayList10);
                            break;
                        case 9:
                            r rVar11 = this.f46411b;
                            ArrayList arrayList11 = new ArrayList();
                            m mVar = (m) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar11.f46422a.get(mVar.b().longValue())).j(mVar.c().doubleValue());
                                arrayList11.add(0, null);
                            } catch (Throwable th11) {
                                arrayList11 = Hf.c.W(th11);
                            }
                            j10.k(arrayList11);
                            break;
                        case 10:
                            r rVar12 = this.f46411b;
                            ArrayList arrayList12 = new ArrayList();
                            C3608h c3608h = (C3608h) ((ArrayList) obj).get(0);
                            try {
                                ((t) rVar12.f46422a.get(c3608h.c().longValue())).i(c3608h.b().doubleValue());
                                arrayList12.add(0, null);
                            } catch (Throwable th12) {
                                arrayList12 = Hf.c.W(th12);
                            }
                            j10.k(arrayList12);
                            break;
                        default:
                            r rVar13 = this.f46411b;
                            ArrayList arrayList13 = new ArrayList();
                            try {
                                ((t) rVar13.f46422a.get(((j) ((ArrayList) obj).get(0)).b().longValue())).e();
                                arrayList13.add(0, null);
                            } catch (Throwable th13) {
                                arrayList13 = Hf.c.W(th13);
                            }
                            j10.k(arrayList13);
                            break;
                    }
                }
            });
        }
    }

    public final j a(C3605e c3605e) {
        s b7;
        String b8;
        io.flutter.embedding.engine.renderer.g d7 = ((io.flutter.embedding.engine.renderer.i) ((io.flutter.view.p) this.f46424c.f5828f)).d();
        Sh.j jVar = new Sh.j((Sh.f) this.f46424c.f5825c, "flutter.io/videoPlayer/videoEvents" + d7.id());
        if (c3605e.b() != null) {
            if (c3605e.f() != null) {
                b8 = ((q) this.f46424c.f5827e).f46421a.c(c3605e.b(), c3605e.f());
            } else {
                b8 = ((q) this.f46424c.f5826d).f46421a.b(c3605e.b());
            }
            b7 = s.a("asset:///" + b8);
        } else if (c3605e.g().startsWith("rtsp://")) {
            b7 = s.c(c3605e.g());
        } else {
            String d8 = c3605e.d();
            int i10 = 1;
            if (d8 != null) {
                switch (d8) {
                    case "ss":
                        i10 = 2;
                        break;
                    case "hls":
                        i10 = 4;
                        break;
                    case "dash":
                        i10 = 3;
                        break;
                }
            }
            b7 = s.b(c3605e.g(), c3605e.e(), i10);
        }
        Long c2 = c3605e.c();
        Eh.c cVar = this.f46425d;
        cVar.f4288c = c2;
        cVar.f4289d = c3605e.h();
        this.f46422a.put(d7.id(), t.a((Context) this.f46424c.f5824b, C2111q.c(jVar), d7, b7, cVar));
        C2111q c2111q = new C2111q(25);
        c2111q.w(Long.valueOf(d7.id()));
        return c2111q.d();
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        Bd.o M8 = Bd.o.M();
        Context context = flutterPlugin$FlutterPluginBinding.f47276a;
        Sh.f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        Mh.d dVar = (Mh.d) M8.f1973b;
        this.f46424c = new C(context, fVar, new q(dVar), new q(dVar), flutterPlugin$FlutterPluginBinding.f47279d, 5);
        b(fVar, this);
        this.f46423b = Executors.newSingleThreadExecutor();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        if (this.f46424c == null) {
            Log.wtf("VideoPlayerPlugin", "Detached from the engine before registering to it.");
        }
        ExecutorService executorService = this.f46423b;
        if (executorService != null) {
            executorService.shutdown();
            this.f46423b = null;
        }
        C c2 = this.f46424c;
        Sh.f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        c2.getClass();
        b(fVar, null);
        this.f46424c = null;
        int i10 = 0;
        while (true) {
            LongSparseArray longSparseArray = this.f46422a;
            if (i10 >= longSparseArray.size()) {
                longSparseArray.clear();
                return;
            } else {
                ((t) longSparseArray.valueAt(i10)).b();
                i10++;
            }
        }
    }
}

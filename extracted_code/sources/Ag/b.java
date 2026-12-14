package Ag;

import A.B;
import C2.InterfaceC0214g;
import C2.InterfaceC0220m;
import E6.m;
import Ha.h;
import Ia.d;
import J2.f;
import J2.g;
import O2.e;
import O4.C0650q;
import O4.EnumC0644k;
import O4.r;
import O4.s;
import Rh.C;
import T2.w;
import T2.x;
import W7.p;
import Xh.l;
import android.content.Context;
import android.content.Intent;
import android.widget.EditText;
import c3.C1550C;
import c3.C1580y;
import c3.InterfaceC1556I;
import ci.C1628i;
import ci.H0;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.EnhancedIntentService;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.flutter.map.utils.Convert;
import com.huawei.hms.maps.model.Tile;
import com.huawei.hms.maps.model.TileProvider;
import com.incognia.internal.L8H;
import com.incognia.internal.PIe;
import com.incognia.internal.fVX;
import com.incognia.internal.toy;
import com.incognia.internal.y6;
import com.oppwa.mobile.connect.checkout.uicomponent.card.token.CardTokenUiComponentContainer;
import com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator;
import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.PropagationContext;
import io.sentry.Scope;
import io.sentry.ScopeCallback;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.v1;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import tc.InterfaceC4870f;
import v1.i;
import v1.k;
import v1.o;
import z2.Q;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements InputValidator.Watcher, h, InterfaceC0220m, k, w, InterfaceC4870f, Sh.c, InterfaceC0214g, TileProvider, y6, toy, Scope.IWithPropagationContext, Scope.IWithTransaction, ScopeCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f825a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f826b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f827c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f825a = i10;
        this.f826b = obj;
        this.f827c = obj2;
    }

    @Override // Ha.h
    public void a(File file) {
        d slave = (d) this.f826b;
        Ia.b bVar = (Ia.b) this.f827c;
        Intrinsics.d(slave, "$slave");
        Intrinsics.d(file, "file");
        slave.f7750g = bVar;
        slave.f7749f = file;
        Runnable runnable = slave.f7751h;
        if (runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // io.sentry.Scope.IWithTransaction
    public void accept(ITransaction iTransaction) {
        int i10 = this.f825a;
        Object obj = this.f827c;
        Object obj2 = this.f826b;
        switch (i10) {
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                v1 v1Var = (v1) obj2;
                IScope iScope = (IScope) obj;
                v1Var.getClass();
                if (iTransaction == v1Var) {
                    iScope.clearTransaction();
                    break;
                }
                break;
            default:
                ITransaction iTransaction2 = (ITransaction) obj2;
                IScope iScope2 = (IScope) obj;
                int i11 = ActivityLifecycleIntegration.f48086w;
                if (iTransaction == iTransaction2) {
                    iScope2.clearTransaction();
                    break;
                }
                break;
        }
    }

    @Override // com.incognia.internal.toy
    public void b(String str) {
        fVX.b((fVX) this.f826b, (Function1) this.f827c, str);
    }

    @Override // v1.k
    public Object f(i iVar) {
        Executor executor = (Executor) this.f826b;
        Function0 function0 = (Function0) this.f827c;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        r rVar = new r(atomicBoolean, 1);
        EnumC0644k enumC0644k = EnumC0644k.f11132a;
        o oVar = iVar.f56601c;
        if (oVar != null) {
            oVar.z(rVar, enumC0644k);
        }
        executor.execute(new s(atomicBoolean, iVar, function0, 1));
        return Unit.INSTANCE;
    }

    @Override // com.huawei.hms.maps.model.TileProvider
    public Tile getTile(int i10, int i11, int i12) {
        Tile lambda$toTileProvider$1;
        lambda$toTileProvider$1 = Convert.lambda$toTileProvider$1((List) this.f826b, (byte[]) this.f827c, i10, i11, i12);
        return lambda$toTileProvider$1;
    }

    @Override // C2.InterfaceC0220m
    public void invoke(Object obj) {
        J2.a aVar = (J2.a) this.f826b;
        C1580y c1580y = (C1580y) this.f827c;
        g gVar = (g) ((J2.b) obj);
        gVar.getClass();
        C1550C c1550c = aVar.f8136d;
        if (c1550c == null) {
            return;
        }
        androidx.media3.common.b bVar = c1580y.f23533c;
        bVar.getClass();
        int i10 = c1580y.f23534d;
        f fVar = gVar.f8173c;
        Q q5 = aVar.f8134b;
        c1550c.getClass();
        m mVar = new m(bVar, i10, fVar.c(q5, c1550c));
        int i11 = c1580y.f23532b;
        if (i11 != 0) {
            if (i11 == 1) {
                gVar.f8185q = mVar;
                return;
            } else if (i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                gVar.f8186r = mVar;
                return;
            }
        }
        gVar.f8184p = mVar;
    }

    @Override // Sh.c
    public void k(Object obj) {
        int i10 = this.f825a;
        Object obj2 = this.f827c;
        Object obj3 = this.f826b;
        switch (i10) {
            case 15:
                W7.h hVar = (W7.h) obj3;
                String channelName = (String) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion = Result.INSTANCE;
                    Intrinsics.d(channelName, "channelName");
                    hVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new ai.o("channel-error", B.m("Unable to establish connection on channel: '", channelName, "'."), "")))));
                    break;
                } else {
                    List list = (List) obj;
                    if (list.size() <= 1) {
                        if (list.get(0) != null) {
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type io.flutter.plugins.firebase.database.TransactionHandlerResult");
                            hVar.invoke(Result.m65boximpl(Result.m66constructorimpl((ai.r) obj4)));
                            break;
                        } else {
                            Result.Companion companion2 = Result.INSTANCE;
                            hVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new ai.o("null-error", "Flutter api returned null value for non-null return value.", "")))));
                            break;
                        }
                    } else {
                        Result.Companion companion3 = Result.INSTANCE;
                        Object obj5 = list.get(0);
                        Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.String");
                        Object obj6 = list.get(1);
                        Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                        hVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new ai.o((String) obj5, (String) obj6, (String) list.get(2))))));
                        break;
                    }
                }
            default:
                p pVar = (p) obj3;
                String channelName2 = (String) obj2;
                if (!(obj instanceof List)) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Intrinsics.d(channelName2, "channelName");
                    pVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C1628i("channel-error", B.m("Unable to establish connection on channel: '", channelName2, "'."), "")))));
                    break;
                } else {
                    List list2 = (List) obj;
                    if (list2.size() <= 1) {
                        if (list2.get(0) != null) {
                            Object obj7 = list2.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformTile");
                            pVar.invoke(Result.m65boximpl(Result.m66constructorimpl((H0) obj7)));
                            break;
                        } else {
                            Result.Companion companion5 = Result.INSTANCE;
                            pVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C1628i("null-error", "Flutter api returned null value for non-null return value.", "")))));
                            break;
                        }
                    } else {
                        Result.Companion companion6 = Result.INSTANCE;
                        Object obj8 = list2.get(0);
                        Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.String");
                        Object obj9 = list2.get(1);
                        Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.String");
                        pVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new C1628i((String) obj8, (String) obj9, (String) list2.get(2))))));
                        break;
                    }
                }
        }
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        int i10 = this.f825a;
        Object obj = this.f827c;
        Object obj2 = this.f826b;
        switch (i10) {
            case 7:
                Intrinsics.d(task, "task");
                ((l) obj2).getClass();
                l.c((Xh.c) obj, task);
                break;
            case 8:
                Intrinsics.d(task, "task");
                ((l) obj2).getClass();
                l.c((Xh.c) obj, task);
                break;
            case 9:
                Intrinsics.d(task, "task");
                ((l) obj2).getClass();
                l.b((Xh.c) obj, task);
                break;
            case 10:
                Intrinsics.d(task, "task");
                ((l) obj2).getClass();
                l.c((Xh.c) obj, task);
                break;
            case 11:
                Intrinsics.d(task, "task");
                ((l) obj2).getClass();
                l.b((Xh.c) obj, task);
                break;
            case 12:
                Intrinsics.d(task, "task");
                ((l) obj2).getClass();
                l.c((Xh.c) obj, task);
                break;
            case 13:
                Intrinsics.d(task, "task");
                ((l) obj2).getClass();
                l.c((Xh.c) obj, task);
                break;
            case 14:
                Intrinsics.d(task, "task");
                ((l) obj2).getClass();
                l.c((Xh.c) obj, task);
                break;
            case 15:
            default:
                ((EnhancedIntentService) obj2).a((Intent) obj);
                break;
            case 16:
                kotlin.jvm.internal.s sVar = (kotlin.jvm.internal.s) obj2;
                Xh.c cVar = (Xh.c) obj;
                HashMap hashMap = ai.m.f19969g;
                Intrinsics.d(task, "completedTask");
                if (!sVar.f50898a) {
                    sVar.f50898a = true;
                    if (!task.m()) {
                        Exception i11 = task.i();
                        if (i11 == null) {
                            i11 = new Exception("Unknown error setting value with priority");
                        }
                        Result.Companion companion = Result.INSTANCE;
                        cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new ai.o("firebase_database", i11.getMessage(), null)))));
                        break;
                    } else {
                        Result.Companion companion2 = Result.INSTANCE;
                        cVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    }
                }
                break;
            case 17:
                kotlin.jvm.internal.s sVar2 = (kotlin.jvm.internal.s) obj2;
                Xh.c cVar2 = (Xh.c) obj;
                HashMap hashMap2 = ai.m.f19969g;
                Intrinsics.d(task, "completedTask");
                if (!sVar2.f50898a) {
                    sVar2.f50898a = true;
                    if (!task.m()) {
                        Exception i12 = task.i();
                        if (i12 == null) {
                            i12 = new Exception("Unknown error setting priority");
                        }
                        System.out.println((Object) C.p("Firebase Database setPriority error: ", i12.getMessage()));
                        Result.Companion companion3 = Result.INSTANCE;
                        cVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(i12))));
                        break;
                    } else {
                        Result.Companion companion4 = Result.INSTANCE;
                        cVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    }
                }
                break;
            case 18:
                kotlin.jvm.internal.s sVar3 = (kotlin.jvm.internal.s) obj2;
                Xh.c cVar3 = (Xh.c) obj;
                HashMap hashMap3 = ai.m.f19969g;
                Intrinsics.d(task, "completedTask");
                if (!sVar3.f50898a) {
                    sVar3.f50898a = true;
                    if (!task.m()) {
                        Exception i13 = task.i();
                        if (i13 == null) {
                            i13 = new Exception("Unknown error setting value");
                        }
                        Result.Companion companion5 = Result.INSTANCE;
                        cVar3.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new ai.o("firebase_database", i13.getMessage(), null)))));
                        break;
                    } else {
                        Result.Companion companion6 = Result.INSTANCE;
                        cVar3.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                        break;
                    }
                }
                break;
        }
    }

    @Override // com.oppwa.mobile.connect.checkout.uicomponent.util.validator.InputValidator.Watcher
    public void onValidationResult(String str) {
        ((CardTokenUiComponentContainer) this.f826b).a((EditText) this.f827c, str);
    }

    @Override // io.sentry.ScopeCallback
    public void run(IScope iScope) {
        ActivityLifecycleIntegration activityLifecycleIntegration = (ActivityLifecycleIntegration) this.f826b;
        ITransaction iTransaction = (ITransaction) this.f827c;
        int i10 = ActivityLifecycleIntegration.f48086w;
        iScope.withTransaction(new C0650q(activityLifecycleIntegration, iScope, iTransaction, 4));
    }

    @Override // com.incognia.internal.y6
    public void b(boolean z5) {
        L8H.b((L8H) this.f826b, (PIe) this.f827c, z5);
    }

    @Override // T2.w
    public int b(Object obj) {
        Context context = (Context) this.f826b;
        androidx.media3.common.b bVar = (androidx.media3.common.b) this.f827c;
        T2.o oVar = (T2.o) obj;
        String str = oVar.f15549b;
        return ((str.equals(bVar.n) || str.equals(x.c(bVar))) && oVar.c(context, bVar, false) && oVar.d(bVar)) ? 1 : 0;
    }

    @Override // C2.InterfaceC0214g
    public void accept(Object obj) {
        e eVar = (e) this.f826b;
        ((InterfaceC1556I) obj).d(eVar.f11046a, eVar.f11047b, (C1580y) this.f827c);
    }

    @Override // io.sentry.Scope.IWithPropagationContext
    public void accept(PropagationContext propagationContext) {
        ((IScope) this.f826b).setPropagationContext((PropagationContext) this.f827c);
    }
}

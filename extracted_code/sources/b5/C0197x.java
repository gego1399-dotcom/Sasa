package B5;

import O4.C0635b;
import O4.EnumC0646m;
import P4.AbstractC0691j;
import P4.C0686e;
import P4.InterfaceC0688g;
import android.content.Context;
import android.net.ConnectivityManager;
import androidx.work.impl.WorkDatabase;
import com.braze.Braze;
import com.braze.enums.DataStoreKey;
import com.braze.managers.y0;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.c2;
import com.braze.storage.f1;
import com.braze.storage.h2;
import com.braze.storage.i1;
import com.braze.storage.m2;
import com.braze.storage.q1;
import com.braze.storage.t1;
import com.braze.storage.v2;
import com.braze.storage.x0;
import com.braze.storage.x1;
import com.deliveryhero.perseus.hits.PerseusWorker;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: B5.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0197x implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1612a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1613b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1614c;

    public /* synthetic */ C0197x(int i10, Object obj, Object obj2) {
        this.f1612a = i10;
        this.f1613b = obj;
        this.f1614c = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Unit _set_registeredPushToken_$lambda$36;
        Unit _init_$lambda$27;
        final boolean z5;
        String readBoolean$lambda$2;
        String readString$lambda$3;
        File createOrGetDataStore$lambda$7$lambda$6;
        String readInt$lambda$4;
        String readLong$lambda$5;
        String orCreateScopeForKey$lambda$3$lambda$2;
        switch (this.f1612a) {
            case 0:
                _set_registeredPushToken_$lambda$36 = Braze._set_registeredPushToken_$lambda$36((Braze) this.f1613b, (String) this.f1614c);
                return _set_registeredPushToken_$lambda$36;
            case 1:
                _init_$lambda$27 = Braze._init_$lambda$27((Braze) this.f1613b, (Context) this.f1614c);
                return _init_$lambda$27;
            case 2:
                return com.braze.events.b.a((Class) this.f1613b, (Set) this.f1614c);
            case 3:
                return com.braze.managers.n.a((com.braze.managers.n) this.f1613b, (String) this.f1614c);
            case 4:
                return com.braze.managers.r.a((com.braze.managers.r) this.f1613b, (com.braze.models.k) this.f1614c);
            case 5:
                return y0.a((List) this.f1613b, (ArrayList) this.f1614c);
            case 6:
                P4.w wVar = (P4.w) this.f1613b;
                O4.I i10 = (O4.I) this.f1614c;
                W4.u g8 = wVar.f12332c.g();
                List d7 = g8.d(PerseusWorker.PERIODIC_WORKER_NAME);
                if (d7.size() > 1) {
                    throw new UnsupportedOperationException("Can't apply UPDATE policy to the chains of work.");
                }
                W4.n nVar = (W4.n) CollectionsKt.L(d7);
                if (nVar == null) {
                    X4.a.a(new P4.p(wVar, PerseusWorker.PERIODIC_WORKER_NAME, EnumC0646m.f11136b, kotlin.collections.o.h(i10), 0));
                    Unit unit = Unit.INSTANCE;
                    return Unit.INSTANCE;
                }
                String str = nVar.f17580a;
                W4.o c2 = g8.c(str);
                if (c2 == null) {
                    throw new IllegalStateException(A.B.m("WorkSpec with ", str, ", that matches a name \"perseus_periodic_worker\", wasn't found"));
                }
                if (!c2.c()) {
                    throw new UnsupportedOperationException("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
                }
                if (nVar.f17581b == O4.J.f11084f) {
                    g8.a(str);
                    X4.a.a(new P4.p(wVar, PerseusWorker.PERIODIC_WORKER_NAME, EnumC0646m.f11136b, kotlin.collections.o.h(i10), 0));
                    Unit unit2 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                }
                final W4.o b7 = W4.o.b(i10.f11091b, nVar.f17580a, null, null, null, 0, 0L, 0, 0, 0L, 0, 33554430);
                C0686e c0686e = wVar.f12335f;
                Intrinsics.c(c0686e, "getProcessor(...)");
                final WorkDatabase workDatabase = wVar.f12332c;
                Intrinsics.c(workDatabase, "getWorkDatabase(...)");
                C0635b c0635b = wVar.f12331b;
                Intrinsics.c(c0635b, "<get-configuration>(...)");
                final List list = wVar.f12334e;
                Intrinsics.c(list, "getSchedulers(...)");
                final Set set = i10.f11092c;
                final String str2 = b7.f17583a;
                final W4.o c4 = workDatabase.g().c(str2);
                if (c4 == null) {
                    throw new IllegalArgumentException(A.B.m("Worker with ", str2, " doesn't exist"));
                }
                if (c4.f17584b.a()) {
                    O4.K[] kArr = O4.K.f11086a;
                } else {
                    if (c4.c() ^ b7.c()) {
                        StringBuilder sb2 = new StringBuilder("Can't update ");
                        sb2.append(c4.c() ? "Periodic" : "OneTime");
                        sb2.append(" Worker to ");
                        throw new UnsupportedOperationException(A.B.q(sb2, b7.c() ? "Periodic" : "OneTime", " Worker. Update operation must preserve worker's type."));
                    }
                    synchronized (c0686e.f12287k) {
                        z5 = c0686e.c(str2) != null;
                    }
                    if (!z5) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC0688g) it.next()).b(str2);
                        }
                    }
                    workDatabase.runInTransaction(new Runnable() { // from class: P4.A
                        @Override // java.lang.Runnable
                        public final void run() {
                            WorkDatabase workDatabase2 = WorkDatabase.this;
                            W4.u g9 = workDatabase2.g();
                            W4.w h6 = workDatabase2.h();
                            W4.o oVar = c4;
                            O4.J j10 = oVar.f17584b;
                            int i11 = oVar.f17593k;
                            long j11 = oVar.n;
                            int i12 = oVar.f17600t + 1;
                            int i13 = oVar.f17599s;
                            long j12 = oVar.u;
                            int i14 = oVar.f17601v;
                            W4.o oVar2 = b7;
                            W4.o b8 = W4.o.b(oVar2, null, j10, null, null, i11, j11, i13, i12, j12, i14, 29613053);
                            if (oVar2.f17601v == 1) {
                                b8.u = oVar2.u;
                                b8.f17601v++;
                            }
                            W4.o E02 = za.f.E0(list, b8);
                            g9.getClass();
                            A2.k.O(g9.f17614a, false, true, new W4.r(g9, E02, 1));
                            h6.getClass();
                            String id2 = str2;
                            Intrinsics.d(id2, "id");
                            A2.k.O(h6.f17619a, false, true, new C5.g(id2, 24));
                            h6.a(id2, set);
                            if (z5) {
                                return;
                            }
                            g9.e(-1L, id2);
                            W4.m f6 = workDatabase2.f();
                            f6.getClass();
                            A2.k.O(f6.f17578a, false, true, new C5.g(id2, 15));
                        }
                    });
                    if (!z5) {
                        AbstractC0691j.b(c0635b, workDatabase, list);
                    }
                    O4.K[] kArr2 = O4.K.f11086a;
                }
                return Unit.INSTANCE;
            case 7:
                C5.q qVar = (C5.q) this.f1613b;
                ConnectivityManager connectivityManager = (ConnectivityManager) this.f1614c;
                synchronized (S4.g.f15007b) {
                    LinkedHashMap linkedHashMap = S4.g.f15008c;
                    linkedHashMap.remove(qVar);
                    if (linkedHashMap.isEmpty()) {
                        O4.y c10 = O4.y.c();
                        int i11 = S4.l.f15021a;
                        c10.getClass();
                        connectivityManager.unregisterNetworkCallback(S4.g.f15006a);
                        S4.g.f15011f = null;
                        S4.g.f15009d = null;
                        S4.g.f15010e = false;
                    }
                }
                return Unit.INSTANCE;
            case 8:
                return com.braze.requests.d.a((com.braze.requests.d) this.f1613b, (JSONObject) this.f1614c);
            case 9:
                return com.braze.requests.d.a((com.braze.requests.d) this.f1613b, (JSONArray) this.f1614c);
            case 10:
                return com.braze.requests.d.a((com.braze.requests.d) this.f1613b, (com.braze.models.response.m) this.f1614c);
            case 11:
                readBoolean$lambda$2 = DataStoreProvider.readBoolean$lambda$2((DataStoreKey) this.f1613b, (Boolean) this.f1614c);
                return readBoolean$lambda$2;
            case 12:
                readString$lambda$3 = DataStoreProvider.readString$lambda$3((DataStoreKey) this.f1613b, (String) this.f1614c);
                return readString$lambda$3;
            case 13:
                createOrGetDataStore$lambda$7$lambda$6 = DataStoreProvider.createOrGetDataStore$lambda$7$lambda$6((DataStoreProvider) this.f1613b, (String) this.f1614c);
                return createOrGetDataStore$lambda$7$lambda$6;
            case 14:
                readInt$lambda$4 = DataStoreProvider.readInt$lambda$4((DataStoreKey) this.f1613b, (Integer) this.f1614c);
                return readInt$lambda$4;
            case 15:
                readLong$lambda$5 = DataStoreProvider.readLong$lambda$5((DataStoreKey) this.f1613b, (Long) this.f1614c);
                return readLong$lambda$5;
            case 16:
                orCreateScopeForKey$lambda$3$lambda$2 = DataStoreProvider.Companion.getOrCreateScopeForKey$lambda$3$lambda$2((String) this.f1614c, (il.d) this.f1613b);
                return orCreateScopeForKey$lambda$3$lambda$2;
            case 17:
                return c2.a((Context) this.f1613b, (c2) this.f1614c);
            case 18:
                return com.braze.storage.e.a((Context) this.f1613b, (com.braze.storage.e) this.f1614c);
            case 19:
                return f1.a((f1) this.f1613b, (Set) this.f1614c);
            case 20:
                return f1.a((f1) this.f1613b, (com.braze.models.k) this.f1614c);
            case 21:
                return h2.a((Context) this.f1613b, (h2) this.f1614c);
            case 22:
                return i1.a((Context) this.f1613b, (i1) this.f1614c);
            case 23:
                return com.braze.storage.m.a((Context) this.f1613b, (com.braze.storage.m) this.f1614c);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return m2.a((Context) this.f1613b, (m2) this.f1614c);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return q1.a((Context) this.f1613b, (q1) this.f1614c);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return t1.a((Context) this.f1613b, (t1) this.f1614c);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return v2.a((Context) this.f1613b, (v2) this.f1614c);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return x0.a((Context) this.f1613b, (x0) this.f1614c);
            default:
                return x1.a((Context) this.f1613b, (x1) this.f1614c);
        }
    }

    public /* synthetic */ C0197x(String str, il.d dVar) {
        this.f1612a = 16;
        this.f1614c = str;
        this.f1613b = dVar;
    }
}

package O4;

import C2.InterfaceC0214g;
import Rd.A0;
import android.app.Activity;
import android.content.IntentSender;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import c3.C1550C;
import c3.C1580y;
import c3.InterfaceC1556I;
import com.braze.ui.inappmessage.BrazeInAppMessageManager;
import com.braze.ui.inappmessage.IInAppMessageViewWrapper;
import com.braze.ui.inappmessage.listeners.IWebViewClientStateListener;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.review.ReviewInfo;
import com.google.firebase.messaging.FirebaseMessaging;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import de.C2959j;
import f3.C3269j;
import hd.l0;
import io.sentry.F1;
import io.sentry.IScope;
import io.sentry.ITransaction;
import io.sentry.Scope;
import io.sentry.SentryLevel;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.C3807c;
import io.sentry.android.core.RunnableC3805b;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.SentryId;
import io.sentry.util.AutoClosableReentrantLock;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import pb.C4578a;
import sb.InterfaceC4798b;
import sh.C4804a;
import tc.InterfaceC4870f;
import tc.InterfaceC4873i;
import x5.C5188d;
import z2.S;

/* renamed from: O4.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0650q implements v1.k, InterfaceC0214g, InterfaceC4873i, f3.n, Scope.IWithTransaction, F1, InterfaceC4798b, rb.f, InterfaceC4870f, IWebViewClientStateListener, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11147a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f11148b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11149c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f11150d;

    public /* synthetic */ C0650q(ActivityLifecycleIntegration activityLifecycleIntegration, WeakReference weakReference, String str) {
        this.f11147a = 5;
        this.f11148b = activityLifecycleIntegration;
        this.f11150d = weakReference;
        this.f11149c = str;
    }

    @Override // sb.InterfaceC4798b
    public Object A() {
        C4578a c4578a = (C4578a) this.f11148b;
        jb.i iVar = (jb.i) this.f11149c;
        jb.h hVar = (jb.h) this.f11150d;
        rb.h hVar2 = (rb.h) c4578a.f53952d;
        hVar2.getClass();
        gb.d dVar = iVar.f49999c;
        if (Log.isLoggable("TRuntime.".concat("SQLiteEventStore"), 3)) {
            new StringBuilder("Storing event with priority=").append(dVar);
        }
        ((Long) hVar2.c(new C0649p(hVar2, hVar, iVar))).longValue();
        c4578a.f53949a.R(iVar, 1, false);
        return null;
    }

    @Override // io.sentry.F1
    public void a(ITransaction iTransaction) {
        C3807c j10;
        ActivityLifecycleIntegration activityLifecycleIntegration = (ActivityLifecycleIntegration) this.f11148b;
        WeakReference weakReference = (WeakReference) this.f11150d;
        String str = (String) this.f11149c;
        int i10 = ActivityLifecycleIntegration.f48086w;
        Activity activity = (Activity) weakReference.get();
        if (activity == null) {
            SentryAndroidOptions sentryAndroidOptions = activityLifecycleIntegration.f48090d;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().n(SentryLevel.WARNING, "Unable to track activity frames as the Activity %s has been destroyed.", str);
                return;
            }
            return;
        }
        Ud.c cVar = activityLifecycleIntegration.f48102r;
        SentryId g8 = iTransaction.g();
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) cVar.f16228g;
        autoClosableReentrantLock.a();
        try {
            if (!cVar.p()) {
                autoClosableReentrantLock.close();
                return;
            }
            C3807c c3807c = null;
            cVar.t(new RunnableC3805b(cVar, activity, 1), null);
            C3807c c3807c2 = (C3807c) ((WeakHashMap) cVar.f16226e).remove(activity);
            if (c3807c2 != null && (j10 = cVar.j()) != null) {
                c3807c = new C3807c(j10.f48329a - c3807c2.f48329a, j10.f48330b - c3807c2.f48330b, j10.f48331c - c3807c2.f48331c);
            }
            if (c3807c != null) {
                int i11 = c3807c.f48331c;
                int i12 = c3807c.f48330b;
                int i13 = c3807c.f48329a;
                if (i13 != 0 || i12 != 0 || i11 != 0) {
                    io.sentry.protocol.j jVar = new io.sentry.protocol.j("none", Integer.valueOf(i13));
                    io.sentry.protocol.j jVar2 = new io.sentry.protocol.j("none", Integer.valueOf(i12));
                    io.sentry.protocol.j jVar3 = new io.sentry.protocol.j("none", Integer.valueOf(i11));
                    HashMap hashMap = new HashMap();
                    hashMap.put("frames_total", jVar);
                    hashMap.put("frames_slow", jVar2);
                    hashMap.put("frames_frozen", jVar3);
                    ((ConcurrentHashMap) cVar.f16225d).put(g8, hashMap);
                    autoClosableReentrantLock.close();
                    return;
                }
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.Scope.IWithTransaction
    public void accept(ITransaction iTransaction) {
        int i10 = this.f11147a;
        Object obj = this.f11150d;
        Object obj2 = this.f11149c;
        Object obj3 = this.f11148b;
        switch (i10) {
            case 4:
                ActivityLifecycleIntegration activityLifecycleIntegration = (ActivityLifecycleIntegration) obj3;
                IScope iScope = (IScope) obj2;
                ITransaction iTransaction2 = (ITransaction) obj;
                if (iTransaction != null) {
                    SentryAndroidOptions sentryAndroidOptions = activityLifecycleIntegration.f48090d;
                    if (sentryAndroidOptions != null) {
                        sentryAndroidOptions.getLogger().n(SentryLevel.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", iTransaction2.getName());
                        break;
                    }
                } else {
                    int i11 = ActivityLifecycleIntegration.f48086w;
                    iScope.setTransaction(iTransaction2);
                    break;
                }
                break;
            default:
                io.sentry.android.core.internal.gestures.g gVar = (io.sentry.android.core.internal.gestures.g) obj3;
                IScope iScope2 = (IScope) obj2;
                ITransaction iTransaction3 = (ITransaction) obj;
                if (iTransaction != null) {
                    gVar.f48437c.getLogger().n(SentryLevel.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", iTransaction3.getName());
                    break;
                } else {
                    iScope2.setTransaction(iTransaction3);
                    break;
                }
        }
    }

    /* JADX WARN: Finally extract failed */
    @Override // rb.f
    public Object apply(Object obj) {
        rb.h hVar;
        int i10;
        int i11 = this.f11147a;
        int i12 = 6;
        int i13 = 5;
        int i14 = 4;
        int i15 = 3;
        Object obj2 = this.f11150d;
        Object obj3 = this.f11149c;
        int i16 = 0;
        int i17 = 1;
        int i18 = 2;
        rb.h hVar2 = (rb.h) this.f11148b;
        switch (i11) {
            case 10:
                ArrayList arrayList = (ArrayList) obj3;
                jb.i iVar = (jb.i) obj2;
                Cursor cursor = (Cursor) obj;
                while (cursor.moveToNext()) {
                    long j10 = cursor.getLong(i16);
                    int i19 = cursor.getInt(7) != 0 ? i17 : i16;
                    C2.G g8 = new C2.G();
                    g8.f2271f = new HashMap();
                    String string = cursor.getString(i17);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    g8.f2266a = string;
                    g8.f2269d = Long.valueOf(cursor.getLong(i18));
                    g8.f2270e = Long.valueOf(cursor.getLong(i15));
                    if (i19 != 0) {
                        String string2 = cursor.getString(i14);
                        g8.f2268c = new jb.l(string2 == null ? rb.h.f54597f : new gb.c(string2), cursor.getBlob(5));
                        hVar = hVar2;
                        i10 = i16;
                    } else {
                        String string3 = cursor.getString(i14);
                        gb.c cVar = string3 == null ? rb.h.f54597f : new gb.c(string3);
                        Cursor query = hVar2.a().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, null, null, "sequence_num");
                        try {
                            Cursor cursor2 = query;
                            ArrayList arrayList2 = new ArrayList();
                            int i20 = i16;
                            while (cursor2.moveToNext()) {
                                byte[] blob = cursor2.getBlob(i16);
                                arrayList2.add(blob);
                                i20 += blob.length;
                            }
                            byte[] bArr = new byte[i20];
                            int i21 = i16;
                            int i22 = i21;
                            while (i21 < arrayList2.size()) {
                                byte[] bArr2 = (byte[]) arrayList2.get(i21);
                                rb.h hVar3 = hVar2;
                                System.arraycopy(bArr2, 0, bArr, i22, bArr2.length);
                                i22 += bArr2.length;
                                i21++;
                                hVar2 = hVar3;
                            }
                            hVar = hVar2;
                            i10 = 0;
                            query.close();
                            g8.f2268c = new jb.l(cVar, bArr);
                        } catch (Throwable th2) {
                            query.close();
                            throw th2;
                        }
                    }
                    if (!cursor.isNull(6)) {
                        g8.f2267b = Integer.valueOf(cursor.getInt(6));
                    }
                    if (!cursor.isNull(8)) {
                        g8.f2272g = Integer.valueOf(cursor.getInt(8));
                    }
                    if (!cursor.isNull(9)) {
                        g8.f2273h = cursor.getString(9);
                    }
                    if (!cursor.isNull(10)) {
                        g8.f2274i = cursor.getBlob(10);
                    }
                    if (!cursor.isNull(11)) {
                        g8.f2275j = cursor.getBlob(11);
                    }
                    arrayList.add(new rb.b(j10, iVar, g8.b()));
                    i16 = i10;
                    hVar2 = hVar;
                    i14 = 4;
                    i15 = 3;
                    i17 = 1;
                    i18 = 2;
                }
                return null;
            default:
                HashMap hashMap = (HashMap) obj3;
                C2959j c2959j = (C2959j) obj2;
                ArrayList arrayList3 = (ArrayList) c2959j.f42406e;
                Cursor cursor3 = (Cursor) obj;
                hVar2.getClass();
                while (cursor3.moveToNext()) {
                    String string4 = cursor3.getString(0);
                    int i23 = cursor3.getInt(1);
                    mb.c cVar2 = mb.c.REASON_UNKNOWN;
                    if (i23 != 0) {
                        if (i23 == 1) {
                            cVar2 = mb.c.MESSAGE_TOO_OLD;
                        } else if (i23 == 2) {
                            cVar2 = mb.c.CACHE_FULL;
                        } else if (i23 == 3) {
                            cVar2 = mb.c.PAYLOAD_TOO_BIG;
                        } else if (i23 == 4) {
                            cVar2 = mb.c.MAX_RETRIES_REACHED;
                        } else if (i23 == i13) {
                            cVar2 = mb.c.INVALID_PAYLOD;
                        } else if (i23 == i12) {
                            cVar2 = mb.c.SERVER_ERROR;
                        } else {
                            A0.p("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i23));
                        }
                    }
                    long j11 = cursor3.getLong(2);
                    if (!hashMap.containsKey(string4)) {
                        hashMap.put(string4, new ArrayList());
                    }
                    ((List) hashMap.get(string4)).add(new mb.d(j11, cVar2));
                    i12 = 6;
                    i13 = 5;
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    int i24 = mb.e.f51767c;
                    new ArrayList();
                    arrayList3.add(new mb.e((String) entry.getKey(), Collections.unmodifiableList((List) entry.getValue())));
                }
                long a2 = hVar2.f54599b.a();
                SQLiteDatabase a10 = hVar2.a();
                a10.beginTransaction();
                try {
                    mb.g gVar = (mb.g) rb.h.h(a10.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new Ih.h(a2));
                    a10.setTransactionSuccessful();
                    a10.endTransaction();
                    c2959j.f42403b = gVar;
                    c2959j.f42404c = new mb.b(new mb.f(hVar2.a().compileStatement("PRAGMA page_size").simpleQueryForLong() * hVar2.a().compileStatement("PRAGMA page_count").simpleQueryForLong(), rb.a.f54584f.f54585a));
                    c2959j.f42405d = (String) hVar2.f54602e.get();
                    return new mb.a((mb.g) c2959j.f42403b, Collections.unmodifiableList(arrayList3), (mb.b) c2959j.f42404c, (String) c2959j.f42405d);
                } catch (Throwable th3) {
                    a10.endTransaction();
                    throw th3;
                }
        }
    }

    public void b() {
        BrazeInAppMessageManager.displayInAppMessage$lambda$51((IInAppMessageViewWrapper) this.f11148b, (BrazeInAppMessageManager) this.f11149c, (Activity) this.f11150d);
    }

    @Override // f3.n
    public l0 c(int i10, S s6, int[] iArr) {
        C3269j c3269j = (C3269j) this.f11148b;
        String str = (String) this.f11149c;
        String str2 = (String) this.f11150d;
        hd.E z5 = hd.J.z();
        for (int i11 = 0; i11 < s6.f58807a; i11++) {
            z5.b(new f3.m(i10, s6, i11, c3269j, iArr[i11], str, str2));
        }
        return z5.g();
    }

    @Override // v1.k
    public Object f(v1.i iVar) {
        Executor executor = (Executor) this.f11148b;
        String str = (String) this.f11149c;
        Function0 function0 = (Function0) this.f11150d;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        r rVar = new r(atomicBoolean, 0);
        EnumC0644k enumC0644k = EnumC0644k.f11132a;
        v1.o oVar = iVar.f56601c;
        if (oVar != null) {
            oVar.z(rVar, enumC0644k);
        }
        executor.execute(new s(atomicBoolean, iVar, function0, 0));
        return str;
    }

    @Override // tc.InterfaceC4870f
    public void onComplete(Task task) {
        C4804a c4804a = (C4804a) this.f11148b;
        io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) this.f11149c;
        com.google.android.play.core.review.b bVar = (com.google.android.play.core.review.b) this.f11150d;
        if (!task.m()) {
            Log.w("InAppReviewPlugin", "onComplete: Unsuccessfully requested review flow");
            aVar.error(UiComponentContainer.RESULT_ERROR, "In-App Review API unavailable", null);
        } else {
            ReviewInfo reviewInfo = (ReviewInfo) task.j();
            if (c4804a.a(aVar)) {
                return;
            }
            bVar.a(c4804a.f54888c, reviewInfo).c(new Rh.p(aVar, 2));
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        C5188d c5188d = (C5188d) this.f11148b;
        Activity activity = (Activity) this.f11149c;
        w5.a aVar = (w5.a) this.f11150d;
        if (!(exc instanceof Fb.i)) {
            if (((Fb.c) exc).f5104a.f28743a == 8502) {
                c5188d.h(c5188d.f57410f);
                return;
            } else {
                aVar.onError(3);
                return;
            }
        }
        if (activity == null) {
            aVar.onError(3);
            return;
        }
        Status status = ((Fb.i) exc).f5104a;
        if (status.f28743a != 6) {
            aVar.onError(3);
            return;
        }
        try {
            status.R(activity, c5188d.f57409e);
        } catch (IntentSender.SendIntentException unused) {
            aVar.onError(3);
        }
    }

    @Override // tc.InterfaceC4873i
    public Task r(Object obj) {
        Task lambda$blockingGetToken$13;
        lambda$blockingGetToken$13 = ((FirebaseMessaging) this.f11148b).lambda$blockingGetToken$13((String) this.f11149c, (com.google.firebase.messaging.x) this.f11150d, (String) obj);
        return lambda$blockingGetToken$13;
    }

    public /* synthetic */ C0650q(Object obj, Object obj2, Object obj3, int i10) {
        this.f11147a = i10;
        this.f11148b = obj;
        this.f11149c = obj2;
        this.f11150d = obj3;
    }

    @Override // C2.InterfaceC0214g
    public void accept(Object obj) {
        O2.e eVar = (O2.e) this.f11148b;
        ((InterfaceC1556I) obj).e(eVar.f11046a, (C1550C) this.f11149c, (C1580y) this.f11150d);
    }
}

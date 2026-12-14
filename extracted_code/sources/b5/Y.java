package B5;

import He.C0436q;
import He.k0;
import P4.AbstractC0691j;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.lifecycle.n0;
import androidx.work.impl.WorkDatabase;
import com.braze.BrazeUser;
import com.braze.enums.DelayedInitializationAnalyticsBehavior;
import com.braze.enums.DeviceKey;
import com.braze.enums.NotificationSubscriptionType;
import com.braze.managers.h0;
import com.braze.managers.l0;
import com.braze.storage.b2;
import com.braze.storage.d1;
import com.braze.storage.u0;
import com.braze.storage.w2;
import com.deliveryhero.perseus.PerseusApp;
import com.deliveryhero.perseus.PerseusEvent;
import com.deliveryhero.perseus.data.local.SharedPreferencesLocalStorage;
import com.deliveryhero.perseus.data.local.db.TrackingDatabase_Impl;
import com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao_Impl;
import com.google.android.gms.tasks.Task;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import e.C3075A;
import e.C3077C;
import eh.AbstractC3214b;
import eh.C3216d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final /* synthetic */ class Y implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1540a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1541b;

    public /* synthetic */ Y(int i10, Object obj) {
        this.f1540a = i10;
        this.f1541b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String pushNotificationSubscriptionType$lambda$26;
        Unit storeEventForPublishing$lambda$0;
        SharedPreferences sharedPreferences_delegate$lambda$0;
        CachedHitEventsDao_Impl _cachedHitEventsDao$lambda$0;
        int i10 = this.f1540a;
        Object obj = null;
        Object obj2 = this.f1541b;
        switch (i10) {
            case 0:
                pushNotificationSubscriptionType$lambda$26 = BrazeUser.setPushNotificationSubscriptionType$lambda$26((NotificationSubscriptionType) obj2);
                return pushNotificationSubscriptionType$lambda$26;
            case 1:
                return com.braze.dispatch.g.a((b2) obj2);
            case 2:
                ((k0) obj2).getClass();
                UUID randomUUID = UUID.randomUUID();
                Intrinsics.c(randomUUID, "randomUUID(...)");
                String uuid = randomUUID.toString();
                Intrinsics.c(uuid, "toString(...)");
                return uuid;
            case 3:
                return com.braze.events.a.a((com.braze.events.e) obj2);
            case 4:
                return h0.a((List) obj2);
            case 5:
                return h0.a((Set) obj2);
            case 6:
                return l0.a((Task) obj2);
            case 7:
                return com.braze.managers.r.b((com.braze.managers.r) obj2);
            case 8:
                return com.braze.managers.w.a((com.braze.managers.w) obj2);
            case 9:
                P4.p pVar = (P4.p) obj2;
                pVar.getClass();
                X4.a.a(pVar);
                return Unit.INSTANCE;
            case 10:
                P4.w wVar = (P4.w) obj2;
                WorkDatabase workDatabase = wVar.f12332c;
                Context context = wVar.f12330a;
                String str = R4.d.f13749f;
                if (Build.VERSION.SDK_INT >= 34) {
                    R4.b.b(context).cancelAll();
                }
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                ArrayList e10 = R4.d.e(context, jobScheduler);
                if (e10 != null && !e10.isEmpty()) {
                    Iterator it = e10.iterator();
                    while (it.hasNext()) {
                        R4.d.a(jobScheduler, ((JobInfo) it.next()).getId());
                    }
                }
                ((Number) A2.k.O(workDatabase.g().f17614a, false, true, new C0436q(7))).intValue();
                AbstractC0691j.b(wVar.f12331b, workDatabase, wVar.f12334e);
                return Unit.INSTANCE;
            case 11:
                return com.braze.models.outgoing.g.a((DeviceKey) obj2);
            case 12:
                return com.braze.requests.b.c((com.braze.requests.b) obj2);
            case 13:
                return androidx.lifecycle.Z.e((n0) obj2);
            case 14:
                ((Runnable) obj2).run();
                return Unit.INSTANCE;
            case 15:
                return ((Callable) obj2).call();
            case 16:
                return d1.a((Map.Entry) obj2);
            case 17:
                return u0.a((DelayedInitializationAnalyticsBehavior) obj2);
            case 18:
                return w2.a((w2) obj2);
            case 19:
                storeEventForPublishing$lambda$0 = PerseusApp.storeEventForPublishing$lambda$0((PerseusEvent) obj2);
                return storeEventForPublishing$lambda$0;
            case 20:
                sharedPreferences_delegate$lambda$0 = SharedPreferencesLocalStorage.sharedPreferences_delegate$lambda$0((SharedPreferencesLocalStorage) obj2);
                return sharedPreferences_delegate$lambda$0;
            case 21:
                _cachedHitEventsDao$lambda$0 = TrackingDatabase_Impl._cachedHitEventsDao$lambda$0((TrackingDatabase_Impl) obj2);
                return _cachedHitEventsDao$lambda$0;
            case 22:
                return (dh.g) dl.J.y(Aj.l.f841a, new Mg.k((dh.i) obj2, null == true ? 1 : 0, 4));
            case 23:
                return new C3075A((C3077C) obj2);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                C3216d c3216d = (C3216d) obj2;
                SharedPreferences sharedPreferences = c3216d.f44098b.f44095a;
                Iterator it2 = AbstractC3214b.a(c3216d.f44097a.f6491b).iterator();
                if (it2.hasNext()) {
                    obj = it2.next();
                    if (it2.hasNext()) {
                        long j10 = ((eh.g) obj).f44116a;
                        do {
                            Object next = it2.next();
                            long j11 = ((eh.g) next).f44116a;
                            if (j10 < j11) {
                                obj = next;
                                j10 = j11;
                            }
                        } while (it2.hasNext());
                    }
                }
                eh.g gVar = (eh.g) obj;
                if (gVar != null) {
                    long j12 = gVar.f44116a;
                    if (j12 >= ((Number) c3216d.f44099c.invoke()).longValue() - C3216d.f44096f && j12 > sharedPreferences.getLong("last_reported_anr_timestamp_ms", 0L)) {
                        c3216d.f44101e.invoke(0L, gVar.f44118c, "main", Boolean.valueOf(gVar.f44117b));
                        sharedPreferences.edit().putLong("last_reported_anr_timestamp_ms", j12).commit();
                    }
                }
                return Unit.INSTANCE;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return com.braze.triggers.managers.f.a((LinkedHashMap) obj2);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return com.braze.triggers.managers.f.a((com.braze.triggers.actions.g) obj2);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return com.braze.triggers.managers.f.e((com.braze.triggers.actions.h) obj2);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return com.braze.triggers.managers.h.b((Map) obj2);
            default:
                return com.braze.triggers.utils.c.b((JSONArray) obj2);
        }
    }
}

package com.deliveryhero.perseus.logger;

import Bj.h;
import Cj.e;
import Cj.i;
import android.util.Log;
import com.deliveryhero.perseus.PerseusApp;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.deliveryhero.perseus.core.config.PerseusConfigProvider;
import com.deliveryhero.perseus.core.session.AppSessionManager;
import com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStore;
import com.deliveryhero.perseus.data.local.PerseusHitsLocalDataStore;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStore;
import com.deliveryhero.perseus.data.local.db.entity.DatabaseEventInfoMetadata;
import com.deliveryhero.perseus.di.CoreModule;
import com.deliveryhero.perseus.di.a;
import com.deliveryhero.perseus.logging.DatabaseInformationLogger;
import com.deliveryhero.perseus.logging.types.BackLogInfoRequest;
import com.google.gson.j;
import com.huawei.hms.push.constant.RemoteMessageConst;
import dl.G;
import dl.J;
import il.d;
import io.sentry.SentryEvent;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.t;
import kotlin.collections.y;
import kotlin.collections.z;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0014\u001a\u001a\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00110\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001e\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ$\u0010 \u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0013H\u0086@¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0014\u0010(\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R#\u00100\u001a\n +*\u0004\u0018\u00010*0*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R$\u00102\u001a\u0004\u0018\u0001018\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00068"}, d2 = {"Lcom/deliveryhero/perseus/logger/DatabaseInfoLogger;", "", "Lcom/deliveryhero/perseus/core/session/AppSessionManager;", "sessionManager", "Lcom/deliveryhero/perseus/data/local/PerseusUserLocalDataStore;", "userLocalDataStore", "Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;", "configLocalDataStore", "Lcom/deliveryhero/perseus/data/local/PerseusHitsLocalDataStore;", "hitsLocalDataStore", "Lcom/deliveryhero/perseus/logger/PerseusLogger;", SentryEvent.JsonKeys.LOGGER, "<init>", "(Lcom/deliveryhero/perseus/core/session/AppSessionManager;Lcom/deliveryhero/perseus/data/local/PerseusUserLocalDataStore;Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;Lcom/deliveryhero/perseus/data/local/PerseusHitsLocalDataStore;Lcom/deliveryhero/perseus/logger/PerseusLogger;)V", "", "Lcom/deliveryhero/perseus/data/local/db/entity/DatabaseEventInfoMetadata;", "backlogMetadata", "", "", "", "getParsedBacklogMetadata", "(Ljava/util/List;)Ljava/util/Map;", "Lcom/deliveryhero/perseus/logging/types/BackLogInfoRequest;", "infoRequest", "", "logLocal", "(Lcom/deliveryhero/perseus/logging/types/BackLogInfoRequest;)V", "numberOfDeletedStaleEvents", "Ljava/util/Calendar;", "clock", "logBacklogInfo", "(Ljava/lang/Integer;Ljava/util/Calendar;)V", "createBacklogInfoRequest", "(Ljava/util/Calendar;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/deliveryhero/perseus/core/session/AppSessionManager;", "Lcom/deliveryhero/perseus/data/local/PerseusUserLocalDataStore;", "Lcom/deliveryhero/perseus/data/local/PerseusConfigLocalDataStore;", "Lcom/deliveryhero/perseus/data/local/PerseusHitsLocalDataStore;", "Lcom/deliveryhero/perseus/logger/PerseusLogger;", "Ldl/G;", "scope", "Ldl/G;", "Lcom/google/gson/i;", "kotlin.jvm.PlatformType", "gson$delegate", "Lkotlin/Lazy;", "getGson", "()Lcom/google/gson/i;", "gson", "Lcom/deliveryhero/perseus/logging/DatabaseInformationLogger;", "databaseLogger", "Lcom/deliveryhero/perseus/logging/DatabaseInformationLogger;", "getDatabaseLogger$perseus_release", "()Lcom/deliveryhero/perseus/logging/DatabaseInformationLogger;", "setDatabaseLogger$perseus_release", "(Lcom/deliveryhero/perseus/logging/DatabaseInformationLogger;)V", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DatabaseInfoLogger {
    private final PerseusConfigLocalDataStore configLocalDataStore;
    private volatile DatabaseInformationLogger databaseLogger;

    /* renamed from: gson$delegate, reason: from kotlin metadata */
    private final Lazy gson;
    private final PerseusHitsLocalDataStore hitsLocalDataStore;
    private final PerseusLogger logger;
    private final G scope;
    private final AppSessionManager sessionManager;
    private final PerseusUserLocalDataStore userLocalDataStore;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
    @e(c = "com.deliveryhero.perseus.logger.DatabaseInfoLogger$1", f = "DatabaseInfoLogger.kt", l = {39}, m = "invokeSuspend", v = 1)
    /* renamed from: com.deliveryhero.perseus.logger.DatabaseInfoLogger$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements Function2 {
        Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // Cj.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DatabaseInfoLogger.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(G g8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // Cj.a
        public final Object invokeSuspend(Object obj) {
            DatabaseInfoLogger databaseInfoLogger;
            Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.a(obj);
                    DatabaseInfoLogger databaseInfoLogger2 = DatabaseInfoLogger.this;
                    PerseusConfigProvider perseusConfigProvider = CoreModule.INSTANCE.getPerseusConfigProvider();
                    this.L$0 = databaseInfoLogger2;
                    this.label = 1;
                    Object config = perseusConfigProvider.getConfig(this);
                    if (config == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    databaseInfoLogger = databaseInfoLogger2;
                    obj = config;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    databaseInfoLogger = (DatabaseInfoLogger) this.L$0;
                    ResultKt.a(obj);
                }
                databaseInfoLogger.setDatabaseLogger$perseus_release(new DatabaseInformationLogger(((PerseusParamsConfig) obj).getDefaultEndpoint$perseus_release(), PerseusApp.INSTANCE.getInterceptors$perseus_release(), null, 4, null));
            } catch (NoClassDefFoundError unused) {
                Log.w("perseus", "no logging library is detected. revert to no-op.");
            }
            return Unit.INSTANCE;
        }
    }

    public DatabaseInfoLogger(AppSessionManager sessionManager, PerseusUserLocalDataStore userLocalDataStore, PerseusConfigLocalDataStore configLocalDataStore, PerseusHitsLocalDataStore hitsLocalDataStore, PerseusLogger logger) {
        Intrinsics.d(sessionManager, "sessionManager");
        Intrinsics.d(userLocalDataStore, "userLocalDataStore");
        Intrinsics.d(configLocalDataStore, "configLocalDataStore");
        Intrinsics.d(hitsLocalDataStore, "hitsLocalDataStore");
        Intrinsics.d(logger, "logger");
        this.sessionManager = sessionManager;
        this.userLocalDataStore = userLocalDataStore;
        this.configLocalDataStore = configLocalDataStore;
        this.hitsLocalDataStore = hitsLocalDataStore;
        this.logger = logger;
        d b7 = J.b(CoreModule.INSTANCE.getScheduler().plus(J.d()));
        this.scope = b7;
        this.gson = LazyKt.lazy(new a(6));
        J.x(b7, null, null, new AnonymousClass1(null), 3);
    }

    public static /* synthetic */ Object createBacklogInfoRequest$default(DatabaseInfoLogger databaseInfoLogger, Calendar calendar, Integer num, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            num = null;
        }
        return databaseInfoLogger.createBacklogInfoRequest(calendar, num, continuation);
    }

    private final com.google.gson.i getGson() {
        return (com.google.gson.i) this.gson.getValue();
    }

    private final Map<String, Map<String, Integer>> getParsedBacklogMetadata(List<DatabaseEventInfoMetadata> backlogMetadata) {
        if (backlogMetadata.isEmpty()) {
            return t.f50853a;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : backlogMetadata) {
            String eventAction = ((DatabaseEventInfoMetadata) obj).getEventAction();
            Object obj2 = linkedHashMap.get(eventAction);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(eventAction, obj2);
            }
            ((List) obj2).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(z.l(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            Iterator it = list.iterator();
            int i10 = 0;
            int i11 = 0;
            while (it.hasNext()) {
                i11 += ((DatabaseEventInfoMetadata) it.next()).getTotalEventCount();
            }
            DatabaseEventInfoMetadata databaseEventInfoMetadata = (DatabaseEventInfoMetadata) CollectionsKt.L(list);
            if (databaseEventInfoMetadata != null) {
                i10 = databaseEventInfoMetadata.getPriority();
            }
            linkedHashMap2.put(key, y.q(new Pair("total_event_count", Integer.valueOf(i11)), new Pair(RemoteMessageConst.Notification.PRIORITY, Integer.valueOf(i10))));
        }
        return linkedHashMap2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.google.gson.i gson_delegate$lambda$0() {
        j jVar = new j();
        jVar.f33338l = true;
        return jVar.a();
    }

    public static /* synthetic */ void logBacklogInfo$default(DatabaseInfoLogger databaseInfoLogger, Integer num, Calendar calendar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            calendar = Calendar.getInstance();
            Intrinsics.c(calendar, "getInstance(...)");
        }
        databaseInfoLogger.logBacklogInfo(num, calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logLocal(BackLogInfoRequest infoRequest) {
        Map q5 = y.q(new Pair("infoRequest", infoRequest), new Pair("enhancedBacklogMetadata", infoRequest.getBacklogMetadata()));
        PerseusLogger perseusLogger = this.logger;
        String h6 = getGson().h(q5);
        Intrinsics.c(h6, "toJson(...)");
        PerseusLogger.i$default(perseusLogger, h6, null, false, 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createBacklogInfoRequest(java.util.Calendar r34, java.lang.Integer r35, kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.logging.types.BackLogInfoRequest> r36) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.logger.DatabaseInfoLogger.createBacklogInfoRequest(java.util.Calendar, java.lang.Integer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: getDatabaseLogger$perseus_release, reason: from getter */
    public final DatabaseInformationLogger getDatabaseLogger() {
        return this.databaseLogger;
    }

    public final void logBacklogInfo(Integer numberOfDeletedStaleEvents, Calendar clock) {
        Intrinsics.d(clock, "clock");
        J.x(this.scope, null, null, new DatabaseInfoLogger$logBacklogInfo$1(this, clock, numberOfDeletedStaleEvents, null), 3);
    }

    public final void setDatabaseLogger$perseus_release(DatabaseInformationLogger databaseInformationLogger) {
        this.databaseLogger = databaseInformationLogger;
    }
}

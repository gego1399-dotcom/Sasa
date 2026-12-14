package com.deliveryhero.perseus.data.local.db.entity;

import bl.c;
import com.deliveryhero.perseus.PerseusParamsConfig;
import com.deliveryhero.perseus.core.session.AppSessionManager;
import com.deliveryhero.perseus.core.session.ClientIdProvider;
import com.deliveryhero.perseus.logger.PerseusLogger;
import com.deliveryhero.perseus.utils.Provider;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import nl.AbstractC4453d;
import nl.InterfaceC4450a;
import za.f;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J^\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00102\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013H\u0086@¢\u0006\u0002\u0010\u0017J2\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00190\u001d2\u0006\u0010\u001f\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010 R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/entity/HitEventFactory;", "", "clock", "Lcom/deliveryhero/perseus/utils/Provider;", "Ljava/util/Calendar;", "<init>", "(Lcom/deliveryhero/perseus/utils/Provider;)V", "createEventHit", "Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;", "config", "Lcom/deliveryhero/perseus/PerseusParamsConfig;", "appSessionManager", "Lcom/deliveryhero/perseus/core/session/AppSessionManager;", "clientIdProvider", "Lcom/deliveryhero/perseus/core/session/ClientIdProvider;", "eventVariables", "", "", "ecommerceItems", "", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceItem;", "ecommerceComponents", "Lcom/deliveryhero/perseus/data/local/db/entity/EcommerceComponent;", "(Lcom/deliveryhero/perseus/PerseusParamsConfig;Lcom/deliveryhero/perseus/core/session/AppSessionManager;Lcom/deliveryhero/perseus/core/session/ClientIdProvider;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "evaluatePredicate", "", RemoteMessageConst.Notification.PRIORITY, "", "predicate", "Lkotlin/Function1;", "Lcom/deliveryhero/perseus/PerseusEvent;", "event", "(ILkotlin/jvm/functions/Function1;Lcom/deliveryhero/perseus/PerseusEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class HitEventFactory {
    public static final String TAG = "HitEventFactory";
    private final Provider<Calendar> clock;
    private static final long PREDICATE_TIMEOUT_MS = 2000;
    private static final long TIMEOUT_DURATION = f.B0(PREDICATE_TIMEOUT_MS, c.f23221d);
    private static final PerseusLogger logger = new PerseusLogger();
    private static final InterfaceC4450a creationOrderMutex = AbstractC4453d.a();

    public HitEventFactory(Provider<Calendar> clock) {
        Intrinsics.d(clock, "clock");
        this.clock = clock;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object createEventHit$default(HitEventFactory hitEventFactory, PerseusParamsConfig perseusParamsConfig, AppSessionManager appSessionManager, ClientIdProvider clientIdProvider, Map map, List list, List list2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            list = null;
        }
        if ((i10 & 32) != 0) {
            list2 = null;
        }
        return hitEventFactory.createEventHit(perseusParamsConfig, appSessionManager, clientIdProvider, map, list, list2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|7|(1:(2:10|11)(2:17|18))(3:19|20|(1:22))|12|13|14))|25|6|7|(0)(0)|12|13|14) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0033, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005e, code lost:
    
        com.deliveryhero.perseus.data.local.db.entity.HitEventFactoryKt.logPredicateFailure(com.deliveryhero.perseus.data.local.db.entity.HitEventFactory.logger, com.deliveryhero.perseus.data.local.db.entity.HitEventFactory.TAG, Rh.C.j(r7, "[Priority=", "] Predicate timeout after 2000 ms"), r8);
        r7 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object evaluatePredicate(int r7, kotlin.jvm.functions.Function1<? super com.deliveryhero.perseus.PerseusEvent, java.lang.Boolean> r8, com.deliveryhero.perseus.PerseusEvent r9, kotlin.coroutines.Continuation<? super java.lang.Boolean> r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.deliveryhero.perseus.data.local.db.entity.HitEventFactory$evaluatePredicate$1
            if (r0 == 0) goto L13
            r0 = r10
            com.deliveryhero.perseus.data.local.db.entity.HitEventFactory$evaluatePredicate$1 r0 = (com.deliveryhero.perseus.data.local.db.entity.HitEventFactory$evaluatePredicate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.data.local.db.entity.HitEventFactory$evaluatePredicate$1 r0 = new com.deliveryhero.perseus.data.local.db.entity.HitEventFactory$evaluatePredicate$1
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            int r7 = r0.I$0
            java.lang.Object r8 = r0.L$1
            com.deliveryhero.perseus.PerseusEvent r8 = (com.deliveryhero.perseus.PerseusEvent) r8
            java.lang.Object r8 = r0.L$0
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            kotlin.ResultKt.a(r10)     // Catch: dl.K0 -> L33
            goto L57
        L33:
            r8 = move-exception
            goto L5e
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3d:
            kotlin.ResultKt.a(r10)
            long r4 = com.deliveryhero.perseus.data.local.db.entity.HitEventFactory.TIMEOUT_DURATION     // Catch: dl.K0 -> L33
            com.deliveryhero.perseus.data.local.db.entity.HitEventFactory$evaluatePredicate$2 r10 = new com.deliveryhero.perseus.data.local.db.entity.HitEventFactory$evaluatePredicate$2     // Catch: dl.K0 -> L33
            r2 = 0
            r10.<init>(r8, r9, r7, r2)     // Catch: dl.K0 -> L33
            r0.L$0 = r2     // Catch: dl.K0 -> L33
            r0.L$1 = r2     // Catch: dl.K0 -> L33
            r0.I$0 = r7     // Catch: dl.K0 -> L33
            r0.label = r3     // Catch: dl.K0 -> L33
            java.lang.Object r10 = dl.N0.c(r4, r10, r0)     // Catch: dl.K0 -> L33
            if (r10 != r1) goto L57
            return r1
        L57:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: dl.K0 -> L33
            boolean r7 = r10.booleanValue()     // Catch: dl.K0 -> L33
            goto L6e
        L5e:
            com.deliveryhero.perseus.logger.PerseusLogger r9 = com.deliveryhero.perseus.data.local.db.entity.HitEventFactory.logger
            java.lang.String r10 = "[Priority="
            java.lang.String r0 = "] Predicate timeout after 2000 ms"
            java.lang.String r7 = Rh.C.j(r7, r10, r0)
            java.lang.String r10 = "HitEventFactory"
            com.deliveryhero.perseus.data.local.db.entity.HitEventFactoryKt.access$logPredicateFailure(r9, r10, r7, r8)
            r7 = 0
        L6e:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.db.entity.HitEventFactory.evaluatePredicate(int, kotlin.jvm.functions.Function1, com.deliveryhero.perseus.PerseusEvent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createEventHit(com.deliveryhero.perseus.PerseusParamsConfig r37, com.deliveryhero.perseus.core.session.AppSessionManager r38, com.deliveryhero.perseus.core.session.ClientIdProvider r39, java.util.Map<java.lang.String, java.lang.String> r40, java.util.List<com.deliveryhero.perseus.data.local.db.entity.EcommerceItem> r41, java.util.List<com.deliveryhero.perseus.data.local.db.entity.EcommerceComponent> r42, kotlin.coroutines.Continuation<? super com.deliveryhero.perseus.data.local.db.entity.HitEvent> r43) {
        /*
            Method dump skipped, instructions count: 1246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.data.local.db.entity.HitEventFactory.createEventHit(com.deliveryhero.perseus.PerseusParamsConfig, com.deliveryhero.perseus.core.session.AppSessionManager, com.deliveryhero.perseus.core.session.ClientIdProvider, java.util.Map, java.util.List, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

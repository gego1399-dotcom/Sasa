package com.shakebugs.shake.internal;

import B.C0133e0;
import android.app.Application;
import androidx.lifecycle.AbstractC1327a;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.domain.models.ActivityEvent;
import com.shakebugs.shake.internal.domain.models.ActivityHistory;
import com.shakebugs.shake.internal.domain.models.ActivityHistoryEvent;
import com.shakebugs.shake.internal.domain.models.ConsoleLogEvent;
import com.shakebugs.shake.internal.domain.models.LogEvent;
import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import com.shakebugs.shake.internal.domain.models.NotificationEventResource;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import com.shakebugs.shake.internal.domain.models.TouchEvent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class i3 extends AbstractC1327a {

    /* renamed from: a, reason: collision with root package name */
    private final ShakeReport f40658a;

    /* renamed from: b, reason: collision with root package name */
    private final C2794t2 f40659b;

    /* renamed from: c, reason: collision with root package name */
    private final C2804x f40660c;

    /* renamed from: d, reason: collision with root package name */
    private final u2 f40661d;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.lifecycle.J f40662e;

    /* renamed from: f, reason: collision with root package name */
    private final q8 f40663f;

    /* renamed from: g, reason: collision with root package name */
    private final q8 f40664g;

    /* renamed from: h, reason: collision with root package name */
    private final q8 f40665h;

    /* renamed from: i, reason: collision with root package name */
    private final q8 f40666i;

    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return P4.y.D(((ActivityHistoryEvent) obj2).getTimestamp(), ((ActivityHistoryEvent) obj).getTimestamp());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(Application application, ShakeReport shakeReport, C2794t2 c2794t2, C2804x c2804x, u2 u2Var) {
        super(application);
        Intrinsics.d(application, "application");
        Intrinsics.d(shakeReport, "shakeReport");
        this.f40658a = shakeReport;
        this.f40659b = c2794t2;
        this.f40660c = c2804x;
        this.f40661d = u2Var;
        this.f40662e = new androidx.lifecycle.J();
        this.f40663f = new q8();
        this.f40664g = new q8();
        this.f40665h = new q8();
        this.f40666i = new q8();
        c();
        i();
    }

    private final void i() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new C0133e0(this, null, 22), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        this.f40663f.setValue(Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        this.f40664g.setValue(a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new V(this, (Continuation) null, 1), 3);
    }

    public final q8 e() {
        return this.f40664g;
    }

    public final q8 f() {
        return this.f40665h;
    }

    public final androidx.lifecycle.J g() {
        return this.f40662e;
    }

    public final q8 h() {
        return this.f40666i;
    }

    private final List b() {
        ArrayList arrayList = new ArrayList();
        ActivityHistory activityHistory = this.f40658a.getActivityHistory();
        ArrayList arrayList2 = new ArrayList();
        List<TouchEvent> touchEvents = activityHistory != null ? activityHistory.getTouchEvents() : null;
        if (touchEvents == null) {
            touchEvents = CollectionsKt.emptyList();
        }
        arrayList2.addAll(touchEvents);
        List<NetworkRequest> networkRequests = activityHistory != null ? activityHistory.getNetworkRequests() : null;
        if (networkRequests == null) {
            networkRequests = CollectionsKt.emptyList();
        }
        arrayList2.addAll(networkRequests);
        List<SystemEvent> systemEvents = activityHistory != null ? activityHistory.getSystemEvents() : null;
        if (systemEvents == null) {
            systemEvents = CollectionsKt.emptyList();
        }
        arrayList2.addAll(systemEvents);
        List<ActivityEvent> activityEvents = activityHistory != null ? activityHistory.getActivityEvents() : null;
        if (activityEvents == null) {
            activityEvents = CollectionsKt.emptyList();
        }
        arrayList2.addAll(activityEvents);
        List<NotificationEventResource> notificationEvents = activityHistory != null ? activityHistory.getNotificationEvents() : null;
        if (notificationEvents == null) {
            notificationEvents = CollectionsKt.emptyList();
        }
        arrayList2.addAll(notificationEvents);
        List<LogEvent> logEvents = activityHistory != null ? activityHistory.getLogEvents() : null;
        if (logEvents == null) {
            logEvents = CollectionsKt.emptyList();
        }
        arrayList2.addAll(logEvents);
        List<ConsoleLogEvent> consoleLogEvents = activityHistory != null ? activityHistory.getConsoleLogEvents() : null;
        if (consoleLogEvents == null) {
            consoleLogEvents = CollectionsKt.emptyList();
        }
        arrayList2.addAll(consoleLogEvents);
        if (arrayList2.size() > 1) {
            kotlin.collections.p.n(new b(), arrayList2);
        }
        if (arrayList2.size() > 0) {
            arrayList.add(new q5(null, Integer.valueOf(R.drawable.shake_sdk_ic_activity_history), null, Integer.valueOf(R.string.shake_sdk_inspect_ticket_activity_button), null, null, String.valueOf(arrayList2.size()), new D.I(0, this, i3.class, "onActivityHistoryPressed", "onActivityHistoryPressed()V", 0, 6), 53, null));
        }
        arrayList.add(new q5(null, Integer.valueOf(R.drawable.shake_sdk_ic_metadata), null, Integer.valueOf(R.string.shake_sdk_inspect_ticket_metadata_button), null, null, null, new D.I(0, this, i3.class, "onMetadataPressed", "onMetadataPressed()V", 0, 8), 117, null));
        if (this.f40658a.isCrashReport()) {
            arrayList.add(new q5(null, Integer.valueOf(R.drawable.shake_sdk_ic_crash_detected), null, Integer.valueOf(R.string.shake_sdk_inspect_ticket_crash_button), null, null, null, new D.I(0, this, i3.class, "onCrashPressed", "onCrashPressed()V", 0, 7), 117, null));
        }
        return arrayList;
    }

    private final void c() {
        j8 j8Var = new j8();
        j8Var.a().add(new v2(Integer.valueOf(R.string.shake_sdk_inspect_ticket_title), null, 0, null, 14, null));
        j8Var.a().add(new d9(Integer.valueOf(R.string.shake_sdk_inspect_ticket_subtitle), null, 2, null));
        j8Var.a().add(new p5(b(), 0, null, 6, null));
        this.f40662e.setValue(j8Var);
    }

    public final q8 d() {
        return this.f40663f;
    }

    private final ArrayList a() {
        int i10 = R.string.shake_sdk_activity_history_detail_crash;
        String stackTrace = this.f40658a.getStackTrace();
        if (stackTrace == null) {
            stackTrace = "";
        }
        return CollectionsKt.z(new C2782q1(i10, stackTrace));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.shakebugs.shake.internal.N0
            if (r0 == 0) goto L13
            r0 = r8
            com.shakebugs.shake.internal.N0 r0 = (com.shakebugs.shake.internal.N0) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            com.shakebugs.shake.internal.N0 r0 = new com.shakebugs.shake.internal.N0
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f40159l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            com.google.gson.i r1 = r0.f40158k
            com.shakebugs.shake.internal.i3 r0 = r0.f40157j
            kotlin.ResultKt.a(r8)
            goto L58
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L36:
            kotlin.ResultKt.a(r8)
            com.google.gson.j r8 = new com.google.gson.j
            r8.<init>()
            r8.f33338l = r4
            com.google.gson.i r8 = r8.a()
            com.shakebugs.shake.internal.t2 r2 = r7.f40659b
            if (r2 == 0) goto L5b
            r0.f40157j = r7
            r0.f40158k = r8
            r0.n = r4
            java.lang.Object r0 = com.shakebugs.shake.internal.v8.a(r2, r3, r0, r4, r3)
            if (r0 != r1) goto L55
            return r1
        L55:
            r1 = r8
            r8 = r0
            r0 = r7
        L58:
            com.shakebugs.shake.internal.domain.models.User r8 = (com.shakebugs.shake.internal.domain.models.User) r8
            goto L5e
        L5b:
            r0 = r7
            r1 = r8
            r8 = r3
        L5e:
            com.shakebugs.shake.internal.x$a r2 = new com.shakebugs.shake.internal.x$a
            com.shakebugs.shake.internal.domain.models.ShakeReport r5 = r0.f40658a
            r2.<init>(r5)
            com.shakebugs.shake.internal.x r5 = r0.f40660c
            if (r5 == 0) goto L6f
            java.lang.String r2 = r5.a(r2)
            if (r2 != 0) goto L71
        L6f:
            java.lang.String r2 = ""
        L71:
            com.shakebugs.shake.internal.domain.models.ShakeReport r5 = r0.f40658a
            java.util.Map r5 = r5.getMetadata()
            java.lang.String r5 = r1.h(r5)
            if (r8 == 0) goto L82
            java.util.Map r6 = r8.getMetadata()
            goto L83
        L82:
            r6 = r3
        L83:
            java.lang.String r1 = r1.h(r6)
            if (r8 == 0) goto L8d
            java.util.Map r3 = r8.getMetadata()
        L8d:
            java.lang.String r8 = "/"
            if (r3 == 0) goto L97
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L98
        L97:
            r1 = r8
        L98:
            com.shakebugs.shake.internal.domain.models.ShakeReport r0 = r0.f40658a
            java.util.Map r0 = r0.getMetadata()
            if (r0 == 0) goto La7
            boolean r0 = r0.isEmpty()
            if (r0 != r4) goto La7
            r5 = r8
        La7:
            com.shakebugs.shake.internal.q1 r8 = new com.shakebugs.shake.internal.q1
            int r0 = com.shakebugs.shake.R.string.shake_sdk_ticket_metadata_title
            java.lang.String r3 = "ticketMetadataValue"
            kotlin.jvm.internal.Intrinsics.c(r5, r3)
            r8.<init>(r0, r5)
            com.shakebugs.shake.internal.q1 r0 = new com.shakebugs.shake.internal.q1
            int r3 = com.shakebugs.shake.R.string.shake_sdk_user_metadata_title
            java.lang.String r4 = "userMetadataValue"
            kotlin.jvm.internal.Intrinsics.c(r1, r4)
            r0.<init>(r3, r1)
            com.shakebugs.shake.internal.q1 r1 = new com.shakebugs.shake.internal.q1
            int r3 = com.shakebugs.shake.R.string.shake_sdk_automatically_collected_data_title
            r1.<init>(r3, r2)
            com.shakebugs.shake.internal.q1[] r8 = new com.shakebugs.shake.internal.C2782q1[]{r8, r0, r1}
            java.util.ArrayList r8 = kotlin.collections.CollectionsKt.z(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.i3.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}

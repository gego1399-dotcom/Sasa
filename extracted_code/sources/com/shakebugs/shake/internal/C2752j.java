package com.shakebugs.shake.internal;

import B.C0133e0;
import android.app.Application;
import androidx.lifecycle.AbstractC1327a;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.domain.models.ActivityEvent;
import com.shakebugs.shake.internal.domain.models.ActivityHistoryEvent;
import com.shakebugs.shake.internal.domain.models.ConsoleLogEvent;
import com.shakebugs.shake.internal.domain.models.LogEvent;
import com.shakebugs.shake.internal.domain.models.NetworkRequest;
import com.shakebugs.shake.internal.domain.models.NotificationEventResource;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import com.shakebugs.shake.internal.domain.models.TouchEvent;
import com.shakebugs.shake.internal.xa;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2752j extends AbstractC1327a {

    /* renamed from: a, reason: collision with root package name */
    private final ShakeReport f40692a;

    /* renamed from: b, reason: collision with root package name */
    private final xa f40693b;

    /* renamed from: c, reason: collision with root package name */
    private final u2 f40694c;

    /* renamed from: d, reason: collision with root package name */
    private final androidx.lifecycle.J f40695d;

    /* renamed from: e, reason: collision with root package name */
    private final q8 f40696e;

    /* renamed from: f, reason: collision with root package name */
    private final q8 f40697f;

    /* renamed from: g, reason: collision with root package name */
    private final q8 f40698g;

    /* renamed from: h, reason: collision with root package name */
    private final q8 f40699h;

    /* renamed from: i, reason: collision with root package name */
    private final q8 f40700i;

    /* renamed from: j, reason: collision with root package name */
    private final q8 f40701j;

    /* renamed from: k, reason: collision with root package name */
    private final q8 f40702k;

    /* renamed from: l, reason: collision with root package name */
    private final q8 f40703l;
    private final q8 m;
    private boolean n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f40704o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f40705p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f40706q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f40707r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f40708s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f40709t;
    private final List u;

    /* renamed from: com.shakebugs.shake.internal.j$a */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40710a;

        static {
            int[] iArr = new int[ActivityHistoryEvent.EventType.values().length];
            try {
                iArr[ActivityHistoryEvent.EventType.VIEW_CONTROLLER_HISTORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ActivityHistoryEvent.EventType.TOUCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ActivityHistoryEvent.EventType.NETWORK_REQUEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ActivityHistoryEvent.EventType.NOTIFICATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ActivityHistoryEvent.EventType.SYSTEM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ActivityHistoryEvent.EventType.LOG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ActivityHistoryEvent.EventType.CONSOLE_LOG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f40710a = iArr;
        }
    }

    /* renamed from: com.shakebugs.shake.internal.j$b */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return P4.y.D(((ActivityHistoryEvent) obj2).getTimestamp(), ((ActivityHistoryEvent) obj).getTimestamp());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2752j(Application application, ShakeReport shakeReport, xa xaVar, u2 u2Var) {
        super(application);
        Intrinsics.d(application, "application");
        Intrinsics.d(shakeReport, "shakeReport");
        this.f40692a = shakeReport;
        this.f40693b = xaVar;
        this.f40694c = u2Var;
        this.f40695d = new androidx.lifecycle.J();
        this.f40696e = new q8();
        this.f40697f = new q8();
        this.f40698g = new q8();
        this.f40699h = new q8();
        this.f40700i = new q8();
        this.f40701j = new q8();
        this.f40702k = new q8();
        this.f40703l = new q8();
        this.m = new q8();
        this.n = true;
        this.f40704o = true;
        this.f40705p = true;
        this.f40706q = true;
        this.f40707r = true;
        this.f40708s = true;
        this.f40709t = true;
        this.u = new ArrayList();
        l();
        a();
    }

    private final void l() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new C0133e0(this, null, 23), 3);
    }

    public final q8 b() {
        return this.f40697f;
    }

    public final q8 c() {
        return this.f40702k;
    }

    public final q8 d() {
        return this.f40700i;
    }

    public final q8 e() {
        return this.f40699h;
    }

    public final q8 f() {
        return this.f40701j;
    }

    public final q8 g() {
        return this.f40703l;
    }

    public final q8 h() {
        return this.f40696e;
    }

    public final q8 i() {
        return this.f40698g;
    }

    public final androidx.lifecycle.J j() {
        return this.f40695d;
    }

    public final q8 k() {
        return this.m;
    }

    public final List m() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new v9(1, R.string.shake_sdk_activity_history_dialog_user_actions, this.n));
        arrayList.add(new v9(2, R.string.shake_sdk_activity_history_dialog_screen_events, this.f40704o));
        arrayList.add(new v9(3, R.string.shake_sdk_activity_history_dialog_network_traffic, this.f40705p));
        arrayList.add(new v9(4, R.string.shake_sdk_activity_history_dialog_system_events, this.f40706q));
        arrayList.add(new v9(5, R.string.shake_sdk_activity_history_dialog_notifications, this.f40707r));
        arrayList.add(new v9(6, R.string.shake_sdk_activity_history_dialog_custom_logs, this.f40708s));
        arrayList.add(new v9(7, R.string.shake_sdk_activity_history_dialog_console_logs, this.f40709t));
        return arrayList;
    }

    public final void n() {
        Application application = getApplication();
        Intrinsics.c(application, "getApplication<Application>()");
        File file = new File(getApplication().getCacheDir(), AbstractC2800v1.a(application) + "_activity_" + C2762l1.a() + ".log");
        String absolutePath = file.getAbsolutePath();
        Intrinsics.c(absolutePath, "file.absolutePath");
        xa.a aVar = new xa.a(absolutePath, this.u);
        xa xaVar = this.f40693b;
        if (xaVar != null) {
            xaVar.a(aVar);
        }
        if (file.exists()) {
            this.f40703l.setValue(file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(SystemEvent systemEvent) {
        if (systemEvent != null) {
            this.f40696e.setValue(new Pair(Integer.valueOf(R.string.shake_sdk_activity_history_detail_system_event), a(systemEvent)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(ActivityEvent activityEvent) {
        if (activityEvent != null) {
            this.f40697f.setValue(new Pair(Integer.valueOf(R.string.shake_sdk_activity_history_detail_screen_event), a(activityEvent)));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x0255, code lost:
    
        r7 = r4.getStatusCode();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a() {
        /*
            Method dump skipped, instructions count: 928
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.C2752j.a():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(TouchEvent touchEvent) {
        if (touchEvent != null) {
            this.f40698g.setValue(new Pair(Integer.valueOf(R.string.shake_sdk_activity_history_detail_user_action), a(touchEvent)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(NetworkRequest networkRequest) {
        if (networkRequest != null) {
            this.f40699h.setValue(new Pair(Integer.valueOf(R.string.shake_sdk_activity_history_detail_network_request), a(networkRequest)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(LogEvent logEvent) {
        if (logEvent != null) {
            this.f40700i.setValue(new Pair(Integer.valueOf(R.string.shake_sdk_activity_history_detail_custom_log), a(logEvent)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(NotificationEventResource notificationEventResource) {
        if (notificationEventResource != null) {
            this.f40701j.setValue(new Pair(Integer.valueOf(R.string.shake_sdk_activity_history_detail_notification_event), a(notificationEventResource)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(ConsoleLogEvent consoleLogEvent) {
        if (consoleLogEvent != null) {
            this.f40702k.setValue(new Pair(Integer.valueOf(R.string.shake_sdk_activity_history_detail_console_log), a(consoleLogEvent)));
        }
    }

    public final void a(int i10, boolean z5) {
        switch (i10) {
            case 1:
                this.n = z5;
                break;
            case 2:
                this.f40704o = z5;
                break;
            case 3:
                this.f40705p = z5;
                break;
            case 4:
                this.f40706q = z5;
                break;
            case 5:
                this.f40707r = z5;
                break;
            case 6:
                this.f40708s = z5;
                break;
            case 7:
                this.f40709t = z5;
                break;
        }
        a();
    }

    private final ArrayList a(ActivityEvent activityEvent) {
        ArrayList arrayList = new ArrayList();
        String a2 = C2762l1.f40787a.a(activityEvent.getTimestamp());
        int i10 = R.string.shake_sdk_activity_history_screen_value;
        String activity = activityEvent.getActivity();
        Intrinsics.c(activity, "activityEvent.activity");
        arrayList.add(new C2782q1(i10, activity));
        arrayList.add(new C2782q1(R.string.shake_sdk_activity_history_screen_timestamp, a2));
        return arrayList;
    }

    private final ArrayList a(SystemEvent systemEvent) {
        ArrayList arrayList = new ArrayList();
        String a2 = C2762l1.f40787a.a(systemEvent.getTimestamp());
        int i10 = R.string.shake_sdk_activity_history_screen_value;
        String state = systemEvent.getState();
        Intrinsics.c(state, "systemEvent.state");
        arrayList.add(new C2782q1(i10, state));
        arrayList.add(new C2782q1(R.string.shake_sdk_activity_history_screen_timestamp, a2));
        return arrayList;
    }

    private final ArrayList a(TouchEvent touchEvent) {
        ArrayList arrayList = new ArrayList();
        String a2 = C2762l1.f40787a.a(touchEvent.getTimestamp());
        int i10 = R.string.shake_sdk_activity_history_screen_value;
        String property = touchEvent.getProperty();
        Intrinsics.c(property, "touchEvent.property");
        arrayList.add(new C2782q1(i10, property));
        arrayList.add(new C2782q1(R.string.shake_sdk_activity_history_screen_timestamp, a2));
        return arrayList;
    }

    private final ArrayList a(NetworkRequest networkRequest) {
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.f33338l = true;
        com.google.gson.i a2 = jVar.a();
        String requestHeaders = a2.h(networkRequest.getRequestHeaders());
        String responseHeaders = a2.h(networkRequest.getResponseHeaders());
        String responseBody = a2.h(networkRequest.getResponseBody());
        String requestBodyValue = a2.h(networkRequest.getRequestBody());
        String requestBody = networkRequest.getRequestBody();
        if (requestBody == null || requestBody.length() == 0) {
            requestBodyValue = "/";
        }
        float duration = networkRequest.getDuration() / 1000;
        String a10 = C2762l1.f40787a.a(networkRequest.getTimestamp());
        ArrayList arrayList = new ArrayList();
        int i10 = R.string.shake_sdk_network_log_url_title;
        String url = networkRequest.getUrl();
        Intrinsics.c(url, "networkRequest.url");
        arrayList.add(new C2782q1(i10, url));
        int i11 = R.string.shake_sdk_network_log_method_title;
        String method = networkRequest.getMethod();
        Intrinsics.c(method, "networkRequest.method");
        arrayList.add(new C2782q1(i11, method));
        int i12 = R.string.shake_sdk_network_log_status_title;
        String statusCode = networkRequest.getStatusCode();
        Intrinsics.c(statusCode, "networkRequest.statusCode");
        arrayList.add(new C2782q1(i12, statusCode));
        arrayList.add(new C2782q1(R.string.shake_sdk_network_log_duration_title, duration + " s"));
        int i13 = R.string.shake_sdk_network_log_request_body_title;
        Intrinsics.c(requestBodyValue, "requestBodyValue");
        arrayList.add(new C2782q1(i13, requestBodyValue));
        int i14 = R.string.shake_sdk_network_log_request_headers_title;
        Intrinsics.c(requestHeaders, "requestHeaders");
        arrayList.add(new C2782q1(i14, requestHeaders));
        int i15 = R.string.shake_sdk_network_log_response_body_title;
        Intrinsics.c(responseBody, "responseBody");
        arrayList.add(new C2782q1(i15, responseBody));
        int i16 = R.string.shake_sdk_network_log_response_headers_title;
        Intrinsics.c(responseHeaders, "responseHeaders");
        arrayList.add(new C2782q1(i16, responseHeaders));
        arrayList.add(new C2782q1(R.string.shake_sdk_activity_history_screen_timestamp, a10));
        return arrayList;
    }

    private final ArrayList a(LogEvent logEvent) {
        ArrayList arrayList = new ArrayList();
        String a2 = C2762l1.f40787a.a(logEvent.getTimestamp());
        int i10 = R.string.shake_sdk_activity_history_screen_value;
        String message = logEvent.getMessage();
        Intrinsics.c(message, "customLogEvent.message");
        arrayList.add(new C2782q1(i10, message));
        arrayList.add(new C2782q1(R.string.shake_sdk_activity_history_screen_timestamp, a2));
        return arrayList;
    }

    private final ArrayList a(NotificationEventResource notificationEventResource) {
        ArrayList arrayList = new ArrayList();
        String a2 = C2762l1.f40787a.a(notificationEventResource.getTimestamp());
        int i10 = R.string.shake_sdk_activity_history_screen_value;
        String title = notificationEventResource.getTitle();
        Intrinsics.c(title, "notificationEventResource.title");
        arrayList.add(new C2782q1(i10, title));
        arrayList.add(new C2782q1(R.string.shake_sdk_activity_history_screen_timestamp, a2));
        return arrayList;
    }

    private final ArrayList a(ConsoleLogEvent consoleLogEvent) {
        ArrayList arrayList = new ArrayList();
        String a2 = C2762l1.f40787a.a(consoleLogEvent.getTimestamp());
        int i10 = R.string.shake_sdk_activity_history_screen_value;
        String message = consoleLogEvent.getMessage();
        Intrinsics.c(message, "consoleLogEvent.message");
        String substring = message.substring(11);
        Intrinsics.c(substring, "this as java.lang.String).substring(startIndex)");
        arrayList.add(new C2782q1(i10, substring));
        arrayList.add(new C2782q1(R.string.shake_sdk_activity_history_screen_timestamp, a2));
        return arrayList;
    }
}

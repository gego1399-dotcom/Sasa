package com.braze.communication.dust;

import A.B;
import Aj.l;
import B5.C0179e;
import B5.C0180f;
import B5.Z;
import Rh.C;
import com.adjust.sdk.Constants;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.managers.d0;
import com.braze.managers.e0;
import com.braze.managers.f0;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.google.firebase.messaging.ServiceStarter;
import com.huawei.hms.push.constant.RemoteMessageConst;
import dl.InterfaceC3061p0;
import dl.J;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i implements j {

    /* renamed from: b, reason: collision with root package name */
    public static final String f24348b = BrazeLogger.getBrazeLogTag((Class<?>) i.class);

    /* renamed from: c, reason: collision with root package name */
    public static final Qj.g f24349c = new Qj.g(200, 299, 1);

    /* renamed from: d, reason: collision with root package name */
    public static final Qj.g f24350d = new Qj.g(Constants.MINIMAL_ERROR_STATUS_CODE, 499, 1);

    /* renamed from: e, reason: collision with root package name */
    public static final Qj.g f24351e = new Qj.g(ServiceStarter.ERROR_UNKNOWN, 599, 1);

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC3061p0 f24352a;

    public static final String a(i iVar) {
        return "Got call to endStream(). Stream job: " + iVar.f24352a;
    }

    public static final String c(i iVar) {
        return "Not restarting stream since " + iVar.f24352a + " is still active.";
    }

    public static final String d(String str) {
        return C.p("Got call to startStream() for url ", str);
    }

    public final void b() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new E5.d(this, 0), 7, (Object) null);
        InterfaceC3061p0 interfaceC3061p0 = this.f24352a;
        if (interfaceC3061p0 != null) {
            interfaceC3061p0.b(null);
        }
        this.f24352a = null;
    }

    public static final String c(String str) {
        return C.p("Failed to parse data line:\n", str);
    }

    public final void a(String url, d0 ingestor, e0 onConnectionSuccess, f0 onConnectionFailed, boolean z5) {
        InterfaceC3061p0 interfaceC3061p0;
        Intrinsics.d(url, "url");
        Intrinsics.d(ingestor, "ingestor");
        Intrinsics.d(onConnectionSuccess, "onConnectionSuccess");
        Intrinsics.d(onConnectionFailed, "onConnectionFailed");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new Z(url, 12), 7, (Object) null);
        if (z5 && (interfaceC3061p0 = this.f24352a) != null && interfaceC3061p0.i()) {
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new E5.d(this, 1), 7, (Object) null);
            return;
        }
        J.y(l.f841a, new f(this, null));
        this.f24352a = J.x(BrazeCoroutineScope.INSTANCE, null, null, new h(onConnectionFailed, onConnectionSuccess, this, ingestor, url, null), 3);
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new E5.d(this, 2), 7, (Object) null);
    }

    public static final String b(Ref.ObjectRef objectRef) {
        return C.m(objectRef.f50892a, "Recorded data type: ");
    }

    public static final String d(i iVar) {
        return "Started stream job " + iVar.f24352a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Type inference failed for: r8v3, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x009e -> B:10:0x00a3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(dl.G r22, fl.y r23, com.braze.managers.d0 r24, Cj.c r25) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.communication.dust.i.a(dl.G, fl.y, com.braze.managers.d0, Cj.c):java.lang.Object");
    }

    public static final String b(String str) {
        return C.p("Got un-actionable stream line:\n", str);
    }

    public static final String b(i iVar) {
        return "Got call to endStreamAndJoin(). Stream job: " + iVar.f24352a;
    }

    public static final String b(String str, String str2) {
        return B.o("Not handling event: '", str, "' and data: '", str2, "'");
    }

    public static final String a() {
        return "Waiting to consume new line";
    }

    public static final String a(String str) {
        return B.m("Received new line: '", str, "'");
    }

    public static final String a(Ref.ObjectRef objectRef) {
        return C.m(objectRef.f50892a, "Recorded event type: ");
    }

    public static final String a(Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2) {
        return "Handling full event on blank line. lastEventType: '" + objectRef.f50892a + "' \ndata: '" + objectRef2.f50892a + "'";
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(Cj.c r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof com.braze.communication.dust.c
            if (r0 == 0) goto L13
            r0 = r14
            com.braze.communication.dust.c r0 = (com.braze.communication.dust.c) r0
            int r1 = r0.f24328d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24328d = r1
            goto L18
        L13:
            com.braze.communication.dust.c r0 = new com.braze.communication.dust.c
            r0.<init>(r13, r14)
        L18:
            java.lang.Object r14 = r0.f24326b
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f24328d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            com.braze.communication.dust.i r0 = r0.f24325a
            kotlin.ResultKt.a(r14)
            goto L72
        L2e:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L36:
            com.braze.communication.dust.i r2 = r0.f24325a
            kotlin.ResultKt.a(r14)
            goto L62
        L3c:
            kotlin.ResultKt.a(r14)
            com.braze.support.BrazeLogger r5 = com.braze.support.BrazeLogger.INSTANCE
            java.lang.String r6 = com.braze.communication.dust.i.f24348b
            E5.d r10 = new E5.d
            r14 = 3
            r10.<init>(r13, r14)
            r11 = 14
            r12 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            com.braze.support.BrazeLogger.brazelog$default(r5, r6, r7, r8, r9, r10, r11, r12)
            dl.p0 r14 = r13.f24352a
            if (r14 == 0) goto L71
            r0.f24325a = r13
            r0.f24328d = r4
            java.lang.Object r14 = dl.J.i(r14, r0)
            if (r14 != r1) goto L61
            goto L6e
        L61:
            r2 = r13
        L62:
            r0.f24325a = r2
            r0.f24328d = r3
            r3 = 50
            java.lang.Object r14 = dl.J.l(r3, r0)
            if (r14 != r1) goto L6f
        L6e:
            return r1
        L6f:
            r0 = r2
            goto L72
        L71:
            r0 = r13
        L72:
            r14 = 0
            r0.f24352a = r14
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.communication.dust.i.a(Cj.c):java.lang.Object");
    }

    public static void a(String eventType, String data, Function1 ingestor) {
        Intrinsics.d(eventType, "eventType");
        Intrinsics.d(data, "data");
        Intrinsics.d(ingestor, "ingestor");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        String str = f24348b;
        BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0179e(eventType, data, 5), 14, (Object) null);
        if (Intrinsics.areEqual(eventType, RemoteMessageConst.MessageBody.MSG)) {
            try {
                JSONObject jSONObject = new JSONObject(data);
                BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0180f(jSONObject, 1), 14, (Object) null);
                ingestor.invoke(com.braze.models.dust.e.f24824a.a(jSONObject));
                return;
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, f24348b, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new Z(data, 11), 8, (Object) null);
                return;
            }
        }
        BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0179e(eventType, data, 6), 14, (Object) null);
    }

    public static final String a(String str, String str2) {
        return B.o("Got event '", str, "' and data: '", str2, "'");
    }

    public static final String a(JSONObject jSONObject) {
        return C.p("Parsed dust message json to:\n", JsonUtils.getPrettyPrintedString(jSONObject));
    }
}

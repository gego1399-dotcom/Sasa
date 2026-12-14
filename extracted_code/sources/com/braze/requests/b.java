package com.braze.requests;

import B5.Y;
import Rh.C;
import com.braze.Braze;
import com.braze.events.BrazeSdkAuthenticationErrorEvent;
import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class b extends s implements n {

    /* renamed from: b, reason: collision with root package name */
    public String f24985b;

    /* renamed from: c, reason: collision with root package name */
    public final k2 f24986c;

    /* renamed from: d, reason: collision with root package name */
    public Long f24987d;

    /* renamed from: e, reason: collision with root package name */
    public String f24988e;

    /* renamed from: f, reason: collision with root package name */
    public String f24989f;

    /* renamed from: g, reason: collision with root package name */
    public String f24990g;

    /* renamed from: h, reason: collision with root package name */
    public com.braze.models.outgoing.h f24991h;

    /* renamed from: i, reason: collision with root package name */
    public String f24992i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(com.braze.requests.util.d requestTarget, k2 serverConfigStorageProvider) {
        super(requestTarget);
        Intrinsics.d(requestTarget, "requestTarget");
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        this.f24985b = null;
        this.f24986c = serverConfigStorageProvider;
    }

    public static final String b(b bVar) {
        return C.p(">> API key    : ", bVar.f24989f);
    }

    public static final String c(b bVar) {
        return bVar + " for " + bVar.c() + " executed successfully.";
    }

    public static final String d() {
        return "Experienced JSONException while retrieving parameters. Returning null.";
    }

    public static final String f() {
        return "******************************************************************";
    }

    public static final String g() {
        return "******************************************************************";
    }

    public static final String h() {
        return "**                        !! WARNING !!                         **";
    }

    public static final String i() {
        return "**  The current API key/endpoint combination is invalid. This   **";
    }

    public static final String j() {
        return "** is potentially an integration error. Please ensure that your **";
    }

    public static final String k() {
        return "**     API key AND custom endpoint information are correct.     **";
    }

    @Override // com.braze.requests.o
    public void a(com.braze.events.e internalPublisher, com.braze.events.e externalPublisher, com.braze.models.response.g apiResponse) {
        Intrinsics.d(internalPublisher, "internalPublisher");
        Intrinsics.d(externalPublisher, "externalPublisher");
        Intrinsics.d(apiResponse, "apiResponse");
        com.braze.models.response.i iVar = apiResponse.f24903e;
        if (iVar != null) {
            ((com.braze.events.d) externalPublisher).b(new BrazeSdkAuthenticationErrorEvent(new com.braze.models.response.h(iVar.f24918a, iVar.f24919b, iVar.f24920c, null)), BrazeSdkAuthenticationErrorEvent.class);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, (BrazeLogger.Priority) null, (Throwable) null, c() == m.n, new Y(12, this), 3, (Object) null);
    }

    public final com.braze.requests.util.d e() {
        return new com.braze.requests.util.d(Braze.INSTANCE.getApiEndpoint(this.f25085a.f25105b));
    }

    public String toString() {
        return hashCode() + " - " + JsonUtils.getPrettyPrintedString(b()) + "\nto target: " + e();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(com.braze.requests.util.d requestTarget, String str, k2 serverConfigStorageProvider) {
        super(requestTarget);
        Intrinsics.d(requestTarget, "requestTarget");
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        this.f24985b = str;
        this.f24986c = serverConfigStorageProvider;
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            com.braze.models.outgoing.h hVar = this.f24991h;
            if (hVar != null && !hVar.isEmpty()) {
                jSONObject.put("device", hVar.getKey());
            }
            String str = this.f24988e;
            if (str != null) {
                jSONObject.put("device_id", str);
            }
            Long l10 = this.f24987d;
            if (l10 != null) {
                jSONObject.put("time", l10);
            }
            String str2 = this.f24989f;
            if (str2 != null) {
                jSONObject.put("api_key", str2);
            }
            String str3 = this.f24990g;
            if (str3 != null) {
                jSONObject.put(HianalyticsBaseData.SDK_VERSION, str3);
            }
            return jSONObject;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new defpackage.c(1), 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.o
    public void a(com.braze.events.e internalPublisher, com.braze.events.e externalPublisher, com.braze.models.response.d responseError) {
        Intrinsics.d(internalPublisher, "internalPublisher");
        Intrinsics.d(externalPublisher, "externalPublisher");
        Intrinsics.d(responseError, "responseError");
        String a2 = responseError.a();
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.f25329W;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new V5.b(a2, 13), 6, (Object) null);
        if (responseError instanceof com.braze.models.response.e) {
            ((com.braze.events.d) internalPublisher).b(responseError, com.braze.models.response.e.class);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new W8.c(9), 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new W8.c(10), 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new W8.c(11), 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new W8.c(12), 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new W8.c(13), 6, (Object) null);
            final int i10 = 0;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0(this) { // from class: X5.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ com.braze.requests.b f18300b;

                {
                    this.f18300b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i10) {
                        case 0:
                            return com.braze.requests.b.b(this.f18300b);
                        default:
                            return com.braze.requests.b.a(this.f18300b);
                    }
                }
            }, 6, (Object) null);
            final int i11 = 1;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Function0(this) { // from class: X5.a

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ com.braze.requests.b f18300b;

                {
                    this.f18300b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    switch (i11) {
                        case 0:
                            return com.braze.requests.b.b(this.f18300b);
                        default:
                            return com.braze.requests.b.a(this.f18300b);
                    }
                }
            }, 6, (Object) null);
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new W8.c(8), 6, (Object) null);
        }
        if (responseError instanceof com.braze.models.response.h) {
            ((com.braze.events.d) externalPublisher).b(new BrazeSdkAuthenticationErrorEvent((com.braze.models.response.h) responseError), BrazeSdkAuthenticationErrorEvent.class);
        }
    }

    public static final String a(String str) {
        return C.p("Error occurred while executing Braze request: ", str);
    }

    public static final String a(b bVar) {
        return ">> Request Uri: " + bVar.e();
    }

    @Override // com.braze.requests.o
    public void a(com.braze.events.d internalPublisher) {
        Intrinsics.d(internalPublisher, "internalPublisher");
        internalPublisher.b(new com.braze.events.internal.r(this), com.braze.events.internal.r.class);
    }

    @Override // com.braze.requests.o
    public void a(com.braze.events.e internalPublisher) {
        Intrinsics.d(internalPublisher, "internalPublisher");
        ((com.braze.events.d) internalPublisher).b(new com.braze.events.internal.q(this), com.braze.events.internal.q.class);
    }

    public void a(HashMap existingHeaders) {
        Intrinsics.d(existingHeaders, "existingHeaders");
        existingHeaders.put("X-Braze-Api-Key", this.f24989f);
        String str = this.f24992i;
        if (str == null || str.length() == 0) {
            return;
        }
        existingHeaders.put("X-Braze-Auth-Signature", this.f24992i);
    }
}

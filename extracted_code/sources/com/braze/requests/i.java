package com.braze.requests;

import com.braze.events.internal.j;
import com.braze.events.internal.k;
import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import com.shakebugs.shake.chat.ChatNotification;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class i extends b {

    /* renamed from: j, reason: collision with root package name */
    public final m f25064j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k2 serverConfigStorageProvider, String urlBase, String str) {
        super(new com.braze.requests.util.d(urlBase.concat("feature_flags/sync")), str, serverConfigStorageProvider);
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(urlBase, "urlBase");
        this.f25064j = m.f25068e;
    }

    public static final String l() {
        return "Experienced JSONException while creating Feature Flags request. Returning null.";
    }

    public static final String m() {
        return "FeatureFlagsSyncRequest failed.";
    }

    public static final String n() {
        return "FeatureFlagsSyncRequest executed successfully.";
    }

    @Override // com.braze.requests.n
    public final boolean a() {
        return false;
    }

    @Override // com.braze.requests.b, com.braze.requests.n
    public final JSONObject b() {
        JSONObject b7 = super.b();
        if (b7 == null) {
            return null;
        }
        try {
            String str = this.f24985b;
            if (str != null && !StringsKt.G1(str)) {
                b7.put(ChatNotification.USER, this.f24985b);
                return b7;
            }
            return b7;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new W8.c(16), 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.n
    public final m c() {
        return this.f25064j;
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.e internalPublisher, com.braze.events.e externalPublisher, com.braze.models.response.g apiResponse) {
        Intrinsics.d(internalPublisher, "internalPublisher");
        Intrinsics.d(externalPublisher, "externalPublisher");
        Intrinsics.d(apiResponse, "apiResponse");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new W8.c(17), 7, (Object) null);
        ((com.braze.events.d) internalPublisher).b(new k(this), k.class);
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.e internalPublisher, com.braze.events.e externalPublisher, com.braze.models.response.d responseError) {
        Intrinsics.d(internalPublisher, "internalPublisher");
        Intrinsics.d(externalPublisher, "externalPublisher");
        Intrinsics.d(responseError, "responseError");
        super.a(internalPublisher, externalPublisher, responseError);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new W8.c(18), 6, (Object) null);
        ((com.braze.events.d) internalPublisher).b(new j(), j.class);
    }

    @Override // com.braze.requests.b, com.braze.requests.n
    public final void a(HashMap existingHeaders) {
        Intrinsics.d(existingHeaders, "existingHeaders");
        super.a(existingHeaders);
        existingHeaders.put("X-Braze-DataRequest", "true");
        existingHeaders.put("X-Braze-FeatureFlagsRequest", "true");
    }
}

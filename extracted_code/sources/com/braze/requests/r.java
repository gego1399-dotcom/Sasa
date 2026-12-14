package com.braze.requests;

import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import com.shakebugs.shake.chat.ChatNotification;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class r extends b {

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f25082j;

    /* renamed from: k, reason: collision with root package name */
    public final long f25083k;

    /* renamed from: l, reason: collision with root package name */
    public final List f25084l;
    public final m m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(k2 serverConfigStorageProvider, String urlBase, String str, ArrayList campaignIds, long j10, List dedupeIds) {
        super(new com.braze.requests.util.d(urlBase.concat("push/redeliver")), str, serverConfigStorageProvider);
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(urlBase, "urlBase");
        Intrinsics.d(campaignIds, "campaignIds");
        Intrinsics.d(dedupeIds, "dedupeIds");
        this.f25082j = campaignIds;
        this.f25083k = j10;
        this.f25084l = dedupeIds;
        this.m = m.f25074k;
    }

    public static final String l() {
        return "Experienced JSONException while creating PushMaxSendRequest. Returning null.";
    }

    public static final String m() {
        return "PushMaxSendRequest executed successfully.";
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
            }
            b7.put("campaign_ids", new JSONArray((Collection) this.f25082j));
            b7.put("last_sync_at", this.f25083k);
            if (!this.f25084l.isEmpty()) {
                b7.put("dedupe_ids", new JSONArray((Collection) this.f25084l));
            }
            return b7;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new W8.c(20), 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.n
    public final m c() {
        return this.m;
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.e internalPublisher, com.braze.events.e externalPublisher, com.braze.models.response.g apiResponse) {
        Intrinsics.d(internalPublisher, "internalPublisher");
        Intrinsics.d(externalPublisher, "externalPublisher");
        Intrinsics.d(apiResponse, "apiResponse");
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new W8.c(21), 7, (Object) null);
        long j10 = apiResponse.f24911o;
        if (j10 != -1) {
            ((com.braze.events.d) internalPublisher).b(new com.braze.events.internal.p(j10), com.braze.events.internal.p.class);
        }
    }
}

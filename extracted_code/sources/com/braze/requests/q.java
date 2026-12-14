package com.braze.requests;

import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import com.shakebugs.shake.chat.ChatNotification;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class q extends b {

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f25079j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f25080k;

    /* renamed from: l, reason: collision with root package name */
    public final m f25081l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(k2 serverConfigStorageProvider, String urlBase, String str, ArrayList pushDeliveryEvents) {
        super(new com.braze.requests.util.d(urlBase.concat("push/delivery_events")), str, serverConfigStorageProvider);
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(urlBase, "urlBase");
        Intrinsics.d(pushDeliveryEvents, "pushDeliveryEvents");
        this.f25079j = pushDeliveryEvents;
        this.f25080k = pushDeliveryEvents.isEmpty();
        this.f25081l = m.f25071h;
    }

    public static final String d() {
        return "Experienced JSONException while creating PushDeliverySendRequest. Returning null.";
    }

    @Override // com.braze.requests.n
    public final boolean a() {
        return this.f25080k;
    }

    @Override // com.braze.requests.b, com.braze.requests.n
    public final JSONObject b() {
        JSONObject b7 = super.b();
        if (b7 == null) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f25079j.iterator();
            while (it.hasNext()) {
                com.braze.models.push.a aVar = (com.braze.models.push.a) it.next();
                aVar.f24855e.setValue(aVar, com.braze.models.outgoing.event.b.f24850h[0], this.f24985b);
                jSONArray.put(aVar.getJsonKey());
            }
            b7.put("events", jSONArray);
            String str = this.f24985b;
            if (str != null && !StringsKt.G1(str)) {
                b7.put(ChatNotification.USER, this.f24985b);
            }
            return b7;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new W8.c(19), 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.n
    public final m c() {
        return this.f25081l;
    }
}

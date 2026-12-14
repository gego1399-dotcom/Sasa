package com.braze.requests;

import A.B;
import com.braze.managers.d1;
import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import com.shakebugs.shake.chat.ChatNotification;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class w extends b {

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f25114j;

    /* renamed from: k, reason: collision with root package name */
    public final m f25115k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(k2 serverConfigStorageProvider, String urlBase, String str, ArrayList logs) {
        super(new com.braze.requests.util.d(urlBase.concat("debugger/log"), true), str, serverConfigStorageProvider);
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(urlBase, "urlBase");
        Intrinsics.d(logs, "logs");
        this.f25114j = logs;
        this.f25115k = m.n;
    }

    public static final String d() {
        return "Experienced JSONException while creating SDK Debugger Log request. Returning null.";
    }

    @Override // com.braze.requests.n
    public final boolean a() {
        return this.f25114j.isEmpty();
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
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f25114j.iterator();
            while (it.hasNext()) {
                com.braze.models.o oVar = (com.braze.models.o) it.next();
                oVar.getClass();
                jSONArray.put(new JSONObject().put("log", oVar.f24846a).put("time", oVar.f24847b));
            }
            b7.put("data", new JSONArray().put(new JSONObject().put("type", "sdk_event_log").put("data", jSONArray)));
            return b7;
        } catch (JSONException e10) {
            BrazeLogger.INSTANCE.brazelog((Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, true, (Function0<String>) new W8.c(23));
            return null;
        }
    }

    @Override // com.braze.requests.n
    public final m c() {
        return this.f25115k;
    }

    @Override // com.braze.requests.b, com.braze.requests.o
    public final void a(com.braze.events.e internalPublisher, com.braze.events.e externalPublisher, com.braze.models.response.d responseError) {
        Intrinsics.d(internalPublisher, "internalPublisher");
        Intrinsics.d(externalPublisher, "externalPublisher");
        Intrinsics.d(responseError, "responseError");
        super.a(internalPublisher, externalPublisher, responseError);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, true, (Function0) new X5.d(responseError, 2), 3, (Object) null);
        ((com.braze.events.d) internalPublisher).b(new com.braze.events.internal.t(new d1()), com.braze.events.internal.t.class);
    }

    public static final String a(com.braze.models.response.d dVar) {
        return B.m("SDK Debugger Log Request failed ", dVar.a(), ". Disabling SDK Debugger.");
    }

    @Override // com.braze.requests.b, com.braze.requests.n
    public final void a(HashMap existingHeaders) {
        Intrinsics.d(existingHeaders, "existingHeaders");
        super.a(existingHeaders);
        existingHeaders.put("X-Braze-Rec-Auth-Code", this.f24986c.y());
    }
}

package com.braze.requests;

import com.braze.storage.k2;
import com.braze.support.BrazeLogger;
import com.shakebugs.shake.chat.ChatNotification;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class g extends b {

    /* renamed from: j, reason: collision with root package name */
    public final m f25061j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k2 serverConfigStorageProvider, String urlBase, String str) {
        super(new com.braze.requests.util.d(urlBase.concat("dust/config")), str, serverConfigStorageProvider);
        Intrinsics.d(serverConfigStorageProvider, "serverConfigStorageProvider");
        Intrinsics.d(urlBase, "urlBase");
        this.f25061j = m.f25076o;
    }

    public static final String l() {
        return "Experienced JSONException while creating DUST config request. Returning null.";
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
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new W8.c(15), 4, (Object) null);
            return null;
        }
    }

    @Override // com.braze.requests.n
    public final m c() {
        return this.f25061j;
    }
}

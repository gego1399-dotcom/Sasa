package com.braze.triggers.actions;

import B5.C0180f;
import Rh.C;
import android.content.Context;
import c6.C1595h;
import com.braze.enums.inappmessage.MessageType;
import com.braze.events.internal.m;
import com.braze.managers.r;
import com.braze.models.inappmessage.InAppMessageBase;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.braze.triggers.actions.c;
import e6.C3185a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.y;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class c extends h {

    /* renamed from: g, reason: collision with root package name */
    public final InAppMessageBase f25360g;

    /* renamed from: h, reason: collision with root package name */
    public final JSONObject f25361h;

    /* renamed from: i, reason: collision with root package name */
    public final r f25362i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(JSONObject json, r brazeManager) {
        super(json);
        Intrinsics.d(json, "json");
        Intrinsics.d(brazeManager, "brazeManager");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new C0180f(json, 17), 6, (Object) null);
        JSONObject jSONObject = json.getJSONObject("data");
        this.f25362i = brazeManager;
        this.f25361h = jSONObject;
        Intrinsics.checkNotNull(jSONObject);
        InAppMessageBase a2 = com.braze.support.r.a(jSONObject, brazeManager);
        this.f25360g = a2;
        if (a2 != null) {
            return;
        }
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C1595h(8), 6, (Object) null);
        throw new IllegalArgumentException(C.p("Failed to parse in-app message triggered action with JSON: ", JsonUtils.getPrettyPrintedString(json)));
    }

    public static final String a(c cVar) {
        InAppMessageBase inAppMessageBase = cVar.f25360g;
        return "Failed to return remote paths to assets for type: " + (inAppMessageBase != null ? inAppMessageBase.getMessageType() : null);
    }

    public static final String c(com.braze.triggers.events.b bVar) {
        return "Cannot perform triggered action for " + bVar + " due to in-app message json being null";
    }

    public static final String d(com.braze.triggers.events.b bVar) {
        return "Cannot perform triggered action for " + bVar + " due to deserialized in-app message being null";
    }

    public static final String e() {
        return "In-app message has no remote assets for prefetch. Returning empty list.";
    }

    public static final String f() {
        return "Failed to parse in-app message triggered action.";
    }

    public static final String g() {
        return "Caught exception while performing triggered action.";
    }

    @Override // com.braze.triggers.actions.a
    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        InAppMessageBase inAppMessageBase = this.f25360g;
        List<String> remoteAssetPathsForPrefetch = inAppMessageBase != null ? inAppMessageBase.getRemoteAssetPathsForPrefetch() : null;
        if (remoteAssetPathsForPrefetch == null || remoteAssetPathsForPrefetch.isEmpty()) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C1595h(10), 7, (Object) null);
            return arrayList;
        }
        InAppMessageBase inAppMessageBase2 = this.f25360g;
        MessageType messageType = inAppMessageBase2 != null ? inAppMessageBase2.getMessageType() : null;
        int i10 = messageType == null ? -1 : b.f25359a[messageType.ordinal()];
        if (i10 == 1) {
            arrayList.add(new com.braze.triggers.utils.a(com.braze.triggers.enums.b.f25407a, remoteAssetPathsForPrefetch.get(0)));
            return arrayList;
        }
        if (i10 == 2 || i10 == 3 || i10 == 4) {
            arrayList.add(new com.braze.triggers.utils.a(com.braze.triggers.enums.b.f25408b, remoteAssetPathsForPrefetch.get(0)));
            return arrayList;
        }
        if (i10 != 5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C3185a(this, 1), 6, (Object) null);
            return arrayList;
        }
        Iterator<String> it = remoteAssetPathsForPrefetch.iterator();
        while (it.hasNext()) {
            arrayList.add(new com.braze.triggers.utils.a(com.braze.triggers.enums.b.f25409c, it.next()));
        }
        return arrayList;
    }

    @Override // com.braze.triggers.actions.g, com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut */
    public final Object getJsonKey() {
        try {
            JSONObject jsonKey = super.getJsonKey();
            if (jsonKey != null) {
                InAppMessageBase inAppMessageBase = this.f25360g;
                jsonKey.put("data", inAppMessageBase != null ? inAppMessageBase.getJsonKey() : null);
                jsonKey.put("type", "inapp");
                return jsonKey;
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    public static final String a(JSONObject jSONObject) {
        return C.p("Attempting to parse in-app message triggered action with JSON: ", JsonUtils.getPrettyPrintedString(jSONObject));
    }

    @Override // com.braze.triggers.actions.a
    public final void a(Context context, com.braze.events.e internalEventPublisher, final com.braze.triggers.events.b triggerEvent, long j10) {
        Intrinsics.d(context, "context");
        Intrinsics.d(internalEventPublisher, "internalEventPublisher");
        Intrinsics.d(triggerEvent, "triggerEvent");
        try {
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            final int i10 = 0;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C3185a(this, 0), 7, (Object) null);
            JSONObject jSONObject = this.f25361h;
            if (jSONObject == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, new Function0() { // from class: e6.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i10) {
                            case 0:
                                return c.c(triggerEvent);
                            default:
                                return c.d(triggerEvent);
                        }
                    }
                }, 6, (Object) null);
                return;
            }
            InAppMessageBase a2 = com.braze.support.r.a(jSONObject, this.f25362i);
            String a10 = triggerEvent.a();
            int i11 = com.braze.triggers.events.h.f25416g;
            final int i12 = 1;
            if (Intrinsics.areEqual(a10, "test")) {
                if (a2 != null) {
                    a2.setTestSend(true);
                }
                this.f25361h.put("is_test_send", true);
            }
            if (a2 == null) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) null, false, new Function0() { // from class: e6.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        switch (i12) {
                            case 0:
                                return c.c(triggerEvent);
                            default:
                                return c.d(triggerEvent);
                        }
                    }
                }, 6, (Object) null);
                return;
            }
            a2.setLocalPrefetchedAssetPaths(y.y(this.f25374f));
            a2.setExpirationTimestamp(j10);
            ((com.braze.events.d) internalEventPublisher).b(new m(triggerEvent, this, a2, this.f25362i.f24748b), m.class);
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new C1595h(9), 4, (Object) null);
        }
    }

    public static final String b(c cVar) {
        return C.j(cVar.d().d(), "Attempting to publish in-app message after delay of ", " seconds.");
    }
}

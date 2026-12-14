package com.braze.models.outgoing.event;

import B.C0132e;
import B.I;
import B5.C0179e;
import B5.C0184j;
import B5.C0199z;
import B5.Q;
import B5.S;
import B5.V;
import M5.C0599c;
import M5.m;
import M5.r;
import M5.s;
import M5.u;
import com.braze.enums.c;
import com.braze.enums.d;
import com.braze.enums.g;
import com.braze.models.FeatureFlag;
import com.braze.models.IBrazeLocation;
import com.braze.models.k;
import com.braze.models.outgoing.BrazeProperties;
import com.braze.models.q;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import com.shakebugs.shake.chat.ChatNotification;
import io.sentry.protocol.User;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.l;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a {
    public static final k b(String str, BrazeProperties brazeProperties) {
        JSONObject put = new JSONObject().put("n", str);
        if (brazeProperties != null && brazeProperties.getSize() > 0) {
            put.put("p", brazeProperties.getJsonKey());
        }
        d dVar = d.f24428e;
        Intrinsics.checkNotNull(put);
        return new b(dVar, put, 0.0d, 12);
    }

    public static final k d(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONObject.put("ids", jSONArray);
        return new b(d.f24435l, jSONObject, 0.0d, 12);
    }

    public static final k f(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONObject.put("ids", jSONArray);
        return new b(d.n, jSONObject, 0.0d, 12);
    }

    public static final k h(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONObject.put("ids", jSONArray);
        return new b(d.f24436o, jSONObject, 0.0d, 12);
    }

    public static final k j(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(str);
        jSONObject.put("ids", jSONArray);
        return new b(d.m, jSONObject, 0.0d, 12);
    }

    public static final k l(String str, String str2) {
        return new b(d.u, b.f24849g.a(str, (String) null, str2), 0.0d, 12);
    }

    public static final k n(String str, String str2) {
        return new b(d.f24441t, b.f24849g.a(str, (String) null, str2), 0.0d, 12);
    }

    public static final k p(String str, String str2) {
        JSONObject put = new JSONObject().put("cid", str).put("a", str2);
        d dVar = d.f24430g;
        Intrinsics.checkNotNull(put);
        return new b(dVar, put, 0.0d, 12);
    }

    public static final k r(String str, String str2) {
        JSONObject put = new JSONObject().put("key", str).put(AppMeasurementSdk.ConditionalUserProperty.VALUE, str2);
        d dVar = d.f24439r;
        Intrinsics.checkNotNull(put);
        return new b(dVar, put, 0.0d, 12);
    }

    public static final k t(String str, String str2) {
        JSONObject put = new JSONObject().put("a", str).put("l", str2);
        d dVar = d.f24444x;
        Intrinsics.checkNotNull(put);
        return new b(dVar, put, 0.0d, 12);
    }

    public final k a(String eventName, BrazeProperties brazeProperties) {
        Intrinsics.d(eventName, "eventName");
        return a(new C0184j(eventName, brazeProperties, 2));
    }

    public final k c(String cardId) {
        Intrinsics.d(cardId, "cardId");
        return a(new m(cardId, 19));
    }

    public final k e(String cardId) {
        Intrinsics.d(cardId, "cardId");
        return a(new m(cardId, 20));
    }

    public final k g(String cardId) {
        Intrinsics.d(cardId, "cardId");
        return a(new m(cardId, 21));
    }

    public final k i(String cardId) {
        Intrinsics.d(cardId, "cardId");
        return a(new m(cardId, 18));
    }

    public final k k(String triggerId, String str) {
        Intrinsics.d(triggerId, "triggerId");
        return a(new C0179e(triggerId, str, 15));
    }

    public final k m(String triggerId, String str) {
        Intrinsics.d(triggerId, "triggerId");
        return a(new C0179e(triggerId, str, 16));
    }

    public final k o(String campaignId, String pageId) {
        Intrinsics.d(campaignId, "campaignId");
        Intrinsics.d(pageId, "pageId");
        return a(new C0179e(campaignId, pageId, 14));
    }

    public final k q(String key, String value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        return a(new C0179e(key, value, 13));
    }

    public final k s(String alias, String label) {
        Intrinsics.d(alias, "alias");
        Intrinsics.d(label, "label");
        return a(new C0179e(alias, label, 19));
    }

    public static final k l(String str) {
        return new b(d.f24442v, b.f24849g.a(str, (String) null, (String) null), 0.0d, 12);
    }

    public final k a(final String productId, final String currencyCode, final BigDecimal price, final int i10, final BrazeProperties brazeProperties) {
        Intrinsics.d(productId, "productId");
        Intrinsics.d(currencyCode, "currencyCode");
        Intrinsics.d(price, "price");
        return a(new Function0() { // from class: S5.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return com.braze.models.outgoing.event.a.a(BrazeProperties.this, productId, currencyCode, price, i10);
            }
        });
    }

    public final k c(String trackingId, String str) {
        Intrinsics.d(trackingId, "trackingId");
        return a(new C0179e(trackingId, str, 17));
    }

    public final k e(String serializedEvent, String uniqueIdentifier) {
        Intrinsics.d(serializedEvent, "serializedEvent");
        Intrinsics.d(uniqueIdentifier, "uniqueIdentifier");
        return a(new S5.a(serializedEvent, uniqueIdentifier, 0));
    }

    public final k i(String triggerId, String buttonId) {
        Intrinsics.d(triggerId, "triggerId");
        Intrinsics.d(buttonId, "buttonId");
        return a(new C0179e(triggerId, buttonId, 18));
    }

    public final k k(String triggerId) {
        Intrinsics.d(triggerId, "triggerId");
        return a(new m(triggerId, 22));
    }

    public static final k a(BrazeProperties brazeProperties, String str, String str2, BigDecimal bigDecimal, int i10) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pid", str);
        jSONObject.put("c", str2);
        Intrinsics.d(bigDecimal, "<this>");
        BigDecimal scale = bigDecimal.setScale(2, RoundingMode.HALF_UP);
        Intrinsics.c(scale, "setScale(...)");
        jSONObject.put("p", scale.doubleValue());
        jSONObject.put("q", i10);
        if (brazeProperties != null && brazeProperties.getSize() > 0) {
            jSONObject.put("pr", brazeProperties.getJsonKey());
        }
        return new b(d.f24429f, jSONObject, 0.0d, 12);
    }

    public static final k b(IBrazeLocation iBrazeLocation) {
        return new b(d.f24427d, iBrazeLocation.getJsonKey(), 0.0d, 12);
    }

    public static final k d(String str, String str2) {
        JSONObject put = new JSONObject().put(User.JsonKeys.ID, str);
        if (str2 != null && str2.length() > 0) {
            put.put("bid", str2);
        }
        d dVar = d.f24421G;
        Intrinsics.checkNotNull(put);
        return new b(dVar, put, 0.0d, 12);
    }

    public static final k f(String str, String uniqueIdentifier) {
        q qVar;
        JSONObject jSONObject = new JSONObject(str);
        String value = jSONObject.getString("name");
        c cVar = d.f24425b;
        Intrinsics.checkNotNull(value);
        cVar.getClass();
        Intrinsics.d(value, "value");
        Object obj = d.f24426c.get(value);
        if (obj == null) {
            obj = d.f24423I;
        }
        d eventType = (d) obj;
        JSONObject eventData = jSONObject.getJSONObject("data");
        double d7 = jSONObject.getDouble("time");
        String optionalString = JsonUtils.getOptionalString(jSONObject, ChatNotification.USER);
        String optionalString2 = JsonUtils.getOptionalString(jSONObject, PerseusUserLocalDataStoreImpl.SESSION_ID_KEY);
        Intrinsics.checkNotNull(eventData);
        Intrinsics.d(eventType, "eventType");
        Intrinsics.d(eventData, "eventData");
        Intrinsics.d(uniqueIdentifier, "uniqueIdentifier");
        b bVar = new b(eventType, eventData, d7, uniqueIdentifier);
        bVar.f24855e.setValue(bVar, b.f24850h[0], optionalString);
        if (optionalString2 != null) {
            UUID fromString = UUID.fromString(optionalString2);
            Intrinsics.c(fromString, "fromString(...)");
            qVar = new q(fromString);
        } else {
            qVar = null;
        }
        bVar.a(qVar);
        return bVar;
    }

    public static final k j(String str, String str2) {
        return new b(d.f24443w, b.f24849g.a(str, str2, (String) null), 0.0d, 12);
    }

    public static final k b(Throwable th2, q qVar, boolean z5) {
        String str;
        String name = th2.getClass().getName();
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        if (qVar != null) {
            str = "session_id: " + qVar;
        } else {
            str = null;
        }
        b.f24849g.getClass();
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        String stringWriter2 = stringWriter.toString();
        Intrinsics.c(stringWriter2, "toString(...)");
        JSONObject put = new JSONObject().put("e", l.Y0("\n                original_sdk_version: 40.1.1\n                exception_class: " + name + "\n                available_cpus: " + availableProcessors + "\n                " + str + "\n                " + StringsKt.d2(5000, stringWriter2) + "\n            "));
        if (!z5) {
            put.put("nop", true);
        }
        d dVar = d.f24433j;
        Intrinsics.checkNotNull(put);
        return new b(dVar, put, 0.0d, 12);
    }

    public final k a(IBrazeLocation location) {
        Intrinsics.d(location, "location");
        return a(new u(location, 1));
    }

    public final k a(Throwable throwable, q qVar, boolean z5) {
        Intrinsics.d(throwable, "throwable");
        return a(new C0199z(2, throwable, qVar, z5));
    }

    public final k a(FeatureFlag ff2) {
        Intrinsics.d(ff2, "ff");
        return a(new r(ff2, 5));
    }

    public final k a(String trackingId) {
        Intrinsics.d(trackingId, "trackingId");
        return a(new m(trackingId, 23));
    }

    public final k a(String customUserAttributeKey, int i10) {
        Intrinsics.d(customUserAttributeKey, "customUserAttributeKey");
        return a(new Q(customUserAttributeKey, i10, 1));
    }

    public final k a(String key, String value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        return a(new C0179e(key, value, 20));
    }

    public final k a(String key, String[] strArr) {
        Intrinsics.d(key, "key");
        return a(new C0132e(25, key, strArr));
    }

    public final k a(q sessionId) {
        Intrinsics.d(sessionId, "sessionId");
        return a(new I(27, sessionId));
    }

    public static final k b(FeatureFlag featureFlag) {
        JSONObject put = new JSONObject().put("fid", featureFlag.getId()).put("fts", featureFlag.getTrackingString());
        d dVar = d.f24419E;
        Intrinsics.checkNotNull(put);
        return new b(dVar, put, 0.0d, 12);
    }

    public final k a(long j10) {
        return a(new C0599c(j10, 9));
    }

    public final k a(String key, double d7, double d8) {
        Intrinsics.d(key, "key");
        return a(new V(key, d7, d8, 1));
    }

    public final k a(String key, JSONObject json) {
        Intrinsics.d(key, "key");
        Intrinsics.d(json, "json");
        return a(new S(json, key, 1));
    }

    public final k a(String subscriptionGroupId, g subscriptionGroupStatus) {
        Intrinsics.d(subscriptionGroupId, "subscriptionGroupId");
        Intrinsics.d(subscriptionGroupStatus, "subscriptionGroupStatus");
        return a(new C0132e(24, subscriptionGroupId, subscriptionGroupStatus));
    }

    public static final k b(String str) {
        JSONObject put = new JSONObject().put("ids", JsonUtils.constructJsonArray(new String[]{str}));
        d dVar = d.f24420F;
        Intrinsics.checkNotNull(put);
        return new b(dVar, put, 0.0d, 12);
    }

    public final JSONObject a(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        if (str != null && str.length() != 0) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(str);
            jSONObject.put("trigger_ids", jSONArray);
        }
        if (str2 != null && str2.length() != 0) {
            jSONObject.put("bid", str2);
        }
        if (str3 != null) {
            jSONObject.put("message_extras", str3);
            return jSONObject;
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new Q5.a(9), 6, (Object) null);
        return jSONObject;
    }

    public static final k b(String str, int i10) {
        JSONObject put = new JSONObject().put("key", str).put(AppMeasurementSdk.ConditionalUserProperty.VALUE, i10);
        d dVar = d.f24437p;
        Intrinsics.checkNotNull(put);
        return new b(dVar, put, 0.0d, 12);
    }

    public static final k b(String str, String str2) {
        JSONObject put = new JSONObject().put("key", str).put(AppMeasurementSdk.ConditionalUserProperty.VALUE, str2);
        d dVar = d.f24438q;
        Intrinsics.checkNotNull(put);
        return new b(dVar, put, 0.0d, 12);
    }

    public static final String a() {
        return "Message extras are null, not adding to event";
    }

    public final k a(Function0 function0) {
        try {
            return (k) function0.invoke();
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new s(19), 4, (Object) null);
            return null;
        }
    }

    public static final k b(String str, String[] strArr) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", str);
        if (strArr == null) {
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, JSONObject.NULL);
        } else {
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, JsonUtils.constructJsonArray(strArr));
        }
        return new b(d.f24440s, jSONObject, 0.0d, 12);
    }

    public static final k b(q qVar) {
        b bVar = new b(d.f24445y, (JSONObject) null, 0.0d, 14);
        bVar.a(qVar);
        return bVar;
    }

    public static final k b(long j10) {
        JSONObject put = new JSONObject().put("d", j10);
        d dVar = d.f24446z;
        Intrinsics.checkNotNull(put);
        return new b(dVar, put, 0.0d, 12);
    }

    public static final k b(String str, double d7, double d8) {
        JSONObject put = new JSONObject().put("key", str).put(Param.LATITUDE, d7).put(Param.LONGITUDE, d8);
        d dVar = d.f24415A;
        Intrinsics.checkNotNull(put);
        return new b(dVar, put, 0.0d, 12);
    }

    public static final k b(String str, JSONObject jSONObject) {
        JSONObject put = new JSONObject().put("key", str).put(AppMeasurementSdk.ConditionalUserProperty.VALUE, jSONObject);
        d dVar = d.f24417C;
        Intrinsics.checkNotNull(put);
        return new b(dVar, put, 0.0d, 12);
    }

    public static final k b(String str, g gVar) {
        String str2;
        JSONObject put = new JSONObject().put("group_id", str);
        int ordinal = gVar.ordinal();
        if (ordinal == 0) {
            str2 = "subscribed";
        } else if (ordinal == 1) {
            str2 = "unsubscribed";
        } else {
            throw new NoWhenBranchMatchedException();
        }
        JSONObject put2 = put.put("status", str2);
        d dVar = d.f24418D;
        Intrinsics.checkNotNull(put2);
        return new b(dVar, put2, 0.0d, 12);
    }

    public static final String b() {
        return "Failed to create event";
    }
}

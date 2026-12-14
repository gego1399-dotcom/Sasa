package com.braze.models;

import A.B;
import M5.r;
import M5.v;
import Rh.C;
import com.braze.support.BrazeLogger;
import com.braze.support.JsonUtils;
import io.sentry.protocol.User;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.json.JSONException;
import org.json.JSONObject;
import vl.InterfaceC5073b;
import wl.AbstractC5155i0;
import wl.t0;
import wl.y0;

@sl.g
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0087\b\u0018\u0000 62\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u000278B-\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bB-\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\rBA\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\n\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010'\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0001¢\u0006\u0004\b%\u0010&R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010(\u0012\u0004\b*\u0010+\u001a\u0004\b)\u0010\u0019R \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010,\u0012\u0004\b/\u0010+\u001a\u0004\b-\u0010.R\u001a\u0010\b\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\b\u0010(\u0012\u0004\b0\u0010+R\"\u0010\t\u001a\u0004\u0018\u00010\u00048\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\t\u0010(\u0012\u0004\b2\u0010+\u001a\u0004\b1\u0010\u0019R\u001b\u0010\f\u001a\u00020\u00028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u0010\u0014¨\u00069"}, d2 = {"Lcom/braze/models/FeatureFlag;", "Lcom/braze/models/IPutIntoJson;", "Lorg/json/JSONObject;", "", "", User.JsonKeys.ID, "", "enabled", "propertiesJson", "trackingString", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "properties", "(Ljava/lang/String;ZLorg/json/JSONObject;Ljava/lang/String;)V", "", "seen0", "Lwl/t0;", "serializationConstructorMarker", "(ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lwl/t0;)V", "forJsonPut", "()Lorg/json/JSONObject;", "deepcopy$android_sdk_base_release", "()Lcom/braze/models/FeatureFlag;", "deepcopy", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "self", "Lvl/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$android_sdk_base_release", "(Lcom/braze/models/FeatureFlag;Lvl/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "Ljava/lang/String;", "getId", "getId$annotations", "()V", "Z", "getEnabled", "()Z", "getEnabled$annotations", "getPropertiesJson$annotations", "getTrackingString$android_sdk_base_release", "getTrackingString$android_sdk_base_release$annotations", "properties$delegate", "Lkotlin/Lazy;", "getProperties", "Companion", "com/braze/models/j", "com/braze/models/i", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class FeatureFlag implements IPutIntoJson<JSONObject> {
    public static final j Companion = new j();
    private final boolean enabled;
    private final String id;

    /* renamed from: properties$delegate, reason: from kotlin metadata */
    private final Lazy properties;
    private final String propertiesJson;
    private final String trackingString;

    public /* synthetic */ FeatureFlag(int i10, String str, boolean z5, String str2, String str3, t0 t0Var) {
        if (7 != (i10 & 7)) {
            AbstractC5155i0.j(i10, 7, i.f24834a.getDescriptor());
            throw null;
        }
        this.id = str;
        this.enabled = z5;
        this.propertiesJson = str2;
        if ((i10 & 8) == 0) {
            this.trackingString = null;
        } else {
            this.trackingString = str3;
        }
        this.properties = LazyKt.lazy(new r(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JSONObject _init_$lambda$4(FeatureFlag featureFlag) {
        try {
            return StringsKt.G1(featureFlag.propertiesJson) ? new JSONObject() : new JSONObject(featureFlag.propertiesJson);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) featureFlag, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new r(featureFlag, 4), 4, (Object) null);
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String _init_$lambda$4$lambda$3(FeatureFlag featureFlag) {
        return C.p("Failed to parse properties JSON: ", featureFlag.propertiesJson);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String forJsonPut$lambda$2() {
        return "Caught exception creating FeatureFlag Json.";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final JSONObject properties_delegate$lambda$1(FeatureFlag featureFlag) {
        try {
            return StringsKt.G1(featureFlag.propertiesJson) ? new JSONObject() : new JSONObject(featureFlag.propertiesJson);
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) featureFlag, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new r(featureFlag, 3), 4, (Object) null);
            return new JSONObject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String properties_delegate$lambda$1$lambda$0(FeatureFlag featureFlag) {
        return C.p("Failed to parse properties JSON: ", featureFlag.propertiesJson);
    }

    public static final /* synthetic */ void write$Self$android_sdk_base_release(FeatureFlag self, InterfaceC5073b output, SerialDescriptor serialDesc) {
        za.f fVar = (za.f) output;
        fVar.L(serialDesc, 0, self.id);
        fVar.E(serialDesc, 1, self.enabled);
        fVar.L(serialDesc, 2, self.propertiesJson);
        if (!fVar.k(serialDesc) && self.trackingString == null) {
            return;
        }
        fVar.g(serialDesc, 3, y0.f57262a, self.trackingString);
    }

    public final FeatureFlag deepcopy$android_sdk_base_release() {
        return new FeatureFlag(this.id, this.enabled, JsonUtils.deepcopy(getProperties()), this.trackingString);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureFlag)) {
            return false;
        }
        FeatureFlag featureFlag = (FeatureFlag) other;
        return Intrinsics.areEqual(this.id, featureFlag.id) && this.enabled == featureFlag.enabled && Intrinsics.areEqual(this.propertiesJson, featureFlag.propertiesJson) && Intrinsics.areEqual(this.trackingString, featureFlag.trackingString);
    }

    public final String getId() {
        return this.id;
    }

    public JSONObject getProperties() {
        return (JSONObject) this.properties.getValue();
    }

    /* renamed from: getTrackingString$android_sdk_base_release, reason: from getter */
    public final String getTrackingString() {
        return this.trackingString;
    }

    public int hashCode() {
        int e10 = C.e(B.h(this.id.hashCode() * 31, 31, this.enabled), 31, this.propertiesJson);
        String str = this.trackingString;
        return e10 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.id;
        boolean z5 = this.enabled;
        String str2 = this.propertiesJson;
        String str3 = this.trackingString;
        StringBuilder sb2 = new StringBuilder("FeatureFlag(id=");
        sb2.append(str);
        sb2.append(", enabled=");
        sb2.append(z5);
        sb2.append(", propertiesJson=");
        return B.r(sb2, str2, ", trackingString=", str3, ")");
    }

    @Override // com.braze.models.IPutIntoJson
    /* renamed from: forJsonPut, reason: avoid collision after fix types in other method */
    public JSONObject getKey() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(User.JsonKeys.ID, this.id);
            jSONObject.put("enabled", this.enabled);
            jSONObject.put("properties", getProperties());
            jSONObject.put("fts", this.trackingString);
            return jSONObject;
        } catch (JSONException e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new v(29), 4, (Object) null);
            return jSONObject;
        }
    }

    public FeatureFlag(String id2, boolean z5, String propertiesJson, String str) {
        Intrinsics.d(id2, "id");
        Intrinsics.d(propertiesJson, "propertiesJson");
        this.id = id2;
        this.enabled = z5;
        this.propertiesJson = propertiesJson;
        this.trackingString = str;
        this.properties = LazyKt.lazy(new r(this, 1));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FeatureFlag(java.lang.String r2, boolean r3, org.json.JSONObject r4, java.lang.String r5) {
        /*
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.Intrinsics.d(r2, r0)
            java.lang.String r0 = "properties"
            kotlin.jvm.internal.Intrinsics.d(r4, r0)
            java.lang.String r4 = r4.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.c(r4, r0)
            r1.<init>(r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.models.FeatureFlag.<init>(java.lang.String, boolean, org.json.JSONObject, java.lang.String):void");
    }
}

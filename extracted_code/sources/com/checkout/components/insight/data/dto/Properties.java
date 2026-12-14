package com.checkout.components.insight.data.dto;

import A.B;
import Ig.InterfaceC0529o;
import Ig.InterfaceC0532s;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b-\b\u0081\b\u0018\u00002\u00020\u0001Bý\u0001\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002\u0012\u0016\b\u0003\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002\u0012\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0086\u0002\u0010\u0017\u001a\u00020\u00002\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00022\u0016\b\u0003\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00022\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00022\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R.\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR(\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b#\u0010\u001e\u001a\u0004\b!\u0010\"R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010\u001e\u001a\u0004\b&\u0010'R\"\u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010%\u0012\u0004\b+\u0010\u001e\u001a\u0004\b*\u0010'R\"\u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010%\u0012\u0004\b.\u0010\u001e\u001a\u0004\b-\u0010'R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u0010%\u0012\u0004\b1\u0010\u001e\u001a\u0004\b0\u0010'R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u0010%\u0012\u0004\b4\u0010\u001e\u001a\u0004\b3\u0010'¨\u00065"}, d2 = {"Lcom/checkout/components/insight/data/dto/Properties;", "", "", "", "appearance", "componentCallbacks", "locale", "translations", "", "featureFlagsEnabled", "experiments", "integrationDomain", "url", "method", "componentName", "paymentMethodName", "actionType", "renderer", "paymentId", "result", "name", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "copy", "(Ljava/util/Map;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/checkout/components/insight/data/dto/Properties;", "b", "Ljava/util/Map;", "getComponentCallbacks", "()Ljava/util/Map;", "getComponentCallbacks$annotations", "()V", "e", "Ljava/util/List;", "getFeatureFlagsEnabled", "()Ljava/util/List;", "getFeatureFlagsEnabled$annotations", "g", "Ljava/lang/String;", "getIntegrationDomain", "()Ljava/lang/String;", "getIntegrationDomain$annotations", "j", "getComponentName", "getComponentName$annotations", "k", "getPaymentMethodName", "getPaymentMethodName$annotations", "l", "getActionType", "getActionType$annotations", "n", "getPaymentId", "getPaymentId$annotations", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Properties {

    /* renamed from: a, reason: collision with root package name */
    public final Map f25949a;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    public final Map componentCallbacks;

    /* renamed from: c, reason: collision with root package name */
    public final String f25951c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f25952d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final List featureFlagsEnabled;

    /* renamed from: f, reason: collision with root package name */
    public final Map f25954f;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final String integrationDomain;

    /* renamed from: h, reason: collision with root package name */
    public final String f25956h;

    /* renamed from: i, reason: collision with root package name */
    public final String f25957i;

    /* renamed from: j, reason: collision with root package name and from kotlin metadata */
    public final String componentName;

    /* renamed from: k, reason: collision with root package name and from kotlin metadata */
    public final String paymentMethodName;

    /* renamed from: l, reason: collision with root package name and from kotlin metadata */
    public final String actionType;
    public final String m;

    /* renamed from: n, reason: from kotlin metadata */
    public final String paymentId;

    /* renamed from: o, reason: collision with root package name */
    public final String f25961o;

    /* renamed from: p, reason: collision with root package name */
    public final String f25962p;

    public Properties(Map<String, ? extends Object> map, @InterfaceC0529o(name = "component_callbacks") Map<String, ? extends Object> map2, String str, Map<String, ? extends Object> map3, @InterfaceC0529o(name = "feature_flags_enabled") List<String> list, Map<String, ? extends Object> map4, @InterfaceC0529o(name = "integration_domain") String str2, String str3, String str4, @InterfaceC0529o(name = "component_name") String str5, @InterfaceC0529o(name = "payment_method_name") String str6, @InterfaceC0529o(name = "action_type") String str7, String str8, @InterfaceC0529o(name = "payment_id") String str9, String str10, String str11) {
        this.f25949a = map;
        this.componentCallbacks = map2;
        this.f25951c = str;
        this.f25952d = map3;
        this.featureFlagsEnabled = list;
        this.f25954f = map4;
        this.integrationDomain = str2;
        this.f25956h = str3;
        this.f25957i = str4;
        this.componentName = str5;
        this.paymentMethodName = str6;
        this.actionType = str7;
        this.m = str8;
        this.paymentId = str9;
        this.f25961o = str10;
        this.f25962p = str11;
    }

    @InterfaceC0529o(name = "action_type")
    public static /* synthetic */ void getActionType$annotations() {
    }

    @InterfaceC0529o(name = "component_callbacks")
    public static /* synthetic */ void getComponentCallbacks$annotations() {
    }

    @InterfaceC0529o(name = "component_name")
    public static /* synthetic */ void getComponentName$annotations() {
    }

    @InterfaceC0529o(name = "feature_flags_enabled")
    public static /* synthetic */ void getFeatureFlagsEnabled$annotations() {
    }

    @InterfaceC0529o(name = "integration_domain")
    public static /* synthetic */ void getIntegrationDomain$annotations() {
    }

    @InterfaceC0529o(name = "payment_id")
    public static /* synthetic */ void getPaymentId$annotations() {
    }

    @InterfaceC0529o(name = "payment_method_name")
    public static /* synthetic */ void getPaymentMethodName$annotations() {
    }

    public final Properties copy(Map<String, ? extends Object> appearance, @InterfaceC0529o(name = "component_callbacks") Map<String, ? extends Object> componentCallbacks, String locale, Map<String, ? extends Object> translations, @InterfaceC0529o(name = "feature_flags_enabled") List<String> featureFlagsEnabled, Map<String, ? extends Object> experiments, @InterfaceC0529o(name = "integration_domain") String integrationDomain, String url, String method, @InterfaceC0529o(name = "component_name") String componentName, @InterfaceC0529o(name = "payment_method_name") String paymentMethodName, @InterfaceC0529o(name = "action_type") String actionType, String renderer, @InterfaceC0529o(name = "payment_id") String paymentId, String result, String name) {
        return new Properties(appearance, componentCallbacks, locale, translations, featureFlagsEnabled, experiments, integrationDomain, url, method, componentName, paymentMethodName, actionType, renderer, paymentId, result, name);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Properties)) {
            return false;
        }
        Properties properties = (Properties) obj;
        return Intrinsics.areEqual(this.f25949a, properties.f25949a) && Intrinsics.areEqual(this.componentCallbacks, properties.componentCallbacks) && Intrinsics.areEqual(this.f25951c, properties.f25951c) && Intrinsics.areEqual(this.f25952d, properties.f25952d) && Intrinsics.areEqual(this.featureFlagsEnabled, properties.featureFlagsEnabled) && Intrinsics.areEqual(this.f25954f, properties.f25954f) && Intrinsics.areEqual(this.integrationDomain, properties.integrationDomain) && Intrinsics.areEqual(this.f25956h, properties.f25956h) && Intrinsics.areEqual(this.f25957i, properties.f25957i) && Intrinsics.areEqual(this.componentName, properties.componentName) && Intrinsics.areEqual(this.paymentMethodName, properties.paymentMethodName) && Intrinsics.areEqual(this.actionType, properties.actionType) && Intrinsics.areEqual(this.m, properties.m) && Intrinsics.areEqual(this.paymentId, properties.paymentId) && Intrinsics.areEqual(this.f25961o, properties.f25961o) && Intrinsics.areEqual(this.f25962p, properties.f25962p);
    }

    public final int hashCode() {
        Map map = this.f25949a;
        int hashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map map2 = this.componentCallbacks;
        int hashCode2 = (hashCode + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str = this.f25951c;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Map map3 = this.f25952d;
        int hashCode4 = (hashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        List list = this.featureFlagsEnabled;
        int hashCode5 = (hashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Map map4 = this.f25954f;
        int hashCode6 = (hashCode5 + (map4 == null ? 0 : map4.hashCode())) * 31;
        String str2 = this.integrationDomain;
        int hashCode7 = (hashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f25956h;
        int hashCode8 = (hashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f25957i;
        int hashCode9 = (hashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.componentName;
        int hashCode10 = (hashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.paymentMethodName;
        int hashCode11 = (hashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.actionType;
        int hashCode12 = (hashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.m;
        int hashCode13 = (hashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.paymentId;
        int hashCode14 = (hashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f25961o;
        int hashCode15 = (hashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f25962p;
        return hashCode15 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Properties(appearance=");
        sb2.append(this.f25949a);
        sb2.append(", componentCallbacks=");
        sb2.append(this.componentCallbacks);
        sb2.append(", locale=");
        sb2.append(this.f25951c);
        sb2.append(", translations=");
        sb2.append(this.f25952d);
        sb2.append(", featureFlagsEnabled=");
        sb2.append(this.featureFlagsEnabled);
        sb2.append(", experiments=");
        sb2.append(this.f25954f);
        sb2.append(", integrationDomain=");
        B.z(sb2, this.integrationDomain, ", url=", this.f25956h, ", method=");
        B.z(sb2, this.f25957i, ", componentName=", this.componentName, ", paymentMethodName=");
        B.z(sb2, this.paymentMethodName, ", actionType=", this.actionType, ", renderer=");
        B.z(sb2, this.m, ", paymentId=", this.paymentId, ", result=");
        return B.r(sb2, this.f25961o, ", name=", this.f25962p, ")");
    }

    public /* synthetic */ Properties(Map map, Map map2, String str, Map map3, List list, Map map4, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : map, (i10 & 2) != 0 ? null : map2, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : map3, (i10 & 16) != 0 ? null : list, (i10 & 32) != 0 ? null : map4, (i10 & 64) != 0 ? null : str2, (i10 & 128) != 0 ? null : str3, (i10 & 256) != 0 ? null : str4, (i10 & 512) != 0 ? null : str5, (i10 & 1024) != 0 ? null : str6, (i10 & 2048) != 0 ? null : str7, (i10 & 4096) != 0 ? null : str8, (i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? null : str9, (i10 & 16384) != 0 ? null : str10, (i10 & 32768) != 0 ? null : str11);
    }
}

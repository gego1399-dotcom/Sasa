package com.deliveryhero.adtechsdk.domain.model;

import A.B;
import Rh.C;
import com.adjust.sdk.Constants;
import com.huawei.hms.flutter.map.constants.Param;
import h1.AbstractC3533l;
import j0.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B©\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\u0015\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J\u0010\u00103\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u001fJ\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u0017\u0010;\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J \u0010<\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0006HÀ\u0003¢\u0006\u0002\b=J\u000e\u0010>\u001a\u00020\u0016HÀ\u0003¢\u0006\u0002\b?JÌ\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u001a\b\u0002\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u0016HÆ\u0001¢\u0006\u0002\u0010AJ\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010E\u001a\u00020\bHÖ\u0001J\t\u0010F\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010 \u001a\u0004\b#\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001aR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001aR\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR&\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0014\u0010\u0015\u001a\u00020\u0016X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020\u00168G¢\u0006\u0006\u001a\u0004\b-\u0010+R&\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u001d¨\u0006G"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "", "creativeUuid", "", "creativeType", "data", "", Param.HEIGHT, "", "mediaUrl", "redirectUrl", Param.WIDTH, "advertiserId", "advertiserParentId", "advertiserType", "adType", "events", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;", "", "Lcom/deliveryhero/adtechsdk/domain/model/AdTracker;", "mediaValue", "Lcom/deliveryhero/adtechsdk/domain/model/Media;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/deliveryhero/adtechsdk/domain/model/Media;)V", "getCreativeUuid", "()Ljava/lang/String;", "getCreativeType", "getData", "()Ljava/util/Map;", "getHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMediaUrl", "getRedirectUrl", "getWidth", "getAdvertiserId", "getAdvertiserParentId", "getAdvertiserType", "getAdType", "getEvents", "getTrackers$adtechsdk_core_release", "getMediaValue$adtechsdk_core_release", "()Lcom/deliveryhero/adtechsdk/domain/model/Media;", "media", "getMedia", "openMeasurementTrackers", "getOpenMeasurementTrackers$adtechsdk_core_release", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component13$adtechsdk_core_release", "component14", "component14$adtechsdk_core_release", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/deliveryhero/adtechsdk/domain/model/Media;)Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "equals", "", "other", "hashCode", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Creative {
    private final String adType;
    private final String advertiserId;
    private final String advertiserParentId;
    private final String advertiserType;
    private final String creativeType;
    private final String creativeUuid;
    private final Map<String, String> data;
    private final Map<String, String> events;
    private final Integer height;
    private final String mediaUrl;
    private final Media mediaValue;
    private final String redirectUrl;
    private final Map<InternalAdTrackerType, List<AdTracker>> trackers;
    private final Integer width;

    /* JADX WARN: Multi-variable type inference failed */
    public Creative(String creativeUuid, String creativeType, Map<String, String> data, Integer num, String str, String redirectUrl, Integer num2, String advertiserId, String advertiserParentId, String advertiserType, String adType, Map<String, String> map, Map<InternalAdTrackerType, ? extends List<AdTracker>> trackers, Media mediaValue) {
        Intrinsics.d(creativeUuid, "creativeUuid");
        Intrinsics.d(creativeType, "creativeType");
        Intrinsics.d(data, "data");
        Intrinsics.d(redirectUrl, "redirectUrl");
        Intrinsics.d(advertiserId, "advertiserId");
        Intrinsics.d(advertiserParentId, "advertiserParentId");
        Intrinsics.d(advertiserType, "advertiserType");
        Intrinsics.d(adType, "adType");
        Intrinsics.d(trackers, "trackers");
        Intrinsics.d(mediaValue, "mediaValue");
        this.creativeUuid = creativeUuid;
        this.creativeType = creativeType;
        this.data = data;
        this.height = num;
        this.mediaUrl = str;
        this.redirectUrl = redirectUrl;
        this.width = num2;
        this.advertiserId = advertiserId;
        this.advertiserParentId = advertiserParentId;
        this.advertiserType = advertiserType;
        this.adType = adType;
        this.events = map;
        this.trackers = trackers;
        this.mediaValue = mediaValue;
    }

    /* renamed from: component1, reason: from getter */
    public final String getCreativeUuid() {
        return this.creativeUuid;
    }

    /* renamed from: component10, reason: from getter */
    public final String getAdvertiserType() {
        return this.advertiserType;
    }

    /* renamed from: component11, reason: from getter */
    public final String getAdType() {
        return this.adType;
    }

    public final Map<String, String> component12() {
        return this.events;
    }

    public final Map<InternalAdTrackerType, List<AdTracker>> component13$adtechsdk_core_release() {
        return this.trackers;
    }

    /* renamed from: component14$adtechsdk_core_release, reason: from getter */
    public final Media getMediaValue() {
        return this.mediaValue;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCreativeType() {
        return this.creativeType;
    }

    public final Map<String, String> component3() {
        return this.data;
    }

    /* renamed from: component4, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    /* renamed from: component5, reason: from getter */
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    /* renamed from: component6, reason: from getter */
    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    /* renamed from: component7, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    /* renamed from: component8, reason: from getter */
    public final String getAdvertiserId() {
        return this.advertiserId;
    }

    /* renamed from: component9, reason: from getter */
    public final String getAdvertiserParentId() {
        return this.advertiserParentId;
    }

    public final Creative copy(String creativeUuid, String creativeType, Map<String, String> data, Integer height, String mediaUrl, String redirectUrl, Integer width, String advertiserId, String advertiserParentId, String advertiserType, String adType, Map<String, String> events, Map<InternalAdTrackerType, ? extends List<AdTracker>> trackers, Media mediaValue) {
        Intrinsics.d(creativeUuid, "creativeUuid");
        Intrinsics.d(creativeType, "creativeType");
        Intrinsics.d(data, "data");
        Intrinsics.d(redirectUrl, "redirectUrl");
        Intrinsics.d(advertiserId, "advertiserId");
        Intrinsics.d(advertiserParentId, "advertiserParentId");
        Intrinsics.d(advertiserType, "advertiserType");
        Intrinsics.d(adType, "adType");
        Intrinsics.d(trackers, "trackers");
        Intrinsics.d(mediaValue, "mediaValue");
        return new Creative(creativeUuid, creativeType, data, height, mediaUrl, redirectUrl, width, advertiserId, advertiserParentId, advertiserType, adType, events, trackers, mediaValue);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Creative)) {
            return false;
        }
        Creative creative = (Creative) other;
        return Intrinsics.areEqual(this.creativeUuid, creative.creativeUuid) && Intrinsics.areEqual(this.creativeType, creative.creativeType) && Intrinsics.areEqual(this.data, creative.data) && Intrinsics.areEqual(this.height, creative.height) && Intrinsics.areEqual(this.mediaUrl, creative.mediaUrl) && Intrinsics.areEqual(this.redirectUrl, creative.redirectUrl) && Intrinsics.areEqual(this.width, creative.width) && Intrinsics.areEqual(this.advertiserId, creative.advertiserId) && Intrinsics.areEqual(this.advertiserParentId, creative.advertiserParentId) && Intrinsics.areEqual(this.advertiserType, creative.advertiserType) && Intrinsics.areEqual(this.adType, creative.adType) && Intrinsics.areEqual(this.events, creative.events) && Intrinsics.areEqual(this.trackers, creative.trackers) && Intrinsics.areEqual(this.mediaValue, creative.mediaValue);
    }

    public final String getAdType() {
        return this.adType;
    }

    public final String getAdvertiserId() {
        return this.advertiserId;
    }

    public final String getAdvertiserParentId() {
        return this.advertiserParentId;
    }

    public final String getAdvertiserType() {
        return this.advertiserType;
    }

    public final String getCreativeType() {
        return this.creativeType;
    }

    public final String getCreativeUuid() {
        return this.creativeUuid;
    }

    public final Map<String, String> getData() {
        return this.data;
    }

    public final Map<String, String> getEvents() {
        return this.events;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Media getMedia() {
        return this.mediaValue;
    }

    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    public final Media getMediaValue$adtechsdk_core_release() {
        return this.mediaValue;
    }

    public final Map<InternalAdTrackerType, List<AdTracker>> getOpenMeasurementTrackers$adtechsdk_core_release() {
        Map<InternalAdTrackerType, List<AdTracker>> map = this.trackers;
        LinkedHashMap linkedHashMap = new LinkedHashMap(z.l(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((AdTracker) obj).getTagType() == AdTrackerTagType.OMSDK) {
                    arrayList.add(obj);
                }
            }
            linkedHashMap.put(key, arrayList);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (!((List) entry2.getValue()).isEmpty()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        return linkedHashMap2;
    }

    public final String getRedirectUrl() {
        return this.redirectUrl;
    }

    public final Map<InternalAdTrackerType, List<AdTracker>> getTrackers$adtechsdk_core_release() {
        return this.trackers;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int j10 = AbstractC3533l.j(C.e(this.creativeUuid.hashCode() * 31, 31, this.creativeType), 31, this.data);
        Integer num = this.height;
        int hashCode = (j10 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.mediaUrl;
        int e10 = C.e((hashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.redirectUrl);
        Integer num2 = this.width;
        int e11 = C.e(C.e(C.e(C.e((e10 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, this.advertiserId), 31, this.advertiserParentId), 31, this.advertiserType), 31, this.adType);
        Map<String, String> map = this.events;
        return this.mediaValue.hashCode() + AbstractC3533l.j((e11 + (map != null ? map.hashCode() : 0)) * 31, 31, this.trackers);
    }

    public String toString() {
        String str = this.creativeUuid;
        String str2 = this.creativeType;
        Map<String, String> map = this.data;
        Integer num = this.height;
        String str3 = this.mediaUrl;
        String str4 = this.redirectUrl;
        Integer num2 = this.width;
        String str5 = this.advertiserId;
        String str6 = this.advertiserParentId;
        String str7 = this.advertiserType;
        String str8 = this.adType;
        Map<String, String> map2 = this.events;
        Map<InternalAdTrackerType, List<AdTracker>> map3 = this.trackers;
        Media media = this.mediaValue;
        StringBuilder p10 = f.p("Creative(creativeUuid=", str, ", creativeType=", str2, ", data=");
        p10.append(map);
        p10.append(", height=");
        p10.append(num);
        p10.append(", mediaUrl=");
        B.z(p10, str3, ", redirectUrl=", str4, ", width=");
        p10.append(num2);
        p10.append(", advertiserId=");
        p10.append(str5);
        p10.append(", advertiserParentId=");
        B.z(p10, str6, ", advertiserType=", str7, ", adType=");
        p10.append(str8);
        p10.append(", events=");
        p10.append(map2);
        p10.append(", trackers=");
        p10.append(map3);
        p10.append(", mediaValue=");
        p10.append(media);
        p10.append(")");
        return p10.toString();
    }
}

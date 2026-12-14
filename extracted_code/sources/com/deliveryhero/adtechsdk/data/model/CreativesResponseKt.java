package com.deliveryhero.adtechsdk.data.model;

import com.adjust.sdk.Constants;
import com.deliveryhero.adtechsdk.data.model.AdTrackerData;
import com.deliveryhero.adtechsdk.data.model.AdTrackerTagTypeData;
import com.deliveryhero.adtechsdk.data.model.AdTrackerTypeData;
import com.deliveryhero.adtechsdk.data.model.CreativeData;
import com.deliveryhero.adtechsdk.data.model.CreativesResponse;
import com.deliveryhero.adtechsdk.domain.model.AdTracker;
import com.deliveryhero.adtechsdk.domain.model.AdTrackerTagType;
import com.deliveryhero.adtechsdk.domain.model.Creative;
import com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType;
import com.deliveryhero.adtechsdk.domain.model.Media;
import com.huawei.hms.flutter.map.constants.Param;
import com.oppwa.mobile.connect.provider.AsyncPaymentActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u0016\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0000\u001a2\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\n*\u0016\u0012\u0004\u0012\u00020\u000e\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f0\nH\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0007*\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\n2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a$\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f0\n2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\f2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002\u001a\f\u0010\u0005\u001a\u00020\u000b*\u00020\u000eH\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u000e*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0012H\u0000\u001a\f\u0010\u0005\u001a\u00020\r*\u00020\u000fH\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u000f*\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0004H\u0000\u001a\f\u0010\u0005\u001a\u00020\u001a*\u00020\u001bH\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u001b*\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0012H\u0000¨\u0006\u001d"}, d2 = {"fromJson", "Lcom/deliveryhero/adtechsdk/data/model/CreativesResponse;", "Lcom/deliveryhero/adtechsdk/data/model/CreativesResponse$Companion;", "json", "Lorg/json/JSONObject;", "toDomain", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "Lcom/deliveryhero/adtechsdk/data/model/CreativeData;", "media", "Lcom/deliveryhero/adtechsdk/domain/model/Media;", "", "Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;", "", "Lcom/deliveryhero/adtechsdk/domain/model/AdTracker;", "Lcom/deliveryhero/adtechsdk/data/model/AdTrackerTypeData;", "Lcom/deliveryhero/adtechsdk/data/model/AdTrackerData;", "Lcom/deliveryhero/adtechsdk/data/model/CreativeData$Companion;", "fromJsonMapStringString", "", "fromJsonMapAdTrackerTypeResponseListTrackerDataResponse", "fromJsonListTrackerDataResponse", "jsonArray", "Lorg/json/JSONArray;", "Lcom/deliveryhero/adtechsdk/data/model/AdTrackerTypeData$Companion;", "key", "Lcom/deliveryhero/adtechsdk/data/model/AdTrackerData$Companion;", "Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerTagType;", "Lcom/deliveryhero/adtechsdk/data/model/AdTrackerTagTypeData;", "Lcom/deliveryhero/adtechsdk/data/model/AdTrackerTagTypeData$Companion;", "adtechsdk-core_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CreativesResponseKt {
    public static final CreativesResponse fromJson(CreativesResponse.Companion companion, JSONObject json) {
        Intrinsics.d(companion, "<this>");
        Intrinsics.d(json, "json");
        JSONArray jSONArray = json.getJSONArray("creatives");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            CreativeData.Companion companion2 = CreativeData.INSTANCE;
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            Intrinsics.c(jSONObject, "getJSONObject(...)");
            arrayList.add(fromJson(companion2, jSONObject));
        }
        return new CreativesResponse(arrayList);
    }

    private static final List<AdTrackerData> fromJsonListTrackerDataResponse(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            AdTrackerData.Companion companion = AdTrackerData.INSTANCE;
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            Intrinsics.c(jSONObject, "getJSONObject(...)");
            arrayList.add(fromJson(companion, jSONObject));
        }
        return arrayList;
    }

    private static final Map<AdTrackerTypeData, List<AdTrackerData>> fromJsonMapAdTrackerTypeResponseListTrackerDataResponse(JSONObject jSONObject) {
        List<AdTrackerData> fromJsonListTrackerDataResponse;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            AdTrackerTypeData.Companion companion = AdTrackerTypeData.INSTANCE;
            Intrinsics.checkNotNull(next);
            AdTrackerTypeData fromJson = fromJson(companion, next);
            if (jSONObject.isNull(next)) {
                fromJsonListTrackerDataResponse = null;
            } else {
                JSONArray jSONArray = jSONObject.getJSONArray(next);
                Intrinsics.c(jSONArray, "getJSONArray(...)");
                fromJsonListTrackerDataResponse = fromJsonListTrackerDataResponse(jSONArray);
            }
            linkedHashMap.put(fromJson, fromJsonListTrackerDataResponse);
        }
        return linkedHashMap;
    }

    private static final Map<String, String> fromJsonMapStringString(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            linkedHashMap.put(next, jSONObject.getString(next));
        }
        return linkedHashMap;
    }

    public static final Creative toDomain(CreativeData creativeData, Media media) {
        Intrinsics.d(creativeData, "<this>");
        Intrinsics.d(media, "media");
        return new Creative(creativeData.getCreativeUuid(), creativeData.getCreativeType(), creativeData.getData(), creativeData.getHeight(), creativeData.getMediaUrl(), creativeData.getRedirectUrl(), creativeData.getWidth(), creativeData.getAdvertiserId(), creativeData.getAdvertiserParentId(), creativeData.getAdvertiserType(), creativeData.getAdType(), creativeData.getEvents(), toDomain(creativeData.getTrackers()), media);
    }

    public static /* synthetic */ Creative toDomain$default(CreativeData creativeData, Media media, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            media = Media.Unknown.INSTANCE;
        }
        return toDomain(creativeData, media);
    }

    public static final CreativeData fromJson(CreativeData.Companion companion, JSONObject json) {
        Intrinsics.d(companion, "<this>");
        Intrinsics.d(json, "json");
        String str = json.getString("campaign_creative_id").toString();
        String string = json.getString("creative_type");
        Intrinsics.c(string, "getString(...)");
        JSONObject jSONObject = json.getJSONObject("data");
        Intrinsics.c(jSONObject, "getJSONObject(...)");
        Map<String, String> fromJsonMapStringString = fromJsonMapStringString(jSONObject);
        Map<String, String> map = null;
        Integer valueOf = json.isNull(Param.HEIGHT) ? null : Integer.valueOf(json.getInt(Param.HEIGHT));
        String string2 = json.isNull("media_url") ? null : json.getString("media_url");
        String string3 = json.getString(AsyncPaymentActivity.EXTRA_REDIRECT_URL);
        Intrinsics.c(string3, "getString(...)");
        JSONObject jSONObject2 = json.getJSONObject(Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH);
        Intrinsics.c(jSONObject2, "getJSONObject(...)");
        Map<AdTrackerTypeData, List<AdTrackerData>> fromJsonMapAdTrackerTypeResponseListTrackerDataResponse = fromJsonMapAdTrackerTypeResponseListTrackerDataResponse(jSONObject2);
        Integer valueOf2 = json.isNull(Param.WIDTH) ? null : Integer.valueOf(json.getInt(Param.WIDTH));
        String string4 = json.getString("advertiser_id");
        Intrinsics.c(string4, "getString(...)");
        String string5 = json.getString("advertiser_parent_id");
        Intrinsics.c(string5, "getString(...)");
        String string6 = json.getString("advertiser_type");
        Intrinsics.c(string6, "getString(...)");
        String string7 = json.getString("ad_type");
        Intrinsics.c(string7, "getString(...)");
        if (!json.isNull("events")) {
            JSONObject jSONObject3 = json.getJSONObject("events");
            Intrinsics.c(jSONObject3, "getJSONObject(...)");
            map = fromJsonMapStringString(jSONObject3);
        }
        return new CreativeData(str, string, fromJsonMapStringString, string3, fromJsonMapAdTrackerTypeResponseListTrackerDataResponse, string4, string5, string6, string7, valueOf2, valueOf, string2, map);
    }

    public static final InternalAdTrackerType toDomain(AdTrackerTypeData adTrackerTypeData) {
        Intrinsics.d(adTrackerTypeData, "<this>");
        return InternalAdTrackerType.valueOf(adTrackerTypeData.name());
    }

    public static final AdTracker toDomain(AdTrackerData adTrackerData) {
        Intrinsics.d(adTrackerData, "<this>");
        return new AdTracker(adTrackerData.getTag(), toDomain(adTrackerData.getTagType()), adTrackerData.getTagVendor(), adTrackerData.getTagParams());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static final AdTrackerTypeData fromJson(AdTrackerTypeData.Companion companion, String key) {
        Intrinsics.d(companion, "<this>");
        Intrinsics.d(key, "key");
        switch (key.hashCode()) {
            case -2038469739:
                if (key.equals("DISPLAY_PREVIEW_VIEWABLE_IMPRESSION")) {
                    return AdTrackerTypeData.PREVIEW_VIEWABLE_IMPRESSION;
                }
                break;
            case -1893395108:
                if (key.equals("DISPLAY_VIDEO_THIRD_QUARTILE")) {
                    return AdTrackerTypeData.VIDEO_THIRD_QUARTILE;
                }
                break;
            case -1842951959:
                if (key.equals("DISPLAY_VIDEO_MIDPOINT")) {
                    return AdTrackerTypeData.VIDEO_MIDPOINT;
                }
                break;
            case -1744350325:
                if (key.equals("DISPLAY_CLICK")) {
                    return AdTrackerTypeData.CLICK;
                }
                break;
            case -1224392902:
                if (key.equals("DISPLAY_VIDEO_MUTE")) {
                    return AdTrackerTypeData.VIDEO_MUTE;
                }
                break;
            case -1200359967:
                if (key.equals("DISPLAY_FULLSCREEN_CLICK")) {
                    return AdTrackerTypeData.FULLSCREEN_CLICK;
                }
                break;
            case -1144702590:
                if (key.equals("DISPLAY_FULLSCREEN_VIEWABLE_IMPRESSION")) {
                    return AdTrackerTypeData.FULLSCREEN_VIEWABLE_IMPRESSION;
                }
                break;
            case -1083808340:
                if (key.equals("DISPLAY_VIEWABLE_IMPRESSION")) {
                    return AdTrackerTypeData.VIEWABLE_IMPRESSION;
                }
                break;
            case -803562022:
                if (key.equals("DISPLAY_VIDEO_COMPLETE")) {
                    return AdTrackerTypeData.VIDEO_COMPLETE;
                }
                break;
            case -499845836:
                if (key.equals("DISPLAY_PREVIEW_CLICK")) {
                    return AdTrackerTypeData.PREVIEW_CLICK;
                }
                break;
            case 401838355:
                if (key.equals("DISPLAY_VIDEO_UNMUTE")) {
                    return AdTrackerTypeData.VIDEO_UNMUTE;
                }
                break;
            case 484726214:
                if (key.equals("DISPLAY_IMPRESSION")) {
                    return AdTrackerTypeData.IMPRESSION;
                }
                break;
            case 700701909:
                if (key.equals("DISPLAY_VIDEO_PAUSE")) {
                    return AdTrackerTypeData.VIDEO_PAUSE;
                }
                break;
            case 704019265:
                if (key.equals("DISPLAY_VIDEO_START")) {
                    return AdTrackerTypeData.VIDEO_START;
                }
                break;
            case 1111599667:
                if (key.equals("DISPLAY_VIDEO_FIRST_QUARTILE")) {
                    return AdTrackerTypeData.VIDEO_FIRST_QUARTILE;
                }
                break;
            case 1930918270:
                if (key.equals("DISPLAY_S2S_CONVERSION")) {
                    return AdTrackerTypeData.S2S_CONVERSION;
                }
                break;
        }
        return AdTrackerTypeData.UNKNOWN;
    }

    public static final AdTrackerTagType toDomain(AdTrackerTagTypeData adTrackerTagTypeData) {
        Intrinsics.d(adTrackerTagTypeData, "<this>");
        return AdTrackerTagType.valueOf(adTrackerTagTypeData.name());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.List] */
    public static final Map<InternalAdTrackerType, List<AdTracker>> toDomain(Map<AdTrackerTypeData, ? extends List<AdTrackerData>> map) {
        Object emptyList;
        int collectionSizeOrDefault;
        Intrinsics.d(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<AdTrackerTypeData, ? extends List<AdTrackerData>> entry : map.entrySet()) {
            if (entry.getKey() != AdTrackerTypeData.UNKNOWN) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            AdTrackerTypeData adTrackerTypeData = (AdTrackerTypeData) entry2.getKey();
            List list = (List) entry2.getValue();
            InternalAdTrackerType domain = toDomain(adTrackerTypeData);
            if (list != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    if (((AdTrackerData) obj).getTagType() != AdTrackerTagTypeData.UNKNOWN) {
                        arrayList2.add(obj);
                    }
                }
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10);
                emptyList = new ArrayList(collectionSizeOrDefault);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    emptyList.add(toDomain((AdTrackerData) it.next()));
                }
            } else {
                emptyList = CollectionsKt.emptyList();
            }
            arrayList.add(new Pair(domain, emptyList));
        }
        return y.x(arrayList);
    }

    public static final AdTrackerData fromJson(AdTrackerData.Companion companion, JSONObject json) {
        Intrinsics.d(companion, "<this>");
        Intrinsics.d(json, "json");
        String string = json.getString("tag");
        Intrinsics.c(string, "getString(...)");
        AdTrackerTagTypeData.Companion companion2 = AdTrackerTagTypeData.INSTANCE;
        String string2 = json.getString("tag_type");
        Intrinsics.c(string2, "getString(...)");
        return new AdTrackerData(string, fromJson(companion2, string2), json.isNull("tag_vendor") ? null : json.getString("tag_vendor"), json.isNull("tag_params") ? null : json.getString("tag_params"));
    }

    public static final AdTrackerTagTypeData fromJson(AdTrackerTagTypeData.Companion companion, String key) {
        Intrinsics.d(companion, "<this>");
        Intrinsics.d(key, "key");
        return Intrinsics.areEqual(key, "URL") ? AdTrackerTagTypeData.URL : Intrinsics.areEqual(key, "OMSDK") ? AdTrackerTagTypeData.OMSDK : AdTrackerTagTypeData.UNKNOWN;
    }
}

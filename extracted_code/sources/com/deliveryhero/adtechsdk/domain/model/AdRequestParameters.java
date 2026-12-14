package com.deliveryhero.adtechsdk.domain.model;

import A.AbstractC0032a;
import A.B;
import Rh.C;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0006HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\u0017\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000eHÆ\u0003Jm\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u001f\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/AdRequestParameters;", "", "count", "", "adTypes", "", "", Param.LATITUDE, "", Param.LONGITUDE, "perseusClientId", "perseusSessionId", "externalReferenceId", "ext", "", "<init>", "(ILjava/util/List;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getCount", "()I", "getAdTypes", "()Ljava/util/List;", "getLatitude", "()D", "getLongitude", "getPerseusClientId", "()Ljava/lang/String;", "getPerseusSessionId", "getExternalReferenceId", "getExt", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AdRequestParameters {
    private final List<String> adTypes;
    private final int count;
    private final Map<String, String> ext;
    private final String externalReferenceId;
    private final double latitude;
    private final double longitude;
    private final String perseusClientId;
    private final String perseusSessionId;

    public AdRequestParameters(int i10, List<String> adTypes, double d7, double d8, String perseusClientId, String perseusSessionId, String externalReferenceId, Map<String, String> map) {
        Intrinsics.d(adTypes, "adTypes");
        Intrinsics.d(perseusClientId, "perseusClientId");
        Intrinsics.d(perseusSessionId, "perseusSessionId");
        Intrinsics.d(externalReferenceId, "externalReferenceId");
        this.count = i10;
        this.adTypes = adTypes;
        this.latitude = d7;
        this.longitude = d8;
        this.perseusClientId = perseusClientId;
        this.perseusSessionId = perseusSessionId;
        this.externalReferenceId = externalReferenceId;
        this.ext = map;
    }

    public static /* synthetic */ AdRequestParameters copy$default(AdRequestParameters adRequestParameters, int i10, List list, double d7, double d8, String str, String str2, String str3, Map map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = adRequestParameters.count;
        }
        if ((i11 & 2) != 0) {
            list = adRequestParameters.adTypes;
        }
        if ((i11 & 4) != 0) {
            d7 = adRequestParameters.latitude;
        }
        if ((i11 & 8) != 0) {
            d8 = adRequestParameters.longitude;
        }
        if ((i11 & 16) != 0) {
            str = adRequestParameters.perseusClientId;
        }
        if ((i11 & 32) != 0) {
            str2 = adRequestParameters.perseusSessionId;
        }
        if ((i11 & 64) != 0) {
            str3 = adRequestParameters.externalReferenceId;
        }
        if ((i11 & 128) != 0) {
            map = adRequestParameters.ext;
        }
        double d10 = d8;
        double d11 = d7;
        return adRequestParameters.copy(i10, list, d11, d10, str, str2, str3, map);
    }

    /* renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final List<String> component2() {
        return this.adTypes;
    }

    /* renamed from: component3, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* renamed from: component4, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPerseusClientId() {
        return this.perseusClientId;
    }

    /* renamed from: component6, reason: from getter */
    public final String getPerseusSessionId() {
        return this.perseusSessionId;
    }

    /* renamed from: component7, reason: from getter */
    public final String getExternalReferenceId() {
        return this.externalReferenceId;
    }

    public final Map<String, String> component8() {
        return this.ext;
    }

    public final AdRequestParameters copy(int count, List<String> adTypes, double latitude, double longitude, String perseusClientId, String perseusSessionId, String externalReferenceId, Map<String, String> ext) {
        Intrinsics.d(adTypes, "adTypes");
        Intrinsics.d(perseusClientId, "perseusClientId");
        Intrinsics.d(perseusSessionId, "perseusSessionId");
        Intrinsics.d(externalReferenceId, "externalReferenceId");
        return new AdRequestParameters(count, adTypes, latitude, longitude, perseusClientId, perseusSessionId, externalReferenceId, ext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdRequestParameters)) {
            return false;
        }
        AdRequestParameters adRequestParameters = (AdRequestParameters) other;
        return this.count == adRequestParameters.count && Intrinsics.areEqual(this.adTypes, adRequestParameters.adTypes) && Double.compare(this.latitude, adRequestParameters.latitude) == 0 && Double.compare(this.longitude, adRequestParameters.longitude) == 0 && Intrinsics.areEqual(this.perseusClientId, adRequestParameters.perseusClientId) && Intrinsics.areEqual(this.perseusSessionId, adRequestParameters.perseusSessionId) && Intrinsics.areEqual(this.externalReferenceId, adRequestParameters.externalReferenceId) && Intrinsics.areEqual(this.ext, adRequestParameters.ext);
    }

    public final List<String> getAdTypes() {
        return this.adTypes;
    }

    public final int getCount() {
        return this.count;
    }

    public final Map<String, String> getExt() {
        return this.ext;
    }

    public final String getExternalReferenceId() {
        return this.externalReferenceId;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    public final String getPerseusClientId() {
        return this.perseusClientId;
    }

    public final String getPerseusSessionId() {
        return this.perseusSessionId;
    }

    public int hashCode() {
        int e10 = C.e(C.e(C.e(AbstractC0032a.b(this.longitude, AbstractC0032a.b(this.latitude, B.g(Integer.hashCode(this.count) * 31, 31, this.adTypes), 31), 31), 31, this.perseusClientId), 31, this.perseusSessionId), 31, this.externalReferenceId);
        Map<String, String> map = this.ext;
        return e10 + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        int i10 = this.count;
        List<String> list = this.adTypes;
        double d7 = this.latitude;
        double d8 = this.longitude;
        String str = this.perseusClientId;
        String str2 = this.perseusSessionId;
        String str3 = this.externalReferenceId;
        Map<String, String> map = this.ext;
        StringBuilder sb2 = new StringBuilder("AdRequestParameters(count=");
        sb2.append(i10);
        sb2.append(", adTypes=");
        sb2.append(list);
        sb2.append(", latitude=");
        sb2.append(d7);
        sb2.append(", longitude=");
        sb2.append(d8);
        sb2.append(", perseusClientId=");
        B.z(sb2, str, ", perseusSessionId=", str2, ", externalReferenceId=");
        sb2.append(str3);
        sb2.append(", ext=");
        sb2.append(map);
        sb2.append(")");
        return sb2.toString();
    }

    public /* synthetic */ AdRequestParameters(int i10, List list, double d7, double d8, String str, String str2, String str3, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, list, d7, d8, str, str2, str3, (i11 & 128) != 0 ? null : map);
    }
}

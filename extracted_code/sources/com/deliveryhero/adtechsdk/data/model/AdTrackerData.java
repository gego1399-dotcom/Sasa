package com.deliveryhero.adtechsdk.data.model;

import A.B;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/AdTrackerData;", "", "tag", "", "tagType", "Lcom/deliveryhero/adtechsdk/data/model/AdTrackerTagTypeData;", "tagVendor", "tagParams", "<init>", "(Ljava/lang/String;Lcom/deliveryhero/adtechsdk/data/model/AdTrackerTagTypeData;Ljava/lang/String;Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "getTagType", "()Lcom/deliveryhero/adtechsdk/data/model/AdTrackerTagTypeData;", "getTagVendor", "getTagParams", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class AdTrackerData {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String tag;
    private final String tagParams;
    private final AdTrackerTagTypeData tagType;
    private final String tagVendor;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/AdTrackerData$Companion;", "", "<init>", "()V", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public AdTrackerData(String tag, AdTrackerTagTypeData tagType, String str, String str2) {
        Intrinsics.d(tag, "tag");
        Intrinsics.d(tagType, "tagType");
        this.tag = tag;
        this.tagType = tagType;
        this.tagVendor = str;
        this.tagParams = str2;
    }

    public static /* synthetic */ AdTrackerData copy$default(AdTrackerData adTrackerData, String str, AdTrackerTagTypeData adTrackerTagTypeData, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = adTrackerData.tag;
        }
        if ((i10 & 2) != 0) {
            adTrackerTagTypeData = adTrackerData.tagType;
        }
        if ((i10 & 4) != 0) {
            str2 = adTrackerData.tagVendor;
        }
        if ((i10 & 8) != 0) {
            str3 = adTrackerData.tagParams;
        }
        return adTrackerData.copy(str, adTrackerTagTypeData, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    /* renamed from: component2, reason: from getter */
    public final AdTrackerTagTypeData getTagType() {
        return this.tagType;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTagVendor() {
        return this.tagVendor;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTagParams() {
        return this.tagParams;
    }

    public final AdTrackerData copy(String tag, AdTrackerTagTypeData tagType, String tagVendor, String tagParams) {
        Intrinsics.d(tag, "tag");
        Intrinsics.d(tagType, "tagType");
        return new AdTrackerData(tag, tagType, tagVendor, tagParams);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdTrackerData)) {
            return false;
        }
        AdTrackerData adTrackerData = (AdTrackerData) other;
        return Intrinsics.areEqual(this.tag, adTrackerData.tag) && this.tagType == adTrackerData.tagType && Intrinsics.areEqual(this.tagVendor, adTrackerData.tagVendor) && Intrinsics.areEqual(this.tagParams, adTrackerData.tagParams);
    }

    public final String getTag() {
        return this.tag;
    }

    public final String getTagParams() {
        return this.tagParams;
    }

    public final AdTrackerTagTypeData getTagType() {
        return this.tagType;
    }

    public final String getTagVendor() {
        return this.tagVendor;
    }

    public int hashCode() {
        int hashCode = (this.tagType.hashCode() + (this.tag.hashCode() * 31)) * 31;
        String str = this.tagVendor;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tagParams;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        String str = this.tag;
        AdTrackerTagTypeData adTrackerTagTypeData = this.tagType;
        String str2 = this.tagVendor;
        String str3 = this.tagParams;
        StringBuilder sb2 = new StringBuilder("AdTrackerData(tag=");
        sb2.append(str);
        sb2.append(", tagType=");
        sb2.append(adTrackerTagTypeData);
        sb2.append(", tagVendor=");
        return B.r(sb2, str2, ", tagParams=", str3, ")");
    }
}

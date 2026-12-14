package com.deliveryhero.adtechsdk.data.model;

import A.B;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bHÆ\u0003J;\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/PlacementData;", "", "adTypes", "", "", "count", "", "ext", "", "<init>", "(Ljava/util/List;ILjava/util/Map;)V", "getAdTypes", "()Ljava/util/List;", "getCount", "()I", "getExt", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PlacementData {
    private final List<String> adTypes;
    private final int count;
    private final Map<String, String> ext;

    public PlacementData(List<String> adTypes, int i10, Map<String, String> map) {
        Intrinsics.d(adTypes, "adTypes");
        this.adTypes = adTypes;
        this.count = i10;
        this.ext = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlacementData copy$default(PlacementData placementData, List list, int i10, Map map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = placementData.adTypes;
        }
        if ((i11 & 2) != 0) {
            i10 = placementData.count;
        }
        if ((i11 & 4) != 0) {
            map = placementData.ext;
        }
        return placementData.copy(list, i10, map);
    }

    public final List<String> component1() {
        return this.adTypes;
    }

    /* renamed from: component2, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    public final Map<String, String> component3() {
        return this.ext;
    }

    public final PlacementData copy(List<String> adTypes, int count, Map<String, String> ext) {
        Intrinsics.d(adTypes, "adTypes");
        return new PlacementData(adTypes, count, ext);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlacementData)) {
            return false;
        }
        PlacementData placementData = (PlacementData) other;
        return Intrinsics.areEqual(this.adTypes, placementData.adTypes) && this.count == placementData.count && Intrinsics.areEqual(this.ext, placementData.ext);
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

    public int hashCode() {
        int e10 = B.e(this.count, this.adTypes.hashCode() * 31, 31);
        Map<String, String> map = this.ext;
        return e10 + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        return "PlacementData(adTypes=" + this.adTypes + ", count=" + this.count + ", ext=" + this.ext + ")";
    }
}

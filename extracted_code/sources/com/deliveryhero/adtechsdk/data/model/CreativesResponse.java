package com.deliveryhero.adtechsdk.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0080\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/CreativesResponse;", "", "creatives", "", "Lcom/deliveryhero/adtechsdk/data/model/CreativeData;", "<init>", "(Ljava/util/List;)V", "getCreatives", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Companion", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CreativesResponse {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<CreativeData> creatives;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/CreativesResponse$Companion;", "", "<init>", "()V", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CreativesResponse(List<CreativeData> creatives) {
        Intrinsics.d(creatives, "creatives");
        this.creatives = creatives;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreativesResponse copy$default(CreativesResponse creativesResponse, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = creativesResponse.creatives;
        }
        return creativesResponse.copy(list);
    }

    public final List<CreativeData> component1() {
        return this.creatives;
    }

    public final CreativesResponse copy(List<CreativeData> creatives) {
        Intrinsics.d(creatives, "creatives");
        return new CreativesResponse(creatives);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CreativesResponse) && Intrinsics.areEqual(this.creatives, ((CreativesResponse) other).creatives);
    }

    public final List<CreativeData> getCreatives() {
        return this.creatives;
    }

    public int hashCode() {
        return this.creatives.hashCode();
    }

    public String toString() {
        return "CreativesResponse(creatives=" + this.creatives + ")";
    }
}

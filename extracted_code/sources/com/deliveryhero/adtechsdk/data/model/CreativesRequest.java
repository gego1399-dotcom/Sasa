package com.deliveryhero.adtechsdk.data.model;

import Rh.C;
import io.sentry.SentryBaseEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/model/CreativesRequest;", "", "device", "Lcom/deliveryhero/adtechsdk/data/model/DeviceData;", "globalEntityId", "", "placement", "Lcom/deliveryhero/adtechsdk/data/model/PlacementData;", SentryBaseEvent.JsonKeys.USER, "Lcom/deliveryhero/adtechsdk/data/model/UserData;", "<init>", "(Lcom/deliveryhero/adtechsdk/data/model/DeviceData;Ljava/lang/String;Lcom/deliveryhero/adtechsdk/data/model/PlacementData;Lcom/deliveryhero/adtechsdk/data/model/UserData;)V", "getDevice", "()Lcom/deliveryhero/adtechsdk/data/model/DeviceData;", "getGlobalEntityId", "()Ljava/lang/String;", "getPlacement", "()Lcom/deliveryhero/adtechsdk/data/model/PlacementData;", "getUser", "()Lcom/deliveryhero/adtechsdk/data/model/UserData;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CreativesRequest {
    private final DeviceData device;
    private final String globalEntityId;
    private final PlacementData placement;
    private final UserData user;

    public CreativesRequest(DeviceData device, String globalEntityId, PlacementData placement, UserData user) {
        Intrinsics.d(device, "device");
        Intrinsics.d(globalEntityId, "globalEntityId");
        Intrinsics.d(placement, "placement");
        Intrinsics.d(user, "user");
        this.device = device;
        this.globalEntityId = globalEntityId;
        this.placement = placement;
        this.user = user;
    }

    public static /* synthetic */ CreativesRequest copy$default(CreativesRequest creativesRequest, DeviceData deviceData, String str, PlacementData placementData, UserData userData, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            deviceData = creativesRequest.device;
        }
        if ((i10 & 2) != 0) {
            str = creativesRequest.globalEntityId;
        }
        if ((i10 & 4) != 0) {
            placementData = creativesRequest.placement;
        }
        if ((i10 & 8) != 0) {
            userData = creativesRequest.user;
        }
        return creativesRequest.copy(deviceData, str, placementData, userData);
    }

    /* renamed from: component1, reason: from getter */
    public final DeviceData getDevice() {
        return this.device;
    }

    /* renamed from: component2, reason: from getter */
    public final String getGlobalEntityId() {
        return this.globalEntityId;
    }

    /* renamed from: component3, reason: from getter */
    public final PlacementData getPlacement() {
        return this.placement;
    }

    /* renamed from: component4, reason: from getter */
    public final UserData getUser() {
        return this.user;
    }

    public final CreativesRequest copy(DeviceData device, String globalEntityId, PlacementData placement, UserData user) {
        Intrinsics.d(device, "device");
        Intrinsics.d(globalEntityId, "globalEntityId");
        Intrinsics.d(placement, "placement");
        Intrinsics.d(user, "user");
        return new CreativesRequest(device, globalEntityId, placement, user);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreativesRequest)) {
            return false;
        }
        CreativesRequest creativesRequest = (CreativesRequest) other;
        return Intrinsics.areEqual(this.device, creativesRequest.device) && Intrinsics.areEqual(this.globalEntityId, creativesRequest.globalEntityId) && Intrinsics.areEqual(this.placement, creativesRequest.placement) && Intrinsics.areEqual(this.user, creativesRequest.user);
    }

    public final DeviceData getDevice() {
        return this.device;
    }

    public final String getGlobalEntityId() {
        return this.globalEntityId;
    }

    public final PlacementData getPlacement() {
        return this.placement;
    }

    public final UserData getUser() {
        return this.user;
    }

    public int hashCode() {
        return this.user.hashCode() + ((this.placement.hashCode() + C.e(this.device.hashCode() * 31, 31, this.globalEntityId)) * 31);
    }

    public String toString() {
        return "CreativesRequest(device=" + this.device + ", globalEntityId=" + this.globalEntityId + ", placement=" + this.placement + ", user=" + this.user + ")";
    }
}

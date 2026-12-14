package com.deliveryhero.adtechsdk.domain.model;

import android.view.View;
import com.huawei.hms.flutter.map.constants.Param;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fB7\b\u0016\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\u000eJ\u0015\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0013\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007HÂ\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\tHÂ\u0003JA\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\u0004\u0018\u00010\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstruction;", "", "type", "Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;", Param.REASON, "", "applicableCreativeUuids", "", "viewReference", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;Ljava/lang/String;Ljava/util/List;Ljava/lang/ref/WeakReference;)V", "view", "(Landroid/view/View;Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;Ljava/lang/String;Ljava/util/List;)V", "getType", "()Lcom/deliveryhero/adtechsdk/domain/model/FriendlyObstructionType;", "getReason", "()Ljava/lang/String;", "getView$adtechsdk_core_release", "()Landroid/view/View;", "isGlobal", "", "isGlobal$adtechsdk_core_release", "()Z", "shouldApplyTo", "creativeUuid", "shouldApplyTo$adtechsdk_core_release", "hashCode", "", "equals", "other", "component1", "component2", "component3", "component4", "copy", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class FriendlyObstruction {
    private final List<String> applicableCreativeUuids;
    private final String reason;
    private final FriendlyObstructionType type;
    private final WeakReference<View> viewReference;

    public FriendlyObstruction(FriendlyObstructionType type, String str, List<String> list, WeakReference<View> viewReference) {
        Intrinsics.d(type, "type");
        Intrinsics.d(viewReference, "viewReference");
        this.type = type;
        this.reason = str;
        this.applicableCreativeUuids = list;
        this.viewReference = viewReference;
    }

    private final List<String> component3() {
        return this.applicableCreativeUuids;
    }

    private final WeakReference<View> component4() {
        return this.viewReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FriendlyObstruction copy$default(FriendlyObstruction friendlyObstruction, FriendlyObstructionType friendlyObstructionType, String str, List list, WeakReference weakReference, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            friendlyObstructionType = friendlyObstruction.type;
        }
        if ((i10 & 2) != 0) {
            str = friendlyObstruction.reason;
        }
        if ((i10 & 4) != 0) {
            list = friendlyObstruction.applicableCreativeUuids;
        }
        if ((i10 & 8) != 0) {
            weakReference = friendlyObstruction.viewReference;
        }
        return friendlyObstruction.copy(friendlyObstructionType, str, list, weakReference);
    }

    /* renamed from: component1, reason: from getter */
    public final FriendlyObstructionType getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    public final FriendlyObstruction copy(FriendlyObstructionType type, String reason, List<String> applicableCreativeUuids, WeakReference<View> viewReference) {
        Intrinsics.d(type, "type");
        Intrinsics.d(viewReference, "viewReference");
        return new FriendlyObstruction(type, reason, applicableCreativeUuids, viewReference);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(FriendlyObstruction.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.b(other, "null cannot be cast to non-null type com.deliveryhero.adtechsdk.domain.model.FriendlyObstruction");
        FriendlyObstruction friendlyObstruction = (FriendlyObstruction) other;
        return this.type == friendlyObstruction.type && Intrinsics.areEqual(this.reason, friendlyObstruction.reason) && Intrinsics.areEqual(this.applicableCreativeUuids, friendlyObstruction.applicableCreativeUuids) && Intrinsics.areEqual(getView$adtechsdk_core_release(), friendlyObstruction.getView$adtechsdk_core_release());
    }

    public final String getReason() {
        return this.reason;
    }

    public final FriendlyObstructionType getType() {
        return this.type;
    }

    public final View getView$adtechsdk_core_release() {
        return this.viewReference.get();
    }

    public int hashCode() {
        int hashCode = this.type.hashCode() * 31;
        String str = this.reason;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        List<String> list = this.applicableCreativeUuids;
        int hashCode3 = (hashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        View view$adtechsdk_core_release = getView$adtechsdk_core_release();
        return hashCode3 + (view$adtechsdk_core_release != null ? view$adtechsdk_core_release.hashCode() : 0);
    }

    public final boolean isGlobal$adtechsdk_core_release() {
        return this.applicableCreativeUuids == null;
    }

    public final boolean shouldApplyTo$adtechsdk_core_release(String creativeUuid) {
        Intrinsics.d(creativeUuid, "creativeUuid");
        List<String> list = this.applicableCreativeUuids;
        if (list != null) {
            return list.contains(creativeUuid);
        }
        return true;
    }

    public String toString() {
        return "FriendlyObstruction(type=" + this.type + ", reason=" + this.reason + ", applicableCreativeUuids=" + this.applicableCreativeUuids + ", viewReference=" + this.viewReference + ")";
    }

    public /* synthetic */ FriendlyObstruction(View view, FriendlyObstructionType friendlyObstructionType, String str, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, friendlyObstructionType, (i10 & 4) != 0 ? null : str, (List<String>) ((i10 & 8) != 0 ? null : list));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FriendlyObstruction(View view, FriendlyObstructionType type, String str, List<String> list) {
        this(type, str, list, (WeakReference<View>) new WeakReference(view));
        Intrinsics.d(view, "view");
        Intrinsics.d(type, "type");
    }
}

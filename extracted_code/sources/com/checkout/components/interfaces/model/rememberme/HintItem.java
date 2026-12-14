package com.checkout.components.interfaces.model.rememberme;

import A.B;
import Ig.InterfaceC0532s;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@InterfaceC0532s(generateAdapter = true)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006!"}, d2 = {"Lcom/checkout/components/interfaces/model/rememberme/HintItem;", "", "", "ordinal", "Lcom/checkout/components/interfaces/model/rememberme/HintType;", "type", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "<init>", "(ILcom/checkout/components/interfaces/model/rememberme/HintType;Ljava/lang/String;)V", "component1", "()I", "component2", "()Lcom/checkout/components/interfaces/model/rememberme/HintType;", "component3", "()Ljava/lang/String;", "copy", "(ILcom/checkout/components/interfaces/model/rememberme/HintType;Ljava/lang/String;)Lcom/checkout/components/interfaces/model/rememberme/HintItem;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getOrdinal", "b", "Lcom/checkout/components/interfaces/model/rememberme/HintType;", "getType", "c", "Ljava/lang/String;", "getValue", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class HintItem {
    public static final int $stable = 0;

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int ordinal;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final HintType type;

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String value;

    public HintItem(int i10, HintType hintType, String str) {
        this.ordinal = i10;
        this.type = hintType;
        this.value = str;
    }

    public static HintItem copy$default(HintItem hintItem, int i10, HintType hintType, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = hintItem.ordinal;
        }
        if ((i11 & 2) != 0) {
            hintType = hintItem.type;
        }
        if ((i11 & 4) != 0) {
            str = hintItem.value;
        }
        hintItem.getClass();
        return new HintItem(i10, hintType, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getOrdinal() {
        return this.ordinal;
    }

    /* renamed from: component2, reason: from getter */
    public final HintType getType() {
        return this.type;
    }

    /* renamed from: component3, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final HintItem copy(int ordinal, HintType type, String value) {
        return new HintItem(ordinal, type, value);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HintItem)) {
            return false;
        }
        HintItem hintItem = (HintItem) other;
        return this.ordinal == hintItem.ordinal && this.type == hintItem.type && Intrinsics.areEqual(this.value, hintItem.value);
    }

    public final int getOrdinal() {
        return this.ordinal;
    }

    public final HintType getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.ordinal) * 31;
        HintType hintType = this.type;
        int hashCode2 = (hashCode + (hintType == null ? 0 : hintType.hashCode())) * 31;
        String str = this.value;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        int i10 = this.ordinal;
        HintType hintType = this.type;
        String str = this.value;
        StringBuilder sb2 = new StringBuilder("HintItem(ordinal=");
        sb2.append(i10);
        sb2.append(", type=");
        sb2.append(hintType);
        sb2.append(", value=");
        return B.q(sb2, str, ")");
    }
}

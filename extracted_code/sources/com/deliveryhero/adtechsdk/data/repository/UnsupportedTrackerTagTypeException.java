package com.deliveryhero.adtechsdk.data.repository;

import com.deliveryhero.adtechsdk.domain.model.AdTrackerTagType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/deliveryhero/adtechsdk/data/repository/UnsupportedTrackerTagTypeException;", "", "tagType", "Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerTagType;", "<init>", "(Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerTagType;)V", "getTagType", "()Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerTagType;", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UnsupportedTrackerTagTypeException extends Throwable {
    private final AdTrackerTagType tagType;

    public UnsupportedTrackerTagTypeException(AdTrackerTagType tagType) {
        Intrinsics.d(tagType, "tagType");
        this.tagType = tagType;
    }

    public final AdTrackerTagType getTagType() {
        return this.tagType;
    }
}

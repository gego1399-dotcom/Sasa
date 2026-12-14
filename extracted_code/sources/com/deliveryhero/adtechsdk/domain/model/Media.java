package com.deliveryhero.adtechsdk.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0017¨\u0006\u000b"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/Media;", "", "<init>", "()V", "secondaryTrackerTypes", "", "Lcom/deliveryhero/adtechsdk/domain/model/InternalAdTrackerType;", "trackerType", "presentationMode", "Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "Unknown", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class Media {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/Media$Unknown;", "Lcom/deliveryhero/adtechsdk/domain/model/Media;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Unknown extends Media {
        public static final Unknown INSTANCE = new Unknown();

        private Unknown() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Unknown);
        }

        public int hashCode() {
            return 1324575825;
        }

        public String toString() {
            return "Unknown";
        }
    }

    public List<InternalAdTrackerType> secondaryTrackerTypes(InternalAdTrackerType trackerType, PresentationMode presentationMode) {
        Intrinsics.d(trackerType, "trackerType");
        Intrinsics.d(presentationMode, "presentationMode");
        return CollectionsKt.emptyList();
    }
}

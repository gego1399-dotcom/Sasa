package com.deliveryhero.adtechsdk.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/VideoAdOptions;", "Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "isCacheEnabled", "", "preferredResolution", "Lcom/deliveryhero/adtechsdk/domain/model/VideoResolution;", "<init>", "(ZLcom/deliveryhero/adtechsdk/domain/model/VideoResolution;)V", "()Z", "getPreferredResolution", "()Lcom/deliveryhero/adtechsdk/domain/model/VideoResolution;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class VideoAdOptions implements AdOptions {
    private final boolean isCacheEnabled;
    private final VideoResolution preferredResolution;

    /* JADX WARN: Multi-variable type inference failed */
    public VideoAdOptions() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ VideoAdOptions copy$default(VideoAdOptions videoAdOptions, boolean z5, VideoResolution videoResolution, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z5 = videoAdOptions.isCacheEnabled;
        }
        if ((i10 & 2) != 0) {
            videoResolution = videoAdOptions.preferredResolution;
        }
        return videoAdOptions.copy(z5, videoResolution);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsCacheEnabled() {
        return this.isCacheEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final VideoResolution getPreferredResolution() {
        return this.preferredResolution;
    }

    public final VideoAdOptions copy(boolean isCacheEnabled, VideoResolution preferredResolution) {
        Intrinsics.d(preferredResolution, "preferredResolution");
        return new VideoAdOptions(isCacheEnabled, preferredResolution);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoAdOptions)) {
            return false;
        }
        VideoAdOptions videoAdOptions = (VideoAdOptions) other;
        return this.isCacheEnabled == videoAdOptions.isCacheEnabled && this.preferredResolution == videoAdOptions.preferredResolution;
    }

    public final VideoResolution getPreferredResolution() {
        return this.preferredResolution;
    }

    public int hashCode() {
        return this.preferredResolution.hashCode() + (Boolean.hashCode(this.isCacheEnabled) * 31);
    }

    public final boolean isCacheEnabled() {
        return this.isCacheEnabled;
    }

    public String toString() {
        return "VideoAdOptions(isCacheEnabled=" + this.isCacheEnabled + ", preferredResolution=" + this.preferredResolution + ")";
    }

    public VideoAdOptions(boolean z5, VideoResolution preferredResolution) {
        Intrinsics.d(preferredResolution, "preferredResolution");
        this.isCacheEnabled = z5;
        this.preferredResolution = preferredResolution;
    }

    public /* synthetic */ VideoAdOptions(boolean z5, VideoResolution videoResolution, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z5, (i10 & 2) != 0 ? VideoResolution.MAX : videoResolution);
    }
}

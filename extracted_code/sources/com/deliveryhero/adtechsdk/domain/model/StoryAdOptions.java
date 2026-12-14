package com.deliveryhero.adtechsdk.domain.model;

import A.B;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/StoryAdOptions;", "Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "isFullscreenCacheEnabled", "", "isPreviewCacheEnabled", "fullscreenPreferredResolution", "Lcom/deliveryhero/adtechsdk/domain/model/VideoResolution;", "<init>", "(ZZLcom/deliveryhero/adtechsdk/domain/model/VideoResolution;)V", "()Z", "getFullscreenPreferredResolution", "()Lcom/deliveryhero/adtechsdk/domain/model/VideoResolution;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class StoryAdOptions implements AdOptions {
    private final VideoResolution fullscreenPreferredResolution;
    private final boolean isFullscreenCacheEnabled;
    private final boolean isPreviewCacheEnabled;

    public StoryAdOptions() {
        this(false, false, null, 7, null);
    }

    public static /* synthetic */ StoryAdOptions copy$default(StoryAdOptions storyAdOptions, boolean z5, boolean z6, VideoResolution videoResolution, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z5 = storyAdOptions.isFullscreenCacheEnabled;
        }
        if ((i10 & 2) != 0) {
            z6 = storyAdOptions.isPreviewCacheEnabled;
        }
        if ((i10 & 4) != 0) {
            videoResolution = storyAdOptions.fullscreenPreferredResolution;
        }
        return storyAdOptions.copy(z5, z6, videoResolution);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsFullscreenCacheEnabled() {
        return this.isFullscreenCacheEnabled;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsPreviewCacheEnabled() {
        return this.isPreviewCacheEnabled;
    }

    /* renamed from: component3, reason: from getter */
    public final VideoResolution getFullscreenPreferredResolution() {
        return this.fullscreenPreferredResolution;
    }

    public final StoryAdOptions copy(boolean isFullscreenCacheEnabled, boolean isPreviewCacheEnabled, VideoResolution fullscreenPreferredResolution) {
        Intrinsics.d(fullscreenPreferredResolution, "fullscreenPreferredResolution");
        return new StoryAdOptions(isFullscreenCacheEnabled, isPreviewCacheEnabled, fullscreenPreferredResolution);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoryAdOptions)) {
            return false;
        }
        StoryAdOptions storyAdOptions = (StoryAdOptions) other;
        return this.isFullscreenCacheEnabled == storyAdOptions.isFullscreenCacheEnabled && this.isPreviewCacheEnabled == storyAdOptions.isPreviewCacheEnabled && this.fullscreenPreferredResolution == storyAdOptions.fullscreenPreferredResolution;
    }

    public final VideoResolution getFullscreenPreferredResolution() {
        return this.fullscreenPreferredResolution;
    }

    public int hashCode() {
        return this.fullscreenPreferredResolution.hashCode() + B.h(Boolean.hashCode(this.isFullscreenCacheEnabled) * 31, 31, this.isPreviewCacheEnabled);
    }

    public final boolean isFullscreenCacheEnabled() {
        return this.isFullscreenCacheEnabled;
    }

    public final boolean isPreviewCacheEnabled() {
        return this.isPreviewCacheEnabled;
    }

    public String toString() {
        return "StoryAdOptions(isFullscreenCacheEnabled=" + this.isFullscreenCacheEnabled + ", isPreviewCacheEnabled=" + this.isPreviewCacheEnabled + ", fullscreenPreferredResolution=" + this.fullscreenPreferredResolution + ")";
    }

    public StoryAdOptions(boolean z5, boolean z6, VideoResolution fullscreenPreferredResolution) {
        Intrinsics.d(fullscreenPreferredResolution, "fullscreenPreferredResolution");
        this.isFullscreenCacheEnabled = z5;
        this.isPreviewCacheEnabled = z6;
        this.fullscreenPreferredResolution = fullscreenPreferredResolution;
    }

    public /* synthetic */ StoryAdOptions(boolean z5, boolean z6, VideoResolution videoResolution, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z5, (i10 & 2) != 0 ? false : z6, (i10 & 4) != 0 ? VideoResolution.MAX : videoResolution);
    }
}

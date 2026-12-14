package com.deliveryhero.dh_adtech_sdk_flutter.generated;

import A.B;
import h1.AbstractC3533l;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010¨\u0006&"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdOptions;", "", "type", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdOptionsType;", "isVideoCacheEnabled", "", "videoPreferredResolution", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/VideoResolution;", "isStoryPreviewCacheEnabled", "isStoryFullscreenCacheEnabled", "storyFullscreenPreferredResolution", "createSessionWhenMainLooperIsIdle", "<init>", "(Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdOptionsType;ZLcom/deliveryhero/dh_adtech_sdk_flutter/generated/VideoResolution;ZZLcom/deliveryhero/dh_adtech_sdk_flutter/generated/VideoResolution;Z)V", "getType", "()Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdOptionsType;", "()Z", "getVideoPreferredResolution", "()Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/VideoResolution;", "getStoryFullscreenPreferredResolution", "getCreateSessionWhenMainLooperIsIdle", "toList", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class AdOptions {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean createSessionWhenMainLooperIsIdle;
    private final boolean isStoryFullscreenCacheEnabled;
    private final boolean isStoryPreviewCacheEnabled;
    private final boolean isVideoCacheEnabled;
    private final VideoResolution storyFullscreenPreferredResolution;
    private final AdOptionsType type;
    private final VideoResolution videoPreferredResolution;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdOptions$Companion;", "", "<init>", "()V", "fromList", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdOptions;", "pigeonVar_list", "", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AdOptions fromList(List<? extends Object> pigeonVar_list) {
            Intrinsics.d(pigeonVar_list, "pigeonVar_list");
            Object obj = pigeonVar_list.get(0);
            Intrinsics.b(obj, "null cannot be cast to non-null type com.deliveryhero.dh_adtech_sdk_flutter.generated.AdOptionsType");
            AdOptionsType adOptionsType = (AdOptionsType) obj;
            Object obj2 = pigeonVar_list.get(1);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj2).booleanValue();
            Object obj3 = pigeonVar_list.get(2);
            Intrinsics.b(obj3, "null cannot be cast to non-null type com.deliveryhero.dh_adtech_sdk_flutter.generated.VideoResolution");
            VideoResolution videoResolution = (VideoResolution) obj3;
            Object obj4 = pigeonVar_list.get(3);
            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue2 = ((Boolean) obj4).booleanValue();
            Object obj5 = pigeonVar_list.get(4);
            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue3 = ((Boolean) obj5).booleanValue();
            Object obj6 = pigeonVar_list.get(5);
            Intrinsics.b(obj6, "null cannot be cast to non-null type com.deliveryhero.dh_adtech_sdk_flutter.generated.VideoResolution");
            Object obj7 = pigeonVar_list.get(6);
            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.Boolean");
            return new AdOptions(adOptionsType, booleanValue, videoResolution, booleanValue2, booleanValue3, (VideoResolution) obj6, ((Boolean) obj7).booleanValue());
        }

        private Companion() {
        }
    }

    public AdOptions(AdOptionsType type, boolean z5, VideoResolution videoPreferredResolution, boolean z6, boolean z10, VideoResolution storyFullscreenPreferredResolution, boolean z11) {
        Intrinsics.d(type, "type");
        Intrinsics.d(videoPreferredResolution, "videoPreferredResolution");
        Intrinsics.d(storyFullscreenPreferredResolution, "storyFullscreenPreferredResolution");
        this.type = type;
        this.isVideoCacheEnabled = z5;
        this.videoPreferredResolution = videoPreferredResolution;
        this.isStoryPreviewCacheEnabled = z6;
        this.isStoryFullscreenCacheEnabled = z10;
        this.storyFullscreenPreferredResolution = storyFullscreenPreferredResolution;
        this.createSessionWhenMainLooperIsIdle = z11;
    }

    public static /* synthetic */ AdOptions copy$default(AdOptions adOptions, AdOptionsType adOptionsType, boolean z5, VideoResolution videoResolution, boolean z6, boolean z10, VideoResolution videoResolution2, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            adOptionsType = adOptions.type;
        }
        if ((i10 & 2) != 0) {
            z5 = adOptions.isVideoCacheEnabled;
        }
        if ((i10 & 4) != 0) {
            videoResolution = adOptions.videoPreferredResolution;
        }
        if ((i10 & 8) != 0) {
            z6 = adOptions.isStoryPreviewCacheEnabled;
        }
        if ((i10 & 16) != 0) {
            z10 = adOptions.isStoryFullscreenCacheEnabled;
        }
        if ((i10 & 32) != 0) {
            videoResolution2 = adOptions.storyFullscreenPreferredResolution;
        }
        if ((i10 & 64) != 0) {
            z11 = adOptions.createSessionWhenMainLooperIsIdle;
        }
        VideoResolution videoResolution3 = videoResolution2;
        boolean z12 = z11;
        boolean z13 = z10;
        VideoResolution videoResolution4 = videoResolution;
        return adOptions.copy(adOptionsType, z5, videoResolution4, z6, z13, videoResolution3, z12);
    }

    /* renamed from: component1, reason: from getter */
    public final AdOptionsType getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getIsVideoCacheEnabled() {
        return this.isVideoCacheEnabled;
    }

    /* renamed from: component3, reason: from getter */
    public final VideoResolution getVideoPreferredResolution() {
        return this.videoPreferredResolution;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsStoryPreviewCacheEnabled() {
        return this.isStoryPreviewCacheEnabled;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getIsStoryFullscreenCacheEnabled() {
        return this.isStoryFullscreenCacheEnabled;
    }

    /* renamed from: component6, reason: from getter */
    public final VideoResolution getStoryFullscreenPreferredResolution() {
        return this.storyFullscreenPreferredResolution;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getCreateSessionWhenMainLooperIsIdle() {
        return this.createSessionWhenMainLooperIsIdle;
    }

    public final AdOptions copy(AdOptionsType type, boolean isVideoCacheEnabled, VideoResolution videoPreferredResolution, boolean isStoryPreviewCacheEnabled, boolean isStoryFullscreenCacheEnabled, VideoResolution storyFullscreenPreferredResolution, boolean createSessionWhenMainLooperIsIdle) {
        Intrinsics.d(type, "type");
        Intrinsics.d(videoPreferredResolution, "videoPreferredResolution");
        Intrinsics.d(storyFullscreenPreferredResolution, "storyFullscreenPreferredResolution");
        return new AdOptions(type, isVideoCacheEnabled, videoPreferredResolution, isStoryPreviewCacheEnabled, isStoryFullscreenCacheEnabled, storyFullscreenPreferredResolution, createSessionWhenMainLooperIsIdle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdOptions)) {
            return false;
        }
        AdOptions adOptions = (AdOptions) other;
        return this.type == adOptions.type && this.isVideoCacheEnabled == adOptions.isVideoCacheEnabled && this.videoPreferredResolution == adOptions.videoPreferredResolution && this.isStoryPreviewCacheEnabled == adOptions.isStoryPreviewCacheEnabled && this.isStoryFullscreenCacheEnabled == adOptions.isStoryFullscreenCacheEnabled && this.storyFullscreenPreferredResolution == adOptions.storyFullscreenPreferredResolution && this.createSessionWhenMainLooperIsIdle == adOptions.createSessionWhenMainLooperIsIdle;
    }

    public final boolean getCreateSessionWhenMainLooperIsIdle() {
        return this.createSessionWhenMainLooperIsIdle;
    }

    public final VideoResolution getStoryFullscreenPreferredResolution() {
        return this.storyFullscreenPreferredResolution;
    }

    public final AdOptionsType getType() {
        return this.type;
    }

    public final VideoResolution getVideoPreferredResolution() {
        return this.videoPreferredResolution;
    }

    public int hashCode() {
        return Boolean.hashCode(this.createSessionWhenMainLooperIsIdle) + ((this.storyFullscreenPreferredResolution.hashCode() + B.h(B.h((this.videoPreferredResolution.hashCode() + B.h(this.type.hashCode() * 31, 31, this.isVideoCacheEnabled)) * 31, 31, this.isStoryPreviewCacheEnabled), 31, this.isStoryFullscreenCacheEnabled)) * 31);
    }

    public final boolean isStoryFullscreenCacheEnabled() {
        return this.isStoryFullscreenCacheEnabled;
    }

    public final boolean isStoryPreviewCacheEnabled() {
        return this.isStoryPreviewCacheEnabled;
    }

    public final boolean isVideoCacheEnabled() {
        return this.isVideoCacheEnabled;
    }

    public final List<Object> toList() {
        return CollectionsKt.listOf(this.type, Boolean.valueOf(this.isVideoCacheEnabled), this.videoPreferredResolution, Boolean.valueOf(this.isStoryPreviewCacheEnabled), Boolean.valueOf(this.isStoryFullscreenCacheEnabled), this.storyFullscreenPreferredResolution, Boolean.valueOf(this.createSessionWhenMainLooperIsIdle));
    }

    public String toString() {
        AdOptionsType adOptionsType = this.type;
        boolean z5 = this.isVideoCacheEnabled;
        VideoResolution videoResolution = this.videoPreferredResolution;
        boolean z6 = this.isStoryPreviewCacheEnabled;
        boolean z10 = this.isStoryFullscreenCacheEnabled;
        VideoResolution videoResolution2 = this.storyFullscreenPreferredResolution;
        boolean z11 = this.createSessionWhenMainLooperIsIdle;
        StringBuilder sb2 = new StringBuilder("AdOptions(type=");
        sb2.append(adOptionsType);
        sb2.append(", isVideoCacheEnabled=");
        sb2.append(z5);
        sb2.append(", videoPreferredResolution=");
        sb2.append(videoResolution);
        sb2.append(", isStoryPreviewCacheEnabled=");
        sb2.append(z6);
        sb2.append(", isStoryFullscreenCacheEnabled=");
        sb2.append(z10);
        sb2.append(", storyFullscreenPreferredResolution=");
        sb2.append(videoResolution2);
        sb2.append(", createSessionWhenMainLooperIsIdle=");
        return AbstractC3533l.l(sb2, z11, ")");
    }
}

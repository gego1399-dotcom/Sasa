package com.deliveryhero.adtechsdk.domain.model;

import android.util.Size;
import h1.AbstractC3533l;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import z2.C5398y;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b\u0007\u0010\u000f¨\u0006!"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/VideoMedia;", "Lcom/deliveryhero/adtechsdk/domain/model/Media;", "Lz2/y;", "asset", "Landroid/util/Size;", "preferredResolution", "", "isCacheEnabled", "<init>", "(Lz2/y;Landroid/util/Size;Z)V", "component1", "()Lz2/y;", "component2", "()Landroid/util/Size;", "component3", "()Z", "copy", "(Lz2/y;Landroid/util/Size;Z)Lcom/deliveryhero/adtechsdk/domain/model/VideoMedia;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lz2/y;", "getAsset", "Landroid/util/Size;", "getPreferredResolution", "Z", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class VideoMedia extends Media {
    private final C5398y asset;
    private final boolean isCacheEnabled;
    private final Size preferredResolution;

    public /* synthetic */ VideoMedia(C5398y c5398y, Size size, boolean z5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c5398y, (i10 & 2) != 0 ? new Size(0, 0) : size, (i10 & 4) != 0 ? false : z5);
    }

    public static /* synthetic */ VideoMedia copy$default(VideoMedia videoMedia, C5398y c5398y, Size size, boolean z5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            c5398y = videoMedia.asset;
        }
        if ((i10 & 2) != 0) {
            size = videoMedia.preferredResolution;
        }
        if ((i10 & 4) != 0) {
            z5 = videoMedia.isCacheEnabled;
        }
        return videoMedia.copy(c5398y, size, z5);
    }

    /* renamed from: component1, reason: from getter */
    public final C5398y getAsset() {
        return this.asset;
    }

    /* renamed from: component2, reason: from getter */
    public final Size getPreferredResolution() {
        return this.preferredResolution;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsCacheEnabled() {
        return this.isCacheEnabled;
    }

    public final VideoMedia copy(C5398y asset, Size preferredResolution, boolean isCacheEnabled) {
        Intrinsics.d(asset, "asset");
        Intrinsics.d(preferredResolution, "preferredResolution");
        return new VideoMedia(asset, preferredResolution, isCacheEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoMedia)) {
            return false;
        }
        VideoMedia videoMedia = (VideoMedia) other;
        return Intrinsics.areEqual(this.asset, videoMedia.asset) && Intrinsics.areEqual(this.preferredResolution, videoMedia.preferredResolution) && this.isCacheEnabled == videoMedia.isCacheEnabled;
    }

    public final C5398y getAsset() {
        return this.asset;
    }

    public final Size getPreferredResolution() {
        return this.preferredResolution;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isCacheEnabled) + ((this.preferredResolution.hashCode() + (this.asset.hashCode() * 31)) * 31);
    }

    public final boolean isCacheEnabled() {
        return this.isCacheEnabled;
    }

    public String toString() {
        C5398y c5398y = this.asset;
        Size size = this.preferredResolution;
        boolean z5 = this.isCacheEnabled;
        StringBuilder sb2 = new StringBuilder("VideoMedia(asset=");
        sb2.append(c5398y);
        sb2.append(", preferredResolution=");
        sb2.append(size);
        sb2.append(", isCacheEnabled=");
        return AbstractC3533l.l(sb2, z5, ")");
    }

    public VideoMedia(C5398y asset, Size preferredResolution, boolean z5) {
        Intrinsics.d(asset, "asset");
        Intrinsics.d(preferredResolution, "preferredResolution");
        this.asset = asset;
        this.preferredResolution = preferredResolution;
        this.isCacheEnabled = z5;
    }
}

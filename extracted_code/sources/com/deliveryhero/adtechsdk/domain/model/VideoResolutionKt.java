package com.deliveryhero.adtechsdk.domain.model;

import android.util.Size;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0004"}, d2 = {"toWidthConstrainedSize", "Landroid/util/Size;", "Lcom/deliveryhero/adtechsdk/domain/model/VideoResolution;", "toHeightConstrainedSize", "adtechsdk-video_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class VideoResolutionKt {
    public static final Size toHeightConstrainedSize(VideoResolution videoResolution) {
        Intrinsics.d(videoResolution, "<this>");
        return new Size(Integer.MAX_VALUE, videoResolution.getRawValue());
    }

    public static final Size toWidthConstrainedSize(VideoResolution videoResolution) {
        Intrinsics.d(videoResolution, "<this>");
        return new Size(videoResolution.getRawValue(), Integer.MAX_VALUE);
    }
}

package com.deliveryhero.adtechsdk.presentation;

import android.util.Size;
import com.deliveryhero.adtechsdk.DisplayAd;
import com.deliveryhero.adtechsdk.domain.model.Media;
import com.deliveryhero.adtechsdk.domain.model.StoryMedia;
import com.deliveryhero.adtechsdk.domain.model.VideoMedia;
import com.deliveryhero.adtechsdk.infrastructure.logging.AdtechSDKLogger;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.t;
import kotlin.jvm.internal.Intrinsics;
import z2.C5398y;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a3\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\f\u001a\u0004\u0018\u00010\u0006*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/deliveryhero/adtechsdk/DisplayAd;", "Lcom/deliveryhero/adtechsdk/presentation/StoryMediaSelector;", "storyMediaSelector", "Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;", SentryEvent.JsonKeys.LOGGER, "Lkotlin/Pair;", "Lz2/y;", "Landroid/util/Size;", "toMediaItemWithResolution", "(Lcom/deliveryhero/adtechsdk/DisplayAd;Lcom/deliveryhero/adtechsdk/presentation/StoryMediaSelector;Lcom/deliveryhero/adtechsdk/infrastructure/logging/AdtechSDKLogger;)Lkotlin/Pair;", "Lcom/deliveryhero/adtechsdk/domain/model/StoryMedia;", "selector", "selectAsset", "(Lcom/deliveryhero/adtechsdk/domain/model/StoryMedia;Lcom/deliveryhero/adtechsdk/presentation/StoryMediaSelector;)Lz2/y;", "", "PROGRESS_POLLING_INTERVAL_MS", "J", "", "DELEGATION_ERROR_MESSAGE", "Ljava/lang/String;", "adtechsdk-video_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdPlayerKt {
    private static final String DELEGATION_ERROR_MESSAGE = "This method is not supported by AdPlayer. Please use replaceDisplayAd() instead.";
    private static final long PROGRESS_POLLING_INTERVAL_MS = 500;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StoryMediaSelector.values().length];
            try {
                iArr[StoryMediaSelector.PREVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StoryMediaSelector.FULLSCREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final C5398y selectAsset(StoryMedia storyMedia, StoryMediaSelector selector) {
        Intrinsics.d(storyMedia, "<this>");
        Intrinsics.d(selector, "selector");
        int i10 = WhenMappings.$EnumSwitchMapping$0[selector.ordinal()];
        if (i10 == 1) {
            return storyMedia.getPreviewAsset();
        }
        if (i10 == 2) {
            return storyMedia.getFullscreenAsset();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final Pair<C5398y, Size> toMediaItemWithResolution(DisplayAd displayAd, StoryMediaSelector storyMediaSelector, AdtechSDKLogger adtechSDKLogger) {
        Intrinsics.d(displayAd, "<this>");
        Intrinsics.d(storyMediaSelector, "storyMediaSelector");
        Media media = displayAd.getCreative().getMedia();
        if (media instanceof VideoMedia) {
            VideoMedia videoMedia = (VideoMedia) media;
            return new Pair<>(videoMedia.getAsset(), videoMedia.getPreferredResolution());
        }
        if (media instanceof StoryMedia) {
            StoryMedia storyMedia = (StoryMedia) media;
            return new Pair<>(selectAsset(storyMedia, storyMediaSelector), storyMedia.getFullscreenPreferredResolution());
        }
        if (adtechSDKLogger != null) {
            adtechSDKLogger.debug("Unsupported media type for AdPlayer: ".concat(media.getClass().getSimpleName()), t.f50853a);
        }
        return new Pair<>(null, new Size(Integer.MAX_VALUE, Integer.MAX_VALUE));
    }
}

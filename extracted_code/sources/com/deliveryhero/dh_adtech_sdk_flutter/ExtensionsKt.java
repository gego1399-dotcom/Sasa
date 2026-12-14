package com.deliveryhero.dh_adtech_sdk_flutter;

import com.adjust.sdk.Constants;
import com.deliveryhero.adtechsdk.domain.model.AdOptions;
import com.deliveryhero.adtechsdk.domain.model.AdRequestParameters;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKSettings;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementOptions;
import com.deliveryhero.adtechsdk.domain.model.PresentationMode;
import com.deliveryhero.adtechsdk.domain.model.StoryAdOptions;
import com.deliveryhero.adtechsdk.domain.model.VideoAdOptions;
import com.deliveryhero.adtechsdk.domain.processor.BackoffOptions;
import com.deliveryhero.adtechsdk.presentation.StoryMediaSelector;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdOptionsType;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerStoryMediaSelector;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdTrackerType;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.Creative;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.PlatformSDKSettings;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.VideoResolution;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000^\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\u0014\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\f\u0010\b\u001a\u00020\t*\u00020\nH\u0000\u001a\f\u0010\u000b\u001a\u00020\f*\u00020\rH\u0000\u001a\f\u0010\u000e\u001a\u00020\u000f*\u00020\u0010H\u0000\u001a\f\u0010\u0011\u001a\u00020\u0012*\u00020\u0013H\u0000\u001a\f\u0010\u0014\u001a\u00020\u0015*\u00020\u0016H\u0000\u001a\f\u0010\u0017\u001a\u00020\u0018*\u00020\u0019H\u0000\u001a\f\u0010\u001a\u001a\u00020\u001b*\u00020\u0007H\u0000¨\u0006\u001c"}, d2 = {"toNativeAdtechSDKSettings", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechSDKSettings;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/PlatformSDKSettings;", "toFlutterCreative", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/Creative;", "Lcom/deliveryhero/adtechsdk/domain/model/Creative;", "instanceId", "", "toNativeAdTrackerType", "Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerType;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdTrackerType;", "toNativeAdRequestParameters", "Lcom/deliveryhero/adtechsdk/domain/model/AdRequestParameters;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdRequestParameters;", "toNativeBackoffOptions", "Lcom/deliveryhero/adtechsdk/domain/processor/BackoffOptions;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/BackoffOptions;", "toNativeVideoResolution", "Lcom/deliveryhero/adtechsdk/domain/model/VideoResolution;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/VideoResolution;", "toNativeAdOptions", "Lcom/deliveryhero/adtechsdk/domain/model/AdOptions;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdOptions;", "toNativeStoryMediaSelector", "Lcom/deliveryhero/adtechsdk/presentation/StoryMediaSelector;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerStoryMediaSelector;", "toPresentationMode", "Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "dh_adtech_sdk_flutter_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ExtensionsKt {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[AdTrackerType.values().length];
            try {
                iArr[AdTrackerType.CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdTrackerType.S2S_CONVERSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdTrackerType.VIDEO_MUTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdTrackerType.VIDEO_UNMUTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AdTrackerType.VIDEO_PAUSE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AdTrackerType.VIDEO_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AdTrackerType.VIDEO_FIRST_QUARTILE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AdTrackerType.VIDEO_MIDPOINT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AdTrackerType.VIDEO_THIRD_QUARTILE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AdTrackerType.VIDEO_COMPLETE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VideoResolution.values().length];
            try {
                iArr2[VideoResolution.P144.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[VideoResolution.P240.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[VideoResolution.P360.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[VideoResolution.P480.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[VideoResolution.P720.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[VideoResolution.P1080.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[VideoResolution.MAX.ordinal()] = 7;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[AdOptionsType.values().length];
            try {
                iArr3[AdOptionsType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr3[AdOptionsType.STORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[AdOptionsType.OPEN_MEASUREMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[AdPlayerStoryMediaSelector.values().length];
            try {
                iArr4[AdPlayerStoryMediaSelector.PREVIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr4[AdPlayerStoryMediaSelector.FULLSCREEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    public static final Creative toFlutterCreative(com.deliveryhero.adtechsdk.domain.model.Creative creative, String instanceId) {
        Intrinsics.d(creative, "<this>");
        Intrinsics.d(instanceId, "instanceId");
        return new Creative(creative.getCreativeUuid(), instanceId, creative.getAdType(), creative.getCreativeType(), creative.getData(), creative.getRedirectUrl(), creative.getAdvertiserId(), creative.getAdvertiserType(), creative.getAdvertiserParentId(), creative.getMediaUrl(), creative.getEvents(), creative.getWidth() != null ? Long.valueOf(r0.intValue()) : null, creative.getHeight() != null ? Long.valueOf(r14.intValue()) : null);
    }

    public static final AdOptions toNativeAdOptions(com.deliveryhero.dh_adtech_sdk_flutter.generated.AdOptions adOptions) {
        Intrinsics.d(adOptions, "<this>");
        int i10 = WhenMappings.$EnumSwitchMapping$2[adOptions.getType().ordinal()];
        if (i10 == 1) {
            return new VideoAdOptions(adOptions.isVideoCacheEnabled(), toNativeVideoResolution(adOptions.getVideoPreferredResolution()));
        }
        if (i10 == 2) {
            return new StoryAdOptions(adOptions.isStoryFullscreenCacheEnabled(), adOptions.isStoryPreviewCacheEnabled(), toNativeVideoResolution(adOptions.getStoryFullscreenPreferredResolution()));
        }
        if (i10 == 3) {
            return new OpenMeasurementOptions(adOptions.getCreateSessionWhenMainLooperIsIdle());
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final AdRequestParameters toNativeAdRequestParameters(com.deliveryhero.dh_adtech_sdk_flutter.generated.AdRequestParameters adRequestParameters) {
        Intrinsics.d(adRequestParameters, "<this>");
        String externalReferenceId = adRequestParameters.getExternalReferenceId();
        double latitude = adRequestParameters.getLatitude();
        double longitude = adRequestParameters.getLongitude();
        return new AdRequestParameters((int) adRequestParameters.getCount(), adRequestParameters.getAdTypes(), latitude, longitude, adRequestParameters.getPerseusClientId(), adRequestParameters.getPerseusSessionId(), externalReferenceId, adRequestParameters.getExt());
    }

    public static final com.deliveryhero.adtechsdk.domain.model.AdTrackerType toNativeAdTrackerType(AdTrackerType adTrackerType) {
        Intrinsics.d(adTrackerType, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[adTrackerType.ordinal()]) {
            case 1:
                return com.deliveryhero.adtechsdk.domain.model.AdTrackerType.CLICK;
            case 2:
                return com.deliveryhero.adtechsdk.domain.model.AdTrackerType.S2S_CONVERSION;
            case 3:
                return com.deliveryhero.adtechsdk.domain.model.AdTrackerType.VIDEO_MUTE;
            case 4:
                return com.deliveryhero.adtechsdk.domain.model.AdTrackerType.VIDEO_UNMUTE;
            case 5:
                return com.deliveryhero.adtechsdk.domain.model.AdTrackerType.VIDEO_PAUSE;
            case 6:
                return com.deliveryhero.adtechsdk.domain.model.AdTrackerType.VIDEO_START;
            case 7:
                return com.deliveryhero.adtechsdk.domain.model.AdTrackerType.VIDEO_FIRST_QUARTILE;
            case 8:
                return com.deliveryhero.adtechsdk.domain.model.AdTrackerType.VIDEO_MIDPOINT;
            case 9:
                return com.deliveryhero.adtechsdk.domain.model.AdTrackerType.VIDEO_THIRD_QUARTILE;
            case 10:
                return com.deliveryhero.adtechsdk.domain.model.AdTrackerType.VIDEO_COMPLETE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final AdtechSDKSettings toNativeAdtechSDKSettings(PlatformSDKSettings platformSDKSettings) {
        Intrinsics.d(platformSDKSettings, "<this>");
        return new AdtechSDKSettings(platformSDKSettings.isStaging(), platformSDKSettings.getGlobalEntityId(), platformSDKSettings.getLocale(), platformSDKSettings.getDeviceId(), platformSDKSettings.getAppVersionCode(), platformSDKSettings.isDebuggerEnabled(), platformSDKSettings.getDebuggerAddress(), platformSDKSettings.getAndroidVideoCacheSize());
    }

    public static final BackoffOptions toNativeBackoffOptions(com.deliveryhero.dh_adtech_sdk_flutter.generated.BackoffOptions backoffOptions) {
        Intrinsics.d(backoffOptions, "<this>");
        return new BackoffOptions((int) backoffOptions.getMaxRetries(), backoffOptions.getDelayFactor(), null, 4, null);
    }

    public static final StoryMediaSelector toNativeStoryMediaSelector(AdPlayerStoryMediaSelector adPlayerStoryMediaSelector) {
        Intrinsics.d(adPlayerStoryMediaSelector, "<this>");
        int i10 = WhenMappings.$EnumSwitchMapping$3[adPlayerStoryMediaSelector.ordinal()];
        if (i10 == 1) {
            return StoryMediaSelector.PREVIEW;
        }
        if (i10 == 2) {
            return StoryMediaSelector.FULLSCREEN;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final com.deliveryhero.adtechsdk.domain.model.VideoResolution toNativeVideoResolution(VideoResolution videoResolution) {
        Intrinsics.d(videoResolution, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$1[videoResolution.ordinal()]) {
            case 1:
                return com.deliveryhero.adtechsdk.domain.model.VideoResolution.P144;
            case 2:
                return com.deliveryhero.adtechsdk.domain.model.VideoResolution.P240;
            case 3:
                return com.deliveryhero.adtechsdk.domain.model.VideoResolution.P360;
            case 4:
                return com.deliveryhero.adtechsdk.domain.model.VideoResolution.P480;
            case 5:
                return com.deliveryhero.adtechsdk.domain.model.VideoResolution.P720;
            case 6:
                return com.deliveryhero.adtechsdk.domain.model.VideoResolution.P1080;
            case 7:
                return com.deliveryhero.adtechsdk.domain.model.VideoResolution.MAX;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final PresentationMode toPresentationMode(String str) {
        Intrinsics.d(str, "<this>");
        if (!Intrinsics.areEqual(str, Constants.NORMAL) && Intrinsics.areEqual(str, "fullscreen")) {
            return PresentationMode.FULLSCREEN;
        }
        return PresentationMode.NORMAL;
    }
}

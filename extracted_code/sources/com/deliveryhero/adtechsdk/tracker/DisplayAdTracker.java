package com.deliveryhero.adtechsdk.tracker;

import android.view.View;
import com.deliveryhero.adtechsdk.domain.model.AdTrackerType;
import com.deliveryhero.adtechsdk.domain.model.AdtechResult;
import com.deliveryhero.adtechsdk.domain.model.AdtechSDKError;
import com.deliveryhero.adtechsdk.domain.model.InternalAdTrackerType;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementAdTracker;
import com.deliveryhero.adtechsdk.domain.model.OpenMeasurementMediaTracker;
import com.deliveryhero.adtechsdk.domain.model.PresentationMode;
import com.deliveryhero.adtechsdk.domain.repository.LoggingRepository;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0001;B1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0000¢\u0006\u0002\b\u001aJ\u001e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c2\u0006\u0010\u0018\u001a\u00020\u0019H\u0080@¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u0017H\u0000¢\u0006\u0002\b J\u0018\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#H\u0016J\b\u0010%\u001a\u00020\u0017H\u0016J\b\u0010&\u001a\u00020\u0017H\u0016J\b\u0010'\u001a\u00020\u0017H\u0016J\b\u0010(\u001a\u00020\u0017H\u0016J\b\u0010)\u001a\u00020\u0017H\u0016J\b\u0010*\u001a\u00020\u0017H\u0016J\b\u0010+\u001a\u00020\u0017H\u0016J\b\u0010,\u001a\u00020\u0017H\u0016J\b\u0010-\u001a\u00020\u0017H\u0016J\u0010\u0010.\u001a\u00020\u00172\u0006\u0010$\u001a\u00020#H\u0016J\u001d\u0010/\u001a\u00020\u00172\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0013H\u0000¢\u0006\u0002\b3J\u0015\u00104\u001a\u00020\u00172\u0006\u00100\u001a\u000201H\u0000¢\u0006\u0002\b5J\r\u00104\u001a\u00020\u0017H\u0000¢\u0006\u0002\b5J\u0010\u00106\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u00107\u001a\u00020\u0017H\u0002J\u0017\u00108\u001a\u00020\u00172\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00170:H\u0082\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006<"}, d2 = {"Lcom/deliveryhero/adtechsdk/tracker/DisplayAdTracker;", "Lcom/deliveryhero/adtechsdk/tracker/VideoAdTracker;", "internalAdTracker", "Lcom/deliveryhero/adtechsdk/tracker/InternalAdTracker;", "viewabilityTracker", "Lcom/deliveryhero/adtechsdk/tracker/ViewabilityTracker;", "openMeasurementAdTracker", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementAdTracker;", "openMeasurementMediaTracker", "Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementMediaTracker;", SentryEvent.JsonKeys.LOGGER, "Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;", "<init>", "(Lcom/deliveryhero/adtechsdk/tracker/InternalAdTracker;Lcom/deliveryhero/adtechsdk/tracker/ViewabilityTracker;Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementAdTracker;Lcom/deliveryhero/adtechsdk/domain/model/OpenMeasurementMediaTracker;Lcom/deliveryhero/adtechsdk/domain/repository/LoggingRepository;)V", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "isMuted", "()Z", "presentationMode", "Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "getPresentationMode", "()Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "track", "", "trackerType", "Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerType;", "track$adtechsdk_core_release", "trackWithResult", "Lcom/deliveryhero/adtechsdk/domain/model/AdtechResult;", "trackWithResult$adtechsdk_core_release", "(Lcom/deliveryhero/adtechsdk/domain/model/AdTrackerType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackLoaded", "trackLoaded$adtechsdk_core_release", "trackVideoStart", Param.DURATION, "", "volume", "trackVideoFirstQuartile", "trackVideoMidpoint", "trackVideoThirdQuartile", "trackVideoComplete", "trackVideoPause", "trackVideoResume", "trackVideoBufferPause", "trackVideoBufferResume", "trackVideoSkipped", "trackAdPlayerVolumeChange", "startTrackingViewability", "view", "Landroid/view/View;", "mode", "startTrackingViewability$adtechsdk_core_release", "stopTrackingViewability", "stopTrackingViewability$adtechsdk_core_release", "trackWithOpenMeasurement", "trackOpenMeasurementLoadedImpression", "trackOpenMeasurement", "block", "Lkotlin/Function0;", "Companion", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DisplayAdTracker implements VideoAdTracker {
    private static final String OPEN_MEASUREMENT_TRACK_ERROR = "Open Measurement Tracking Event Error";
    private final InternalAdTracker internalAdTracker;
    private boolean isMuted;
    private final LoggingRepository logger;
    private final OpenMeasurementAdTracker openMeasurementAdTracker;
    private final OpenMeasurementMediaTracker openMeasurementMediaTracker;
    private final ViewabilityTracker viewabilityTracker;

    public DisplayAdTracker(InternalAdTracker internalAdTracker, ViewabilityTracker viewabilityTracker, OpenMeasurementAdTracker openMeasurementAdTracker, OpenMeasurementMediaTracker openMeasurementMediaTracker, LoggingRepository logger) {
        Intrinsics.d(internalAdTracker, "internalAdTracker");
        Intrinsics.d(viewabilityTracker, "viewabilityTracker");
        Intrinsics.d(openMeasurementAdTracker, "openMeasurementAdTracker");
        Intrinsics.d(openMeasurementMediaTracker, "openMeasurementMediaTracker");
        Intrinsics.d(logger, "logger");
        this.internalAdTracker = internalAdTracker;
        this.viewabilityTracker = viewabilityTracker;
        this.openMeasurementAdTracker = openMeasurementAdTracker;
        this.openMeasurementMediaTracker = openMeasurementMediaTracker;
        this.logger = logger;
    }

    private final void trackOpenMeasurement(Function0<Unit> block) {
        try {
            block.invoke();
        } catch (IllegalStateException e10) {
            LoggingRepository.DefaultImpls.error$default(this.logger, OPEN_MEASUREMENT_TRACK_ERROR, new AdtechSDKError.Error(e10), null, 4, null);
        }
    }

    private final void trackOpenMeasurementLoadedImpression() {
        try {
            this.openMeasurementAdTracker.trackLoaded();
            this.openMeasurementAdTracker.trackImpression();
        } catch (IllegalStateException e10) {
            LoggingRepository.DefaultImpls.error$default(this.logger, OPEN_MEASUREMENT_TRACK_ERROR, new AdtechSDKError.Error(e10), null, 4, null);
        }
    }

    private final void trackWithOpenMeasurement(AdTrackerType trackerType) {
        if (trackerType == AdTrackerType.CLICK) {
            try {
                this.openMeasurementMediaTracker.trackClick();
            } catch (IllegalStateException e10) {
                LoggingRepository.DefaultImpls.error$default(this.logger, OPEN_MEASUREMENT_TRACK_ERROR, new AdtechSDKError.Error(e10), null, 4, null);
            }
        }
    }

    public final PresentationMode getPresentationMode() {
        return this.viewabilityTracker.getPresentationMode();
    }

    /* renamed from: isMuted, reason: from getter */
    public final boolean getIsMuted() {
        return this.isMuted;
    }

    public final void startTrackingViewability$adtechsdk_core_release(View view, PresentationMode mode) {
        Intrinsics.d(view, "view");
        Intrinsics.d(mode, "mode");
        this.viewabilityTracker.startTracking(view, mode);
    }

    public final void stopTrackingViewability$adtechsdk_core_release(View view) {
        Intrinsics.d(view, "view");
        this.viewabilityTracker.stopTracking(view);
    }

    public final void track$adtechsdk_core_release(AdTrackerType trackerType) {
        Intrinsics.d(trackerType, "trackerType");
        trackWithOpenMeasurement(trackerType);
        this.internalAdTracker.track(trackerType.getBaseType(), getPresentationMode());
    }

    @Override // com.deliveryhero.adtechsdk.tracker.VideoAdTracker
    public void trackAdPlayerVolumeChange(float volume) {
        if (volume == BitmapDescriptorFactory.HUE_RED && !this.isMuted) {
            this.isMuted = true;
            this.internalAdTracker.track(InternalAdTrackerType.VIDEO_MUTE, getPresentationMode());
        } else if (volume > BitmapDescriptorFactory.HUE_RED && this.isMuted) {
            this.isMuted = false;
            this.internalAdTracker.track(InternalAdTrackerType.VIDEO_UNMUTE, getPresentationMode());
        }
        try {
            this.openMeasurementMediaTracker.trackVolumeChange(volume);
        } catch (IllegalStateException e10) {
            LoggingRepository.DefaultImpls.error$default(this.logger, OPEN_MEASUREMENT_TRACK_ERROR, new AdtechSDKError.Error(e10), null, 4, null);
        }
    }

    public final void trackLoaded$adtechsdk_core_release() {
        this.internalAdTracker.track(InternalAdTrackerType.IMPRESSION, getPresentationMode());
        trackOpenMeasurementLoadedImpression();
    }

    @Override // com.deliveryhero.adtechsdk.tracker.VideoAdTracker
    public void trackVideoBufferPause() {
        try {
            this.openMeasurementMediaTracker.trackBufferPause();
        } catch (IllegalStateException e10) {
            LoggingRepository.DefaultImpls.error$default(this.logger, OPEN_MEASUREMENT_TRACK_ERROR, new AdtechSDKError.Error(e10), null, 4, null);
        }
    }

    @Override // com.deliveryhero.adtechsdk.tracker.VideoAdTracker
    public void trackVideoBufferResume() {
        try {
            this.openMeasurementMediaTracker.trackBufferResume();
        } catch (IllegalStateException e10) {
            LoggingRepository.DefaultImpls.error$default(this.logger, OPEN_MEASUREMENT_TRACK_ERROR, new AdtechSDKError.Error(e10), null, 4, null);
        }
    }

    @Override // com.deliveryhero.adtechsdk.tracker.VideoAdTracker
    public void trackVideoComplete() {
        this.internalAdTracker.track(InternalAdTrackerType.VIDEO_COMPLETE, getPresentationMode());
        try {
            this.openMeasurementMediaTracker.trackComplete();
        } catch (IllegalStateException e10) {
            LoggingRepository.DefaultImpls.error$default(this.logger, OPEN_MEASUREMENT_TRACK_ERROR, new AdtechSDKError.Error(e10), null, 4, null);
        }
    }

    @Override // com.deliveryhero.adtechsdk.tracker.VideoAdTracker
    public void trackVideoFirstQuartile() {
        this.internalAdTracker.track(InternalAdTrackerType.VIDEO_FIRST_QUARTILE, getPresentationMode());
        try {
            this.openMeasurementMediaTracker.trackFirstQuartile();
        } catch (IllegalStateException e10) {
            LoggingRepository.DefaultImpls.error$default(this.logger, OPEN_MEASUREMENT_TRACK_ERROR, new AdtechSDKError.Error(e10), null, 4, null);
        }
    }

    @Override // com.deliveryhero.adtechsdk.tracker.VideoAdTracker
    public void trackVideoMidpoint() {
        this.internalAdTracker.track(InternalAdTrackerType.VIDEO_MIDPOINT, getPresentationMode());
        try {
            this.openMeasurementMediaTracker.trackMidpoint();
        } catch (IllegalStateException e10) {
            LoggingRepository.DefaultImpls.error$default(this.logger, OPEN_MEASUREMENT_TRACK_ERROR, new AdtechSDKError.Error(e10), null, 4, null);
        }
    }

    @Override // com.deliveryhero.adtechsdk.tracker.VideoAdTracker
    public void trackVideoPause() {
        this.internalAdTracker.track(InternalAdTrackerType.VIDEO_PAUSE, getPresentationMode());
        try {
            this.openMeasurementMediaTracker.trackPause();
        } catch (IllegalStateException e10) {
            LoggingRepository.DefaultImpls.error$default(this.logger, OPEN_MEASUREMENT_TRACK_ERROR, new AdtechSDKError.Error(e10), null, 4, null);
        }
    }

    @Override // com.deliveryhero.adtechsdk.tracker.VideoAdTracker
    public void trackVideoResume() {
        try {
            this.openMeasurementMediaTracker.trackResume();
        } catch (IllegalStateException e10) {
            LoggingRepository.DefaultImpls.error$default(this.logger, OPEN_MEASUREMENT_TRACK_ERROR, new AdtechSDKError.Error(e10), null, 4, null);
        }
    }

    @Override // com.deliveryhero.adtechsdk.tracker.VideoAdTracker
    public void trackVideoSkipped() {
        try {
            this.openMeasurementMediaTracker.trackSkipped();
        } catch (IllegalStateException e10) {
            LoggingRepository.DefaultImpls.error$default(this.logger, OPEN_MEASUREMENT_TRACK_ERROR, new AdtechSDKError.Error(e10), null, 4, null);
        }
    }

    @Override // com.deliveryhero.adtechsdk.tracker.VideoAdTracker
    public void trackVideoStart(float duration, float volume) {
        this.isMuted = volume == BitmapDescriptorFactory.HUE_RED;
        this.internalAdTracker.track(InternalAdTrackerType.VIDEO_START, getPresentationMode());
        try {
            this.openMeasurementMediaTracker.trackStart(duration, volume);
        } catch (IllegalStateException e10) {
            LoggingRepository.DefaultImpls.error$default(this.logger, OPEN_MEASUREMENT_TRACK_ERROR, new AdtechSDKError.Error(e10), null, 4, null);
        }
    }

    @Override // com.deliveryhero.adtechsdk.tracker.VideoAdTracker
    public void trackVideoThirdQuartile() {
        this.internalAdTracker.track(InternalAdTrackerType.VIDEO_THIRD_QUARTILE, getPresentationMode());
        try {
            this.openMeasurementMediaTracker.trackThirdQuartile();
        } catch (IllegalStateException e10) {
            LoggingRepository.DefaultImpls.error$default(this.logger, OPEN_MEASUREMENT_TRACK_ERROR, new AdtechSDKError.Error(e10), null, 4, null);
        }
    }

    public final Object trackWithResult$adtechsdk_core_release(AdTrackerType adTrackerType, Continuation<? super AdtechResult<Unit>> continuation) {
        trackWithOpenMeasurement(adTrackerType);
        return this.internalAdTracker.trackWithResult(adTrackerType.getBaseType(), getPresentationMode(), continuation);
    }

    public final void stopTrackingViewability$adtechsdk_core_release() {
        this.viewabilityTracker.stopTracking();
    }
}

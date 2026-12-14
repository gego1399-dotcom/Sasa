package com.deliveryhero.adtechsdk.presentation;

import I2.I;
import androidx.media3.exoplayer.ExoPlayer;
import com.deliveryhero.adtechsdk.tracker.VideoAdTracker;
import com.huawei.hms.flutter.map.constants.Param;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import dl.G;
import dl.InterfaceC3061p0;
import dl.J;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import z2.C5373B;
import z2.C5379e;
import z2.C5384j;
import z2.C5398y;
import z2.D;
import z2.H;
import z2.K;
import z2.L;
import z2.M;
import z2.Q;
import z2.W;
import z2.Y;
import z2.c0;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ'\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\fJ\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u000f\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\fJ%\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010$\u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\"H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\n¢\u0006\u0004\b/\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00102R\u0018\u00104\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u00107\u001a\b\u0012\u0004\u0012\u00020\u001a068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u00109\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010;\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010:¨\u0006<"}, d2 = {"Lcom/deliveryhero/adtechsdk/presentation/AdPlayerTracker;", "Lz2/K;", "Lcom/deliveryhero/adtechsdk/tracker/VideoAdTracker;", "adTracker", "Ldl/G;", "scope", "Landroidx/media3/exoplayer/ExoPlayer;", "player", "<init>", "(Lcom/deliveryhero/adtechsdk/tracker/VideoAdTracker;Ldl/G;Landroidx/media3/exoplayer/ExoPlayer;)V", "", "startProgressTracking", "()V", "stopProgressTracking", "", "positionMs", "durationMs", "", "volume", "onProgressUpdate", "(JJF)V", SystemEvent.STATE_BACKGROUND, SystemEvent.STATE_FOREGROUND, "onBuffering", "onComplete", "reset", "Lcom/deliveryhero/adtechsdk/presentation/AdPlayerProgress;", "progress", "Lkotlin/Function0;", "trackingCall", "addProgressEvent", "(Lcom/deliveryhero/adtechsdk/presentation/AdPlayerProgress;Lkotlin/jvm/functions/Function0;)V", "Lz2/y;", "mediaItem", "", Param.REASON, "onMediaItemTransition", "(Lz2/y;I)V", "", "isPlaying", "onIsPlayingChanged", "(Z)V", "playbackState", "onPlaybackStateChanged", "(I)V", "onVolumeChanged", "(F)V", "release", "Lcom/deliveryhero/adtechsdk/tracker/VideoAdTracker;", "Ldl/G;", "Landroidx/media3/exoplayer/ExoPlayer;", "Ldl/p0;", "progressTrackingJob", "Ldl/p0;", "", "progressEvents", "Ljava/util/Set;", "isPaused", "Z", "isBuffering", "adtechsdk-video_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AdPlayerTracker implements K {
    private final VideoAdTracker adTracker;
    private boolean isBuffering;
    private boolean isPaused;
    private final ExoPlayer player;
    private final Set<AdPlayerProgress> progressEvents;
    private InterfaceC3061p0 progressTrackingJob;
    private final G scope;

    public AdPlayerTracker(VideoAdTracker adTracker, G scope, ExoPlayer player) {
        Intrinsics.d(adTracker, "adTracker");
        Intrinsics.d(scope, "scope");
        Intrinsics.d(player, "player");
        this.adTracker = adTracker;
        this.scope = scope;
        this.player = player;
        this.progressEvents = new LinkedHashSet();
        ((I) player).n.a(this);
    }

    private final void addProgressEvent(AdPlayerProgress progress, Function0<Unit> trackingCall) {
        if (this.progressEvents.add(progress)) {
            trackingCall.invoke();
        }
    }

    private final void onBuffering() {
        if (this.isBuffering) {
            return;
        }
        this.adTracker.trackVideoBufferPause();
        this.isBuffering = true;
    }

    private final void onComplete() {
        addProgressEvent(AdPlayerProgress.VIDEO_COMPLETE, new b(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onComplete$lambda$4(AdPlayerTracker adPlayerTracker) {
        adPlayerTracker.adTracker.trackVideoComplete();
        return Unit.INSTANCE;
    }

    private final void onPause() {
        if (this.isPaused || this.isBuffering) {
            return;
        }
        this.adTracker.trackVideoPause();
        this.isPaused = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onProgressUpdate(long positionMs, final long durationMs, final float volume) {
        if (durationMs <= 0) {
            return;
        }
        float f6 = positionMs / durationMs;
        if (f6 > BitmapDescriptorFactory.HUE_RED) {
            addProgressEvent(AdPlayerProgress.VIDEO_START, new Function0() { // from class: com.deliveryhero.adtechsdk.presentation.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit onProgressUpdate$lambda$0;
                    onProgressUpdate$lambda$0 = AdPlayerTracker.onProgressUpdate$lambda$0(AdPlayerTracker.this, durationMs, volume);
                    return onProgressUpdate$lambda$0;
                }
            });
        }
        double d7 = f6;
        if (d7 >= 0.25d) {
            addProgressEvent(AdPlayerProgress.VIDEO_FIRST_QUARTILE, new b(this, 1));
        }
        if (d7 >= 0.5d) {
            addProgressEvent(AdPlayerProgress.VIDEO_MIDPOINT, new b(this, 2));
        }
        if (d7 >= 0.75d) {
            addProgressEvent(AdPlayerProgress.VIDEO_THIRD_QUARTILE, new b(this, 3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onProgressUpdate$lambda$0(AdPlayerTracker adPlayerTracker, long j10, float f6) {
        adPlayerTracker.adTracker.trackVideoStart(j10 / 1000.0f, f6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onProgressUpdate$lambda$1(AdPlayerTracker adPlayerTracker) {
        adPlayerTracker.adTracker.trackVideoFirstQuartile();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onProgressUpdate$lambda$2(AdPlayerTracker adPlayerTracker) {
        adPlayerTracker.adTracker.trackVideoMidpoint();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onProgressUpdate$lambda$3(AdPlayerTracker adPlayerTracker) {
        adPlayerTracker.adTracker.trackVideoThirdQuartile();
        return Unit.INSTANCE;
    }

    private final void onResume() {
        if (this.isPaused) {
            this.adTracker.trackVideoResume();
            this.isPaused = false;
        }
        if (this.isBuffering) {
            this.adTracker.trackVideoBufferResume();
            this.isBuffering = false;
        }
    }

    private final void reset() {
        this.progressEvents.clear();
        this.isPaused = false;
        this.isBuffering = false;
    }

    private final void startProgressTracking() {
        InterfaceC3061p0 interfaceC3061p0 = this.progressTrackingJob;
        if (interfaceC3061p0 == null || !interfaceC3061p0.i()) {
            this.progressTrackingJob = J.x(this.scope, null, null, new AdPlayerTracker$startProgressTracking$1(this, null), 3);
        }
    }

    private final void stopProgressTracking() {
        InterfaceC3061p0 interfaceC3061p0 = this.progressTrackingJob;
        if (interfaceC3061p0 != null) {
            interfaceC3061p0.b(null);
        }
        this.progressTrackingJob = null;
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(C5379e c5379e) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i10) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(z2.I i10) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onCues(B2.d dVar) {
    }

    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(C5384j c5384j) {
    }

    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i10, boolean z5) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onEvents(M m, z2.J j10) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z5) {
    }

    @Override // z2.K
    public void onIsPlayingChanged(boolean isPlaying) {
        if (isPlaying) {
            onResume();
            startProgressTracking();
        } else {
            stopProgressTracking();
            if (((I) this.player).getPlaybackState() == 3) {
                onPause();
            }
        }
    }

    @Override // z2.K
    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z5) {
    }

    public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j10) {
    }

    @Override // z2.K
    public void onMediaItemTransition(C5398y mediaItem, int reason) {
        if (reason == 0) {
            onComplete();
            reset();
        }
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(C5373B c5373b) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onMetadata(D d7) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z5, int i10) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(H h6) {
    }

    @Override // z2.K
    public void onPlaybackStateChanged(int playbackState) {
        if (playbackState == 2) {
            onBuffering();
        } else {
            if (playbackState != 4) {
                return;
            }
            onComplete();
        }
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onPlayerError(z2.G g8) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(z2.G g8) {
    }

    @Override // z2.K
    @Deprecated
    public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z5, int i10) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(C5373B c5373b) {
    }

    @Override // z2.K
    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i10) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i10) {
    }

    public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j10) {
    }

    public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j10) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z5) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z5) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i10, int i11) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onTimelineChanged(Q q5, int i10) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(W w6) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onTracksChanged(Y y6) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onVideoSizeChanged(c0 c0Var) {
    }

    @Override // z2.K
    public void onVolumeChanged(float volume) {
        this.adTracker.trackAdPlayerVolumeChange(volume);
    }

    public final void release() {
        stopProgressTracking();
        ((I) this.player).U(this);
    }

    @Override // z2.K
    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(List list) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(L l10, L l11, int i10) {
    }
}

package com.deliveryhero.dh_adtech_sdk_flutter.ad_player;

import B2.d;
import android.view.Surface;
import ci.r;
import com.deliveryhero.adtechsdk.presentation.AdPlayer;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformEvent;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformEventHandler;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformEventType;
import com.huawei.hms.flutter.map.constants.Param;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import dl.G;
import dl.InterfaceC3061p0;
import dl.J;
import dl.W;
import io.flutter.view.o;
import java.util.List;
import kl.C4061e;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import z2.C5373B;
import z2.C5379e;
import z2.C5384j;
import z2.C5398y;
import z2.D;
import z2.H;
import z2.I;
import z2.K;
import z2.L;
import z2.M;
import z2.Q;
import z2.Y;
import z2.c0;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0010¢\u0006\u0004\b\u0018\u0010\u0012J\r\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u0012J\r\u0010\u001a\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u0012J\u0015\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010!\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\f¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00102\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J!\u0010-\u001a\u00020\u00102\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020&H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\u00102\u0006\u0010/\u001a\u00020\u001fH\u0016¢\u0006\u0004\b0\u0010\"J\u0017\u00101\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b1\u0010\u001eJ\u0017\u00104\u001a\u00020\u00102\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u00102\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0010¢\u0006\u0004\b:\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010<R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010>R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010?R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010@R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0011\u0010F\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/ad_player/AdPlayerController;", "Lz2/K;", "Ldl/G;", "coroutineScope", "Lcom/deliveryhero/adtechsdk/presentation/AdPlayer;", "adPlayer", "Lio/flutter/view/o;", "texture", "Landroid/view/Surface;", "surface", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEventHandler;", "eventHandler", "", "progressRefreshIntervalMs", "<init>", "(Ldl/G;Lcom/deliveryhero/adtechsdk/presentation/AdPlayer;Lio/flutter/view/o;Landroid/view/Surface;Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEventHandler;J)V", "", "startProgressPolling", "()V", "stopProgressPolling", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEvent;", "event", "sendEventToFlutter", "(Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEvent;)V", "initialize", "play", "pause", "", "volume", "setVolume", "(F)V", "", "isLoopingEnabled", "setIsLoopingEnabled", "(Z)V", "timeMs", "seekTo", "(J)V", "", "playbackState", "onPlaybackStateChanged", "(I)V", "Lz2/y;", "mediaItem", Param.REASON, "onMediaItemTransition", "(Lz2/y;I)V", "isPlaying", "onIsPlayingChanged", "onVolumeChanged", "Lz2/c0;", "videoSize", "onVideoSizeChanged", "(Lz2/c0;)V", "Lz2/G;", UiComponentContainer.RESULT_ERROR, "onPlayerError", "(Lz2/G;)V", "dispose", "Ldl/G;", "Lcom/deliveryhero/adtechsdk/presentation/AdPlayer;", "Lio/flutter/view/o;", "Landroid/view/Surface;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEventHandler;", "J", "Ldl/p0;", "progressPollingJob", "Ldl/p0;", "getPlayerId", "()J", "playerId", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AdPlayerController implements K {
    private final AdPlayer adPlayer;
    private final G coroutineScope;
    private final AdPlayerPlatformEventHandler eventHandler;
    private InterfaceC3061p0 progressPollingJob;
    private final long progressRefreshIntervalMs;
    private final Surface surface;
    private final o texture;

    public AdPlayerController(G coroutineScope, AdPlayer adPlayer, o texture, Surface surface, AdPlayerPlatformEventHandler eventHandler, long j10) {
        Intrinsics.d(coroutineScope, "coroutineScope");
        Intrinsics.d(adPlayer, "adPlayer");
        Intrinsics.d(texture, "texture");
        Intrinsics.d(surface, "surface");
        Intrinsics.d(eventHandler, "eventHandler");
        this.coroutineScope = coroutineScope;
        this.adPlayer = adPlayer;
        this.texture = texture;
        this.surface = surface;
        this.eventHandler = eventHandler;
        this.progressRefreshIntervalMs = j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendEventToFlutter(AdPlayerPlatformEvent event) {
        this.eventHandler.handleEvent(event, new r(12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sendEventToFlutter$lambda$0(Result result) {
        return Unit.INSTANCE;
    }

    private final void startProgressPolling() {
        InterfaceC3061p0 interfaceC3061p0 = this.progressPollingJob;
        if (interfaceC3061p0 == null || !interfaceC3061p0.i()) {
            G g8 = this.coroutineScope;
            C4061e c4061e = W.f42970a;
            this.progressPollingJob = J.x(g8, il.o.f47249a, null, new AdPlayerController$startProgressPolling$1(this, null), 2);
        }
    }

    private final void stopProgressPolling() {
        InterfaceC3061p0 interfaceC3061p0 = this.progressPollingJob;
        if (interfaceC3061p0 != null) {
            interfaceC3061p0.b(null);
        }
        this.progressPollingJob = null;
    }

    public final void dispose() {
        stopProgressPolling();
        this.adPlayer.removeListener(this);
        this.adPlayer.release();
        this.surface.release();
        this.texture.release();
    }

    public final long getPlayerId() {
        return this.texture.id();
    }

    public final void initialize() {
        this.adPlayer.setVideoSurface(this.surface);
        this.adPlayer.addListener(this);
        this.adPlayer.prepare();
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(C5379e c5379e) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i10) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(I i10) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onCues(d dVar) {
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
            startProgressPolling();
            return;
        }
        stopProgressPolling();
        if (this.adPlayer.getPlaybackState() == 3) {
            sendEventToFlutter(new AdPlayerPlatformEvent(getPlayerId(), AdPlayerPlatformEventType.PAUSED, null, null, null, null, null, null, 252, null));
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
            sendEventToFlutter(new AdPlayerPlatformEvent(getPlayerId(), AdPlayerPlatformEventType.COMPLETED, null, null, null, null, null, Long.valueOf(this.adPlayer.getDuration()), 124, null));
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
            sendEventToFlutter(new AdPlayerPlatformEvent(getPlayerId(), AdPlayerPlatformEventType.BUFFERING, null, null, null, null, null, null, 252, null));
            return;
        }
        if (playbackState != 3) {
            if (playbackState != 4) {
                return;
            }
            sendEventToFlutter(new AdPlayerPlatformEvent(getPlayerId(), AdPlayerPlatformEventType.COMPLETED, null, null, null, null, null, Long.valueOf(this.adPlayer.getDuration()), 124, null));
            return;
        }
        sendEventToFlutter(new AdPlayerPlatformEvent(getPlayerId(), AdPlayerPlatformEventType.READY, Double.valueOf(this.adPlayer.getVideoSize().f58878b), Double.valueOf(this.adPlayer.getVideoSize().f58877a), Double.valueOf(this.adPlayer.getVolume()), null, Long.valueOf(this.adPlayer.getDuration()), Long.valueOf(this.adPlayer.getCurrentPosition()), 32, null));
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i10) {
    }

    @Override // z2.K
    public void onPlayerError(z2.G error) {
        Intrinsics.d(error, "error");
        sendEventToFlutter(new AdPlayerPlatformEvent(getPlayerId(), AdPlayerPlatformEventType.ERROR, null, null, null, error.getMessage(), null, null, 220, null));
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
    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(z2.W w6) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onTracksChanged(Y y6) {
    }

    @Override // z2.K
    public void onVideoSizeChanged(c0 videoSize) {
        Intrinsics.d(videoSize, "videoSize");
        sendEventToFlutter(new AdPlayerPlatformEvent(getPlayerId(), AdPlayerPlatformEventType.SIZE_CHANGE, Double.valueOf(videoSize.f58878b), Double.valueOf(videoSize.f58877a), null, null, null, null, 240, null));
    }

    @Override // z2.K
    public void onVolumeChanged(float volume) {
        sendEventToFlutter(new AdPlayerPlatformEvent(getPlayerId(), AdPlayerPlatformEventType.VOLUME_CHANGE, null, null, Double.valueOf(volume), null, null, null, 236, null));
    }

    public final void pause() {
        this.adPlayer.pause();
    }

    public final void play() {
        this.adPlayer.play();
    }

    public final void seekTo(long timeMs) {
        this.adPlayer.seekTo(timeMs);
        sendEventToFlutter(new AdPlayerPlatformEvent(getPlayerId(), AdPlayerPlatformEventType.PROGRESS_UPDATE, null, null, null, null, null, Long.valueOf(this.adPlayer.getCurrentPosition()), 124, null));
    }

    public final void setIsLoopingEnabled(boolean isLoopingEnabled) {
        this.adPlayer.setRepeatMode(isLoopingEnabled ? 2 : 0);
    }

    public final void setVolume(float volume) {
        this.adPlayer.setVolume(volume);
    }

    @Override // z2.K
    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(List list) {
    }

    @Override // z2.K
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(L l10, L l11, int i10) {
    }
}

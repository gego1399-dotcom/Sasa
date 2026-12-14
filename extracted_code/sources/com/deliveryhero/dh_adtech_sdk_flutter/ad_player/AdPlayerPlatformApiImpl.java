package com.deliveryhero.dh_adtech_sdk_flutter.ad_player;

import A.B;
import com.deliveryhero.adtechsdk.DisplayAd;
import com.deliveryhero.dh_adtech_sdk_flutter.DisplayAdProvider;
import com.deliveryhero.dh_adtech_sdk_flutter.ExtensionsKt;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformApi;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformApiError;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerStoryMediaSelector;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007JJ\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\n2\u0018\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0019\u0012\u0004\u0012\u00020\r0\u0018H\u0016J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\nH\u0016J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\nH\u0016J\u0018\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nH\u0016J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\nH\u0016J\u0010\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\nH\u0002J\u0006\u0010#\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/ad_player/AdPlayerPlatformApiImpl;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformApi;", "displayAdProvider", "Lcom/deliveryhero/dh_adtech_sdk_flutter/DisplayAdProvider;", "adPlayerControllerFactory", "Lcom/deliveryhero/dh_adtech_sdk_flutter/ad_player/AdPlayerControllerFactory;", "<init>", "(Lcom/deliveryhero/dh_adtech_sdk_flutter/DisplayAdProvider;Lcom/deliveryhero/dh_adtech_sdk_flutter/ad_player/AdPlayerControllerFactory;)V", "controllers", "", "", "Lcom/deliveryhero/dh_adtech_sdk_flutter/ad_player/AdPlayerController;", "initializeAdPlayer", "", "adInstanceId", "", "volume", "", "isLoopingEnabled", "", "storyMediaSelector", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerStoryMediaSelector;", "progressRefreshIntervalMs", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "play", "playerId", "pause", "setVolume", "setIsLoopingEnabled", "seekTo", "timeMs", "disposeAdPlayer", "getController", "disposeAdPlayers", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AdPlayerPlatformApiImpl implements AdPlayerPlatformApi {
    private final AdPlayerControllerFactory adPlayerControllerFactory;
    private final Map<Long, AdPlayerController> controllers;
    private final DisplayAdProvider displayAdProvider;

    public AdPlayerPlatformApiImpl(DisplayAdProvider displayAdProvider, AdPlayerControllerFactory adPlayerControllerFactory) {
        Intrinsics.d(displayAdProvider, "displayAdProvider");
        Intrinsics.d(adPlayerControllerFactory, "adPlayerControllerFactory");
        this.displayAdProvider = displayAdProvider;
        this.adPlayerControllerFactory = adPlayerControllerFactory;
        this.controllers = new LinkedHashMap();
    }

    private final AdPlayerController getController(long playerId) {
        AdPlayerController adPlayerController = this.controllers.get(Long.valueOf(playerId));
        if (adPlayerController != null) {
            return adPlayerController;
        }
        throw new AdPlayerPlatformApiError("playerNotFound", B.l("AdPlayer with ID ", playerId, " not found."), null, 4, null);
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformApi
    public void disposeAdPlayer(long playerId) {
        AdPlayerController remove = this.controllers.remove(Long.valueOf(playerId));
        if (remove != null) {
            remove.dispose();
        }
    }

    public final void disposeAdPlayers() {
        Iterator<T> it = this.controllers.values().iterator();
        while (it.hasNext()) {
            ((AdPlayerController) it.next()).dispose();
        }
        this.controllers.clear();
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformApi
    public void initializeAdPlayer(String adInstanceId, double volume, boolean isLoopingEnabled, AdPlayerStoryMediaSelector storyMediaSelector, long progressRefreshIntervalMs, Function1<? super Result<Long>, Unit> callback) {
        Intrinsics.d(adInstanceId, "adInstanceId");
        Intrinsics.d(storyMediaSelector, "storyMediaSelector");
        Intrinsics.d(callback, "callback");
        DisplayAd displayAd = this.displayAdProvider.getDisplayAd(adInstanceId);
        if (displayAd == null) {
            Result.Companion companion = Result.INSTANCE;
            callback.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new AdPlayerPlatformApiError("displayAdNotFound", B.m("DisplayAd with instance ID: ", adInstanceId, " not found"), null, 4, null)))));
            return;
        }
        AdPlayerController invoke = this.adPlayerControllerFactory.invoke(displayAd, volume, isLoopingEnabled, ExtensionsKt.toNativeStoryMediaSelector(storyMediaSelector), progressRefreshIntervalMs);
        this.controllers.put(Long.valueOf(invoke.getPlayerId()), invoke);
        Result.Companion companion2 = Result.INSTANCE;
        callback.invoke(Result.m65boximpl(Result.m66constructorimpl(Long.valueOf(invoke.getPlayerId()))));
        invoke.initialize();
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformApi
    public void pause(long playerId) {
        getController(playerId).pause();
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformApi
    public void play(long playerId) {
        getController(playerId).play();
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformApi
    public void seekTo(long playerId, long timeMs) {
        getController(playerId).seekTo(timeMs);
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformApi
    public void setIsLoopingEnabled(long playerId, boolean isLoopingEnabled) {
        getController(playerId).setIsLoopingEnabled(isLoopingEnabled);
    }

    @Override // com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformApi
    public void setVolume(long playerId, double volume) {
        getController(playerId).setVolume((float) volume);
    }
}

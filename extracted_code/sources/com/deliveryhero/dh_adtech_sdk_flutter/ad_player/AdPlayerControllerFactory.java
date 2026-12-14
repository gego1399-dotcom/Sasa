package com.deliveryhero.dh_adtech_sdk_flutter.ad_player;

import android.content.Context;
import android.view.Surface;
import com.deliveryhero.adtechsdk.DisplayAd;
import com.deliveryhero.adtechsdk.presentation.AdPlayer;
import com.deliveryhero.adtechsdk.presentation.StoryMediaSelector;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformEventHandler;
import dl.G;
import io.flutter.embedding.engine.renderer.g;
import io.flutter.embedding.engine.renderer.i;
import io.flutter.view.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ8\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0086\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/ad_player/AdPlayerControllerFactory;", "", "Landroid/content/Context;", "context", "Ldl/G;", "coroutineScope", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEventHandler;", "eventHandler", "Lio/flutter/view/p;", "textureRegistry", "<init>", "(Landroid/content/Context;Ldl/G;Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEventHandler;Lio/flutter/view/p;)V", "Lcom/deliveryhero/adtechsdk/DisplayAd;", "displayAd", "", "volume", "", "isLoopingEnabled", "Lcom/deliveryhero/adtechsdk/presentation/StoryMediaSelector;", "storyMediaSelector", "", "progressRefreshIntervalMs", "Lcom/deliveryhero/dh_adtech_sdk_flutter/ad_player/AdPlayerController;", "invoke", "(Lcom/deliveryhero/adtechsdk/DisplayAd;DZLcom/deliveryhero/adtechsdk/presentation/StoryMediaSelector;J)Lcom/deliveryhero/dh_adtech_sdk_flutter/ad_player/AdPlayerController;", "Landroid/content/Context;", "Ldl/G;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEventHandler;", "Lio/flutter/view/p;", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AdPlayerControllerFactory {
    private final Context context;
    private final G coroutineScope;
    private final AdPlayerPlatformEventHandler eventHandler;
    private final p textureRegistry;

    public AdPlayerControllerFactory(Context context, G coroutineScope, AdPlayerPlatformEventHandler eventHandler, p textureRegistry) {
        Intrinsics.d(context, "context");
        Intrinsics.d(coroutineScope, "coroutineScope");
        Intrinsics.d(eventHandler, "eventHandler");
        Intrinsics.d(textureRegistry, "textureRegistry");
        this.context = context;
        this.coroutineScope = coroutineScope;
        this.eventHandler = eventHandler;
        this.textureRegistry = textureRegistry;
    }

    public final AdPlayerController invoke(DisplayAd displayAd, double volume, boolean isLoopingEnabled, StoryMediaSelector storyMediaSelector, long progressRefreshIntervalMs) {
        Intrinsics.d(displayAd, "displayAd");
        Intrinsics.d(storyMediaSelector, "storyMediaSelector");
        AdPlayer create$default = AdPlayer.Companion.create$default(AdPlayer.INSTANCE, this.context, displayAd, storyMediaSelector, null, 8, null);
        create$default.setVolume((float) volume);
        create$default.setRepeatMode(isLoopingEnabled ? 2 : 0);
        g d7 = ((i) this.textureRegistry).d();
        return new AdPlayerController(this.coroutineScope, create$default, d7, new Surface(d7.surfaceTexture()), this.eventHandler, progressRefreshIntervalMs);
    }
}

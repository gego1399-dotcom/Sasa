package com.deliveryhero.dh_adtech_sdk_flutter;

import I2.C0484b;
import Oh.b;
import Sh.f;
import android.content.Context;
import com.deliveryhero.dh_adtech_sdk_flutter.ad_player.AdPlayerControllerFactory;
import com.deliveryhero.dh_adtech_sdk_flutter.ad_player.AdPlayerPlatformApiImpl;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformApi;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformEventHandler;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKLoggerApi;
import dl.J;
import il.d;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.view.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/DhAdtechSdkFlutterPlugin;", "LOh/b;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "flutterPluginBinding", "", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "binding", "onDetachedFromEngine", "Lcom/deliveryhero/dh_adtech_sdk_flutter/AdtechSDKApiImpl;", "sdkApi", "Lcom/deliveryhero/dh_adtech_sdk_flutter/AdtechSDKApiImpl;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/ad_player/AdPlayerPlatformApiImpl;", "adPlayerApi", "Lcom/deliveryhero/dh_adtech_sdk_flutter/ad_player/AdPlayerPlatformApiImpl;", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DhAdtechSdkFlutterPlugin implements b {
    private AdPlayerPlatformApiImpl adPlayerApi;
    private AdtechSDKApiImpl sdkApi;

    @Override // Oh.b
    public void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        d b7 = J.b(J.d());
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        f fVar = flutterPluginBinding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        AdtechSDKApiImpl adtechSDKApiImpl = new AdtechSDKApiImpl(context, b7, new AdtechSDKLoggerApi(fVar, null, 2, null), null, null, 24, null);
        AdPlayerPlatformEventHandler adPlayerPlatformEventHandler = new AdPlayerPlatformEventHandler(fVar, null, 2, null);
        p pVar = flutterPluginBinding.f47279d;
        Intrinsics.c(pVar, "getTextureRegistry(...)");
        AdPlayerPlatformApiImpl adPlayerPlatformApiImpl = new AdPlayerPlatformApiImpl(adtechSDKApiImpl, new AdPlayerControllerFactory(context, b7, adPlayerPlatformEventHandler, pVar));
        AdtechSDKApi.Companion.setUp$default(AdtechSDKApi.INSTANCE, fVar, adtechSDKApiImpl, null, 4, null);
        AdPlayerPlatformApi.Companion.setUp$default(AdPlayerPlatformApi.INSTANCE, fVar, adPlayerPlatformApiImpl, null, 4, null);
        ((C0484b) flutterPluginBinding.f47280e).d("com.deliveryhero.dh_adtech_sdk_flutter.display_ad_view", new DisplayAdViewFactory(adtechSDKApiImpl));
        this.sdkApi = adtechSDKApiImpl;
        this.adPlayerApi = adPlayerPlatformApiImpl;
    }

    @Override // Oh.b
    public void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        AdtechSDKApi.Companion companion = AdtechSDKApi.INSTANCE;
        f fVar = binding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        AdtechSDKApi.Companion.setUp$default(companion, fVar, null, null, 4, null);
        AdPlayerPlatformApi.Companion companion2 = AdPlayerPlatformApi.INSTANCE;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        AdPlayerPlatformApi.Companion.setUp$default(companion2, fVar, null, null, 4, null);
        AdtechSDKApiImpl adtechSDKApiImpl = this.sdkApi;
        if (adtechSDKApiImpl != null) {
            adtechSDKApiImpl.disposeDisplayAds();
        }
        AdPlayerPlatformApiImpl adPlayerPlatformApiImpl = this.adPlayerApi;
        if (adPlayerPlatformApiImpl != null) {
            adPlayerPlatformApiImpl.disposeAdPlayers();
        }
    }
}

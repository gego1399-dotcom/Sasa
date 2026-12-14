package com.deliveryhero.dh_adtech_sdk_flutter;

import Sh.t;
import W7.p;
import android.content.Context;
import android.view.View;
import com.deliveryhero.adtechsdk.DisplayAd;
import io.flutter.plugin.platform.h;
import io.flutter.plugin.platform.i;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/DisplayAdViewFactory;", "Lio/flutter/plugin/platform/i;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/DisplayAdProvider;", "displayAdProvider", "<init>", "(Lcom/deliveryhero/dh_adtech_sdk_flutter/DisplayAdProvider;)V", "Landroid/content/Context;", "context", "", "viewId", "", "args", "Lio/flutter/plugin/platform/h;", "create", "(Landroid/content/Context;ILjava/lang/Object;)Lio/flutter/plugin/platform/h;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/DisplayAdProvider;", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DisplayAdViewFactory extends i {
    private final DisplayAdProvider displayAdProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayAdViewFactory(DisplayAdProvider displayAdProvider) {
        super(t.INSTANCE);
        Intrinsics.d(displayAdProvider, "displayAdProvider");
        this.displayAdProvider = displayAdProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$0(DisplayAd displayAd, View it) {
        Intrinsics.d(it, "it");
        if (displayAd != null) {
            displayAd.stopTrackingViewability(it);
        }
        return Unit.INSTANCE;
    }

    @Override // io.flutter.plugin.platform.i
    public h create(Context context, int viewId, Object args) {
        Map map = args instanceof Map ? (Map) args : null;
        Object obj = map != null ? map.get("instanceId") : null;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        Object obj2 = map != null ? map.get("presentationMode") : null;
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        String str3 = str2 != null ? str2 : "";
        DisplayAd displayAd = this.displayAdProvider.getDisplayAd(str);
        AdDisplayPlatformView adDisplayPlatformView = new AdDisplayPlatformView(context, new p(10, displayAd));
        if (displayAd != null) {
            displayAd.startTrackingViewability(adDisplayPlatformView.getView(), ExtensionsKt.toPresentationMode(str3));
        }
        return adDisplayPlatformView;
    }
}

package com.deliveryhero.dh_adtech_sdk_flutter;

import android.content.Context;
import android.view.View;
import io.flutter.plugin.platform.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/AdDisplayPlatformView;", "Lio/flutter/plugin/platform/h;", "Landroid/content/Context;", "context", "Lkotlin/Function1;", "Landroid/view/View;", "", "onDispose", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)V", "getView", "()Landroid/view/View;", "dispose", "()V", "Lkotlin/jvm/functions/Function1;", "view", "Landroid/view/View;", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdDisplayPlatformView implements h {
    private final Function1<View, Unit> onDispose;
    private final View view;

    /* JADX WARN: Multi-variable type inference failed */
    public AdDisplayPlatformView(Context context, Function1<? super View, Unit> onDispose) {
        Intrinsics.d(onDispose, "onDispose");
        this.onDispose = onDispose;
        this.view = new View(context);
    }

    @Override // io.flutter.plugin.platform.h
    public void dispose() {
        this.onDispose.invoke(this.view);
    }

    @Override // io.flutter.plugin.platform.h
    public View getView() {
        return this.view;
    }

    @Override // io.flutter.plugin.platform.h
    public /* bridge */ /* synthetic */ void onFlutterViewAttached(View view) {
    }

    @Override // io.flutter.plugin.platform.h
    public /* bridge */ /* synthetic */ void onFlutterViewDetached() {
    }

    @Override // io.flutter.plugin.platform.h
    public /* bridge */ /* synthetic */ void onInputConnectionLocked() {
    }

    @Override // io.flutter.plugin.platform.h
    public /* bridge */ /* synthetic */ void onInputConnectionUnlocked() {
    }
}

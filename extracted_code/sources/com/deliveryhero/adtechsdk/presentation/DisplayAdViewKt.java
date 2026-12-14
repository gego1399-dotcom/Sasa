package com.deliveryhero.adtechsdk.presentation;

import R1.C0770n;
import T0.C0929t0;
import android.content.Context;
import androidx.lifecycle.EnumC1342p;
import androidx.lifecycle.InterfaceC1349x;
import com.deliveryhero.adtechsdk.DisplayAd;
import com.deliveryhero.adtechsdk.domain.model.PresentationMode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.shakebugs.shake.internal.domain.models.SystemEvent;
import h0.C3474b;
import h0.C3507s;
import h0.H;
import h0.I;
import h0.InterfaceC3500o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import t0.InterfaceC4837r;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u001aC\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aa\u0010\u0013\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0001¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lt0/r;", "modifier", "Lcom/deliveryhero/adtechsdk/DisplayAd;", "displayAd", "", "isViewabilityTrackingEnabled", "Lcom/deliveryhero/adtechsdk/domain/model/PresentationMode;", "presentationMode", "Lkotlin/Function0;", "", RemoteMessageConst.Notification.CONTENT, "DisplayAdView", "(Lt0/r;Lcom/deliveryhero/adtechsdk/DisplayAd;ZLcom/deliveryhero/adtechsdk/domain/model/PresentationMode;Lkotlin/jvm/functions/Function2;Lh0/o;II)V", "Landroidx/lifecycle/x;", "lifecycleOwner", SystemEvent.STATE_FOREGROUND, "onStart", "onStop", "onDispose", "ComposeLifecycle", "(Landroidx/lifecycle/x;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lh0/o;II)V", "adtechsdk-compose_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class DisplayAdViewKt {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void ComposeLifecycle(androidx.lifecycle.InterfaceC1349x r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, h0.InterfaceC3500o r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.presentation.DisplayAdViewKt.ComposeLifecycle(androidx.lifecycle.x, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, h0.o, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H ComposeLifecycle$lambda$16$lambda$15(final InterfaceC1349x interfaceC1349x, Function0 function0, Function0 function02, Function0 function03, final Function0 function04, I DisposableEffect) {
        Intrinsics.d(DisposableEffect, "$this$DisposableEffect");
        final C0770n c0770n = new C0770n(function0, function02, function03, 1);
        interfaceC1349x.getLifecycle().a(c0770n);
        return new H() { // from class: com.deliveryhero.adtechsdk.presentation.DisplayAdViewKt$ComposeLifecycle$lambda$16$lambda$15$$inlined$onDispose$1
            @Override // h0.H
            public void dispose() {
                InterfaceC1349x.this.getLifecycle().c(c0770n);
                Function0 function05 = function04;
                if (function05 != null) {
                    function05.invoke();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ComposeLifecycle$lambda$16$lambda$15$lambda$13(Function0 function0, Function0 function02, Function0 function03, InterfaceC1349x interfaceC1349x, EnumC1342p event) {
        Intrinsics.d(interfaceC1349x, "<unused var>");
        Intrinsics.d(event, "event");
        if (event == EnumC1342p.ON_RESUME && function0 != null) {
            function0.invoke();
        }
        if (event == EnumC1342p.ON_START && function02 != null) {
            function02.invoke();
        }
        if (event != EnumC1342p.ON_STOP || function03 == null) {
            return;
        }
        function03.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ComposeLifecycle$lambda$17(InterfaceC1349x interfaceC1349x, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i10, int i11, InterfaceC3500o interfaceC3500o, int i12) {
        ComposeLifecycle(interfaceC1349x, function0, function02, function03, function04, interfaceC3500o, C3474b.t(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0176, code lost:
    
        if (r7 == r1) goto L97;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DisplayAdView(t0.InterfaceC4837r r22, final com.deliveryhero.adtechsdk.DisplayAd r23, boolean r24, com.deliveryhero.adtechsdk.domain.model.PresentationMode r25, final kotlin.jvm.functions.Function2 r26, h0.InterfaceC3500o r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.presentation.DisplayAdViewKt.DisplayAdView(t0.r, com.deliveryhero.adtechsdk.DisplayAd, boolean, com.deliveryhero.adtechsdk.domain.model.PresentationMode, kotlin.jvm.functions.Function2, h0.o, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAdView$lambda$11$lambda$10(DisplayAdViewState displayAdViewState, DisplayAd displayAd, boolean z5, PresentationMode presentationMode, C0929t0 it) {
        Intrinsics.d(it, "it");
        displayAdViewState.setDisplayAd(displayAd);
        displayAdViewState.setViewabilityTrackingEnabled(z5);
        displayAdViewState.setPresentationMode(presentationMode);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAdView$lambda$12(InterfaceC4837r interfaceC4837r, DisplayAd displayAd, boolean z5, PresentationMode presentationMode, Function2 function2, int i10, int i11, InterfaceC3500o interfaceC3500o, int i12) {
        DisplayAdView(interfaceC4837r, displayAd, z5, presentationMode, function2, interfaceC3500o, C3474b.t(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAdView$lambda$2$lambda$1(DisplayAdViewState displayAdViewState) {
        displayAdViewState.onStart();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAdView$lambda$4$lambda$3(DisplayAdViewState displayAdViewState) {
        displayAdViewState.onStop();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DisplayAdView$lambda$6$lambda$5(DisplayAdViewState displayAdViewState) {
        displayAdViewState.onDispose();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0929t0 DisplayAdView$lambda$9$lambda$8(DisplayAdViewState displayAdViewState, final Function2 function2, Context context) {
        Intrinsics.d(context, "context");
        C0929t0 c0929t0 = new C0929t0(context);
        displayAdViewState.setAdView(c0929t0);
        c0929t0.setContent(new C4557b(true, 1212854131, new Function2() { // from class: com.deliveryhero.adtechsdk.presentation.DisplayAdViewKt$DisplayAdView$4$1$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((InterfaceC3500o) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(InterfaceC3500o interfaceC3500o, int i10) {
                if ((i10 & 3) == 2) {
                    C3507s c3507s = (C3507s) interfaceC3500o;
                    if (c3507s.z()) {
                        c3507s.Q();
                        return;
                    }
                }
                Function2.this.invoke(interfaceC3500o, 0);
            }
        }));
        return c0929t0;
    }
}

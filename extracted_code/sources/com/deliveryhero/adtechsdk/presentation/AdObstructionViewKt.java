package com.deliveryhero.adtechsdk.presentation;

import Q0.InterfaceC0716w;
import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t0.InterfaceC4837r;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lt0/r;", "modifier", "", "showDebugView", "Lkotlin/Function0;", "", RemoteMessageConst.Notification.CONTENT, "AdObstructionView", "(Lt0/r;ZLkotlin/jvm/functions/Function2;Lh0/o;II)V", "adtechsdk-compose_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdObstructionViewKt {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void AdObstructionView(t0.InterfaceC4837r r18, boolean r19, kotlin.jvm.functions.Function2 r20, h0.InterfaceC3500o r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.adtechsdk.presentation.AdObstructionViewKt.AdObstructionView(t0.r, boolean, kotlin.jvm.functions.Function2, h0.o, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdObstructionView$lambda$3$lambda$2(AdObstructionState adObstructionState, Context context, boolean z5) {
        adObstructionState.onResume(context, z5);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdObstructionView$lambda$5$lambda$4(AdObstructionState adObstructionState) {
        adObstructionState.onDispose();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdObstructionView$lambda$7$lambda$6(AdObstructionState adObstructionState, InterfaceC0716w layoutCoordinates) {
        Intrinsics.d(layoutCoordinates, "layoutCoordinates");
        adObstructionState.onObstructionPositionChanged(layoutCoordinates);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdObstructionView$lambda$9(InterfaceC4837r interfaceC4837r, boolean z5, Function2 function2, int i10, int i11, InterfaceC3500o interfaceC3500o, int i12) {
        AdObstructionView(interfaceC4837r, z5, function2, interfaceC3500o, C3474b.t(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}

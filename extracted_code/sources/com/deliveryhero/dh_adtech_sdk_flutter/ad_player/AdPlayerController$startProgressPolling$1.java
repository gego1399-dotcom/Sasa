package com.deliveryhero.dh_adtech_sdk_flutter.ad_player;

import Cj.e;
import Cj.i;
import dl.G;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.dh_adtech_sdk_flutter.ad_player.AdPlayerController$startProgressPolling$1", f = "AdPlayerController.kt", l = {175}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class AdPlayerController$startProgressPolling$1 extends i implements Function2 {
    int label;
    final /* synthetic */ AdPlayerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPlayerController$startProgressPolling$1(AdPlayerController adPlayerController, Continuation<? super AdPlayerController$startProgressPolling$1> continuation) {
        super(2, continuation);
        this.this$0 = adPlayerController;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdPlayerController$startProgressPolling$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((AdPlayerController$startProgressPolling$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Incorrect condition in loop: B:9:0x0023 */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L16
            if (r2 != r3) goto Le
            goto L16
        Le:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L16:
            kotlin.ResultKt.a(r17)
        L19:
            com.deliveryhero.dh_adtech_sdk_flutter.ad_player.AdPlayerController r2 = r0.this$0
            com.deliveryhero.adtechsdk.presentation.AdPlayer r2 = com.deliveryhero.dh_adtech_sdk_flutter.ad_player.AdPlayerController.access$getAdPlayer$p(r2)
            boolean r2 = r2.isPlaying()
            if (r2 == 0) goto L5d
            com.deliveryhero.dh_adtech_sdk_flutter.ad_player.AdPlayerController r2 = r0.this$0
            com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformEvent r4 = new com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformEvent
            com.deliveryhero.dh_adtech_sdk_flutter.ad_player.AdPlayerController r5 = r0.this$0
            long r5 = r5.getPlayerId()
            com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformEventType r7 = com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformEventType.PLAYING
            com.deliveryhero.dh_adtech_sdk_flutter.ad_player.AdPlayerController r8 = r0.this$0
            com.deliveryhero.adtechsdk.presentation.AdPlayer r8 = com.deliveryhero.dh_adtech_sdk_flutter.ad_player.AdPlayerController.access$getAdPlayer$p(r8)
            long r8 = r8.getCurrentPosition()
            java.lang.Long r13 = new java.lang.Long
            r13.<init>(r8)
            r14 = 124(0x7c, float:1.74E-43)
            r15 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r4.<init>(r5, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            com.deliveryhero.dh_adtech_sdk_flutter.ad_player.AdPlayerController.access$sendEventToFlutter(r2, r4)
            com.deliveryhero.dh_adtech_sdk_flutter.ad_player.AdPlayerController r2 = r0.this$0
            long r4 = com.deliveryhero.dh_adtech_sdk_flutter.ad_player.AdPlayerController.access$getProgressRefreshIntervalMs$p(r2)
            r0.label = r3
            java.lang.Object r2 = dl.J.l(r4, r0)
            if (r2 != r1) goto L19
            return r1
        L5d:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.dh_adtech_sdk_flutter.ad_player.AdPlayerController$startProgressPolling$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

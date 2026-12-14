package com.deliveryhero.adtechsdk.presentation;

import Bj.h;
import Cj.i;
import I2.I;
import androidx.media3.exoplayer.ExoPlayer;
import dl.G;
import dl.J;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 1, 0})
@Cj.e(c = "com.deliveryhero.adtechsdk.presentation.AdPlayerTracker$startProgressTracking$1", f = "AdPlayer.kt", l = {407}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class AdPlayerTracker$startProgressTracking$1 extends i implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AdPlayerTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPlayerTracker$startProgressTracking$1(AdPlayerTracker adPlayerTracker, Continuation<? super AdPlayerTracker$startProgressTracking$1> continuation) {
        super(2, continuation);
        this.this$0 = adPlayerTracker;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AdPlayerTracker$startProgressTracking$1 adPlayerTracker$startProgressTracking$1 = new AdPlayerTracker$startProgressTracking$1(this.this$0, continuation);
        adPlayerTracker$startProgressTracking$1.L$0 = obj;
        return adPlayerTracker$startProgressTracking$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((AdPlayerTracker$startProgressTracking$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        G g8;
        ExoPlayer exoPlayer;
        ExoPlayer exoPlayer2;
        ExoPlayer exoPlayer3;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            g8 = (G) this.L$0;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g8 = (G) this.L$0;
            ResultKt.a(obj);
        }
        while (J.v(g8)) {
            AdPlayerTracker adPlayerTracker = this.this$0;
            exoPlayer = adPlayerTracker.player;
            long currentPosition = ((I) exoPlayer).getCurrentPosition();
            exoPlayer2 = this.this$0.player;
            long K5 = ((I) exoPlayer2).K();
            exoPlayer3 = this.this$0.player;
            I i11 = (I) exoPlayer3;
            i11.m0();
            adPlayerTracker.onProgressUpdate(currentPosition, K5, i11.f6988g0);
            this.L$0 = g8;
            this.label = 1;
            if (J.l(500L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}

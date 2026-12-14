package com.deliveryhero.adtechsdk.data.repository;

import Bj.h;
import Cj.e;
import Cj.i;
import com.deliveryhero.adtechsdk.data.data_source.TrackingRemoteDataSource;
import com.deliveryhero.adtechsdk.domain.model.AdTracker;
import com.deliveryhero.adtechsdk.domain.model.AdTrackerTagType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.deliveryhero.adtechsdk.data.repository.TrackingRepositoryImpl$track$2", f = "TrackingRepositoryImpl.kt", l = {17}, m = "invokeSuspend")
/* loaded from: classes3.dex */
public final class TrackingRepositoryImpl$track$2 extends i implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ AdTracker $adTracker;
    int label;
    final /* synthetic */ TrackingRepositoryImpl this$0;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdTrackerTagType.values().length];
            try {
                iArr[AdTrackerTagType.URL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackingRepositoryImpl$track$2(AdTracker adTracker, TrackingRepositoryImpl trackingRepositoryImpl, Continuation<? super TrackingRepositoryImpl$track$2> continuation) {
        super(1, continuation);
        this.$adTracker = adTracker;
        this.this$0 = trackingRepositoryImpl;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new TrackingRepositoryImpl$track$2(this.$adTracker, this.this$0, continuation);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        TrackingRemoteDataSource trackingRemoteDataSource;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        if (i10 == 0) {
            ResultKt.a(obj);
            if (WhenMappings.$EnumSwitchMapping$0[this.$adTracker.getTagType().ordinal()] != 1) {
                throw new UnsupportedTrackerTagTypeException(this.$adTracker.getTagType());
            }
            trackingRemoteDataSource = this.this$0.trackingRemoteDataSource;
            String tag = this.$adTracker.getTag();
            this.label = 1;
            if (trackingRemoteDataSource.track(tag, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((TrackingRepositoryImpl$track$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}

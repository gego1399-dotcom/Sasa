package com.deliveryhero.dh_adtech_sdk_flutter.generated;

import Em.X;
import Rh.C;
import Sh.f;
import Sh.n;
import c6.C1594g;
import ci.C1657y;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0018\u0010\r\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEventHandler;", "", "LSh/f;", "binaryMessenger", "", "messageChannelSuffix", "<init>", "(LSh/f;Ljava/lang/String;)V", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEvent;", "eventArg", "Lkotlin/Function1;", "Lkotlin/Result;", "", "callback", "handleEvent", "(Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEvent;Lkotlin/jvm/functions/Function1;)V", "LSh/f;", "Ljava/lang/String;", "Companion", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AdPlayerPlatformEventHandler {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<AdPlayerPlatformApiPigeonCodec> codec$delegate = LazyKt.lazy(new C1594g(14));
    private final f binaryMessenger;
    private final String messageChannelSuffix;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformEventHandler$Companion;", "", "<init>", "()V", "LSh/n;", "codec$delegate", "Lkotlin/Lazy;", "getCodec", "()LSh/n;", "codec", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final n getCodec() {
            return (n) AdPlayerPlatformEventHandler.codec$delegate.getValue();
        }

        private Companion() {
        }
    }

    public AdPlayerPlatformEventHandler(f binaryMessenger, String messageChannelSuffix) {
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        Intrinsics.d(messageChannelSuffix, "messageChannelSuffix");
        this.binaryMessenger = binaryMessenger;
        this.messageChannelSuffix = messageChannelSuffix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AdPlayerPlatformApiPigeonCodec codec_delegate$lambda$1() {
        return new AdPlayerPlatformApiPigeonCodec();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleEvent$lambda$0(Function1 function1, String str, Object obj) {
        AdPlayerPlatformApiError createConnectionError;
        if (!(obj instanceof List)) {
            Result.Companion companion = Result.INSTANCE;
            createConnectionError = AdPlayerPlatformApi_gKt.createConnectionError(str);
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(createConnectionError))));
            return;
        }
        List list = (List) obj;
        if (list.size() <= 1) {
            Result.Companion companion2 = Result.INSTANCE;
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
            return;
        }
        Result.Companion companion3 = Result.INSTANCE;
        Object obj2 = list.get(0);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
        Object obj3 = list.get(1);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new AdPlayerPlatformApiError((String) obj2, (String) obj3, (String) list.get(2))))));
    }

    public final void handleEvent(AdPlayerPlatformEvent eventArg, Function1<? super Result<Unit>, Unit> callback) {
        Intrinsics.d(eventArg, "eventArg");
        Intrinsics.d(callback, "callback");
        String p10 = C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdPlayerPlatformEventHandler.handleEvent", this.messageChannelSuffix.length() > 0 ? C.p(".", this.messageChannelSuffix) : "");
        new X(this.binaryMessenger, p10, INSTANCE.getCodec(), null, 3).p(o.h(eventArg), new C1657y(callback, p10, 1));
    }

    public /* synthetic */ AdPlayerPlatformEventHandler(f fVar, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, (i10 & 2) != 0 ? "" : str);
    }
}

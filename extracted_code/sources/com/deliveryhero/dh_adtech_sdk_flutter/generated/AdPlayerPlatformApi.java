package com.deliveryhero.dh_adtech_sdk_flutter.generated;

import Em.X;
import Rh.C;
import Rh.J;
import Sh.f;
import Sh.n;
import c6.C1594g;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformApi;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019JJ\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0018\u0010\u000e\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0010\u0012\u0004\u0012\u00020\u00030\u000fH&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\rH&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\rH&J\u0018\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\rH&J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH&¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformApi;", "", "initializeAdPlayer", "", "adInstanceId", "", "volume", "", "isLoopingEnabled", "", "storyMediaSelector", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerStoryMediaSelector;", "progressRefreshIntervalMs", "", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "play", "playerId", "pause", "setVolume", "setIsLoopingEnabled", "disposeAdPlayer", "seekTo", "timeMs", "Companion", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface AdPlayerPlatformApi {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformApi$Companion;", "", "<init>", "()V", "LSh/f;", "binaryMessenger", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformApi;", "api", "", "messageChannelSuffix", "", "setUp", "(LSh/f;Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdPlayerPlatformApi;Ljava/lang/String;)V", "LSh/n;", "codec$delegate", "Lkotlin/Lazy;", "getCodec", "()LSh/n;", "codec", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* renamed from: codec$delegate, reason: from kotlin metadata */
        private static final Lazy<AdPlayerPlatformApiPigeonCodec> codec = LazyKt.lazy(new C1594g(13));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AdPlayerPlatformApiPigeonCodec codec_delegate$lambda$0() {
            return new AdPlayerPlatformApiPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, f fVar, AdPlayerPlatformApi adPlayerPlatformApi, String str, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str = "";
            }
            companion.setUp(fVar, adPlayerPlatformApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$11$lambda$10(AdPlayerPlatformApi adPlayerPlatformApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
            long longValue = ((Long) obj2).longValue();
            Object obj3 = list.get(1);
            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            try {
                adPlayerPlatformApi.setIsLoopingEnabled(longValue, ((Boolean) obj3).booleanValue());
                wrapError = o.h(null);
            } catch (Throwable th2) {
                wrapError = AdPlayerPlatformApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$13$lambda$12(AdPlayerPlatformApi adPlayerPlatformApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
            try {
                adPlayerPlatformApi.disposeAdPlayer(((Long) obj2).longValue());
                wrapError = o.h(null);
            } catch (Throwable th2) {
                wrapError = AdPlayerPlatformApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$15$lambda$14(AdPlayerPlatformApi adPlayerPlatformApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
            long longValue = ((Long) obj2).longValue();
            Object obj3 = list.get(1);
            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
            try {
                adPlayerPlatformApi.seekTo(longValue, ((Long) obj3).longValue());
                wrapError = o.h(null);
            } catch (Throwable th2) {
                wrapError = AdPlayerPlatformApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$3$lambda$2(AdPlayerPlatformApi adPlayerPlatformApi, Object obj, Sh.c reply) {
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Double");
            double doubleValue = ((Double) obj3).doubleValue();
            Object obj4 = list.get(2);
            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
            boolean booleanValue = ((Boolean) obj4).booleanValue();
            Object obj5 = list.get(3);
            Intrinsics.b(obj5, "null cannot be cast to non-null type com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerStoryMediaSelector");
            Object obj6 = list.get(4);
            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
            adPlayerPlatformApi.initializeAdPlayer(str, doubleValue, booleanValue, (AdPlayerStoryMediaSelector) obj5, ((Long) obj6).longValue(), new b(reply, 0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$3$lambda$2$lambda$1(Sh.c cVar, Result result) {
            List wrapResult;
            List wrapError;
            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
            if (m69exceptionOrNullimpl != null) {
                wrapError = AdPlayerPlatformApi_gKt.wrapError(m69exceptionOrNullimpl);
                cVar.k(wrapError);
            } else {
                Object value = result.getValue();
                if (Result.m72isFailureimpl(value)) {
                    value = null;
                }
                wrapResult = AdPlayerPlatformApi_gKt.wrapResult((Long) value);
                cVar.k(wrapResult);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$5$lambda$4(AdPlayerPlatformApi adPlayerPlatformApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
            try {
                adPlayerPlatformApi.play(((Long) obj2).longValue());
                wrapError = o.h(null);
            } catch (Throwable th2) {
                wrapError = AdPlayerPlatformApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$7$lambda$6(AdPlayerPlatformApi adPlayerPlatformApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
            try {
                adPlayerPlatformApi.pause(((Long) obj2).longValue());
                wrapError = o.h(null);
            } catch (Throwable th2) {
                wrapError = AdPlayerPlatformApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$9$lambda$8(AdPlayerPlatformApi adPlayerPlatformApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Long");
            long longValue = ((Long) obj2).longValue();
            Object obj3 = list.get(1);
            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Double");
            try {
                adPlayerPlatformApi.setVolume(longValue, ((Double) obj3).doubleValue());
                wrapError = o.h(null);
            } catch (Throwable th2) {
                wrapError = AdPlayerPlatformApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        public final n getCodec() {
            return codec.getValue();
        }

        public final void setUp(f binaryMessenger, AdPlayerPlatformApi adPlayerPlatformApi) {
            Intrinsics.d(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, adPlayerPlatformApi, null, 4, null);
        }

        public final void setUp(f binaryMessenger, final AdPlayerPlatformApi api, String messageChannelSuffix) {
            Intrinsics.d(binaryMessenger, "binaryMessenger");
            Intrinsics.d(messageChannelSuffix, "messageChannelSuffix");
            String concat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
            Object obj = null;
            X x10 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdPlayerPlatformApi.initializeAdPlayer", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i10 = 0;
                x10.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.a
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i10) {
                            case 0:
                                AdPlayerPlatformApi.Companion.setUp$lambda$3$lambda$2(api, obj2, j10);
                                break;
                            case 1:
                                AdPlayerPlatformApi.Companion.setUp$lambda$5$lambda$4(api, obj2, j10);
                                break;
                            case 2:
                                AdPlayerPlatformApi.Companion.setUp$lambda$7$lambda$6(api, obj2, j10);
                                break;
                            case 3:
                                AdPlayerPlatformApi.Companion.setUp$lambda$9$lambda$8(api, obj2, j10);
                                break;
                            case 4:
                                AdPlayerPlatformApi.Companion.setUp$lambda$11$lambda$10(api, obj2, j10);
                                break;
                            case 5:
                                AdPlayerPlatformApi.Companion.setUp$lambda$13$lambda$12(api, obj2, j10);
                                break;
                            default:
                                AdPlayerPlatformApi.Companion.setUp$lambda$15$lambda$14(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x10.q(null);
            }
            X x11 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdPlayerPlatformApi.play", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i11 = 1;
                x11.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.a
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i11) {
                            case 0:
                                AdPlayerPlatformApi.Companion.setUp$lambda$3$lambda$2(api, obj2, j10);
                                break;
                            case 1:
                                AdPlayerPlatformApi.Companion.setUp$lambda$5$lambda$4(api, obj2, j10);
                                break;
                            case 2:
                                AdPlayerPlatformApi.Companion.setUp$lambda$7$lambda$6(api, obj2, j10);
                                break;
                            case 3:
                                AdPlayerPlatformApi.Companion.setUp$lambda$9$lambda$8(api, obj2, j10);
                                break;
                            case 4:
                                AdPlayerPlatformApi.Companion.setUp$lambda$11$lambda$10(api, obj2, j10);
                                break;
                            case 5:
                                AdPlayerPlatformApi.Companion.setUp$lambda$13$lambda$12(api, obj2, j10);
                                break;
                            default:
                                AdPlayerPlatformApi.Companion.setUp$lambda$15$lambda$14(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x11.q(null);
            }
            X x12 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdPlayerPlatformApi.pause", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i12 = 2;
                x12.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.a
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i12) {
                            case 0:
                                AdPlayerPlatformApi.Companion.setUp$lambda$3$lambda$2(api, obj2, j10);
                                break;
                            case 1:
                                AdPlayerPlatformApi.Companion.setUp$lambda$5$lambda$4(api, obj2, j10);
                                break;
                            case 2:
                                AdPlayerPlatformApi.Companion.setUp$lambda$7$lambda$6(api, obj2, j10);
                                break;
                            case 3:
                                AdPlayerPlatformApi.Companion.setUp$lambda$9$lambda$8(api, obj2, j10);
                                break;
                            case 4:
                                AdPlayerPlatformApi.Companion.setUp$lambda$11$lambda$10(api, obj2, j10);
                                break;
                            case 5:
                                AdPlayerPlatformApi.Companion.setUp$lambda$13$lambda$12(api, obj2, j10);
                                break;
                            default:
                                AdPlayerPlatformApi.Companion.setUp$lambda$15$lambda$14(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x12.q(null);
            }
            X x13 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdPlayerPlatformApi.setVolume", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i13 = 3;
                x13.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.a
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i13) {
                            case 0:
                                AdPlayerPlatformApi.Companion.setUp$lambda$3$lambda$2(api, obj2, j10);
                                break;
                            case 1:
                                AdPlayerPlatformApi.Companion.setUp$lambda$5$lambda$4(api, obj2, j10);
                                break;
                            case 2:
                                AdPlayerPlatformApi.Companion.setUp$lambda$7$lambda$6(api, obj2, j10);
                                break;
                            case 3:
                                AdPlayerPlatformApi.Companion.setUp$lambda$9$lambda$8(api, obj2, j10);
                                break;
                            case 4:
                                AdPlayerPlatformApi.Companion.setUp$lambda$11$lambda$10(api, obj2, j10);
                                break;
                            case 5:
                                AdPlayerPlatformApi.Companion.setUp$lambda$13$lambda$12(api, obj2, j10);
                                break;
                            default:
                                AdPlayerPlatformApi.Companion.setUp$lambda$15$lambda$14(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x13.q(null);
            }
            X x14 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdPlayerPlatformApi.setIsLoopingEnabled", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i14 = 4;
                x14.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.a
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i14) {
                            case 0:
                                AdPlayerPlatformApi.Companion.setUp$lambda$3$lambda$2(api, obj2, j10);
                                break;
                            case 1:
                                AdPlayerPlatformApi.Companion.setUp$lambda$5$lambda$4(api, obj2, j10);
                                break;
                            case 2:
                                AdPlayerPlatformApi.Companion.setUp$lambda$7$lambda$6(api, obj2, j10);
                                break;
                            case 3:
                                AdPlayerPlatformApi.Companion.setUp$lambda$9$lambda$8(api, obj2, j10);
                                break;
                            case 4:
                                AdPlayerPlatformApi.Companion.setUp$lambda$11$lambda$10(api, obj2, j10);
                                break;
                            case 5:
                                AdPlayerPlatformApi.Companion.setUp$lambda$13$lambda$12(api, obj2, j10);
                                break;
                            default:
                                AdPlayerPlatformApi.Companion.setUp$lambda$15$lambda$14(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x14.q(null);
            }
            X x15 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdPlayerPlatformApi.disposeAdPlayer", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i15 = 5;
                x15.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.a
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i15) {
                            case 0:
                                AdPlayerPlatformApi.Companion.setUp$lambda$3$lambda$2(api, obj2, j10);
                                break;
                            case 1:
                                AdPlayerPlatformApi.Companion.setUp$lambda$5$lambda$4(api, obj2, j10);
                                break;
                            case 2:
                                AdPlayerPlatformApi.Companion.setUp$lambda$7$lambda$6(api, obj2, j10);
                                break;
                            case 3:
                                AdPlayerPlatformApi.Companion.setUp$lambda$9$lambda$8(api, obj2, j10);
                                break;
                            case 4:
                                AdPlayerPlatformApi.Companion.setUp$lambda$11$lambda$10(api, obj2, j10);
                                break;
                            case 5:
                                AdPlayerPlatformApi.Companion.setUp$lambda$13$lambda$12(api, obj2, j10);
                                break;
                            default:
                                AdPlayerPlatformApi.Companion.setUp$lambda$15$lambda$14(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x15.q(null);
            }
            X x16 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdPlayerPlatformApi.seekTo", concat), getCodec(), obj, 3);
            if (api == null) {
                x16.q(null);
            } else {
                final int i16 = 6;
                x16.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.a
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i16) {
                            case 0:
                                AdPlayerPlatformApi.Companion.setUp$lambda$3$lambda$2(api, obj2, j10);
                                break;
                            case 1:
                                AdPlayerPlatformApi.Companion.setUp$lambda$5$lambda$4(api, obj2, j10);
                                break;
                            case 2:
                                AdPlayerPlatformApi.Companion.setUp$lambda$7$lambda$6(api, obj2, j10);
                                break;
                            case 3:
                                AdPlayerPlatformApi.Companion.setUp$lambda$9$lambda$8(api, obj2, j10);
                                break;
                            case 4:
                                AdPlayerPlatformApi.Companion.setUp$lambda$11$lambda$10(api, obj2, j10);
                                break;
                            case 5:
                                AdPlayerPlatformApi.Companion.setUp$lambda$13$lambda$12(api, obj2, j10);
                                break;
                            default:
                                AdPlayerPlatformApi.Companion.setUp$lambda$15$lambda$14(api, obj2, j10);
                                break;
                        }
                    }
                });
            }
        }
    }

    void disposeAdPlayer(long playerId);

    void initializeAdPlayer(String adInstanceId, double volume, boolean isLoopingEnabled, AdPlayerStoryMediaSelector storyMediaSelector, long progressRefreshIntervalMs, Function1<? super Result<Long>, Unit> callback);

    void pause(long playerId);

    void play(long playerId);

    void seekTo(long playerId, long timeMs);

    void setIsLoopingEnabled(long playerId, boolean isLoopingEnabled);

    void setVolume(long playerId, double volume);
}

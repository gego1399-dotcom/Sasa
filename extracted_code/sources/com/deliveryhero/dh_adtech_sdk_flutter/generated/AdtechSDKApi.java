package com.deliveryhero.dh_adtech_sdk_flutter.generated;

import Em.X;
import Rh.C;
import Rh.J;
import Sh.f;
import Sh.n;
import c6.C1594g;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 $2\u00020\u0001:\u0001$J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\tH&J\b\u0010\f\u001a\u00020\tH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\tH&J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\tH&J2\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00122\u0018\u0010\u0015\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0017\u0012\u0004\u0012\u00020\u00030\u0016H&J>\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\t2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u001e\u0010\u0015\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001b0\u0017\u0012\u0004\u0012\u00020\u00030\u0016H&JF\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020 2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010!\u001a\u00020\"2\u001e\u0010\u0015\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001b0\u0017\u0012\u0004\u0012\u00020\u00030\u0016H&J\b\u0010#\u001a\u00020\tH&¨\u0006%À\u0006\u0003"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdtechSDKApi;", "", "init", "", "settings", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/PlatformSDKSettings;", "bindToSharedInstance", "", "getGlobalEntityId", "", "setGlobalEntityId", "globalEntityId", "getLocale", "setLocale", "locale", "track", "instanceId", "trackerType", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdTrackerType;", "disposeDisplayAd", "trackWithResult", "callback", "Lkotlin/Function1;", "Lkotlin/Result;", "getCreativesFromJson", "jsonString", "adOptions", "", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdOptions;", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/Creative;", "getCreatives", "params", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdRequestParameters;", "backoffOptions", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/BackoffOptions;", "getSdkVersion", "Companion", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface AdtechSDKApi {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdtechSDKApi$Companion;", "", "<init>", "()V", "LSh/f;", "binaryMessenger", "Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdtechSDKApi;", "api", "", "messageChannelSuffix", "", "setUp", "(LSh/f;Lcom/deliveryhero/dh_adtech_sdk_flutter/generated/AdtechSDKApi;Ljava/lang/String;)V", "LSh/n;", "codec$delegate", "Lkotlin/Lazy;", "getCodec", "()LSh/n;", "codec", "dh_adtech_sdk_flutter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* renamed from: codec$delegate, reason: from kotlin metadata */
        private static final Lazy<AdtechSDKApiPigeonCodec> codec = LazyKt.lazy(new C1594g(15));

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final AdtechSDKApiPigeonCodec codec_delegate$lambda$0() {
            return new AdtechSDKApiPigeonCodec();
        }

        public static /* synthetic */ void setUp$default(Companion companion, f fVar, AdtechSDKApi adtechSDKApi, String str, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                str = "";
            }
            companion.setUp(fVar, adtechSDKApi, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$10$lambda$9(AdtechSDKApi adtechSDKApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            try {
                wrapError = o.h(adtechSDKApi.getLocale());
            } catch (Throwable th2) {
                wrapError = AdtechSDKApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$12$lambda$11(AdtechSDKApi adtechSDKApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                adtechSDKApi.setLocale((String) obj2);
                wrapError = o.h(null);
            } catch (Throwable th2) {
                wrapError = AdtechSDKApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$14$lambda$13(AdtechSDKApi adtechSDKApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(1);
            Intrinsics.b(obj3, "null cannot be cast to non-null type com.deliveryhero.dh_adtech_sdk_flutter.generated.AdTrackerType");
            try {
                adtechSDKApi.track(str, (AdTrackerType) obj3);
                wrapError = o.h(null);
            } catch (Throwable th2) {
                wrapError = AdtechSDKApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$16$lambda$15(AdtechSDKApi adtechSDKApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                adtechSDKApi.disposeDisplayAd((String) obj2);
                wrapError = o.h(null);
            } catch (Throwable th2) {
                wrapError = AdtechSDKApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$19$lambda$18(AdtechSDKApi adtechSDKApi, Object obj, Sh.c reply) {
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(1);
            Intrinsics.b(obj3, "null cannot be cast to non-null type com.deliveryhero.dh_adtech_sdk_flutter.generated.AdTrackerType");
            adtechSDKApi.trackWithResult((String) obj2, (AdTrackerType) obj3, new b(reply, 3));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$19$lambda$18$lambda$17(Sh.c cVar, Result result) {
            List wrapResult;
            List wrapError;
            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
            if (m69exceptionOrNullimpl != null) {
                wrapError = AdtechSDKApi_gKt.wrapError(m69exceptionOrNullimpl);
                cVar.k(wrapError);
            } else {
                wrapResult = AdtechSDKApi_gKt.wrapResult(null);
                cVar.k(wrapResult);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$2$lambda$1(AdtechSDKApi adtechSDKApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type com.deliveryhero.dh_adtech_sdk_flutter.generated.PlatformSDKSettings");
            try {
                adtechSDKApi.init((PlatformSDKSettings) obj2);
                wrapError = o.h(null);
            } catch (Throwable th2) {
                wrapError = AdtechSDKApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$22$lambda$21(AdtechSDKApi adtechSDKApi, Object obj, Sh.c reply) {
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(1);
            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.List<com.deliveryhero.dh_adtech_sdk_flutter.generated.AdOptions>");
            adtechSDKApi.getCreativesFromJson((String) obj2, (List) obj3, new b(reply, 1));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$22$lambda$21$lambda$20(Sh.c cVar, Result result) {
            List wrapResult;
            List wrapError;
            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
            if (m69exceptionOrNullimpl != null) {
                wrapError = AdtechSDKApi_gKt.wrapError(m69exceptionOrNullimpl);
                cVar.k(wrapError);
            } else {
                Object value = result.getValue();
                if (Result.m72isFailureimpl(value)) {
                    value = null;
                }
                wrapResult = AdtechSDKApi_gKt.wrapResult((List) value);
                cVar.k(wrapResult);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$25$lambda$24(AdtechSDKApi adtechSDKApi, Object obj, Sh.c reply) {
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type com.deliveryhero.dh_adtech_sdk_flutter.generated.AdRequestParameters");
            Object obj3 = list.get(1);
            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.List<com.deliveryhero.dh_adtech_sdk_flutter.generated.AdOptions>");
            Object obj4 = list.get(2);
            Intrinsics.b(obj4, "null cannot be cast to non-null type com.deliveryhero.dh_adtech_sdk_flutter.generated.BackoffOptions");
            adtechSDKApi.getCreatives((AdRequestParameters) obj2, (List) obj3, (BackoffOptions) obj4, new b(reply, 2));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit setUp$lambda$25$lambda$24$lambda$23(Sh.c cVar, Result result) {
            List wrapResult;
            List wrapError;
            Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(result.getValue());
            if (m69exceptionOrNullimpl != null) {
                wrapError = AdtechSDKApi_gKt.wrapError(m69exceptionOrNullimpl);
                cVar.k(wrapError);
            } else {
                Object value = result.getValue();
                if (Result.m72isFailureimpl(value)) {
                    value = null;
                }
                wrapResult = AdtechSDKApi_gKt.wrapResult((List) value);
                cVar.k(wrapResult);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$27$lambda$26(AdtechSDKApi adtechSDKApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            try {
                wrapError = o.h(adtechSDKApi.getSdkVersion());
            } catch (Throwable th2) {
                wrapError = AdtechSDKApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$4$lambda$3(AdtechSDKApi adtechSDKApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            try {
                wrapError = o.h(Boolean.valueOf(adtechSDKApi.bindToSharedInstance()));
            } catch (Throwable th2) {
                wrapError = AdtechSDKApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$6$lambda$5(AdtechSDKApi adtechSDKApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            try {
                wrapError = o.h(adtechSDKApi.getGlobalEntityId());
            } catch (Throwable th2) {
                wrapError = AdtechSDKApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setUp$lambda$8$lambda$7(AdtechSDKApi adtechSDKApi, Object obj, Sh.c reply) {
            List wrapError;
            Intrinsics.d(reply, "reply");
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            Object obj2 = ((List) obj).get(0);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
            try {
                adtechSDKApi.setGlobalEntityId((String) obj2);
                wrapError = o.h(null);
            } catch (Throwable th2) {
                wrapError = AdtechSDKApi_gKt.wrapError(th2);
            }
            reply.k(wrapError);
        }

        public final n getCodec() {
            return codec.getValue();
        }

        public final void setUp(f binaryMessenger, AdtechSDKApi adtechSDKApi) {
            Intrinsics.d(binaryMessenger, "binaryMessenger");
            setUp$default(this, binaryMessenger, adtechSDKApi, null, 4, null);
        }

        public final void setUp(f binaryMessenger, final AdtechSDKApi api, String messageChannelSuffix) {
            Intrinsics.d(binaryMessenger, "binaryMessenger");
            Intrinsics.d(messageChannelSuffix, "messageChannelSuffix");
            String concat = messageChannelSuffix.length() > 0 ? ".".concat(messageChannelSuffix) : "";
            Object obj = null;
            X x10 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdtechSDKApi.init", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i10 = 5;
                x10.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.c
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i10) {
                            case 0:
                                AdtechSDKApi.Companion.setUp$lambda$12$lambda$11(api, obj2, j10);
                                break;
                            case 1:
                                AdtechSDKApi.Companion.setUp$lambda$14$lambda$13(api, obj2, j10);
                                break;
                            case 2:
                                AdtechSDKApi.Companion.setUp$lambda$16$lambda$15(api, obj2, j10);
                                break;
                            case 3:
                                AdtechSDKApi.Companion.setUp$lambda$19$lambda$18(api, obj2, j10);
                                break;
                            case 4:
                                AdtechSDKApi.Companion.setUp$lambda$22$lambda$21(api, obj2, j10);
                                break;
                            case 5:
                                AdtechSDKApi.Companion.setUp$lambda$2$lambda$1(api, obj2, j10);
                                break;
                            case 6:
                                AdtechSDKApi.Companion.setUp$lambda$25$lambda$24(api, obj2, j10);
                                break;
                            case 7:
                                AdtechSDKApi.Companion.setUp$lambda$27$lambda$26(api, obj2, j10);
                                break;
                            case 8:
                                AdtechSDKApi.Companion.setUp$lambda$4$lambda$3(api, obj2, j10);
                                break;
                            case 9:
                                AdtechSDKApi.Companion.setUp$lambda$6$lambda$5(api, obj2, j10);
                                break;
                            case 10:
                                AdtechSDKApi.Companion.setUp$lambda$8$lambda$7(api, obj2, j10);
                                break;
                            default:
                                AdtechSDKApi.Companion.setUp$lambda$10$lambda$9(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x10.q(null);
            }
            X x11 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdtechSDKApi.bindToSharedInstance", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i11 = 8;
                x11.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.c
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i11) {
                            case 0:
                                AdtechSDKApi.Companion.setUp$lambda$12$lambda$11(api, obj2, j10);
                                break;
                            case 1:
                                AdtechSDKApi.Companion.setUp$lambda$14$lambda$13(api, obj2, j10);
                                break;
                            case 2:
                                AdtechSDKApi.Companion.setUp$lambda$16$lambda$15(api, obj2, j10);
                                break;
                            case 3:
                                AdtechSDKApi.Companion.setUp$lambda$19$lambda$18(api, obj2, j10);
                                break;
                            case 4:
                                AdtechSDKApi.Companion.setUp$lambda$22$lambda$21(api, obj2, j10);
                                break;
                            case 5:
                                AdtechSDKApi.Companion.setUp$lambda$2$lambda$1(api, obj2, j10);
                                break;
                            case 6:
                                AdtechSDKApi.Companion.setUp$lambda$25$lambda$24(api, obj2, j10);
                                break;
                            case 7:
                                AdtechSDKApi.Companion.setUp$lambda$27$lambda$26(api, obj2, j10);
                                break;
                            case 8:
                                AdtechSDKApi.Companion.setUp$lambda$4$lambda$3(api, obj2, j10);
                                break;
                            case 9:
                                AdtechSDKApi.Companion.setUp$lambda$6$lambda$5(api, obj2, j10);
                                break;
                            case 10:
                                AdtechSDKApi.Companion.setUp$lambda$8$lambda$7(api, obj2, j10);
                                break;
                            default:
                                AdtechSDKApi.Companion.setUp$lambda$10$lambda$9(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x11.q(null);
            }
            X x12 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdtechSDKApi.getGlobalEntityId", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i12 = 9;
                x12.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.c
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i12) {
                            case 0:
                                AdtechSDKApi.Companion.setUp$lambda$12$lambda$11(api, obj2, j10);
                                break;
                            case 1:
                                AdtechSDKApi.Companion.setUp$lambda$14$lambda$13(api, obj2, j10);
                                break;
                            case 2:
                                AdtechSDKApi.Companion.setUp$lambda$16$lambda$15(api, obj2, j10);
                                break;
                            case 3:
                                AdtechSDKApi.Companion.setUp$lambda$19$lambda$18(api, obj2, j10);
                                break;
                            case 4:
                                AdtechSDKApi.Companion.setUp$lambda$22$lambda$21(api, obj2, j10);
                                break;
                            case 5:
                                AdtechSDKApi.Companion.setUp$lambda$2$lambda$1(api, obj2, j10);
                                break;
                            case 6:
                                AdtechSDKApi.Companion.setUp$lambda$25$lambda$24(api, obj2, j10);
                                break;
                            case 7:
                                AdtechSDKApi.Companion.setUp$lambda$27$lambda$26(api, obj2, j10);
                                break;
                            case 8:
                                AdtechSDKApi.Companion.setUp$lambda$4$lambda$3(api, obj2, j10);
                                break;
                            case 9:
                                AdtechSDKApi.Companion.setUp$lambda$6$lambda$5(api, obj2, j10);
                                break;
                            case 10:
                                AdtechSDKApi.Companion.setUp$lambda$8$lambda$7(api, obj2, j10);
                                break;
                            default:
                                AdtechSDKApi.Companion.setUp$lambda$10$lambda$9(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x12.q(null);
            }
            X x13 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdtechSDKApi.setGlobalEntityId", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i13 = 10;
                x13.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.c
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i13) {
                            case 0:
                                AdtechSDKApi.Companion.setUp$lambda$12$lambda$11(api, obj2, j10);
                                break;
                            case 1:
                                AdtechSDKApi.Companion.setUp$lambda$14$lambda$13(api, obj2, j10);
                                break;
                            case 2:
                                AdtechSDKApi.Companion.setUp$lambda$16$lambda$15(api, obj2, j10);
                                break;
                            case 3:
                                AdtechSDKApi.Companion.setUp$lambda$19$lambda$18(api, obj2, j10);
                                break;
                            case 4:
                                AdtechSDKApi.Companion.setUp$lambda$22$lambda$21(api, obj2, j10);
                                break;
                            case 5:
                                AdtechSDKApi.Companion.setUp$lambda$2$lambda$1(api, obj2, j10);
                                break;
                            case 6:
                                AdtechSDKApi.Companion.setUp$lambda$25$lambda$24(api, obj2, j10);
                                break;
                            case 7:
                                AdtechSDKApi.Companion.setUp$lambda$27$lambda$26(api, obj2, j10);
                                break;
                            case 8:
                                AdtechSDKApi.Companion.setUp$lambda$4$lambda$3(api, obj2, j10);
                                break;
                            case 9:
                                AdtechSDKApi.Companion.setUp$lambda$6$lambda$5(api, obj2, j10);
                                break;
                            case 10:
                                AdtechSDKApi.Companion.setUp$lambda$8$lambda$7(api, obj2, j10);
                                break;
                            default:
                                AdtechSDKApi.Companion.setUp$lambda$10$lambda$9(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x13.q(null);
            }
            X x14 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdtechSDKApi.getLocale", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i14 = 11;
                x14.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.c
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i14) {
                            case 0:
                                AdtechSDKApi.Companion.setUp$lambda$12$lambda$11(api, obj2, j10);
                                break;
                            case 1:
                                AdtechSDKApi.Companion.setUp$lambda$14$lambda$13(api, obj2, j10);
                                break;
                            case 2:
                                AdtechSDKApi.Companion.setUp$lambda$16$lambda$15(api, obj2, j10);
                                break;
                            case 3:
                                AdtechSDKApi.Companion.setUp$lambda$19$lambda$18(api, obj2, j10);
                                break;
                            case 4:
                                AdtechSDKApi.Companion.setUp$lambda$22$lambda$21(api, obj2, j10);
                                break;
                            case 5:
                                AdtechSDKApi.Companion.setUp$lambda$2$lambda$1(api, obj2, j10);
                                break;
                            case 6:
                                AdtechSDKApi.Companion.setUp$lambda$25$lambda$24(api, obj2, j10);
                                break;
                            case 7:
                                AdtechSDKApi.Companion.setUp$lambda$27$lambda$26(api, obj2, j10);
                                break;
                            case 8:
                                AdtechSDKApi.Companion.setUp$lambda$4$lambda$3(api, obj2, j10);
                                break;
                            case 9:
                                AdtechSDKApi.Companion.setUp$lambda$6$lambda$5(api, obj2, j10);
                                break;
                            case 10:
                                AdtechSDKApi.Companion.setUp$lambda$8$lambda$7(api, obj2, j10);
                                break;
                            default:
                                AdtechSDKApi.Companion.setUp$lambda$10$lambda$9(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x14.q(null);
            }
            X x15 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdtechSDKApi.setLocale", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i15 = 0;
                x15.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.c
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i15) {
                            case 0:
                                AdtechSDKApi.Companion.setUp$lambda$12$lambda$11(api, obj2, j10);
                                break;
                            case 1:
                                AdtechSDKApi.Companion.setUp$lambda$14$lambda$13(api, obj2, j10);
                                break;
                            case 2:
                                AdtechSDKApi.Companion.setUp$lambda$16$lambda$15(api, obj2, j10);
                                break;
                            case 3:
                                AdtechSDKApi.Companion.setUp$lambda$19$lambda$18(api, obj2, j10);
                                break;
                            case 4:
                                AdtechSDKApi.Companion.setUp$lambda$22$lambda$21(api, obj2, j10);
                                break;
                            case 5:
                                AdtechSDKApi.Companion.setUp$lambda$2$lambda$1(api, obj2, j10);
                                break;
                            case 6:
                                AdtechSDKApi.Companion.setUp$lambda$25$lambda$24(api, obj2, j10);
                                break;
                            case 7:
                                AdtechSDKApi.Companion.setUp$lambda$27$lambda$26(api, obj2, j10);
                                break;
                            case 8:
                                AdtechSDKApi.Companion.setUp$lambda$4$lambda$3(api, obj2, j10);
                                break;
                            case 9:
                                AdtechSDKApi.Companion.setUp$lambda$6$lambda$5(api, obj2, j10);
                                break;
                            case 10:
                                AdtechSDKApi.Companion.setUp$lambda$8$lambda$7(api, obj2, j10);
                                break;
                            default:
                                AdtechSDKApi.Companion.setUp$lambda$10$lambda$9(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x15.q(null);
            }
            X x16 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdtechSDKApi.track", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i16 = 1;
                x16.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.c
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i16) {
                            case 0:
                                AdtechSDKApi.Companion.setUp$lambda$12$lambda$11(api, obj2, j10);
                                break;
                            case 1:
                                AdtechSDKApi.Companion.setUp$lambda$14$lambda$13(api, obj2, j10);
                                break;
                            case 2:
                                AdtechSDKApi.Companion.setUp$lambda$16$lambda$15(api, obj2, j10);
                                break;
                            case 3:
                                AdtechSDKApi.Companion.setUp$lambda$19$lambda$18(api, obj2, j10);
                                break;
                            case 4:
                                AdtechSDKApi.Companion.setUp$lambda$22$lambda$21(api, obj2, j10);
                                break;
                            case 5:
                                AdtechSDKApi.Companion.setUp$lambda$2$lambda$1(api, obj2, j10);
                                break;
                            case 6:
                                AdtechSDKApi.Companion.setUp$lambda$25$lambda$24(api, obj2, j10);
                                break;
                            case 7:
                                AdtechSDKApi.Companion.setUp$lambda$27$lambda$26(api, obj2, j10);
                                break;
                            case 8:
                                AdtechSDKApi.Companion.setUp$lambda$4$lambda$3(api, obj2, j10);
                                break;
                            case 9:
                                AdtechSDKApi.Companion.setUp$lambda$6$lambda$5(api, obj2, j10);
                                break;
                            case 10:
                                AdtechSDKApi.Companion.setUp$lambda$8$lambda$7(api, obj2, j10);
                                break;
                            default:
                                AdtechSDKApi.Companion.setUp$lambda$10$lambda$9(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x16.q(null);
            }
            X x17 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdtechSDKApi.disposeDisplayAd", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i17 = 2;
                x17.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.c
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i17) {
                            case 0:
                                AdtechSDKApi.Companion.setUp$lambda$12$lambda$11(api, obj2, j10);
                                break;
                            case 1:
                                AdtechSDKApi.Companion.setUp$lambda$14$lambda$13(api, obj2, j10);
                                break;
                            case 2:
                                AdtechSDKApi.Companion.setUp$lambda$16$lambda$15(api, obj2, j10);
                                break;
                            case 3:
                                AdtechSDKApi.Companion.setUp$lambda$19$lambda$18(api, obj2, j10);
                                break;
                            case 4:
                                AdtechSDKApi.Companion.setUp$lambda$22$lambda$21(api, obj2, j10);
                                break;
                            case 5:
                                AdtechSDKApi.Companion.setUp$lambda$2$lambda$1(api, obj2, j10);
                                break;
                            case 6:
                                AdtechSDKApi.Companion.setUp$lambda$25$lambda$24(api, obj2, j10);
                                break;
                            case 7:
                                AdtechSDKApi.Companion.setUp$lambda$27$lambda$26(api, obj2, j10);
                                break;
                            case 8:
                                AdtechSDKApi.Companion.setUp$lambda$4$lambda$3(api, obj2, j10);
                                break;
                            case 9:
                                AdtechSDKApi.Companion.setUp$lambda$6$lambda$5(api, obj2, j10);
                                break;
                            case 10:
                                AdtechSDKApi.Companion.setUp$lambda$8$lambda$7(api, obj2, j10);
                                break;
                            default:
                                AdtechSDKApi.Companion.setUp$lambda$10$lambda$9(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x17.q(null);
            }
            X x18 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdtechSDKApi.trackWithResult", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i18 = 3;
                x18.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.c
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i18) {
                            case 0:
                                AdtechSDKApi.Companion.setUp$lambda$12$lambda$11(api, obj2, j10);
                                break;
                            case 1:
                                AdtechSDKApi.Companion.setUp$lambda$14$lambda$13(api, obj2, j10);
                                break;
                            case 2:
                                AdtechSDKApi.Companion.setUp$lambda$16$lambda$15(api, obj2, j10);
                                break;
                            case 3:
                                AdtechSDKApi.Companion.setUp$lambda$19$lambda$18(api, obj2, j10);
                                break;
                            case 4:
                                AdtechSDKApi.Companion.setUp$lambda$22$lambda$21(api, obj2, j10);
                                break;
                            case 5:
                                AdtechSDKApi.Companion.setUp$lambda$2$lambda$1(api, obj2, j10);
                                break;
                            case 6:
                                AdtechSDKApi.Companion.setUp$lambda$25$lambda$24(api, obj2, j10);
                                break;
                            case 7:
                                AdtechSDKApi.Companion.setUp$lambda$27$lambda$26(api, obj2, j10);
                                break;
                            case 8:
                                AdtechSDKApi.Companion.setUp$lambda$4$lambda$3(api, obj2, j10);
                                break;
                            case 9:
                                AdtechSDKApi.Companion.setUp$lambda$6$lambda$5(api, obj2, j10);
                                break;
                            case 10:
                                AdtechSDKApi.Companion.setUp$lambda$8$lambda$7(api, obj2, j10);
                                break;
                            default:
                                AdtechSDKApi.Companion.setUp$lambda$10$lambda$9(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x18.q(null);
            }
            X x19 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdtechSDKApi.getCreativesFromJson", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i19 = 4;
                x19.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.c
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i19) {
                            case 0:
                                AdtechSDKApi.Companion.setUp$lambda$12$lambda$11(api, obj2, j10);
                                break;
                            case 1:
                                AdtechSDKApi.Companion.setUp$lambda$14$lambda$13(api, obj2, j10);
                                break;
                            case 2:
                                AdtechSDKApi.Companion.setUp$lambda$16$lambda$15(api, obj2, j10);
                                break;
                            case 3:
                                AdtechSDKApi.Companion.setUp$lambda$19$lambda$18(api, obj2, j10);
                                break;
                            case 4:
                                AdtechSDKApi.Companion.setUp$lambda$22$lambda$21(api, obj2, j10);
                                break;
                            case 5:
                                AdtechSDKApi.Companion.setUp$lambda$2$lambda$1(api, obj2, j10);
                                break;
                            case 6:
                                AdtechSDKApi.Companion.setUp$lambda$25$lambda$24(api, obj2, j10);
                                break;
                            case 7:
                                AdtechSDKApi.Companion.setUp$lambda$27$lambda$26(api, obj2, j10);
                                break;
                            case 8:
                                AdtechSDKApi.Companion.setUp$lambda$4$lambda$3(api, obj2, j10);
                                break;
                            case 9:
                                AdtechSDKApi.Companion.setUp$lambda$6$lambda$5(api, obj2, j10);
                                break;
                            case 10:
                                AdtechSDKApi.Companion.setUp$lambda$8$lambda$7(api, obj2, j10);
                                break;
                            default:
                                AdtechSDKApi.Companion.setUp$lambda$10$lambda$9(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x19.q(null);
            }
            X x20 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdtechSDKApi.getCreatives", concat), getCodec(), obj, 3);
            if (api != null) {
                final int i20 = 6;
                x20.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.c
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i20) {
                            case 0:
                                AdtechSDKApi.Companion.setUp$lambda$12$lambda$11(api, obj2, j10);
                                break;
                            case 1:
                                AdtechSDKApi.Companion.setUp$lambda$14$lambda$13(api, obj2, j10);
                                break;
                            case 2:
                                AdtechSDKApi.Companion.setUp$lambda$16$lambda$15(api, obj2, j10);
                                break;
                            case 3:
                                AdtechSDKApi.Companion.setUp$lambda$19$lambda$18(api, obj2, j10);
                                break;
                            case 4:
                                AdtechSDKApi.Companion.setUp$lambda$22$lambda$21(api, obj2, j10);
                                break;
                            case 5:
                                AdtechSDKApi.Companion.setUp$lambda$2$lambda$1(api, obj2, j10);
                                break;
                            case 6:
                                AdtechSDKApi.Companion.setUp$lambda$25$lambda$24(api, obj2, j10);
                                break;
                            case 7:
                                AdtechSDKApi.Companion.setUp$lambda$27$lambda$26(api, obj2, j10);
                                break;
                            case 8:
                                AdtechSDKApi.Companion.setUp$lambda$4$lambda$3(api, obj2, j10);
                                break;
                            case 9:
                                AdtechSDKApi.Companion.setUp$lambda$6$lambda$5(api, obj2, j10);
                                break;
                            case 10:
                                AdtechSDKApi.Companion.setUp$lambda$8$lambda$7(api, obj2, j10);
                                break;
                            default:
                                AdtechSDKApi.Companion.setUp$lambda$10$lambda$9(api, obj2, j10);
                                break;
                        }
                    }
                });
            } else {
                x20.q(null);
            }
            X x21 = new X(binaryMessenger, C.p("dev.flutter.pigeon.dh_adtech_sdk_flutter.AdtechSDKApi.getSdkVersion", concat), getCodec(), obj, 3);
            if (api == null) {
                x21.q(null);
            } else {
                final int i21 = 7;
                x21.q(new Sh.b() { // from class: com.deliveryhero.dh_adtech_sdk_flutter.generated.c
                    @Override // Sh.b
                    public final void d(Object obj2, J j10) {
                        switch (i21) {
                            case 0:
                                AdtechSDKApi.Companion.setUp$lambda$12$lambda$11(api, obj2, j10);
                                break;
                            case 1:
                                AdtechSDKApi.Companion.setUp$lambda$14$lambda$13(api, obj2, j10);
                                break;
                            case 2:
                                AdtechSDKApi.Companion.setUp$lambda$16$lambda$15(api, obj2, j10);
                                break;
                            case 3:
                                AdtechSDKApi.Companion.setUp$lambda$19$lambda$18(api, obj2, j10);
                                break;
                            case 4:
                                AdtechSDKApi.Companion.setUp$lambda$22$lambda$21(api, obj2, j10);
                                break;
                            case 5:
                                AdtechSDKApi.Companion.setUp$lambda$2$lambda$1(api, obj2, j10);
                                break;
                            case 6:
                                AdtechSDKApi.Companion.setUp$lambda$25$lambda$24(api, obj2, j10);
                                break;
                            case 7:
                                AdtechSDKApi.Companion.setUp$lambda$27$lambda$26(api, obj2, j10);
                                break;
                            case 8:
                                AdtechSDKApi.Companion.setUp$lambda$4$lambda$3(api, obj2, j10);
                                break;
                            case 9:
                                AdtechSDKApi.Companion.setUp$lambda$6$lambda$5(api, obj2, j10);
                                break;
                            case 10:
                                AdtechSDKApi.Companion.setUp$lambda$8$lambda$7(api, obj2, j10);
                                break;
                            default:
                                AdtechSDKApi.Companion.setUp$lambda$10$lambda$9(api, obj2, j10);
                                break;
                        }
                    }
                });
            }
        }
    }

    boolean bindToSharedInstance();

    void disposeDisplayAd(String instanceId);

    void getCreatives(AdRequestParameters params, List<AdOptions> adOptions, BackoffOptions backoffOptions, Function1<? super Result<? extends List<Creative>>, Unit> callback);

    void getCreativesFromJson(String jsonString, List<AdOptions> adOptions, Function1<? super Result<? extends List<Creative>>, Unit> callback);

    String getGlobalEntityId();

    String getLocale();

    String getSdkVersion();

    void init(PlatformSDKSettings settings);

    void setGlobalEntityId(String globalEntityId);

    void setLocale(String locale);

    void track(String instanceId, AdTrackerType trackerType);

    void trackWithResult(String instanceId, AdTrackerType trackerType, Function1<? super Result<Unit>, Unit> callback);
}

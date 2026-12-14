package io.sentry.android.replay;

import a.AbstractC1046a;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.MotionEvent;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.huawei.hms.flutter.map.constants.Param;
import i3.RunnableC3658B;
import io.sentry.C3850d1;
import io.sentry.C3852e0;
import io.sentry.DataCategory;
import io.sentry.Hint;
import io.sentry.IConnectionStatusProvider;
import io.sentry.IScope;
import io.sentry.IScopes;
import io.sentry.ISentryExecutorService;
import io.sentry.Integration;
import io.sentry.ReplayBreadcrumbConverter;
import io.sentry.ReplayController;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayOptions;
import io.sentry.android.core.BuildConfig;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.capture.CaptureStrategy;
import io.sentry.android.replay.gestures.GestureRecorder;
import io.sentry.android.replay.util.MainLooperHandler;
import io.sentry.android.replay.util.ReplayExecutorService;
import io.sentry.cache.PersistingScopeObserver;
import io.sentry.protocol.SentryId;
import io.sentry.transport.ICurrentDateProvider;
import io.sentry.transport.RateLimiter;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Date;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u008c\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 ¿\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\n¿\u0001À\u0001Á\u0001Â\u0001Ã\u0001BA\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010¢\u0006\u0004\b\u0014\u0010\u0015B\u0019\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0014\u0010\u0016Bu\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u001eJ\u001f\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020#H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020#H\u0016¢\u0006\u0004\b*\u0010)J\u0017\u0010,\u001a\u00020#2\u0006\u0010+\u001a\u00020\u0017H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020#H\u0016¢\u0006\u0004\b.\u0010)J\u000f\u0010/\u001a\u00020#H\u0016¢\u0006\u0004\b/\u0010)J\u000f\u00100\u001a\u00020#H\u0016¢\u0006\u0004\b0\u0010)J\u0019\u00102\u001a\u00020\u00112\b\u00101\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0011H\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020#H\u0016¢\u0006\u0004\b6\u0010)J\u0017\u00109\u001a\u00020#2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000207H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020#H\u0016¢\u0006\u0004\b=\u0010)J\u000f\u0010>\u001a\u00020#H\u0016¢\u0006\u0004\b>\u0010)J\u000f\u0010?\u001a\u00020#H\u0016¢\u0006\u0004\b?\u0010)J\u000f\u0010@\u001a\u00020\u0017H\u0016¢\u0006\u0004\b@\u0010'J\u0017\u0010B\u001a\u00020#2\u0006\u0010A\u001a\u00020\u0011H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010F\u001a\u00020#2\u0006\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020#H\u0016¢\u0006\u0004\bH\u0010)J\u0017\u0010K\u001a\u00020#2\u0006\u0010J\u001a\u00020IH\u0016¢\u0006\u0004\bK\u0010LJ\u001f\u0010K\u001a\u00020#2\u0006\u0010N\u001a\u00020M2\u0006\u0010P\u001a\u00020OH\u0016¢\u0006\u0004\bK\u0010QJ\u000f\u0010R\u001a\u00020#H\u0016¢\u0006\u0004\bR\u0010)J\u0017\u0010U\u001a\u00020#2\u0006\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bU\u0010VJ\u0017\u0010Y\u001a\u00020#2\u0006\u0010X\u001a\u00020WH\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010]\u001a\u00020#2\u0006\u0010\\\u001a\u00020[H\u0016¢\u0006\u0004\b]\u0010^J\u001f\u0010b\u001a\u00020#2\u0006\u0010`\u001a\u00020_2\u0006\u0010a\u001a\u00020_H\u0016¢\u0006\u0004\bb\u0010cJ\u0015\u0010f\u001a\u00020#2\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020#2\u0006\u0010h\u001a\u00020\u0017H\u0002¢\u0006\u0004\bi\u0010-J\u000f\u0010j\u001a\u00020#H\u0002¢\u0006\u0004\bj\u0010)JE\u0010p\u001a\u00020#2\u0006\u0010k\u001a\u00020O2\u0006\u0010l\u001a\u00020\u00112$\u0010o\u001a \u0012\u0004\u0012\u00020\u0018\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020#0\u0010\u0012\u0004\u0012\u00020#0mH\u0002¢\u0006\u0004\bp\u0010qJ\u000f\u0010r\u001a\u00020#H\u0002¢\u0006\u0004\br\u0010)J\u0019\u0010t\u001a\u00020#2\b\b\u0002\u0010s\u001a\u00020\u0017H\u0002¢\u0006\u0004\bt\u0010-J\u0017\u0010v\u001a\u00020#2\u0006\u0010u\u001a\u00020\u0017H\u0002¢\u0006\u0004\bv\u0010-J\u000f\u0010w\u001a\u00020#H\u0002¢\u0006\u0004\bw\u0010)J \u0010y\u001a\u00020#2\u000e\b\u0004\u0010x\u001a\b\u0012\u0004\u0012\u00020#0\rH\u0082\b¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020#H\u0002¢\u0006\u0004\b{\u0010)J\u000f\u0010|\u001a\u00020#H\u0002¢\u0006\u0004\b|\u0010)J\u000f\u0010}\u001a\u00020#H\u0002¢\u0006\u0004\b}\u0010)J\u0019\u0010\u007f\u001a\u00020#2\b\b\u0002\u0010~\u001a\u00020DH\u0002¢\u0006\u0004\b\u007f\u0010GJ\u0011\u0010\u0080\u0001\u001a\u00020#H\u0002¢\u0006\u0005\b\u0080\u0001\u0010)J\u001e\u0010\u0083\u0001\u001a\u00020\u00172\n\u0010\u0082\u0001\u001a\u0005\u0018\u00010\u0081\u0001H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010\u0085\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010\u0086\u0001R\u001d\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000f\u0010\u0087\u0001R#\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0013\u0010\u0088\u0001R\u0019\u0010\u0089\u0001\u001a\u00020S8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0019\u0010\u008b\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0017\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0007\n\u0005\b\"\u0010\u008d\u0001R\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0010\u008e\u0001R\u001b\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001b\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001f\u0010\u0095\u0001\u001a\n\u0012\u0005\u0012\u00030\u0094\u00010\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R!\u0010\u009c\u0001\u001a\u00030\u0097\u00018@X\u0080\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R'\u0010\u009f\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010\u009d\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u009f\u0001\u0010\u0099\u0001\u001a\u0006\b \u0001\u0010¡\u0001R'\u0010¢\u0001\u001a\n\u0012\u0005\u0012\u00030\u009e\u00010\u009d\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¢\u0001\u0010\u0099\u0001\u001a\u0006\b£\u0001\u0010¡\u0001R \u0010¥\u0001\u001a\u00030¤\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0006\b§\u0001\u0010¨\u0001R'\u0010©\u0001\u001a\u00020\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b©\u0001\u0010\u008c\u0001\u001a\u0005\bª\u0001\u0010'\"\u0005\b«\u0001\u0010-R\u0019\u0010¬\u0001\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R%\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0019\u0010\u0088\u0001R\u0017\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001b\u0010®\u0001R\u001f\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010\u0087\u0001R)\u0010²\u0001\u001a\u0014\u0012\u000f\u0012\r ±\u0001*\u0005\u0018\u00010°\u00010°\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R!\u0010¸\u0001\u001a\u00030\u009e\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b´\u0001\u0010µ\u0001*\u0006\b¶\u0001\u0010·\u0001R!\u0010»\u0001\u001a\u00030\u009e\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b¹\u0001\u0010µ\u0001*\u0006\bº\u0001\u0010·\u0001R\u0016\u0010¾\u0001\u001a\u0004\u0018\u00010M8F¢\u0006\b\u001a\u0006\b¼\u0001\u0010½\u0001¨\u0006Ä\u0001"}, d2 = {"Lio/sentry/android/replay/ReplayIntegration;", "Lio/sentry/Integration;", "Ljava/io/Closeable;", "Lio/sentry/android/replay/v;", "Lio/sentry/android/replay/gestures/b;", "Lio/sentry/ReplayController;", "Lio/sentry/A;", "Lio/sentry/transport/m;", "Lio/sentry/android/replay/y;", "Landroid/content/Context;", "context", "Lio/sentry/transport/ICurrentDateProvider;", "dateProvider", "Lkotlin/Function0;", "Lio/sentry/android/replay/Recorder;", "recorderProvider", "Lkotlin/Function1;", "Lio/sentry/protocol/SentryId;", "Lio/sentry/android/replay/ReplayCache;", "replayCacheProvider", "<init>", "(Landroid/content/Context;Lio/sentry/transport/ICurrentDateProvider;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "(Landroid/content/Context;Lio/sentry/transport/ICurrentDateProvider;)V", "", "Lio/sentry/android/replay/capture/CaptureStrategy;", "replayCaptureStrategyProvider", "Lio/sentry/android/replay/util/MainLooperHandler;", "mainLooperHandler", "Lio/sentry/android/replay/gestures/GestureRecorder;", "gestureRecorderProvider", "(Landroid/content/Context;Lio/sentry/transport/ICurrentDateProvider;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lio/sentry/android/replay/util/MainLooperHandler;Lkotlin/jvm/functions/Function0;)V", "Lio/sentry/IScopes;", "scopes", "Lio/sentry/SentryOptions;", "options", "", "register", "(Lio/sentry/IScopes;Lio/sentry/SentryOptions;)V", "isRecording", "()Z", "start", "()V", "startBuffering", "startNewSession", "onAppForegrounded", "(Z)V", "onAppBackgrounded", "onAppSessionEnded", "resume", "isTerminating", "captureReplay", "(Ljava/lang/Boolean;)Lio/sentry/protocol/SentryId;", "getReplayId", "()Lio/sentry/protocol/SentryId;", "flush", "Lio/sentry/ReplayBreadcrumbConverter;", "converter", "setBreadcrumbConverter", "(Lio/sentry/ReplayBreadcrumbConverter;)V", "getBreadcrumbConverter", "()Lio/sentry/ReplayBreadcrumbConverter;", "pause", "enableDebugMaskingOverlay", "disableDebugMaskingOverlay", "isDebugMaskingOverlayEnabled", "traceId", "registerTraceId", "(Lio/sentry/protocol/SentryId;)V", "", "segmentName", "registerSegmentName", "(Ljava/lang/String;)V", "stop", "Landroid/graphics/Bitmap;", "bitmap", "onScreenshotRecorded", "(Landroid/graphics/Bitmap;)V", "Ljava/io/File;", "screenshot", "", "frameTimestamp", "(Ljava/io/File;J)V", "close", "Lio/sentry/IConnectionStatusProvider$ConnectionStatus;", "status", "onConnectionStatusChanged", "(Lio/sentry/IConnectionStatusProvider$ConnectionStatus;)V", "Lio/sentry/transport/RateLimiter;", "rateLimiter", "onRateLimitChanged", "(Lio/sentry/transport/RateLimiter;)V", "Landroid/view/MotionEvent;", "event", "onTouchEvent", "(Landroid/view/MotionEvent;)V", "", Param.WIDTH, Param.HEIGHT, "onWindowSizeChanged", "(II)V", "Lio/sentry/android/replay/ScreenshotRecorderConfig;", "config", "onConfigurationChanged", "(Lio/sentry/android/replay/ScreenshotRecorderConfig;)V", "isFullSession", "startInternal", "resumeInternal", "expectedGeneration", "expectedReplayId", "Lkotlin/Function2;", "Ljava/util/Date;", "capture", "captureCurrentReplay", "(JLio/sentry/protocol/SentryId;Lkotlin/jvm/functions/Function2;)V", "pauseInternal", "resetManualPause", "stopInternal", "waitForTermination", "shutdownExecutors", "closeInternal", "block", "enqueueOnMainThread", "(Lkotlin/jvm/functions/Function0;)V", "checkCanRecord", "registerRootViewListeners", "unregisterRootViewListeners", "unfinishedReplayId", "cleanupReplays", "finalizePreviousReplay", "", "rate", "sample", "(Ljava/lang/Double;)Z", "Landroid/content/Context;", "Lio/sentry/transport/ICurrentDateProvider;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "lastKnownConnectionStatus", "Lio/sentry/IConnectionStatusProvider$ConnectionStatus;", "debugMaskingEnabled", "Z", "Lio/sentry/SentryOptions;", "Lio/sentry/IScopes;", "recorder", "Lio/sentry/android/replay/Recorder;", "gestureRecorder", "Lio/sentry/android/replay/gestures/GestureRecorder;", "Ljava/lang/ThreadLocal;", "Lio/sentry/util/k;", "random", "Ljava/lang/ThreadLocal;", "Lio/sentry/android/replay/RootViewsSpy;", "rootViewsSpy$delegate", "Lkotlin/Lazy;", "getRootViewsSpy$sentry_android_replay_release", "()Lio/sentry/android/replay/RootViewsSpy;", "rootViewsSpy", "Lkotlin/Lazy;", "Lio/sentry/android/replay/util/ReplayExecutorService;", "lazyReplayExecutor", "getLazyReplayExecutor$sentry_android_replay_release", "()Lkotlin/Lazy;", "lazyPersistingExecutor", "getLazyPersistingExecutor$sentry_android_replay_release", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isEnabled", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isEnabled$sentry_android_replay_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "isManualPause", "isManualPause$sentry_android_replay_release", "setManualPause$sentry_android_replay_release", "replayBreadcrumbConverter", "Lio/sentry/ReplayBreadcrumbConverter;", "Lio/sentry/android/replay/util/MainLooperHandler;", "Ljava/util/concurrent/atomic/AtomicReference;", "Lio/sentry/android/replay/ReplayIntegration$ReplayState;", "kotlin.jvm.PlatformType", "state", "Ljava/util/concurrent/atomic/AtomicReference;", "getReplayExecutor$sentry_android_replay_release", "()Lio/sentry/android/replay/util/ReplayExecutorService;", "getReplayExecutor$sentry_android_replay_release$delegate", "(Lio/sentry/android/replay/ReplayIntegration;)Ljava/lang/Object;", "replayExecutor", "getPersistingExecutor$sentry_android_replay_release", "getPersistingExecutor$sentry_android_replay_release$delegate", "persistingExecutor", "getReplayCacheDir", "()Ljava/io/File;", "replayCacheDir", "Companion", "PreviousReplayHint", "ReplayExecutorServiceThreadFactory", "ReplayPersistingExecutorServiceThreadFactory", "ReplayState", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ReplayIntegration implements Integration, Closeable, v, io.sentry.android.replay.gestures.b, ReplayController, io.sentry.A, io.sentry.transport.m, y {
    private final Context context;
    private final ICurrentDateProvider dateProvider;
    private boolean debugMaskingEnabled;
    private GestureRecorder gestureRecorder;
    private Function0<GestureRecorder> gestureRecorderProvider;
    private final AtomicBoolean isEnabled;
    private boolean isManualPause;
    private IConnectionStatusProvider.ConnectionStatus lastKnownConnectionStatus;
    private final Lazy<ReplayExecutorService> lazyPersistingExecutor;
    private final Lazy<ReplayExecutorService> lazyReplayExecutor;
    private MainLooperHandler mainLooperHandler;
    private SentryOptions options;
    private final ThreadLocal<io.sentry.util.k> random;
    private Recorder recorder;
    private final Function0<Recorder> recorderProvider;
    private ReplayBreadcrumbConverter replayBreadcrumbConverter;
    private final Function1<SentryId, ReplayCache> replayCacheProvider;
    private Function1<? super Boolean, ? extends CaptureStrategy> replayCaptureStrategyProvider;

    /* renamed from: rootViewsSpy$delegate, reason: from kotlin metadata */
    private final Lazy rootViewsSpy;
    private IScopes scopes;
    private final AtomicReference<ReplayState> state;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/sentry/android/replay/ReplayIntegration$Companion;", "", "()V", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lio/sentry/android/replay/ReplayIntegration$PreviousReplayHint;", "Lio/sentry/hints/b;", "<init>", "()V", "", "shouldEnrich", "()Z", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class PreviousReplayHint implements io.sentry.hints.b {
        @Override // io.sentry.hints.b
        public boolean shouldEnrich() {
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lio/sentry/android/replay/ReplayIntegration$ReplayExecutorServiceThreadFactory;", "Ljava/util/concurrent/ThreadFactory;", "()V", "cnt", "", "newThread", "Ljava/lang/Thread;", "r", "Ljava/lang/Runnable;", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class ReplayExecutorServiceThreadFactory implements ThreadFactory {
        private int cnt;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r5) {
            Intrinsics.d(r5, "r");
            StringBuilder sb2 = new StringBuilder("SentryReplayIntegration-");
            int i10 = this.cnt;
            this.cnt = i10 + 1;
            sb2.append(i10);
            Thread thread = new Thread(r5, sb2.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lio/sentry/android/replay/ReplayIntegration$ReplayPersistingExecutorServiceThreadFactory;", "Ljava/util/concurrent/ThreadFactory;", "()V", "cnt", "", "newThread", "Ljava/lang/Thread;", "r", "Ljava/lang/Runnable;", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class ReplayPersistingExecutorServiceThreadFactory implements ThreadFactory {
        private int cnt;

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r5) {
            Intrinsics.d(r5, "r");
            StringBuilder sb2 = new StringBuilder("SentryReplayPersister-");
            int i10 = this.cnt;
            this.cnt = i10 + 1;
            sb2.append(i10);
            Thread thread = new Thread(r5, sb2.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J3\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\u0016\u0010!\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lio/sentry/android/replay/ReplayIntegration$ReplayState;", "", "generation", "", "lifecycleState", "Lio/sentry/android/replay/ReplayLifecycleState;", "replayId", "Lio/sentry/protocol/SentryId;", "captureStrategy", "Lio/sentry/android/replay/capture/CaptureStrategy;", "(JLio/sentry/android/replay/ReplayLifecycleState;Lio/sentry/protocol/SentryId;Lio/sentry/android/replay/capture/CaptureStrategy;)V", "getCaptureStrategy", "()Lio/sentry/android/replay/capture/CaptureStrategy;", "getGeneration", "()J", "isBuffering", "", "()Z", "isRecording", "isTouchRecordingAllowed", "getLifecycleState", "()Lio/sentry/android/replay/ReplayLifecycleState;", "getReplayId", "()Lio/sentry/protocol/SentryId;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "matches", "toString", "", "sentry-android-replay_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ReplayState {
        private final CaptureStrategy captureStrategy;
        private final long generation;
        private final ReplayLifecycleState lifecycleState;
        private final SentryId replayId;

        public ReplayState() {
            this(0L, null, null, null, 15, null);
        }

        public static /* synthetic */ ReplayState copy$default(ReplayState replayState, long j10, ReplayLifecycleState replayLifecycleState, SentryId sentryId, CaptureStrategy captureStrategy, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                j10 = replayState.generation;
            }
            long j11 = j10;
            if ((i10 & 2) != 0) {
                replayLifecycleState = replayState.lifecycleState;
            }
            ReplayLifecycleState replayLifecycleState2 = replayLifecycleState;
            if ((i10 & 4) != 0) {
                sentryId = replayState.replayId;
            }
            SentryId sentryId2 = sentryId;
            if ((i10 & 8) != 0) {
                captureStrategy = replayState.captureStrategy;
            }
            return replayState.copy(j11, replayLifecycleState2, sentryId2, captureStrategy);
        }

        /* renamed from: component1, reason: from getter */
        public final long getGeneration() {
            return this.generation;
        }

        /* renamed from: component2, reason: from getter */
        public final ReplayLifecycleState getLifecycleState() {
            return this.lifecycleState;
        }

        /* renamed from: component3, reason: from getter */
        public final SentryId getReplayId() {
            return this.replayId;
        }

        /* renamed from: component4, reason: from getter */
        public final CaptureStrategy getCaptureStrategy() {
            return this.captureStrategy;
        }

        public final ReplayState copy(long generation, ReplayLifecycleState lifecycleState, SentryId replayId, CaptureStrategy captureStrategy) {
            Intrinsics.d(lifecycleState, "lifecycleState");
            Intrinsics.d(replayId, "replayId");
            return new ReplayState(generation, lifecycleState, replayId, captureStrategy);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReplayState)) {
                return false;
            }
            ReplayState replayState = (ReplayState) other;
            return this.generation == replayState.generation && this.lifecycleState == replayState.lifecycleState && Intrinsics.areEqual(this.replayId, replayState.replayId) && Intrinsics.areEqual(this.captureStrategy, replayState.captureStrategy);
        }

        public final CaptureStrategy getCaptureStrategy() {
            return this.captureStrategy;
        }

        public final long getGeneration() {
            return this.generation;
        }

        public final ReplayLifecycleState getLifecycleState() {
            return this.lifecycleState;
        }

        public final SentryId getReplayId() {
            return this.replayId;
        }

        public int hashCode() {
            int hashCode = (this.replayId.hashCode() + ((this.lifecycleState.hashCode() + (Long.hashCode(this.generation) * 31)) * 31)) * 31;
            CaptureStrategy captureStrategy = this.captureStrategy;
            return hashCode + (captureStrategy == null ? 0 : captureStrategy.hashCode());
        }

        public final boolean isBuffering() {
            return this.captureStrategy instanceof io.sentry.android.replay.capture.h;
        }

        public final boolean isRecording() {
            return this.lifecycleState.compareTo(ReplayLifecycleState.STARTED) >= 0 && this.lifecycleState.compareTo(ReplayLifecycleState.STOPPED) < 0;
        }

        public final boolean isTouchRecordingAllowed() {
            ReplayLifecycleState replayLifecycleState = this.lifecycleState;
            return replayLifecycleState == ReplayLifecycleState.STARTED || replayLifecycleState == ReplayLifecycleState.RESUMED;
        }

        public final boolean matches(long generation, SentryId replayId) {
            Intrinsics.d(replayId, "replayId");
            return isRecording() && this.generation == generation && Intrinsics.areEqual(this.replayId, replayId);
        }

        public String toString() {
            return "ReplayState(generation=" + this.generation + ", lifecycleState=" + this.lifecycleState + ", replayId=" + this.replayId + ", captureStrategy=" + this.captureStrategy + ')';
        }

        public ReplayState(long j10, ReplayLifecycleState lifecycleState, SentryId replayId, CaptureStrategy captureStrategy) {
            Intrinsics.d(lifecycleState, "lifecycleState");
            Intrinsics.d(replayId, "replayId");
            this.generation = j10;
            this.lifecycleState = lifecycleState;
            this.replayId = replayId;
            this.captureStrategy = captureStrategy;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* synthetic */ ReplayState(long r7, io.sentry.android.replay.ReplayLifecycleState r9, io.sentry.protocol.SentryId r10, io.sentry.android.replay.capture.CaptureStrategy r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            /*
                r6 = this;
                r13 = r12 & 1
                if (r13 == 0) goto L6
                r7 = 0
            L6:
                r1 = r7
                r7 = r12 & 2
                if (r7 == 0) goto Ld
                io.sentry.android.replay.ReplayLifecycleState r9 = io.sentry.android.replay.ReplayLifecycleState.INITIAL
            Ld:
                r3 = r9
                r7 = r12 & 4
                if (r7 == 0) goto L19
                io.sentry.protocol.SentryId r10 = io.sentry.protocol.SentryId.EMPTY_ID
                java.lang.String r7 = "EMPTY_ID"
                kotlin.jvm.internal.Intrinsics.c(r10, r7)
            L19:
                r4 = r10
                r7 = r12 & 8
                if (r7 == 0) goto L1f
                r11 = 0
            L1f:
                r0 = r6
                r5 = r11
                r0.<init>(r1, r3, r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.ReplayIntegration.ReplayState.<init>(long, io.sentry.android.replay.ReplayLifecycleState, io.sentry.protocol.SentryId, io.sentry.android.replay.capture.CaptureStrategy, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
        }
    }

    static {
        C3850d1.d().b("maven:io.sentry:sentry-android-replay", BuildConfig.VERSION_NAME);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ReplayIntegration(android.content.Context r2, io.sentry.transport.ICurrentDateProvider r3) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.d(r2, r0)
            java.lang.String r0 = "dateProvider"
            kotlin.jvm.internal.Intrinsics.d(r3, r0)
            android.content.Context r0 = r2.getApplicationContext()
            if (r0 != 0) goto L11
            goto L12
        L11:
            r2 = r0
        L12:
            r0 = 0
            r1.<init>(r2, r3, r0, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.ReplayIntegration.<init>(android.content.Context, io.sentry.transport.ICurrentDateProvider):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void captureCurrentReplay(final long expectedGeneration, final SentryId expectedReplayId, Function2 capture) {
        ReplayState replayState = this.state.get();
        CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
        if (!replayState.matches(expectedGeneration, expectedReplayId) || captureStrategy == null) {
            IScopes iScopes = this.scopes;
            if (iScopes != null) {
                iScopes.configureScope(new o(1, expectedReplayId));
            }
            SentryOptions sentryOptions = this.options;
            if (sentryOptions != null) {
                sentryOptions.getLogger().n(SentryLevel.INFO, "Replay was stopped or restarted before capture could run, not capturing replay", new Object[0]);
                return;
            } else {
                Intrinsics.k("options");
                throw null;
            }
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f50892a = captureStrategy;
        capture.invoke(captureStrategy, new Function1<Date, Unit>() { // from class: io.sentry.android.replay.ReplayIntegration$captureCurrentReplay$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Date date) {
                invoke2(date);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(final Date newTimestamp) {
                Intrinsics.d(newTimestamp, "newTimestamp");
                final ReplayIntegration replayIntegration = ReplayIntegration.this;
                final long j10 = expectedGeneration;
                final SentryId sentryId = expectedReplayId;
                final Ref.ObjectRef<CaptureStrategy> objectRef2 = objectRef;
                replayIntegration.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$captureCurrentReplay$2$invoke$$inlined$enqueueOnMainThread$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AtomicReference atomicReference;
                        atomicReference = ReplayIntegration.this.state;
                        ReplayIntegration.ReplayState replayState2 = (ReplayIntegration.ReplayState) atomicReference.get();
                        if (replayState2.matches(j10, sentryId)) {
                            CaptureStrategy captureStrategy2 = replayState2.getCaptureStrategy();
                            Object obj = objectRef2.f50892a;
                            if (captureStrategy2 == obj) {
                                CaptureStrategy captureStrategy3 = (CaptureStrategy) obj;
                                captureStrategy3.c(captureStrategy3.e() + 1);
                                ((CaptureStrategy) objectRef2.f50892a).i(newTimestamp);
                                ((CaptureStrategy) objectRef2.f50892a).f();
                            }
                        }
                    }
                });
            }
        });
        CaptureStrategy g8 = captureStrategy.g();
        objectRef.f50892a = g8;
        SentryId b7 = g8.b();
        AtomicReference<ReplayState> atomicReference = this.state;
        Intrinsics.checkNotNull(replayState);
        if (b7 == null) {
            b7 = SentryId.EMPTY_ID;
        }
        SentryId sentryId = b7;
        Intrinsics.checkNotNull(sentryId);
        atomicReference.set(ReplayState.copy$default(replayState, 0L, null, sentryId, (CaptureStrategy) objectRef.f50892a, 3, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void captureCurrentReplay$lambda$0(SentryId sentryId, IScope it) {
        Intrinsics.d(it, "it");
        if (Intrinsics.areEqual(it.getReplayId(), sentryId)) {
            it.setReplayId(SentryId.EMPTY_ID);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void captureReplay$lambda$0(ReplayState replayState, IScope it) {
        Intrinsics.d(it, "it");
        it.setReplayId(replayState.getReplayId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkCanRecord() {
        IScopes iScopes;
        IScopes iScopes2;
        RateLimiter rateLimiter;
        RateLimiter rateLimiter2;
        if (this.state.get().getCaptureStrategy() instanceof io.sentry.android.replay.capture.r) {
            if (this.lastKnownConnectionStatus == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED || !(((iScopes = this.scopes) == null || (rateLimiter2 = iScopes.getRateLimiter()) == null || !rateLimiter2.b(DataCategory.All)) && ((iScopes2 = this.scopes) == null || (rateLimiter = iScopes2.getRateLimiter()) == null || !rateLimiter.b(DataCategory.Replay)))) {
                pauseInternal();
            }
        }
    }

    private final void cleanupReplays(String unfinishedReplayId) {
        File[] listFiles;
        SentryOptions sentryOptions = this.options;
        if (sentryOptions == null) {
            Intrinsics.k("options");
            throw null;
        }
        String cacheDirPath = sentryOptions.getCacheDirPath();
        if (cacheDirPath == null || (listFiles = new File(cacheDirPath).listFiles()) == null) {
            return;
        }
        Intrinsics.checkNotNull(listFiles);
        for (File file : listFiles) {
            String name = file.getName();
            Intrinsics.checkNotNull(name);
            if (kotlin.text.p.m1(name, "replay_", false)) {
                String sentryId = getReplayId().toString();
                Intrinsics.c(sentryId, "toString(...)");
                if (!StringsKt.w1(name, sentryId, false) && (StringsKt.G1(unfinishedReplayId) || !StringsKt.w1(name, unfinishedReplayId, false))) {
                    io.sentry.util.a.f(file);
                }
            }
        }
    }

    public static /* synthetic */ void cleanupReplays$default(ReplayIntegration replayIntegration, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        replayIntegration.cleanupReplays(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void close$lambda$0(ReplayIntegration replayIntegration, CountDownLatch countDownLatch) {
        try {
            replayIntegration.closeInternal();
        } finally {
            replayIntegration.shutdownExecutors(false);
            countDownLatch.countDown();
        }
    }

    private final void closeInternal() {
        RateLimiter rateLimiter;
        ReplayLifecycleState lifecycleState = this.state.get().getLifecycleState();
        ReplayLifecycleState replayLifecycleState = ReplayLifecycleState.CLOSED;
        if (AbstractC1046a.I(lifecycleState, replayLifecycleState)) {
            SentryOptions sentryOptions = this.options;
            if (sentryOptions == null) {
                Intrinsics.k("options");
                throw null;
            }
            sentryOptions.getConnectionStatusProvider().Y1(this);
            IScopes iScopes = this.scopes;
            if (iScopes != null && (rateLimiter = iScopes.getRateLimiter()) != null) {
                rateLimiter.f49543d.remove(this);
            }
            stopInternal$default(this, false, 1, null);
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.close();
            }
            this.recorder = null;
            getRootViewsSpy$sentry_android_replay_release().close();
            AtomicReference<ReplayState> atomicReference = this.state;
            ReplayState replayState = atomicReference.get();
            Intrinsics.c(replayState, "get(...)");
            atomicReference.set(ReplayState.copy$default(replayState, 0L, replayLifecycleState, null, null, 13, null));
        }
    }

    private final void enqueueOnMainThread(final Function0<Unit> block) {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                block.invoke();
            }
        });
    }

    private final void finalizePreviousReplay() {
        SentryOptions sentryOptions = this.options;
        if (sentryOptions == null) {
            Intrinsics.k("options");
            throw null;
        }
        ISentryExecutorService executorService = sentryOptions.getExecutorService();
        Intrinsics.c(executorService, "getExecutorService(...)");
        SentryOptions sentryOptions2 = this.options;
        if (sentryOptions2 != null) {
            AbstractC2083t.N(executorService, sentryOptions2, new n(this, 0));
        } else {
            Intrinsics.k("options");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finalizePreviousReplay$lambda$0(ReplayIntegration replayIntegration) {
        io.sentry.android.replay.capture.o a2;
        SentryOptions sentryOptions = replayIntegration.options;
        if (sentryOptions == null) {
            Intrinsics.k("options");
            throw null;
        }
        PersistingScopeObserver findPersistingScopeObserver = sentryOptions.findPersistingScopeObserver();
        if (findPersistingScopeObserver != null) {
            SentryOptions sentryOptions2 = replayIntegration.options;
            if (sentryOptions2 == null) {
                Intrinsics.k("options");
                throw null;
            }
            String str = (String) findPersistingScopeObserver.k(sentryOptions2, "replay.json", String.class);
            if (str != null) {
                SentryId sentryId = new SentryId(str);
                if (Intrinsics.areEqual(sentryId, SentryId.EMPTY_ID)) {
                    cleanupReplays$default(replayIntegration, null, 1, null);
                    return;
                }
                SentryOptions sentryOptions3 = replayIntegration.options;
                if (sentryOptions3 == null) {
                    Intrinsics.k("options");
                    throw null;
                }
                g a10 = j.a(sentryOptions3, sentryId, replayIntegration.replayCacheProvider);
                if (a10 == null) {
                    cleanupReplays$default(replayIntegration, null, 1, null);
                    return;
                }
                SentryOptions sentryOptions4 = replayIntegration.options;
                if (sentryOptions4 == null) {
                    Intrinsics.k("options");
                    throw null;
                }
                Object k10 = findPersistingScopeObserver.k(sentryOptions4, "breadcrumbs.json", List.class);
                List list = k10 instanceof List ? (List) k10 : null;
                IScopes iScopes = replayIntegration.scopes;
                SentryOptions sentryOptions5 = replayIntegration.options;
                if (sentryOptions5 == null) {
                    Intrinsics.k("options");
                    throw null;
                }
                a2 = io.sentry.android.replay.capture.k.a(iScopes, sentryOptions5, a10.b(), a10.h(), sentryId, a10.d(), a10.e().getRecordingHeight(), a10.e().getRecordingWidth(), a10.f(), a10.a(), a10.e().getFrameRate(), a10.e().getBitRate(), a10.g(), list, new LinkedList(a10.c()), CollectionsKt.emptyList(), CollectionsKt.emptyList());
                if (a2 instanceof io.sentry.android.replay.capture.m) {
                    Hint e10 = io.sentry.util.a.e(new PreviousReplayHint());
                    IScopes iScopes2 = replayIntegration.scopes;
                    Intrinsics.checkNotNull(e10);
                    ((io.sentry.android.replay.capture.m) a2).a(iScopes2, e10);
                }
                replayIntegration.cleanupReplays(str);
                return;
            }
        }
        cleanupReplays$default(replayIntegration, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onScreenshotRecorded$lambda$0(Ref.ObjectRef objectRef, IScope it) {
        Intrinsics.d(it, "it");
        String screen = it.getScreen();
        objectRef.f50892a = screen != null ? StringsKt.Y1('.', screen, screen) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onScreenshotRecorded$lambda$2(Ref.ObjectRef objectRef, IScope it) {
        Intrinsics.d(it, "it");
        String screen = it.getScreen();
        objectRef.f50892a = screen != null ? StringsKt.Y1('.', screen, screen) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pauseInternal() {
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get()) {
            ReplayLifecycleState lifecycleState = replayState.getLifecycleState();
            ReplayLifecycleState replayLifecycleState = ReplayLifecycleState.PAUSED;
            if (AbstractC1046a.I(lifecycleState, replayLifecycleState)) {
                Recorder recorder = this.recorder;
                if (recorder != null) {
                    recorder.pause();
                }
                CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
                if (captureStrategy != null) {
                    captureStrategy.pause();
                }
                AtomicReference<ReplayState> atomicReference = this.state;
                Intrinsics.checkNotNull(replayState);
                atomicReference.set(ReplayState.copy$default(replayState, 0L, replayLifecycleState, null, null, 13, null));
            }
        }
    }

    private final void registerRootViewListeners() {
        if (this.recorder instanceof h) {
            s a2 = getRootViewsSpy$sentry_android_replay_release().a();
            Recorder recorder = this.recorder;
            Intrinsics.b(recorder, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener");
            a2.add((h) recorder);
        }
        getRootViewsSpy$sentry_android_replay_release().a().add(this.gestureRecorder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resumeInternal() {
        RateLimiter rateLimiter;
        RateLimiter rateLimiter2;
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get()) {
            ReplayLifecycleState lifecycleState = replayState.getLifecycleState();
            ReplayLifecycleState replayLifecycleState = ReplayLifecycleState.RESUMED;
            if (!AbstractC1046a.I(lifecycleState, replayLifecycleState) || this.isManualPause || this.lastKnownConnectionStatus == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                return;
            }
            IScopes iScopes = this.scopes;
            if (iScopes == null || (rateLimiter2 = iScopes.getRateLimiter()) == null || !rateLimiter2.b(DataCategory.All)) {
                IScopes iScopes2 = this.scopes;
                if (iScopes2 == null || (rateLimiter = iScopes2.getRateLimiter()) == null || !rateLimiter.b(DataCategory.Replay)) {
                    CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
                    if (captureStrategy != null) {
                        captureStrategy.resume();
                    }
                    Recorder recorder = this.recorder;
                    if (recorder != null) {
                        recorder.resume();
                    }
                    AtomicReference<ReplayState> atomicReference = this.state;
                    Intrinsics.checkNotNull(replayState);
                    atomicReference.set(ReplayState.copy$default(replayState, 0L, replayLifecycleState, null, null, 13, null));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean sample(Double rate) {
        io.sentry.util.k kVar = this.random.get();
        if (kVar == null) {
            kVar = new io.sentry.util.k();
            this.random.set(kVar);
        }
        return AbstractC2205j0.G(kVar, rate);
    }

    private final void shutdownExecutors(boolean waitForTermination) {
        if (this.lazyReplayExecutor.isInitialized()) {
            if (waitForTermination) {
                getReplayExecutor$sentry_android_replay_release().shutdown();
            } else {
                getReplayExecutor$sentry_android_replay_release().a();
            }
        }
        if (this.lazyPersistingExecutor.isInitialized()) {
            if (waitForTermination) {
                getPersistingExecutor$sentry_android_replay_release().shutdown();
            } else {
                getPersistingExecutor$sentry_android_replay_release().a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startInternal(boolean isFullSession) {
        CaptureStrategy hVar;
        if (this.isEnabled.get()) {
            ReplayState replayState = this.state.get();
            ReplayLifecycleState lifecycleState = replayState.getLifecycleState();
            ReplayLifecycleState replayLifecycleState = ReplayLifecycleState.STARTED;
            if (!AbstractC1046a.I(lifecycleState, replayLifecycleState)) {
                SentryOptions sentryOptions = this.options;
                if (sentryOptions != null) {
                    sentryOptions.getLogger().n(SentryLevel.DEBUG, "Session replay is already being recorded, not starting a new one", new Object[0]);
                    return;
                } else {
                    Intrinsics.k("options");
                    throw null;
                }
            }
            this.isManualPause = false;
            Function1<? super Boolean, ? extends CaptureStrategy> function1 = this.replayCaptureStrategyProvider;
            if (function1 == null || (hVar = function1.invoke(Boolean.valueOf(isFullSession))) == null) {
                if (isFullSession) {
                    SentryOptions sentryOptions2 = this.options;
                    if (sentryOptions2 == null) {
                        Intrinsics.k("options");
                        throw null;
                    }
                    hVar = new io.sentry.android.replay.capture.r(sentryOptions2, this.scopes, this.dateProvider, getReplayExecutor$sentry_android_replay_release(), getPersistingExecutor$sentry_android_replay_release(), this.replayCacheProvider);
                } else {
                    SentryOptions sentryOptions3 = this.options;
                    if (sentryOptions3 == null) {
                        Intrinsics.k("options");
                        throw null;
                    }
                    hVar = new io.sentry.android.replay.capture.h(sentryOptions3, this.scopes, this.dateProvider, getReplayExecutor$sentry_android_replay_release(), getPersistingExecutor$sentry_android_replay_release(), this.replayCacheProvider);
                }
            }
            CaptureStrategy captureStrategy = hVar;
            Recorder recorder = this.recorder;
            if (recorder != null) {
                recorder.start();
            }
            captureStrategy.h(0, new SentryId(), null);
            SentryId b7 = captureStrategy.b();
            AtomicReference<ReplayState> atomicReference = this.state;
            long generation = replayState.getGeneration() + 1;
            if (b7 == null) {
                b7 = SentryId.EMPTY_ID;
            }
            SentryId sentryId = b7;
            Intrinsics.checkNotNull(sentryId);
            atomicReference.set(new ReplayState(generation, replayLifecycleState, sentryId, captureStrategy));
            registerRootViewListeners();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopInternal(boolean resetManualPause) {
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get()) {
            ReplayLifecycleState lifecycleState = replayState.getLifecycleState();
            ReplayLifecycleState replayLifecycleState = ReplayLifecycleState.STOPPED;
            if (AbstractC1046a.I(lifecycleState, replayLifecycleState)) {
                unregisterRootViewListeners();
                Recorder recorder = this.recorder;
                if (recorder != null) {
                    recorder.reset();
                }
                Recorder recorder2 = this.recorder;
                if (recorder2 != null) {
                    recorder2.stop();
                }
                GestureRecorder gestureRecorder = this.gestureRecorder;
                if (gestureRecorder != null) {
                    gestureRecorder.c();
                }
                CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
                if (captureStrategy != null) {
                    captureStrategy.stop();
                }
                if (resetManualPause) {
                    this.isManualPause = false;
                }
                AtomicReference<ReplayState> atomicReference = this.state;
                Intrinsics.checkNotNull(replayState);
                SentryId EMPTY_ID = SentryId.EMPTY_ID;
                Intrinsics.c(EMPTY_ID, "EMPTY_ID");
                atomicReference.set(ReplayState.copy$default(replayState, 0L, replayLifecycleState, EMPTY_ID, null, 1, null));
            }
        }
    }

    public static /* synthetic */ void stopInternal$default(ReplayIntegration replayIntegration, boolean z5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z5 = true;
        }
        replayIntegration.stopInternal(z5);
    }

    private final void unregisterRootViewListeners() {
        if (this.recorder instanceof h) {
            s a2 = getRootViewsSpy$sentry_android_replay_release().a();
            Recorder recorder = this.recorder;
            Intrinsics.b(recorder, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener");
            a2.remove((h) recorder);
        }
        getRootViewsSpy$sentry_android_replay_release().a().remove(this.gestureRecorder);
    }

    @Override // io.sentry.ReplayController
    public SentryId captureReplay(Boolean isTerminating) {
        final ReplayState replayState = this.state.get();
        if (!this.isEnabled.get() || !replayState.isRecording()) {
            SentryId EMPTY_ID = SentryId.EMPTY_ID;
            Intrinsics.c(EMPTY_ID, "EMPTY_ID");
            return EMPTY_ID;
        }
        SentryId replayId = replayState.getReplayId();
        SentryId EMPTY_ID2 = SentryId.EMPTY_ID;
        if (Intrinsics.areEqual(replayId, EMPTY_ID2)) {
            SentryOptions sentryOptions = this.options;
            if (sentryOptions == null) {
                Intrinsics.k("options");
                throw null;
            }
            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Replay id is not set, not capturing for event", new Object[0]);
            Intrinsics.c(EMPTY_ID2, "EMPTY_ID");
            return EMPTY_ID2;
        }
        if (replayState.isBuffering()) {
            SentryOptions sentryOptions2 = this.options;
            if (sentryOptions2 == null) {
                Intrinsics.k("options");
                throw null;
            }
            if (!sample(sentryOptions2.getSessionReplay().getOnErrorSampleRate())) {
                SentryOptions sentryOptions3 = this.options;
                if (sentryOptions3 == null) {
                    Intrinsics.k("options");
                    throw null;
                }
                sentryOptions3.getLogger().n(SentryLevel.INFO, "Replay wasn't sampled by onErrorSampleRate, not capturing for event", new Object[0]);
                Intrinsics.c(EMPTY_ID2, "EMPTY_ID");
                return EMPTY_ID2;
            }
        }
        IScopes iScopes = this.scopes;
        if (iScopes != null) {
            iScopes.configureScope(new o(0, replayState));
        }
        if (Intrinsics.areEqual(isTerminating, Boolean.TRUE)) {
            CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
            if (captureStrategy != null) {
                captureStrategy.d(new Function1<Date, Unit>() { // from class: io.sentry.android.replay.ReplayIntegration$captureReplay$2
                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Date it) {
                        Intrinsics.d(it, "it");
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Date date) {
                        invoke2(date);
                        return Unit.INSTANCE;
                    }
                }, true);
            }
        } else {
            this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$captureReplay$$inlined$enqueueOnMainThread$1
                @Override // java.lang.Runnable
                public final void run() {
                    ReplayIntegration.this.captureCurrentReplay(replayState.getGeneration(), replayState.getReplayId(), new Function2() { // from class: io.sentry.android.replay.ReplayIntegration$captureReplay$3$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((CaptureStrategy) obj, (Function1<? super Date, Unit>) obj2);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(CaptureStrategy strategy, Function1<? super Date, Unit> onSegmentSent) {
                            Intrinsics.d(strategy, "strategy");
                            Intrinsics.d(onSegmentSent, "onSegmentSent");
                            strategy.d(onSegmentSent, false);
                        }
                    });
                }
            });
        }
        return replayState.getReplayId();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.isEnabled.get()) {
            SentryOptions sentryOptions = this.options;
            if (sentryOptions == null) {
                Intrinsics.k("options");
                throw null;
            }
            if (sentryOptions.getThreadChecker().a()) {
                closeInternal();
                shutdownExecutors(false);
                return;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            if (this.mainLooperHandler.a(new RunnableC3658B(10, this, countDownLatch))) {
                try {
                    SentryOptions sentryOptions2 = this.options;
                    if (sentryOptions2 == null) {
                        Intrinsics.k("options");
                        throw null;
                    }
                    if (countDownLatch.await(sentryOptions2.getShutdownTimeoutMillis(), TimeUnit.MILLISECONDS)) {
                        shutdownExecutors(true);
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public void disableDebugMaskingOverlay() {
        this.debugMaskingEnabled = false;
    }

    public void enableDebugMaskingOverlay() {
        this.debugMaskingEnabled = true;
    }

    public void flush() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$flush$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                AtomicReference atomicReference;
                atomicReference = ReplayIntegration.this.state;
                ReplayIntegration.ReplayState replayState = (ReplayIntegration.ReplayState) atomicReference.get();
                if (replayState.isRecording()) {
                    ReplayIntegration.this.captureCurrentReplay(replayState.getGeneration(), replayState.getReplayId(), new Function2() { // from class: io.sentry.android.replay.ReplayIntegration$flush$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            invoke((CaptureStrategy) obj, (Function1<? super Date, Unit>) obj2);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(CaptureStrategy strategy, Function1<? super Date, Unit> onSegmentSent) {
                            Intrinsics.d(strategy, "strategy");
                            Intrinsics.d(onSegmentSent, "onSegmentSent");
                            strategy.a(onSegmentSent);
                        }
                    });
                } else {
                    ReplayIntegration.this.startInternal(true);
                }
            }
        });
    }

    @Override // io.sentry.ReplayController
    /* renamed from: getBreadcrumbConverter, reason: from getter */
    public ReplayBreadcrumbConverter getReplayBreadcrumbConverter() {
        return this.replayBreadcrumbConverter;
    }

    public final Lazy<ReplayExecutorService> getLazyPersistingExecutor$sentry_android_replay_release() {
        return this.lazyPersistingExecutor;
    }

    public final Lazy<ReplayExecutorService> getLazyReplayExecutor$sentry_android_replay_release() {
        return this.lazyReplayExecutor;
    }

    public final ReplayExecutorService getPersistingExecutor$sentry_android_replay_release() {
        return this.lazyPersistingExecutor.getValue();
    }

    public final File getReplayCacheDir() {
        CaptureStrategy captureStrategy = this.state.get().getCaptureStrategy();
        if (captureStrategy != null) {
            return captureStrategy.j();
        }
        return null;
    }

    public final ReplayExecutorService getReplayExecutor$sentry_android_replay_release() {
        return this.lazyReplayExecutor.getValue();
    }

    @Override // io.sentry.ReplayController
    public SentryId getReplayId() {
        return this.state.get().getReplayId();
    }

    public final RootViewsSpy getRootViewsSpy$sentry_android_replay_release() {
        return (RootViewsSpy) this.rootViewsSpy.getValue();
    }

    @Override // io.sentry.ReplayController
    /* renamed from: isDebugMaskingOverlayEnabled, reason: from getter */
    public boolean getDebugMaskingEnabled() {
        return this.debugMaskingEnabled;
    }

    /* renamed from: isEnabled$sentry_android_replay_release, reason: from getter */
    public final AtomicBoolean getIsEnabled() {
        return this.isEnabled;
    }

    /* renamed from: isManualPause$sentry_android_replay_release, reason: from getter */
    public final boolean getIsManualPause() {
        return this.isManualPause;
    }

    public boolean isRecording() {
        return this.state.get().isRecording();
    }

    @Override // io.sentry.ReplayController
    public void onAppBackgrounded() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onAppBackgrounded$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.pauseInternal();
            }
        });
    }

    @Override // io.sentry.ReplayController
    public void onAppForegrounded(final boolean startNewSession) {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onAppForegrounded$$inlined$enqueueOnMainThread$1
            /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r6 = this;
                    io.sentry.android.replay.ReplayIntegration r0 = io.sentry.android.replay.ReplayIntegration.this
                    java.util.concurrent.atomic.AtomicBoolean r0 = r0.getIsEnabled()
                    boolean r0 = r0.get()
                    if (r0 != 0) goto Ld
                    return
                Ld:
                    boolean r0 = r2
                    if (r0 == 0) goto L7d
                    io.sentry.android.replay.ReplayIntegration r0 = io.sentry.android.replay.ReplayIntegration.this
                    boolean r0 = r0.getIsManualPause()
                    io.sentry.android.replay.ReplayIntegration r1 = io.sentry.android.replay.ReplayIntegration.this
                    r2 = 1
                    r3 = 0
                    r4 = 0
                    io.sentry.android.replay.ReplayIntegration.stopInternal$default(r1, r3, r2, r4)
                    io.sentry.android.replay.ReplayIntegration r1 = io.sentry.android.replay.ReplayIntegration.this
                    io.sentry.SentryOptions r2 = io.sentry.android.replay.ReplayIntegration.access$getOptions$p(r1)
                    java.lang.String r5 = "options"
                    if (r2 == 0) goto L79
                    io.sentry.SentryReplayOptions r2 = r2.getSessionReplay()
                    java.lang.Double r2 = r2.getSessionSampleRate()
                    boolean r1 = io.sentry.android.replay.ReplayIntegration.access$sample(r1, r2)
                    if (r1 != 0) goto L67
                    io.sentry.android.replay.ReplayIntegration r2 = io.sentry.android.replay.ReplayIntegration.this
                    io.sentry.SentryOptions r2 = io.sentry.android.replay.ReplayIntegration.access$getOptions$p(r2)
                    if (r2 == 0) goto L63
                    io.sentry.SentryReplayOptions r2 = r2.getSessionReplay()
                    boolean r2 = r2.isSessionReplayForErrorsEnabled()
                    if (r2 != 0) goto L67
                    io.sentry.android.replay.ReplayIntegration r1 = io.sentry.android.replay.ReplayIntegration.this
                    io.sentry.SentryOptions r1 = io.sentry.android.replay.ReplayIntegration.access$getOptions$p(r1)
                    if (r1 == 0) goto L5f
                    io.sentry.ILogger r1 = r1.getLogger()
                    io.sentry.SentryLevel r2 = io.sentry.SentryLevel.INFO
                    java.lang.String r4 = "Session replay is not started, full session was not sampled and onErrorSampleRate is not specified"
                    java.lang.Object[] r3 = new java.lang.Object[r3]
                    r1.n(r2, r4, r3)
                    goto L6c
                L5f:
                    kotlin.jvm.internal.Intrinsics.k(r5)
                    throw r4
                L63:
                    kotlin.jvm.internal.Intrinsics.k(r5)
                    throw r4
                L67:
                    io.sentry.android.replay.ReplayIntegration r2 = io.sentry.android.replay.ReplayIntegration.this
                    io.sentry.android.replay.ReplayIntegration.access$startInternal(r2, r1)
                L6c:
                    io.sentry.android.replay.ReplayIntegration r1 = io.sentry.android.replay.ReplayIntegration.this
                    r1.setManualPause$sentry_android_replay_release(r0)
                    if (r0 == 0) goto L7d
                    io.sentry.android.replay.ReplayIntegration r0 = io.sentry.android.replay.ReplayIntegration.this
                    io.sentry.android.replay.ReplayIntegration.access$pauseInternal(r0)
                    goto L7d
                L79:
                    kotlin.jvm.internal.Intrinsics.k(r5)
                    throw r4
                L7d:
                    io.sentry.android.replay.ReplayIntegration r0 = io.sentry.android.replay.ReplayIntegration.this
                    io.sentry.android.replay.ReplayIntegration.access$resumeInternal(r0)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.ReplayIntegration$onAppForegrounded$$inlined$enqueueOnMainThread$1.run():void");
            }
        });
    }

    @Override // io.sentry.ReplayController
    public void onAppSessionEnded() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onAppSessionEnded$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.stopInternal(false);
            }
        });
    }

    public final void onConfigurationChanged(ScreenshotRecorderConfig config) {
        Recorder recorder;
        Intrinsics.d(config, "config");
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && replayState.isRecording()) {
            CaptureStrategy captureStrategy = replayState.getCaptureStrategy();
            if (captureStrategy != null) {
                captureStrategy.onConfigurationChanged(config);
            }
            Recorder recorder2 = this.recorder;
            if (recorder2 != null) {
                recorder2.onConfigurationChanged(config);
            }
            if (replayState.getLifecycleState() != ReplayLifecycleState.PAUSED || (recorder = this.recorder) == null) {
                return;
            }
            recorder.pause();
        }
    }

    @Override // io.sentry.A
    public void onConnectionStatusChanged(final IConnectionStatusProvider.ConnectionStatus status) {
        Intrinsics.d(status, "status");
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onConnectionStatusChanged$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                AtomicReference atomicReference;
                ReplayIntegration.this.lastKnownConnectionStatus = status;
                atomicReference = ReplayIntegration.this.state;
                if (((ReplayIntegration.ReplayState) atomicReference.get()).getCaptureStrategy() instanceof io.sentry.android.replay.capture.r) {
                    if (status == IConnectionStatusProvider.ConnectionStatus.DISCONNECTED) {
                        ReplayIntegration.this.pauseInternal();
                    } else {
                        ReplayIntegration.this.resumeInternal();
                    }
                }
            }
        });
    }

    @Override // io.sentry.transport.m
    public void onRateLimitChanged(final RateLimiter rateLimiter) {
        Intrinsics.d(rateLimiter, "rateLimiter");
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onRateLimitChanged$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                AtomicReference atomicReference;
                atomicReference = ReplayIntegration.this.state;
                if (((ReplayIntegration.ReplayState) atomicReference.get()).getCaptureStrategy() instanceof io.sentry.android.replay.capture.r) {
                    if (rateLimiter.b(DataCategory.All) || rateLimiter.b(DataCategory.Replay)) {
                        ReplayIntegration.this.pauseInternal();
                    } else {
                        ReplayIntegration.this.resumeInternal();
                    }
                }
            }
        });
    }

    @Override // io.sentry.android.replay.v
    public void onScreenshotRecorded(final Bitmap bitmap) {
        Intrinsics.d(bitmap, "bitmap");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IScopes iScopes = this.scopes;
        if (iScopes != null) {
            iScopes.configureScope(new p(objectRef, 1));
        }
        CaptureStrategy captureStrategy = this.state.get().getCaptureStrategy();
        if (captureStrategy != null) {
            captureStrategy.k(new Function2() { // from class: io.sentry.android.replay.ReplayIntegration$onScreenshotRecorded$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((ReplayCache) obj, ((Number) obj2).longValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ReplayCache onScreenshotRecorded, long j10) {
                    SentryOptions sentryOptions;
                    SentryOptions sentryOptions2;
                    Intrinsics.d(onScreenshotRecorded, "$this$onScreenshotRecorded");
                    sentryOptions = ReplayIntegration.this.options;
                    if (sentryOptions == null) {
                        Intrinsics.k("options");
                        throw null;
                    }
                    SentryReplayOptions.ReplayFrameObserver frameObserver = sentryOptions.getSessionReplay().getFrameObserver();
                    if (frameObserver != null) {
                        Bitmap bitmap2 = bitmap;
                        Bitmap.Config config = bitmap2.getConfig();
                        Intrinsics.checkNotNull(config);
                        Bitmap copy = bitmap2.copy(config, false);
                        if (copy != null) {
                            try {
                                Hint hint = new Hint();
                                hint.set("replay:frameBitmap", copy);
                                frameObserver.onMaskedFrameCaptured(hint, j10, (String) objectRef.f50892a);
                            } catch (Throwable th2) {
                                sentryOptions2 = ReplayIntegration.this.options;
                                if (sentryOptions2 == null) {
                                    Intrinsics.k("options");
                                    throw null;
                                }
                                sentryOptions2.getLogger().j(SentryLevel.ERROR, "Error in ReplayFrameObserver", th2);
                                copy.recycle();
                            }
                        }
                    }
                    Bitmap bitmap3 = bitmap;
                    String str = (String) objectRef.f50892a;
                    Intrinsics.d(bitmap3, "bitmap");
                    if (onScreenshotRecorded.c() == null || bitmap3.isRecycled()) {
                        return;
                    }
                    File c2 = onScreenshotRecorded.c();
                    if (c2 != null) {
                        c2.mkdirs();
                    }
                    File file = new File(onScreenshotRecorded.c(), j10 + ".jpg");
                    file.createNewFile();
                    synchronized (bitmap3) {
                        if (!bitmap3.isRecycled()) {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                bitmap3.compress(Bitmap.CompressFormat.JPEG, onScreenshotRecorded.f48738a.getSessionReplay().getQuality().screenshotQuality, fileOutputStream);
                                fileOutputStream.flush();
                                Unit unit = Unit.INSTANCE;
                                fileOutputStream.close();
                                onScreenshotRecorded.a(file, j10, str);
                            } finally {
                            }
                        }
                    }
                }
            });
        }
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onScreenshotRecorded$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.checkCanRecord();
            }
        });
    }

    @Override // io.sentry.android.replay.gestures.b
    public void onTouchEvent(MotionEvent event) {
        CaptureStrategy captureStrategy;
        Intrinsics.d(event, "event");
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && replayState.isTouchRecordingAllowed() && (captureStrategy = replayState.getCaptureStrategy()) != null) {
            captureStrategy.onTouchEvent(event);
        }
    }

    @Override // io.sentry.android.replay.y
    public void onWindowSizeChanged(int width, int height) {
        if (this.isEnabled.get() && this.state.get().isRecording()) {
            SentryOptions sentryOptions = this.options;
            if (sentryOptions == null) {
                Intrinsics.k("options");
                throw null;
            }
            if (sentryOptions.getSessionReplay().isTrackConfiguration()) {
                ScreenshotRecorderConfig.Companion companion = ScreenshotRecorderConfig.INSTANCE;
                Context context = this.context;
                SentryOptions sentryOptions2 = this.options;
                if (sentryOptions2 == null) {
                    Intrinsics.k("options");
                    throw null;
                }
                SentryReplayOptions sessionReplay = sentryOptions2.getSessionReplay();
                Intrinsics.c(sessionReplay, "getSessionReplay(...)");
                onConfigurationChanged(companion.fromSize(context, sessionReplay, width, height));
            }
        }
    }

    public void pause() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$pause$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.setManualPause$sentry_android_replay_release(true);
                ReplayIntegration.this.pauseInternal();
            }
        });
    }

    @Override // io.sentry.Integration
    public void register(IScopes scopes, SentryOptions options) {
        ReplayIntegration replayIntegration;
        SentryOptions sentryOptions;
        Recorder e10;
        GestureRecorder gestureRecorder;
        Intrinsics.d(scopes, "scopes");
        Intrinsics.d(options, "options");
        this.options = options;
        this.scopes = scopes;
        Function0<Recorder> function0 = this.recorderProvider;
        if (function0 == null || (e10 = function0.invoke()) == null) {
            replayIntegration = this;
            sentryOptions = options;
            e10 = new E(sentryOptions, replayIntegration, this, this.mainLooperHandler, getReplayExecutor$sentry_android_replay_release());
        } else {
            replayIntegration = this;
            sentryOptions = options;
        }
        replayIntegration.recorder = e10;
        Function0<GestureRecorder> function02 = replayIntegration.gestureRecorderProvider;
        if (function02 == null || (gestureRecorder = function02.invoke()) == null) {
            gestureRecorder = new GestureRecorder(sentryOptions, this);
        }
        replayIntegration.gestureRecorder = gestureRecorder;
        replayIntegration.isEnabled.set(true);
        sentryOptions.getConnectionStatusProvider().N1(this);
        RateLimiter rateLimiter = scopes.getRateLimiter();
        if (rateLimiter != null) {
            rateLimiter.f49543d.add(this);
        }
        io.sentry.util.a.a("Replay");
        finalizePreviousReplay();
    }

    @Override // io.sentry.ReplayController
    public void registerSegmentName(String segmentName) {
        CaptureStrategy captureStrategy;
        Intrinsics.d(segmentName, "segmentName");
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && replayState.isRecording() && (captureStrategy = replayState.getCaptureStrategy()) != null) {
            captureStrategy.registerSegmentName(segmentName);
        }
    }

    @Override // io.sentry.ReplayController
    public void registerTraceId(SentryId traceId) {
        CaptureStrategy captureStrategy;
        Intrinsics.d(traceId, "traceId");
        ReplayState replayState = this.state.get();
        if (this.isEnabled.get() && replayState.isRecording() && (captureStrategy = replayState.getCaptureStrategy()) != null) {
            captureStrategy.registerTraceId(traceId);
        }
    }

    public void resume() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$resume$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.setManualPause$sentry_android_replay_release(false);
                ReplayIntegration.this.resumeInternal();
            }
        });
    }

    @Override // io.sentry.ReplayController
    public void setBreadcrumbConverter(ReplayBreadcrumbConverter converter) {
        Intrinsics.d(converter, "converter");
        this.replayBreadcrumbConverter = converter;
    }

    public final void setManualPause$sentry_android_replay_release(boolean z5) {
        this.isManualPause = z5;
    }

    public void start() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$start$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.startInternal(true);
            }
        });
    }

    public void startBuffering() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$startBuffering$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.startInternal(false);
            }
        });
    }

    @Override // io.sentry.IReplayApi
    public void stop() {
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$stop$$inlined$enqueueOnMainThread$1
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.stopInternal$default(ReplayIntegration.this, false, 1, null);
            }
        });
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ReplayIntegration(android.content.Context r2, io.sentry.transport.ICurrentDateProvider r3, kotlin.jvm.functions.Function0<? extends io.sentry.android.replay.Recorder> r4, kotlin.jvm.functions.Function1<? super io.sentry.protocol.SentryId, io.sentry.android.replay.ReplayCache> r5, kotlin.jvm.functions.Function1<? super java.lang.Boolean, ? extends io.sentry.android.replay.capture.CaptureStrategy> r6, io.sentry.android.replay.util.MainLooperHandler r7, kotlin.jvm.functions.Function0<io.sentry.android.replay.gestures.GestureRecorder> r8) {
        /*
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.d(r2, r0)
            java.lang.String r0 = "dateProvider"
            kotlin.jvm.internal.Intrinsics.d(r3, r0)
            android.content.Context r0 = r2.getApplicationContext()
            if (r0 != 0) goto L11
            goto L12
        L11:
            r2 = r0
        L12:
            r1.<init>(r2, r3, r4, r5)
            r1.replayCaptureStrategyProvider = r6
            if (r7 != 0) goto L1e
            io.sentry.android.replay.util.MainLooperHandler r7 = new io.sentry.android.replay.util.MainLooperHandler
            r7.<init>()
        L1e:
            r1.mainLooperHandler = r7
            r1.gestureRecorderProvider = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.ReplayIntegration.<init>(android.content.Context, io.sentry.transport.ICurrentDateProvider, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, io.sentry.android.replay.util.MainLooperHandler, kotlin.jvm.functions.Function0):void");
    }

    public void onScreenshotRecorded(final File screenshot, final long frameTimestamp) {
        Intrinsics.d(screenshot, "screenshot");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        IScopes iScopes = this.scopes;
        if (iScopes != null) {
            iScopes.configureScope(new p(objectRef, 0));
        }
        CaptureStrategy captureStrategy = this.state.get().getCaptureStrategy();
        if (captureStrategy != null) {
            captureStrategy.k(new Function2() { // from class: io.sentry.android.replay.ReplayIntegration$onScreenshotRecorded$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((ReplayCache) obj, ((Number) obj2).longValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ReplayCache onScreenshotRecorded, long j10) {
                    SentryOptions sentryOptions;
                    Bitmap decodeFile;
                    SentryOptions sentryOptions2;
                    Intrinsics.d(onScreenshotRecorded, "$this$onScreenshotRecorded");
                    sentryOptions = ReplayIntegration.this.options;
                    if (sentryOptions == null) {
                        Intrinsics.k("options");
                        throw null;
                    }
                    SentryReplayOptions.ReplayFrameObserver frameObserver = sentryOptions.getSessionReplay().getFrameObserver();
                    if (frameObserver != null && (decodeFile = BitmapFactory.decodeFile(screenshot.getAbsolutePath())) != null) {
                        try {
                            Hint hint = new Hint();
                            hint.set("replay:frameBitmap", decodeFile);
                            frameObserver.onMaskedFrameCaptured(hint, frameTimestamp, (String) objectRef.f50892a);
                        } catch (Throwable th2) {
                            sentryOptions2 = ReplayIntegration.this.options;
                            if (sentryOptions2 == null) {
                                Intrinsics.k("options");
                                throw null;
                            }
                            sentryOptions2.getLogger().j(SentryLevel.ERROR, "Error in ReplayFrameObserver", th2);
                            decodeFile.recycle();
                        }
                    }
                    onScreenshotRecorded.a(screenshot, frameTimestamp, (String) objectRef.f50892a);
                }
            });
        }
        this.mainLooperHandler.a(new Runnable() { // from class: io.sentry.android.replay.ReplayIntegration$onScreenshotRecorded$$inlined$enqueueOnMainThread$2
            @Override // java.lang.Runnable
            public final void run() {
                ReplayIntegration.this.checkCanRecord();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReplayIntegration(Context context, ICurrentDateProvider dateProvider, Function0<? extends Recorder> function0, Function1<? super SentryId, ReplayCache> function1) {
        Intrinsics.d(context, "context");
        Intrinsics.d(dateProvider, "dateProvider");
        this.context = context;
        this.dateProvider = dateProvider;
        this.recorderProvider = function0;
        this.replayCacheProvider = function1;
        this.lastKnownConnectionStatus = IConnectionStatusProvider.ConnectionStatus.UNKNOWN;
        this.random = new ThreadLocal<>();
        this.rootViewsSpy = LazyKt.lazy(new Function0<RootViewsSpy>() { // from class: io.sentry.android.replay.ReplayIntegration$rootViewsSpy$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final RootViewsSpy invoke() {
                return android.support.v4.media.session.a.z();
            }
        });
        this.lazyReplayExecutor = LazyKt.lazy(new Function0<ReplayExecutorService>() { // from class: io.sentry.android.replay.ReplayIntegration$lazyReplayExecutor$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ReplayExecutorService invoke() {
                SentryOptions sentryOptions;
                ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ReplayIntegration.ReplayExecutorServiceThreadFactory());
                Intrinsics.checkNotNull(newSingleThreadScheduledExecutor);
                sentryOptions = ReplayIntegration.this.options;
                if (sentryOptions != null) {
                    return new ReplayExecutorService(newSingleThreadScheduledExecutor, sentryOptions);
                }
                Intrinsics.k("options");
                throw null;
            }
        });
        this.lazyPersistingExecutor = LazyKt.lazy(new Function0<ReplayExecutorService>() { // from class: io.sentry.android.replay.ReplayIntegration$lazyPersistingExecutor$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ReplayExecutorService invoke() {
                SentryOptions sentryOptions;
                ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ReplayIntegration.ReplayPersistingExecutorServiceThreadFactory());
                Intrinsics.checkNotNull(newSingleThreadScheduledExecutor);
                sentryOptions = ReplayIntegration.this.options;
                if (sentryOptions != null) {
                    return new ReplayExecutorService(newSingleThreadScheduledExecutor, sentryOptions);
                }
                Intrinsics.k("options");
                throw null;
            }
        });
        this.isEnabled = new AtomicBoolean(false);
        this.replayBreadcrumbConverter = C3852e0.f49083a;
        this.mainLooperHandler = new MainLooperHandler();
        this.state = new AtomicReference<>(new ReplayState(0L, null, null, null, 15, null));
    }

    public /* synthetic */ ReplayIntegration(Context context, ICurrentDateProvider iCurrentDateProvider, Function0 function0, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, iCurrentDateProvider, (i10 & 4) != 0 ? null : function0, (i10 & 8) != 0 ? null : function1);
    }

    public /* synthetic */ ReplayIntegration(Context context, ICurrentDateProvider iCurrentDateProvider, Function0 function0, Function1 function1, Function1 function12, MainLooperHandler mainLooperHandler, Function0 function02, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, iCurrentDateProvider, function0, function1, (i10 & 16) != 0 ? null : function12, (i10 & 32) != 0 ? null : mainLooperHandler, (i10 & 64) != 0 ? null : function02);
    }
}

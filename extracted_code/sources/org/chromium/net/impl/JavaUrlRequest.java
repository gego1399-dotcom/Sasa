package org.chromium.net.impl;

import A.B;
import Rh.C;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.TrafficStats;
import android.os.Process;
import android.os.Trace;
import android.util.Log;
import com.huawei.hms.flutter.map.constants.Param;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.WritableByteChannel;
import java.time.Duration;
import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.CronetException;
import org.chromium.net.ExperimentalUrlRequest;
import org.chromium.net.InlineExecutionProhibitedException;
import org.chromium.net.ThreadStatsUid;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;
import org.chromium.net.impl.CronetLogger;
import org.chromium.net.impl.JavaUrlRequestUtils;
import org.chromium.net.impl.VersionSafeCallbacks;

/* loaded from: classes4.dex */
final class JavaUrlRequest extends ExperimentalUrlRequest {
    private static final int DEFAULT_CHUNK_LENGTH = 8192;
    private static final String TAG = "JavaUrlRequest";
    private static final String USER_AGENT = "User-Agent";
    private static final String X_ANDROID = "X-Android";
    private static final String X_ANDROID_SELECTED_TRANSPORT = "X-Android-Selected-Transport";
    private final boolean mAllowDirectExecutor;
    private final AsyncUrlRequestCallback mCallbackAsync;
    private final int mCronetEngineId;
    private String mCurrentUrl;
    private HttpURLConnection mCurrentUrlConnection;
    private final JavaCronetEngine mEngine;
    private final Executor mExecutor;
    private boolean mFinalUserCallbackThrew;
    private final String mInitialMethod;
    private final CronetLogger mLogger;
    private final long mNetworkHandle;
    private int mNonfinalUserCallbackExceptionCount;
    private OutputStreamDataSink mOutputStreamDataSink;
    private String mPendingRedirectUrl;
    private int mReadCount;
    private ReadableByteChannel mResponseChannel;
    private final VersionSafeCallbacks.UploadDataProviderWrapper mUploadDataProvider;
    private final Executor mUploadExecutor;
    private UrlResponseInfoImpl mUrlResponseInfo;
    private final String mUserAgent;
    private final Map<String, String> mRequestHeaders = new TreeMap(String.CASE_INSENSITIVE_ORDER);
    private final List<String> mUrlChain = new ArrayList();
    private final AtomicInteger mState = new AtomicInteger(0);
    private final AtomicBoolean mUploadProviderClosed = new AtomicBoolean(false);
    private volatile int mAdditionalStatusDetails = -1;

    public final class AsyncUrlRequestCallback {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        final VersionSafeCallbacks.UrlRequestCallback mCallback;
        final Executor mFallbackExecutor;
        final Executor mUserExecutor;

        public AsyncUrlRequestCallback(UrlRequest.Callback callback, Executor executor) {
            this.mCallback = new VersionSafeCallbacks.UrlRequestCallback(callback);
            if (JavaUrlRequest.this.mAllowDirectExecutor) {
                this.mUserExecutor = executor;
                this.mFallbackExecutor = null;
            } else {
                this.mUserExecutor = new JavaUrlRequestUtils.DirectPreventingExecutor(executor);
                this.mFallbackExecutor = executor;
            }
        }

        private CronetLogger.CronetTrafficInfo buildCronetTrafficInfo() {
            Map<String, List<String>> map;
            String str;
            boolean z5;
            int i10;
            long estimateHeadersSizeInBytes;
            long j10;
            long estimateHeadersSizeInBytesList;
            CronetLogger.CronetTrafficInfo.RequestTerminalState requestTerminalState;
            if (JavaUrlRequest.this.mUrlResponseInfo != null) {
                map = JavaUrlRequest.this.mUrlResponseInfo.getAllHeaders();
                str = JavaUrlRequest.this.mUrlResponseInfo.getNegotiatedProtocol();
                int httpStatusCode = JavaUrlRequest.this.mUrlResponseInfo.getHttpStatusCode();
                z5 = JavaUrlRequest.this.mUrlResponseInfo.wasCached();
                i10 = httpStatusCode;
            } else {
                map = Collections.EMPTY_MAP;
                str = "";
                z5 = false;
                i10 = 0;
            }
            String str2 = str;
            long j11 = -1;
            long j12 = 0;
            if (z5) {
                estimateHeadersSizeInBytes = 0;
                j10 = 0;
            } else {
                estimateHeadersSizeInBytes = JavaUrlRequest.estimateHeadersSizeInBytes(JavaUrlRequest.this.mRequestHeaders);
                j10 = 0;
                j12 = -1;
            }
            if (z5) {
                j11 = j10;
                estimateHeadersSizeInBytesList = j11;
            } else {
                estimateHeadersSizeInBytesList = JavaUrlRequest.estimateHeadersSizeInBytesList(map);
                if (map.containsKey("Content-Length")) {
                    j11 = JavaUrlRequest.parseContentLengthString(map.get("Content-Length").get(0));
                }
            }
            Duration ofSeconds = Duration.ofSeconds(j10);
            Duration ofSeconds2 = Duration.ofSeconds(j10);
            int i11 = JavaUrlRequest.this.mState.get();
            if (i11 == 6) {
                requestTerminalState = CronetLogger.CronetTrafficInfo.RequestTerminalState.ERROR;
            } else if (i11 == 7) {
                requestTerminalState = CronetLogger.CronetTrafficInfo.RequestTerminalState.SUCCEEDED;
            } else {
                if (i11 != 8) {
                    throw new IllegalStateException(C.j(i11, "Internal Cronet error: attempted to report metrics but current state (", ") is not a done state!"));
                }
                requestTerminalState = CronetLogger.CronetTrafficInfo.RequestTerminalState.CANCELLED;
            }
            return new CronetLogger.CronetTrafficInfo(estimateHeadersSizeInBytes, j12, estimateHeadersSizeInBytesList, j11, i10, ofSeconds, ofSeconds2, str2, false, false, requestTerminalState, JavaUrlRequest.this.mNonfinalUserCallbackExceptionCount, JavaUrlRequest.this.mReadCount, JavaUrlRequest.this.mOutputStreamDataSink != null ? JavaUrlRequest.this.mOutputStreamDataSink.getReadCount() : 0, false, JavaUrlRequest.this.mFinalUserCallbackThrew, Process.myUid(), 0, 0, 0, CronetLogger.CronetTrafficInfo.RequestFailureReason.UNKNOWN, false, ImplVersion.getCronetVersion(), CronetLogger.CronetSource.CRONET_SOURCE_FALLBACK, -1L, -1L, -1L, -1L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void lambda$executeOnFallbackExecutor$9(String str, Runnable runnable) {
            Yl.a.b("Cronet JavaUrlRequest.AsyncUrlRequestCallback#executeOnFallbackExecutor  " + str + " running callback");
            try {
                runnable.run();
                Trace.endSection();
            } catch (Throwable th2) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void lambda$executeOnUserExecutor$8(String str, Runnable runnable) {
            Yl.a.b("Cronet JavaUrlRequest.AsyncUrlRequestCallback#executeOnUserExecutor " + str + " running callback");
            try {
                runnable.run();
                Trace.endSection();
            } catch (Throwable th2) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$maybeReportMetrics$4() {
            try {
                JavaUrlRequest.this.mLogger.logCronetTrafficInfo(JavaUrlRequest.this.mCronetEngineId, buildCronetTrafficInfo());
            } catch (RuntimeException unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCanceled$5(UrlResponseInfo urlResponseInfo) {
            try {
                this.mCallback.onCanceled(JavaUrlRequest.this, urlResponseInfo);
            } catch (Exception e10) {
                JavaUrlRequest.this.onFinalCallbackException("onCanceled", e10);
            }
            maybeReportMetrics();
            JavaUrlRequest.this.mEngine.decrementActiveRequestCount();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFailed$7(UrlResponseInfo urlResponseInfo, CronetException cronetException) {
            try {
                this.mCallback.onFailed(JavaUrlRequest.this, urlResponseInfo, cronetException);
            } catch (Exception e10) {
                JavaUrlRequest.this.onFinalCallbackException("onFailed", e10);
            }
            maybeReportMetrics();
            JavaUrlRequest.this.mEngine.decrementActiveRequestCount();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReadCompleted$3(UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) throws Exception {
            if (JavaUrlRequest.this.mState.compareAndSet(5, 4)) {
                this.mCallback.onReadCompleted(JavaUrlRequest.this, urlResponseInfo, byteBuffer);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRedirectReceived$1(UrlResponseInfo urlResponseInfo, String str) throws Exception {
            this.mCallback.onRedirectReceived(JavaUrlRequest.this, urlResponseInfo, str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onResponseStarted$2() throws Exception {
            if (JavaUrlRequest.this.mState.compareAndSet(1, 4)) {
                VersionSafeCallbacks.UrlRequestCallback urlRequestCallback = this.mCallback;
                JavaUrlRequest javaUrlRequest = JavaUrlRequest.this;
                urlRequestCallback.onResponseStarted(javaUrlRequest, javaUrlRequest.mUrlResponseInfo);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSucceeded$6(UrlResponseInfo urlResponseInfo) {
            try {
                this.mCallback.onSucceeded(JavaUrlRequest.this, urlResponseInfo);
            } catch (Exception e10) {
                JavaUrlRequest.this.onFinalCallbackException("onSucceded", e10);
            }
            maybeReportMetrics();
            JavaUrlRequest.this.mEngine.decrementActiveRequestCount();
        }

        private void maybeReportMetrics() {
            JavaUrlRequest.this.executeOnExecutor(new q(0, this), "maybeReportMetrics");
        }

        public void execute(JavaUrlRequestUtils.CheckedRunnable checkedRunnable, String str) {
            try {
                executeOnUserExecutor(JavaUrlRequest.this.userErrorSetting(checkedRunnable), str);
            } catch (RejectedExecutionException e10) {
                JavaUrlRequest.this.enterErrorState(new CronetExceptionImpl("Exception posting task to executor", e10));
            }
        }

        public void executeOnFallbackExecutor(Runnable runnable, String str) {
            Yl.a.b("Cronet JavaUrlRequest.AsyncUrlRequestCallback#executeOnFallbackExecutor " + str);
            try {
                this.mFallbackExecutor.execute(new m(str, runnable, 1));
                Trace.endSection();
            } catch (Throwable th2) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        public void executeOnUserExecutor(Runnable runnable, String str) {
            Yl.a.b("Cronet JavaUrlRequest.AsyncUrlRequestCallback#executeOnUserExecutor " + str);
            try {
                this.mUserExecutor.execute(new m(str, runnable, 2));
                Trace.endSection();
            } catch (Throwable th2) {
                try {
                    Trace.endSection();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }

        public void onCanceled(UrlResponseInfo urlResponseInfo) {
            JavaUrlRequest.this.closeResponseChannel();
            executeOnUserExecutor(new n(this, urlResponseInfo, 1), "onCanceled");
        }

        public void onFailed(UrlResponseInfo urlResponseInfo, CronetException cronetException) {
            JavaUrlRequest.this.closeResponseChannel();
            l lVar = new l(this, urlResponseInfo, cronetException);
            try {
                executeOnUserExecutor(lVar, "onFailed");
            } catch (InlineExecutionProhibitedException unused) {
                if (this.mFallbackExecutor != null) {
                    executeOnFallbackExecutor(lVar, "onFailed");
                }
            }
        }

        public void onReadCompleted(UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
            execute(new c(this, urlResponseInfo, byteBuffer, 2), "onReadCompleted");
        }

        public void onRedirectReceived(UrlResponseInfo urlResponseInfo, String str) {
            execute(new c(this, urlResponseInfo, str, 3), "onRedirectReceived");
        }

        public void onResponseStarted() {
            execute(new o(0, this), "onResponseStarted");
        }

        public void onSucceeded(UrlResponseInfo urlResponseInfo) {
            executeOnUserExecutor(new n(this, urlResponseInfo, 0), "onSucceeded");
        }

        public void sendStatus(final VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener, final int i10) {
            executeOnUserExecutor(new Runnable() { // from class: org.chromium.net.impl.p
                @Override // java.lang.Runnable
                public final void run() {
                    VersionSafeCallbacks.UrlRequestStatusListener.this.onStatus(i10);
                }
            }, "sendStatus");
        }
    }

    public final class OutputStreamDataSink extends JavaUploadDataSinkBase {
        private WritableByteChannel mOutputChannel;
        private final AtomicBoolean mOutputChannelClosed;
        private final HttpURLConnection mUrlConnection;
        private OutputStream mUrlConnectionOutputStream;

        public OutputStreamDataSink(Executor executor, Executor executor2, HttpURLConnection httpURLConnection, VersionSafeCallbacks.UploadDataProviderWrapper uploadDataProviderWrapper) {
            super(executor, executor2, uploadDataProviderWrapper);
            this.mOutputChannelClosed = new AtomicBoolean(false);
            this.mUrlConnection = httpURLConnection;
        }

        public void closeOutputChannel() throws IOException {
            if (this.mOutputChannel == null || !this.mOutputChannelClosed.compareAndSet(false, true)) {
                return;
            }
            this.mOutputChannel.close();
        }

        @Override // org.chromium.net.impl.JavaUploadDataSinkBase
        public void finish() throws IOException {
            closeOutputChannel();
            JavaUrlRequest.this.fireGetHeaders();
        }

        @Override // org.chromium.net.impl.JavaUploadDataSinkBase
        public Runnable getErrorSettingRunnable(JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
            return JavaUrlRequest.this.errorSetting(checkedRunnable);
        }

        @Override // org.chromium.net.impl.JavaUploadDataSinkBase
        public Runnable getUploadErrorSettingRunnable(JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
            return JavaUrlRequest.this.uploadErrorSetting(checkedRunnable);
        }

        @Override // org.chromium.net.impl.JavaUploadDataSinkBase
        public void initializeRead() throws IOException {
            if (this.mOutputChannel == null) {
                JavaUrlRequest.this.mAdditionalStatusDetails = 10;
                this.mUrlConnection.setDoOutput(true);
                this.mUrlConnection.connect();
                JavaUrlRequest.this.mAdditionalStatusDetails = 12;
                OutputStream outputStream = this.mUrlConnection.getOutputStream();
                this.mUrlConnectionOutputStream = outputStream;
                this.mOutputChannel = Channels.newChannel(outputStream);
            }
        }

        @Override // org.chromium.net.impl.JavaUploadDataSinkBase
        public void initializeStart(long j10) {
            if (j10 > 0) {
                this.mUrlConnection.setFixedLengthStreamingMode(j10);
            } else {
                this.mUrlConnection.setChunkedStreamingMode(8192);
            }
        }

        @Override // org.chromium.net.impl.JavaUploadDataSinkBase
        public int processSuccessfulRead(ByteBuffer byteBuffer) throws IOException {
            int i10 = 0;
            while (byteBuffer.hasRemaining()) {
                i10 += this.mOutputChannel.write(byteBuffer);
            }
            this.mUrlConnectionOutputStream.flush();
            return i10;
        }

        @Override // org.chromium.net.impl.JavaUploadDataSinkBase
        public void processUploadError(Throwable th2) {
            JavaUrlRequest.this.enterUploadErrorState(th2);
        }
    }

    public static final class SerializingExecutor implements Executor {
        private boolean mRunning;
        private final Executor mUnderlyingExecutor;
        private final Runnable mRunTasks = new q(1, this);
        private final ArrayDeque<Runnable> mTaskQueue = new ArrayDeque<>();

        public SerializingExecutor(Executor executor) {
            this.mUnderlyingExecutor = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void runTasks() {
            synchronized (this.mTaskQueue) {
                try {
                    if (this.mRunning) {
                        return;
                    }
                    Runnable pollFirst = this.mTaskQueue.pollFirst();
                    this.mRunning = pollFirst != null;
                    while (pollFirst != null) {
                        try {
                            pollFirst.run();
                            synchronized (this.mTaskQueue) {
                                pollFirst = this.mTaskQueue.pollFirst();
                                this.mRunning = pollFirst != null;
                            }
                        } catch (Throwable th2) {
                            synchronized (this.mTaskQueue) {
                                this.mRunning = false;
                                try {
                                    this.mUnderlyingExecutor.execute(this.mRunTasks);
                                } catch (RejectedExecutionException unused) {
                                }
                                throw th2;
                            }
                        }
                    }
                } finally {
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            synchronized (this.mTaskQueue) {
                this.mTaskQueue.addLast(runnable);
                try {
                    this.mUnderlyingExecutor.execute(this.mRunTasks);
                } catch (RejectedExecutionException unused) {
                    this.mTaskQueue.removeLast();
                }
            }
        }
    }

    public JavaUrlRequest(JavaCronetEngine javaCronetEngine, UrlRequest.Callback callback, final Executor executor, Executor executor2, String str, String str2, boolean z5, boolean z6, int i10, final boolean z10, final int i11, long j10, String str3, ArrayList<Map.Entry<String, String>> arrayList, UploadDataProvider uploadDataProvider, Executor executor3) {
        Executor executor4;
        Yl.a.b("Cronet JavaUrlRequest#JavaUrlRequest");
        try {
            Objects.requireNonNull(str, "URL is required");
            Objects.requireNonNull(callback, "Listener is required");
            Objects.requireNonNull(executor, "Executor is required");
            Objects.requireNonNull(executor2, "userExecutor is required");
            this.mAllowDirectExecutor = z5;
            this.mCallbackAsync = new AsyncUrlRequestCallback(callback, executor2);
            final int threadStatsTag = z6 ? i10 : TrafficStats.getThreadStatsTag();
            this.mExecutor = new SerializingExecutor(new Executor() { // from class: org.chromium.net.impl.i
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    JavaUrlRequest.lambda$new$1(executor, threadStatsTag, z10, i11, runnable);
                }
            });
            this.mEngine = javaCronetEngine;
            this.mCronetEngineId = javaCronetEngine.getCronetEngineId();
            this.mLogger = javaCronetEngine.getCronetLogger();
            this.mCurrentUrl = str;
            this.mUserAgent = str2;
            this.mNetworkHandle = j10;
            this.mInitialMethod = checkedHttpMethod(str3);
            setHeaders(arrayList);
            this.mUploadDataProvider = checkedUploadDataProvider(uploadDataProvider);
            if (executor3 != null && !z5) {
                executor4 = new JavaUrlRequestUtils.DirectPreventingExecutor(executor3);
                this.mUploadExecutor = executor4;
                Trace.endSection();
            }
            executor4 = executor3;
            this.mUploadExecutor = executor4;
            Trace.endSection();
        } finally {
        }
    }

    private static String checkedHttpMethod(String str) {
        Objects.requireNonNull(str, "Method is required.");
        if ("OPTIONS".equalsIgnoreCase(str) || "GET".equalsIgnoreCase(str) || "HEAD".equalsIgnoreCase(str) || "POST".equalsIgnoreCase(str) || "PUT".equalsIgnoreCase(str) || "DELETE".equalsIgnoreCase(str) || "TRACE".equalsIgnoreCase(str) || "PATCH".equalsIgnoreCase(str)) {
            return str;
        }
        throw new IllegalArgumentException("Invalid http method ".concat(str));
    }

    private VersionSafeCallbacks.UploadDataProviderWrapper checkedUploadDataProvider(UploadDataProvider uploadDataProvider) {
        if (uploadDataProvider == null) {
            return null;
        }
        if (this.mRequestHeaders.containsKey("Content-Type")) {
            return new VersionSafeCallbacks.UploadDataProviderWrapper(uploadDataProvider);
        }
        throw new IllegalArgumentException("Requests with upload data must have a Content-Type.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeResponseChannel() {
        executeOnExecutor(new g(this, 2), "closeResponseChannel");
    }

    private void enterCronetErrorState(Throwable th2) {
        enterErrorState(new CronetExceptionImpl("System error", th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterErrorState(CronetException cronetException) {
        if (setTerminalState(6)) {
            fireDisconnect();
            fireCloseUploadDataProvider();
            this.mCallbackAsync.onFailed(this.mUrlResponseInfo, cronetException);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterUploadErrorState(Throwable th2) {
        enterErrorState(new CallbackExceptionImpl("Exception received from UploadDataProvider", th2));
    }

    private void enterUserErrorState(Throwable th2) {
        executeOnExecutor(new g(this, 3), "enterUserErrorState");
        enterErrorState(new CallbackExceptionImpl("Exception received from UrlRequest.Callback", th2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable errorSetting(JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
        return new h(this, checkedRunnable, 0);
    }

    public static long estimateHeadersSizeInBytes(Map<String, String> map) {
        long j10 = 0;
        if (map == null) {
            return 0L;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                j10 += r3.length();
            }
            if (entry.getValue() != null) {
                j10 += r2.length();
            }
        }
        return j10;
    }

    public static long estimateHeadersSizeInBytesList(Map<String, List<String>> map) {
        long j10 = 0;
        if (map == null) {
            return 0L;
        }
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                j10 += r3.length();
            }
            if (entry.getValue() != null) {
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    if (it.next() != null) {
                        j10 += r3.length();
                    }
                }
            }
        }
        return j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeOnExecutor(Runnable runnable, String str) {
        Yl.a.b("Cronet JavaUrlRequest#executeOnExecutor " + str);
        try {
            this.mExecutor.execute(new m(str, runnable, 0));
            Trace.endSection();
        } catch (Throwable th2) {
            try {
                Trace.endSection();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private void fireCloseUploadDataProvider() {
        if (this.mUploadDataProvider == null || !this.mUploadProviderClosed.compareAndSet(false, true)) {
            return;
        }
        try {
            Executor executor = this.mUploadExecutor;
            VersionSafeCallbacks.UploadDataProviderWrapper uploadDataProviderWrapper = this.mUploadDataProvider;
            Objects.requireNonNull(uploadDataProviderWrapper);
            executor.execute(uploadErrorSetting(new o(1, uploadDataProviderWrapper)));
        } catch (RejectedExecutionException e10) {
            Log.e(TAG, "Exception when closing uploadDataProvider", e10);
        }
    }

    private void fireDisconnect() {
        executeOnExecutor(new g(this, 0), "fireDisconnect");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireGetHeaders() {
        this.mAdditionalStatusDetails = 13;
        executeOnExecutor(errorSetting(new k(this, 1)), "fireGetHeaders");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fireOpenConnection() {
        executeOnExecutor(errorSetting(new k(this, 0)), "fireOpenConnection");
    }

    private void fireRedirectReceived(String str, UrlResponseInfo urlResponseInfo) {
        transitionStates(1, 2, new l(0, this, urlResponseInfo, str));
    }

    private Network getNetworkFromHandle(long j10) {
        for (Network network : ((ConnectivityManager) this.mEngine.getContext().getSystemService("connectivity")).getAllNetworks()) {
            if (network.getNetworkHandle() == j10) {
                return network;
            }
        }
        return null;
    }

    private static boolean isValidHeaderName(String str) {
        int i10;
        for (0; i10 < str.length(); i10 + 1) {
            char charAt = str.charAt(i10);
            if (charAt != ',' && charAt != '/' && charAt != '{' && charAt != '}') {
                switch (charAt) {
                    case '\'':
                    case '(':
                    case ')':
                        break;
                    default:
                        switch (charAt) {
                            case ':':
                            case ';':
                            case '<':
                            case '=':
                            case '>':
                            case '?':
                            case '@':
                                break;
                            default:
                                switch (charAt) {
                                    case '[':
                                    case '\\':
                                    case ']':
                                        break;
                                    default:
                                        i10 = (Character.isISOControl(charAt) || Character.isWhitespace(charAt)) ? 0 : i10 + 1;
                                        break;
                                }
                        }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$closeResponseChannel$14() {
        ReadableByteChannel readableByteChannel = this.mResponseChannel;
        if (readableByteChannel != null) {
            try {
                readableByteChannel.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            this.mResponseChannel = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enterUserErrorState$3() {
        this.mNonfinalUserCallbackExceptionCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$errorSetting$8(JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
        try {
            checkedRunnable.mo79run();
        } catch (Throwable th2) {
            enterCronetErrorState(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$executeOnExecutor$15(String str, Runnable runnable) {
        Yl.a.b("Cronet JavaUrlRequest#executeOnExecutor " + str + " running callback");
        try {
            runnable.run();
            Trace.endSection();
        } catch (Throwable th2) {
            try {
                Trace.endSection();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fireDisconnect$13() {
        OutputStreamDataSink outputStreamDataSink = this.mOutputStreamDataSink;
        if (outputStreamDataSink != null) {
            try {
                outputStreamDataSink.closeOutputChannel();
            } catch (IOException e10) {
                Log.e(TAG, "Exception when closing OutputChannel", e10);
            }
        }
        HttpURLConnection httpURLConnection = this.mCurrentUrlConnection;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            this.mCurrentUrlConnection = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fireGetHeaders$4() throws Exception {
        List<String> list;
        if (this.mCurrentUrlConnection == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = "http/1.1";
        int i10 = 0;
        while (true) {
            String headerFieldKey = this.mCurrentUrlConnection.getHeaderFieldKey(i10);
            if (headerFieldKey == null) {
                break;
            }
            if (X_ANDROID_SELECTED_TRANSPORT.equalsIgnoreCase(headerFieldKey)) {
                str = this.mCurrentUrlConnection.getHeaderField(i10);
            }
            if (!headerFieldKey.startsWith(X_ANDROID)) {
                arrayList.add(new AbstractMap.SimpleEntry(headerFieldKey, this.mCurrentUrlConnection.getHeaderField(i10)));
            }
            i10++;
        }
        int responseCode = this.mCurrentUrlConnection.getResponseCode();
        UrlResponseInfoImpl urlResponseInfoImpl = new UrlResponseInfoImpl(new ArrayList(this.mUrlChain), responseCode, this.mCurrentUrlConnection.getResponseMessage(), Collections.unmodifiableList(arrayList), false, str, "", 0L);
        if (responseCode >= 300 && responseCode < 400 && (list = urlResponseInfoImpl.getAllHeaders().get(Param.LOCATION)) != null) {
            fireRedirectReceived(list.get(0), urlResponseInfoImpl);
            return;
        }
        this.mUrlResponseInfo = urlResponseInfoImpl;
        fireCloseUploadDataProvider();
        if (responseCode < 400) {
            this.mResponseChannel = InputStreamChannel.wrap(this.mCurrentUrlConnection.getInputStream());
            this.mCallbackAsync.onResponseStarted();
        } else {
            InputStream errorStream = this.mCurrentUrlConnection.getErrorStream();
            this.mResponseChannel = errorStream == null ? null : InputStreamChannel.wrap(errorStream);
            this.mCallbackAsync.onResponseStarted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fireOpenConnection$7() throws Exception {
        if (this.mState.get() == 8) {
            return;
        }
        URL url = new URL(this.mCurrentUrl);
        HttpURLConnection httpURLConnection = this.mCurrentUrlConnection;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            this.mCurrentUrlConnection = null;
        }
        long j10 = this.mNetworkHandle;
        if (j10 == -1) {
            this.mCurrentUrlConnection = (HttpURLConnection) url.openConnection();
        } else {
            Network networkFromHandle = getNetworkFromHandle(j10);
            if (networkFromHandle == null) {
                throw new NetworkExceptionImpl("Network bound to request not found", 9, -4);
            }
            this.mCurrentUrlConnection = (HttpURLConnection) networkFromHandle.openConnection(url);
        }
        this.mCurrentUrlConnection.setInstanceFollowRedirects(false);
        if (!this.mRequestHeaders.containsKey(USER_AGENT)) {
            this.mRequestHeaders.put(USER_AGENT, this.mUserAgent);
        }
        for (Map.Entry<String, String> entry : this.mRequestHeaders.entrySet()) {
            this.mCurrentUrlConnection.setRequestProperty(entry.getKey(), entry.getValue());
        }
        this.mCurrentUrlConnection.setRequestMethod(this.mInitialMethod);
        VersionSafeCallbacks.UploadDataProviderWrapper uploadDataProviderWrapper = this.mUploadDataProvider;
        if (uploadDataProviderWrapper != null) {
            OutputStreamDataSink outputStreamDataSink = new OutputStreamDataSink(this.mUploadExecutor, this.mExecutor, this.mCurrentUrlConnection, uploadDataProviderWrapper);
            this.mOutputStreamDataSink = outputStreamDataSink;
            outputStreamDataSink.start(this.mUrlChain.size() == 1);
        } else {
            this.mAdditionalStatusDetails = 10;
            this.mCurrentUrlConnection.connect();
            fireGetHeaders();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fireRedirectReceived$5(UrlResponseInfo urlResponseInfo) {
        this.mCallbackAsync.onRedirectReceived(urlResponseInfo, this.mPendingRedirectUrl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$fireRedirectReceived$6(String str, UrlResponseInfo urlResponseInfo) {
        String uri = URI.create(this.mCurrentUrl).resolve(str).toString();
        this.mPendingRedirectUrl = uri;
        this.mUrlChain.add(uri);
        transitionStates(2, 3, new a(1, this, urlResponseInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$0(int i10, boolean z5, int i11, Runnable runnable) {
        int threadStatsTag = TrafficStats.getThreadStatsTag();
        TrafficStats.setThreadStatsTag(i10);
        if (z5) {
            ThreadStatsUid.set(i11);
        }
        try {
            runnable.run();
        } finally {
            if (z5) {
                ThreadStatsUid.clear();
            }
            TrafficStats.setThreadStatsTag(threadStatsTag);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$new$1(Executor executor, final int i10, final boolean z5, final int i11, final Runnable runnable) {
        executor.execute(new Runnable() { // from class: org.chromium.net.impl.j
            @Override // java.lang.Runnable
            public final void run() {
                JavaUrlRequest.lambda$new$0(i10, z5, i11, runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$read$11(ByteBuffer byteBuffer) throws Exception {
        int i10;
        ReadableByteChannel readableByteChannel = this.mResponseChannel;
        if (readableByteChannel != null) {
            this.mReadCount++;
            i10 = readableByteChannel.read(byteBuffer);
        } else {
            i10 = -1;
        }
        processReadResult(i10, byteBuffer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$read$12(JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
        executeOnExecutor(errorSetting(checkedRunnable), "read");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$2() {
        this.mUrlChain.add(this.mCurrentUrl);
        fireOpenConnection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$uploadErrorSetting$10(JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
        try {
            checkedRunnable.mo79run();
        } catch (Throwable th2) {
            enterUploadErrorState(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$userErrorSetting$9(JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
        try {
            checkedRunnable.mo79run();
        } catch (Throwable th2) {
            enterUserErrorState(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onFinalCallbackException(String str, Exception exc) {
        Log.e(TAG, "Exception in " + str + " method", exc);
        this.mFinalUserCallbackThrew = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long parseContentLengthString(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    private void processReadResult(int i10, ByteBuffer byteBuffer) throws IOException {
        if (i10 != -1) {
            this.mCallbackAsync.onReadCompleted(this.mUrlResponseInfo, byteBuffer);
            return;
        }
        ReadableByteChannel readableByteChannel = this.mResponseChannel;
        if (readableByteChannel != null) {
            readableByteChannel.close();
        }
        if (this.mState.compareAndSet(5, 7)) {
            fireDisconnect();
            this.mCallbackAsync.onSucceeded(this.mUrlResponseInfo);
        }
    }

    private void setHeaders(ArrayList<Map.Entry<String, String>> arrayList) {
        Iterator<Map.Entry<String, String>> it = arrayList.iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            if (!isValidHeaderName(next.getKey()) || next.getValue().contains("\r\n")) {
                throw new IllegalArgumentException(C.p("Invalid header with headername: ", next.getKey()));
            }
            this.mRequestHeaders.put(next.getKey(), next.getValue());
        }
    }

    private boolean setTerminalState(int i10) {
        int i11;
        do {
            i11 = this.mState.get();
            if (i11 == 0) {
                throw new IllegalStateException("Can't enter error state before start");
            }
            if (i11 == 6 || i11 == 7 || i11 == 8) {
                return false;
            }
        } while (!this.mState.compareAndSet(i11, i10));
        return true;
    }

    private void transitionStates(int i10, int i11, Runnable runnable) {
        if (!this.mState.compareAndSet(i10, i11)) {
            int i12 = this.mState.get();
            if (i12 != 8 && i12 != 6) {
                throw new IllegalStateException(B.B("Invalid state transition - expected ", JavaUrlRequestUtils.stateToString(i10), " but was ", JavaUrlRequestUtils.stateToString(i12)));
            }
            return;
        }
        Yl.a.b("Cronet JavaUrlRequest#transitionStates " + JavaUrlRequestUtils.stateToString(i10) + " -> " + JavaUrlRequestUtils.stateToString(i11));
        try {
            runnable.run();
            Trace.endSection();
        } catch (Throwable th2) {
            try {
                Trace.endSection();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable uploadErrorSetting(JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
        return new h(this, checkedRunnable, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Runnable userErrorSetting(JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
        return new h(this, checkedRunnable, 2);
    }

    @Override // org.chromium.net.UrlRequest
    public void cancel() {
        int andSet = this.mState.getAndSet(8);
        if (andSet == 1 || andSet == 2 || andSet == 3 || andSet == 4 || andSet == 5) {
            fireDisconnect();
            fireCloseUploadDataProvider();
            this.mCallbackAsync.onCanceled(this.mUrlResponseInfo);
        }
    }

    @Override // org.chromium.net.UrlRequest
    public void followRedirect() {
        transitionStates(3, 1, new Runnable() { // from class: org.chromium.net.impl.JavaUrlRequest.1
            @Override // java.lang.Runnable
            public void run() {
                JavaUrlRequest javaUrlRequest = JavaUrlRequest.this;
                javaUrlRequest.mCurrentUrl = javaUrlRequest.mPendingRedirectUrl;
                JavaUrlRequest.this.mPendingRedirectUrl = null;
                JavaUrlRequest.this.fireOpenConnection();
            }
        });
    }

    @Override // org.chromium.net.UrlRequest
    public void getStatus(UrlRequest.StatusListener statusListener) {
        int i10 = this.mState.get();
        int i11 = this.mAdditionalStatusDetails;
        switch (i10) {
            case 0:
            case 6:
            case 7:
            case 8:
                i11 = -1;
                break;
            case 1:
                break;
            case 2:
            case 3:
            case 4:
                i11 = 0;
                break;
            case 5:
                i11 = 14;
                break;
            default:
                throw new IllegalStateException(j0.f.f(i10, "Switch is exhaustive: "));
        }
        this.mCallbackAsync.sendStatus(new VersionSafeCallbacks.UrlRequestStatusListener(statusListener), i11);
    }

    @Override // org.chromium.net.UrlRequest
    public boolean isDone() {
        int i10 = this.mState.get();
        return i10 == 7 || i10 == 6 || i10 == 8;
    }

    @Override // org.chromium.net.UrlRequest
    public void read(ByteBuffer byteBuffer) {
        Preconditions.checkDirect(byteBuffer);
        Preconditions.checkHasRemaining(byteBuffer);
        int i10 = 2;
        transitionStates(4, 5, new a(i10, this, new b(i10, this, byteBuffer)));
    }

    @Override // org.chromium.net.UrlRequest
    public void start() {
        this.mAdditionalStatusDetails = 10;
        this.mEngine.incrementActiveRequestCount();
        transitionStates(0, 1, new g(this, 1));
    }
}

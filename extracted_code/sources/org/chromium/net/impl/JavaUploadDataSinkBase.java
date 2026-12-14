package org.chromium.net.impl;

import android.os.Trace;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;
import org.chromium.net.impl.JavaUrlRequestUtils;
import org.chromium.net.impl.VersionSafeCallbacks;

/* loaded from: classes4.dex */
public abstract class JavaUploadDataSinkBase extends UploadDataSink {
    public static final int DEFAULT_UPLOAD_BUFFER_SIZE = 8192;
    private ByteBuffer mBuffer;
    private final Executor mExecutor;
    private int mReadCount;
    private final AtomicInteger mSinkState = new AtomicInteger(3);
    private long mTotalBytes;
    private final VersionSafeCallbacks.UploadDataProviderWrapper mUploadProvider;
    private final Executor mUserUploadExecutor;
    private long mWrittenBytes;

    @Retention(RetentionPolicy.SOURCE)
    public @interface SinkState {
        public static final int AWAITING_READ_RESULT = 0;
        public static final int AWAITING_REWIND_RESULT = 1;
        public static final int NOT_STARTED = 3;
        public static final int UPLOADING = 2;
    }

    public JavaUploadDataSinkBase(final Executor executor, Executor executor2, UploadDataProvider uploadDataProvider) {
        this.mUserUploadExecutor = new Executor(this) { // from class: org.chromium.net.impl.JavaUploadDataSinkBase.1
            final /* synthetic */ JavaUploadDataSinkBase this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RejectedExecutionException e10) {
                    this.this$0.processUploadError(e10);
                }
            }
        };
        this.mExecutor = executor2;
        this.mUploadProvider = new VersionSafeCallbacks.UploadDataProviderWrapper(uploadDataProvider);
    }

    private void executeOnExecutor(Runnable runnable, String str) {
        Yl.a.b("JavaUploadDataSinkBase#executeOnExecutor " + str);
        try {
            this.mExecutor.execute(new m(str, runnable, 3));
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

    private void executeOnUploadExecutor(JavaUrlRequestUtils.CheckedRunnable checkedRunnable, String str) {
        try {
            Yl.a.b("Cronet JavaUploadDataSinkBase#executeOnUploadExecutor " + str);
            try {
                this.mUserUploadExecutor.execute(new l(2, this, checkedRunnable, str));
                Trace.endSection();
            } finally {
            }
        } catch (RejectedExecutionException e10) {
            processUploadError(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$executeOnExecutor$4(String str, Runnable runnable) {
        Yl.a.b("JavaUploadDataSinkBase#executeOnExecutor " + str + " running callback");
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
    public void lambda$executeOnUploadExecutor$5(String str, JavaUrlRequestUtils.CheckedRunnable checkedRunnable) {
        Yl.a.b("Cronet JavaUploadDataSinkBase#executeOnUploadExecutor " + str + " running callback");
        try {
            getUploadErrorSettingRunnable(checkedRunnable).run();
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
    public /* synthetic */ void lambda$onReadSucceeded$0(boolean z5) throws Exception {
        long j10 = this.mTotalBytes;
        if (j10 != -1 && j10 - this.mWrittenBytes < this.mBuffer.remaining()) {
            processUploadError(new IllegalArgumentException(String.format(Locale.getDefault(), "Read upload data length %d exceeds expected length %d", Long.valueOf(this.mWrittenBytes + this.mBuffer.remaining()), Long.valueOf(this.mTotalBytes))));
            return;
        }
        if (this.mBuffer.remaining() == 0 && !z5) {
            processUploadError(new IllegalStateException("Bytes read can't be zero except for last chunk!"));
            return;
        }
        long processSuccessfulRead = this.mWrittenBytes + processSuccessfulRead(this.mBuffer);
        this.mWrittenBytes = processSuccessfulRead;
        long j11 = this.mTotalBytes;
        if (processSuccessfulRead < j11 || (j11 == -1 && !z5)) {
            this.mSinkState.set(0);
            readFromProvider();
        } else if (j11 == -1) {
            finish();
        } else if (j11 == processSuccessfulRead) {
            finish();
        } else {
            processUploadError(new IllegalArgumentException(String.format(Locale.getDefault(), "Read upload data length %d exceeds expected length %d", Long.valueOf(this.mWrittenBytes), Long.valueOf(this.mTotalBytes))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readFromProvider$2() {
        this.mReadCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readFromProvider$3() throws Exception {
        this.mUploadProvider.read(this, this.mBuffer);
        this.mExecutor.execute(new q(2, this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$start$6(boolean z5) throws Exception {
        long length = this.mUploadProvider.getLength();
        this.mTotalBytes = length;
        if (length == 0) {
            finish();
            return;
        }
        if (length <= 0 || length >= 8192) {
            this.mBuffer = ByteBuffer.allocateDirect(DEFAULT_UPLOAD_BUFFER_SIZE);
        } else {
            this.mBuffer = ByteBuffer.allocateDirect(((int) length) + 1);
        }
        initializeStart(this.mTotalBytes);
        if (z5) {
            startRead();
        } else {
            this.mSinkState.set(1);
            this.mUploadProvider.rewind(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startRead$1() throws Exception {
        initializeRead();
        this.mSinkState.set(0);
        readFromProvider();
    }

    private void readFromProvider() {
        executeOnUploadExecutor(new f(this, 0), "readFromProvider");
    }

    private void startRead() {
        executeOnExecutor(getErrorSettingRunnable(new f(this, 1)), "startRead");
    }

    public abstract void finish() throws IOException;

    public abstract Runnable getErrorSettingRunnable(JavaUrlRequestUtils.CheckedRunnable checkedRunnable);

    public int getReadCount() {
        return this.mReadCount;
    }

    public abstract Runnable getUploadErrorSettingRunnable(JavaUrlRequestUtils.CheckedRunnable checkedRunnable);

    public abstract void initializeRead() throws IOException;

    public abstract void initializeStart(long j10);

    @Override // org.chromium.net.UploadDataSink
    public void onReadError(Exception exc) {
        processUploadError(exc);
    }

    @Override // org.chromium.net.UploadDataSink
    public void onReadSucceeded(boolean z5) {
        if (!this.mSinkState.compareAndSet(0, 2)) {
            throw new IllegalStateException(j0.f.f(this.mSinkState.get(), "onReadSucceeded() called when not awaiting a read result; in state: "));
        }
        executeOnExecutor(getErrorSettingRunnable(new e(this, z5, 1)), "onReadSucceeded");
    }

    @Override // org.chromium.net.UploadDataSink
    public void onRewindError(Exception exc) {
        processUploadError(exc);
    }

    @Override // org.chromium.net.UploadDataSink
    public void onRewindSucceeded() {
        if (!this.mSinkState.compareAndSet(1, 2)) {
            throw new IllegalStateException(j0.f.f(this.mSinkState.get(), "onRewindSucceeded() called when not awaiting a rewind; in state: "));
        }
        startRead();
    }

    public abstract int processSuccessfulRead(ByteBuffer byteBuffer) throws IOException;

    public abstract void processUploadError(Throwable th2);

    public void start(boolean z5) {
        executeOnUploadExecutor(new e(this, z5, 0), "start");
    }
}

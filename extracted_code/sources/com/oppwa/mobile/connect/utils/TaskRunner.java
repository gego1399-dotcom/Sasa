package com.oppwa.mobile.connect.utils;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes4.dex */
public class TaskRunner {

    /* renamed from: a, reason: collision with root package name */
    private final Handler f39951a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    private final Executor f39952b = Executors.newCachedThreadPool();

    public static class RunnableTask<T> implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f39953a;

        /* renamed from: b, reason: collision with root package name */
        private final BaseTask<T> f39954b;

        public RunnableTask(Handler handler, BaseTask<T> baseTask) {
            this.f39953a = handler;
            this.f39954b = baseTask;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f39953a.post(new RunnableTaskForHandler(this.f39954b, this.f39954b.call()));
            } catch (Exception e10) {
                this.f39954b.onError(e10);
            }
        }
    }

    public static class RunnableTaskForHandler<T> implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final BaseTask<T> f39955a;

        /* renamed from: b, reason: collision with root package name */
        private final T f39956b;

        public RunnableTaskForHandler(BaseTask<T> baseTask, T t9) {
            this.f39955a = baseTask;
            this.f39956b = t9;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f39955a.onPostExecute(this.f39956b);
        }
    }

    public <R> void executeAsync(BaseTask<R> baseTask) {
        try {
            this.f39952b.execute(new RunnableTask(this.f39951a, baseTask));
        } catch (Exception e10) {
            baseTask.onError(e10);
        }
    }
}

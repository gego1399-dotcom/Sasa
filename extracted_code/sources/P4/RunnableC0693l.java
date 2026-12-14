package P4;

import com.google.common.util.concurrent.ListenableFuture;
import dl.C3056n;
import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: P4.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC0693l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final ListenableFuture f12301a;

    /* renamed from: b, reason: collision with root package name */
    public final C3056n f12302b;

    public RunnableC0693l(ListenableFuture listenableFuture, C3056n c3056n) {
        this.f12301a = listenableFuture;
        this.f12302b = c3056n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        ListenableFuture listenableFuture = this.f12301a;
        boolean isCancelled = listenableFuture.isCancelled();
        C3056n c3056n = this.f12302b;
        if (isCancelled) {
            c3056n.a(null);
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            boolean z5 = false;
            while (true) {
                try {
                    obj = listenableFuture.get();
                    break;
                } catch (InterruptedException unused) {
                    z5 = true;
                } catch (Throwable th2) {
                    if (z5) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
            c3056n.resumeWith(Result.m66constructorimpl(obj));
        } catch (ExecutionException e10) {
            Result.Companion companion2 = Result.INSTANCE;
            Throwable cause = e10.getCause();
            Intrinsics.checkNotNull(cause);
            c3056n.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(cause)));
        }
    }
}

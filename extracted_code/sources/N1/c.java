package N1;

import android.os.OutcomeReceiver;
import dl.C3056n;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes3.dex */
public final class c extends AtomicBoolean implements OutcomeReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final C3056n f10486a;

    public c(C3056n c3056n) {
        super(false);
        this.f10486a = c3056n;
    }

    public final void onError(Throwable th2) {
        if (compareAndSet(false, true)) {
            Result.Companion companion = Result.INSTANCE;
            this.f10486a.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(th2)));
        }
    }

    public final void onResult(Object obj) {
        if (compareAndSet(false, true)) {
            this.f10486a.resumeWith(Result.m66constructorimpl(obj));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public final String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + ')';
    }
}

package T0;

import android.view.Choreographer;
import dl.C3056n;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class Y implements Choreographer.FrameCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3056n f15338a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f15339b;

    public Y(C3056n c3056n, Z z5, Function1 function1) {
        this.f15338a = c3056n;
        this.f15339b = function1;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        Object m66constructorimpl;
        Function1 function1 = this.f15339b;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(function1.invoke(Long.valueOf(j10)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        this.f15338a.resumeWith(m66constructorimpl);
    }
}

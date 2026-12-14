package Pi;

import androidx.recyclerview.widget.LinearLayoutManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class l implements Continuation, Cj.d {

    /* renamed from: a, reason: collision with root package name */
    public int f12476a = LinearLayoutManager.INVALID_OFFSET;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f12477b;

    public l(m mVar) {
        this.f12477b = mVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.coroutines.Continuation[]] */
    /* JADX WARN: Type inference failed for: r2v2 */
    @Override // Cj.d
    public final Cj.d getCallerFrame() {
        k kVar = k.f12475a;
        int i10 = this.f12476a;
        m mVar = this.f12477b;
        if (i10 == Integer.MIN_VALUE) {
            this.f12476a = mVar.f12482f;
        }
        int i11 = this.f12476a;
        if (i11 < 0) {
            this.f12476a = LinearLayoutManager.INVALID_OFFSET;
            kVar = null;
        } else {
            try {
                ?? r22 = mVar.f12481e[i11];
                if (r22 != 0) {
                    this.f12476a = i11 - 1;
                    kVar = r22;
                }
            } catch (Throwable unused) {
            }
        }
        if (kVar instanceof Cj.d) {
            return kVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final Aj.k getContext() {
        m mVar = this.f12477b;
        Continuation[] continuationArr = mVar.f12481e;
        int i10 = mVar.f12482f;
        Continuation continuation = continuationArr[i10];
        if (continuation != this && continuation != null) {
            return continuation.getContext();
        }
        int i11 = i10 - 1;
        while (i11 >= 0) {
            int i12 = i11 - 1;
            Continuation continuation2 = continuationArr[i11];
            if (continuation2 != this && continuation2 != null) {
                return continuation2.getContext();
            }
            i11 = i12;
        }
        throw new IllegalStateException("Not started");
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        boolean m72isFailureimpl = Result.m72isFailureimpl(obj);
        m mVar = this.f12477b;
        if (!m72isFailureimpl) {
            mVar.e(false);
            return;
        }
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj);
        Intrinsics.checkNotNull(m69exceptionOrNullimpl);
        mVar.f(Result.m66constructorimpl(ResultKt.createFailure(m69exceptionOrNullimpl)));
    }
}

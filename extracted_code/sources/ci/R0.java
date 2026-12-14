package ci;

import kotlin.Result;

/* loaded from: classes4.dex */
public final class R0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f23850a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f23851b;

    /* renamed from: c, reason: collision with root package name */
    public final Throwable f23852c;

    public R0(Object obj) {
        this.f23850a = obj;
        this.f23851b = Result.m72isFailureimpl(obj) ? null : obj;
        this.f23852c = Result.m69exceptionOrNullimpl(obj);
        Result.m73isSuccessimpl(obj);
        Result.m72isFailureimpl(obj);
    }
}

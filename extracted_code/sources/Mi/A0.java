package mi;

import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public final class A0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f51914a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f51915b;

    /* renamed from: c, reason: collision with root package name */
    public final Throwable f51916c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f51917d;

    public A0(Object obj) {
        this.f51914a = obj;
        this.f51915b = Result.m72isFailureimpl(obj) ? null : obj;
        this.f51916c = Result.m69exceptionOrNullimpl(obj);
        Result.m73isSuccessimpl(obj);
        this.f51917d = Result.m72isFailureimpl(obj);
    }

    public static final void a(Function1 function1, Object obj) {
        kotlin.jvm.internal.A.e(1, function1);
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(obj)));
    }
}

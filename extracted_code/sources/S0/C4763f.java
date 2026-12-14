package s0;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.D;
import kotlin.collections.o;
import kotlin.collections.q;
import kotlin.jvm.internal.Intrinsics;
import xj.C5218b;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"Ls0/f;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* renamed from: s0.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4763f extends RuntimeException {

    /* renamed from: a, reason: collision with root package name */
    public final List f54721a;

    public C4763f(List list) {
        this.f54721a = list;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        StringBuilder sb2 = new StringBuilder("Composition stack when thrown:\n");
        C5218b g8 = o.g();
        D s6 = q.s(this.f54721a);
        if (s6.f() > 0) {
            ((C4759b) s6.get(0)).getClass();
            throw null;
        }
        D s10 = q.s(o.a(g8));
        int f6 = s10.f();
        for (int i10 = 0; i10 < f6; i10++) {
            sb2.append("\tat " + ((String) s10.get(i10)));
            sb2.append('\n');
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }
}

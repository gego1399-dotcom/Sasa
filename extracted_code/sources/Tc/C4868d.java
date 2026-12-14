package tc;

/* renamed from: tc.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4868d extends IllegalStateException {
    public static IllegalStateException a(C4881q c4881q) {
        if (!c4881q.l()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception i10 = c4881q.i();
        return new C4868d("Complete with: ".concat(i10 != null ? "failure" : c4881q.m() ? "result ".concat(String.valueOf(c4881q.j())) : c4881q.f55170d ? "cancellation" : "unknown issue"), i10);
    }
}

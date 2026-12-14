package v1;

/* loaded from: classes3.dex */
final class j extends Throwable {
    public j(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
}

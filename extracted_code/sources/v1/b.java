package v1;

/* loaded from: classes3.dex */
class b extends Throwable {
    public b() {
        super("Failure occurred while trying to finish a future.");
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
}

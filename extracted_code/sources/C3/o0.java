package c3;

/* loaded from: classes3.dex */
public class o0 extends z2.F {

    /* renamed from: c, reason: collision with root package name */
    public final hd.J f23495c;

    public o0(String str, hd.l0 l0Var) {
        super(1, str, null, false);
        this.f23495c = hd.J.D(l0Var);
    }

    @Override // z2.F, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        hd.J j10 = this.f23495c;
        if (j10.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + j10;
    }
}

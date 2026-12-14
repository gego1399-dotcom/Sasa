package A2;

/* loaded from: classes3.dex */
public final class o extends Exception {
    public o(m mVar) {
        this("Unhandled input format:", mVar);
    }

    public o(String str, m mVar) {
        super(str + " " + mVar);
    }
}

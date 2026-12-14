package Re;

import A.AbstractC0032a;

/* loaded from: classes.dex */
public class d extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final int f14336a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14337b;

    public d(int i10, String str) {
        super(str);
        this.f14337b = str;
        this.f14336a = i10;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "Error type: " + AbstractC0032a.q(this.f14336a) + ". " + this.f14337b;
    }
}

package Wk;

/* loaded from: classes4.dex */
public final class E extends p {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18040c = 1;

    /* renamed from: d, reason: collision with root package name */
    public final int f18041d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public E(int r3) {
        /*
            r2 = this;
            r0 = 0
            r2.f18040c = r0
            java.lang.String r0 = "must have at least "
            java.lang.String r1 = " value parameter"
            java.lang.StringBuilder r0 = j0.f.l(r3, r0, r1)
            r1 = 1
            if (r3 <= r1) goto L11
            java.lang.String r1 = "s"
            goto L13
        L11:
            java.lang.String r1 = ""
        L13:
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 1
            r2.<init>(r0, r1)
            r2.f18041d = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Wk.E.<init>(int):void");
    }

    @Override // Wk.InterfaceC1044e
    public final boolean b(lk.e eVar) {
        switch (this.f18040c) {
            case 0:
                if (eVar.o0().size() >= this.f18041d) {
                }
                break;
            default:
                if (eVar.o0().size() == this.f18041d) {
                }
                break;
        }
        return false;
    }

    public E() {
        super("must have exactly 2 value parameters", 1);
        this.f18041d = 2;
    }
}

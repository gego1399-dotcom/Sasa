package nc;

import java.util.Objects;

/* loaded from: classes.dex */
public final class o1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52768a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f52769b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC4423x f52770c;

    public o1(r rVar, long j10) {
        this.f52768a = 2;
        this.f52769b = j10;
        Objects.requireNonNull(rVar);
        this.f52770c = rVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ba, code lost:
    
        if (r2.f52550t.a() != false) goto L21;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.o1.run():void");
    }

    public o1(q1 q1Var, long j10, int i10) {
        this.f52768a = i10;
        switch (i10) {
            case 1:
                this.f52769b = j10;
                Objects.requireNonNull(q1Var);
                this.f52770c = q1Var;
                break;
            default:
                this.f52769b = j10;
                Objects.requireNonNull(q1Var);
                this.f52770c = q1Var;
                break;
        }
    }
}

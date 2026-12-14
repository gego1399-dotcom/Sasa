package ze;

import A.B;
import tc.C4874j;

/* loaded from: classes.dex */
public final class f implements i {

    /* renamed from: a, reason: collision with root package name */
    public final j f59172a;

    /* renamed from: b, reason: collision with root package name */
    public final C4874j f59173b;

    public f(j jVar, C4874j c4874j) {
        this.f59172a = jVar;
        this.f59173b = c4874j;
    }

    @Override // ze.i
    public final boolean a(Exception exc) {
        this.f59173b.c(exc);
        return true;
    }

    @Override // ze.i
    public final boolean b(Ae.b bVar) {
        if (bVar.f793b != 4 || this.f59172a.a(bVar)) {
            return false;
        }
        String str = bVar.f794c;
        if (str == null) {
            throw new NullPointerException("Null token");
        }
        long j10 = bVar.f796e;
        long j11 = bVar.f797f;
        byte b7 = (byte) (((byte) 1) | 2);
        if (b7 == 3) {
            this.f59173b.b(new C5419a(str, j10, j11));
            return true;
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b7 & 1) == 0) {
            sb2.append(" tokenExpirationTimestamp");
        }
        if ((b7 & 2) == 0) {
            sb2.append(" tokenCreationTimestamp");
        }
        throw new IllegalStateException(B.p(sb2, "Missing required properties:"));
    }
}

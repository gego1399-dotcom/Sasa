package ze;

import tc.C4874j;

/* loaded from: classes.dex */
public final class g implements i {

    /* renamed from: a, reason: collision with root package name */
    public final C4874j f59174a;

    public g(C4874j c4874j) {
        this.f59174a = c4874j;
    }

    @Override // ze.i
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // ze.i
    public final boolean b(Ae.b bVar) {
        int i10 = bVar.f793b;
        if (i10 != 3 && i10 != 4 && i10 != 5) {
            return false;
        }
        this.f59174a.d(bVar.f792a);
        return true;
    }
}

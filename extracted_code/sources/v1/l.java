package v1;

/* loaded from: classes.dex */
public final class l extends h {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m f56603h;

    public l(m mVar) {
        this.f56603h = mVar;
    }

    @Override // v1.h
    public final String g() {
        i iVar = (i) this.f56603h.f56604a.get();
        if (iVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + iVar.f56599a + "]";
    }
}

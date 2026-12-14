package Qd;

/* loaded from: classes3.dex */
public final class i implements l, pj.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f12853a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f12854b;

    public i(StringBuilder sb2, boolean z5) {
        this.f12853a = sb2;
        this.f12854b = z5;
    }

    @Override // pj.e
    public void c(Object obj) {
        StringBuilder sb2 = this.f12853a;
        sb2.append((String) obj);
        if (this.f12854b) {
            return;
        }
        sb2.append((char) 30);
    }

    @Override // Qd.l
    public void d(k kVar, int i10) {
        boolean z5 = this.f12854b;
        StringBuilder sb2 = this.f12853a;
        if (z5) {
            this.f12854b = false;
        } else {
            sb2.append(", ");
        }
        sb2.append(i10);
    }

    public i(StringBuilder sb2) {
        this.f12853a = sb2;
        this.f12854b = true;
    }
}

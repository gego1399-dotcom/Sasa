package androidx.lifecycle;

/* loaded from: classes3.dex */
public final class U extends J {

    /* renamed from: c, reason: collision with root package name */
    public String f21689c;

    /* renamed from: d, reason: collision with root package name */
    public V f21690d;

    @Override // androidx.lifecycle.J, androidx.lifecycle.G
    public final void setValue(Object obj) {
        Km.f fVar;
        V v10 = this.f21690d;
        if (v10 != null && (fVar = v10.f21692b) != null) {
            fVar.K(this.f21689c, obj);
        }
        super.setValue(obj);
    }
}

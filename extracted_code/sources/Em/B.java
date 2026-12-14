package Em;

import Vl.InterfaceC1021l;

/* loaded from: classes.dex */
public final class B extends Gl.L {

    /* renamed from: b, reason: collision with root package name */
    public final Gl.w f4318b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4319c;

    public B(Gl.w wVar, long j10) {
        this.f4318b = wVar;
        this.f4319c = j10;
    }

    @Override // Gl.L
    public final long a() {
        return this.f4319c;
    }

    @Override // Gl.L
    public final Gl.w b() {
        return this.f4318b;
    }

    @Override // Gl.L
    public final InterfaceC1021l c() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}

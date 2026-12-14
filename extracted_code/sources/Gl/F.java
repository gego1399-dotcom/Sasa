package Gl;

import Vl.InterfaceC1020k;

/* loaded from: classes.dex */
public final class F extends G {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f5837a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5838b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f5839c;

    public F(w wVar, int i10, byte[] bArr) {
        this.f5837a = wVar;
        this.f5838b = i10;
        this.f5839c = bArr;
    }

    @Override // Gl.G
    public final long a() {
        return this.f5838b;
    }

    @Override // Gl.G
    public final w b() {
        return this.f5837a;
    }

    @Override // Gl.G
    public final void c(InterfaceC1020k interfaceC1020k) {
        interfaceC1020k.C1(this.f5838b, this.f5839c);
    }
}

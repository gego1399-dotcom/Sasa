package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.i0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2063i0 implements InterfaceC2073n0 {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC2073n0[] f29408a;

    public C2063i0(InterfaceC2073n0... interfaceC2073n0Arr) {
        this.f29408a = interfaceC2073n0Arr;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2073n0
    public final C2090w0 a(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            InterfaceC2073n0 interfaceC2073n0 = this.f29408a[i10];
            if (interfaceC2073n0.b(cls)) {
                return interfaceC2073n0.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2073n0
    public final boolean b(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.f29408a[i10].b(cls)) {
                return true;
            }
        }
        return false;
    }
}

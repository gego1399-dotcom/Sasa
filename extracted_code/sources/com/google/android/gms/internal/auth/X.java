package com.google.android.gms.internal.auth;

/* loaded from: classes3.dex */
public final class X implements InterfaceC2073n0 {

    /* renamed from: b, reason: collision with root package name */
    public static final X f29392b = new X(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29393a;

    public /* synthetic */ X(int i10) {
        this.f29393a = i10;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2073n0
    public final C2090w0 a(Class cls) {
        switch (this.f29393a) {
            case 0:
                if (!Y.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (C2090w0) Y.a(cls.asSubclass(Y.class)).h(3);
                } catch (Exception e10) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2073n0
    public final boolean b(Class cls) {
        switch (this.f29393a) {
            case 0:
                return Y.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}

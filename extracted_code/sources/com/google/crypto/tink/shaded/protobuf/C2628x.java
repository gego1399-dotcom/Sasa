package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2628x implements S {

    /* renamed from: b, reason: collision with root package name */
    public static final C2628x f32983b = new C2628x(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32984a;

    public /* synthetic */ C2628x(int i10) {
        this.f32984a = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.S
    public final c0 a(Class cls) {
        switch (this.f32984a) {
            case 0:
                if (!A.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (c0) A.g(cls.asSubclass(A.class)).f(3);
                } catch (Exception e10) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.S
    public final boolean b(Class cls) {
        switch (this.f32984a) {
            case 0:
                return A.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}

package com.google.crypto.tink.shaded.protobuf;

/* loaded from: classes.dex */
public final class N implements S {

    /* renamed from: a, reason: collision with root package name */
    public S[] f32887a;

    @Override // com.google.crypto.tink.shaded.protobuf.S
    public final c0 a(Class cls) {
        for (S s6 : this.f32887a) {
            if (s6.b(cls)) {
                return s6.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.S
    public final boolean b(Class cls) {
        for (S s6 : this.f32887a) {
            if (s6.b(cls)) {
                return true;
            }
        }
        return false;
    }
}

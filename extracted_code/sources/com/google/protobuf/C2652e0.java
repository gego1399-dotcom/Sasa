package com.google.protobuf;

/* renamed from: com.google.protobuf.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2652e0 implements InterfaceC2664k0 {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC2664k0[] f33448a;

    @Override // com.google.protobuf.InterfaceC2664k0
    public final x0 a(Class cls) {
        for (InterfaceC2664k0 interfaceC2664k0 : this.f33448a) {
            if (interfaceC2664k0.b(cls)) {
                return interfaceC2664k0.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.protobuf.InterfaceC2664k0
    public final boolean b(Class cls) {
        for (InterfaceC2664k0 interfaceC2664k0 : this.f33448a) {
            if (interfaceC2664k0.b(cls)) {
                return true;
            }
        }
        return false;
    }
}

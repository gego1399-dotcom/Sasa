package com.google.protobuf;

/* loaded from: classes.dex */
public final class D implements InterfaceC2664k0 {

    /* renamed from: b, reason: collision with root package name */
    public static final D f33371b = new D(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33372a;

    public /* synthetic */ D(int i10) {
        this.f33372a = i10;
    }

    @Override // com.google.protobuf.InterfaceC2664k0
    public final x0 a(Class cls) {
        switch (this.f33372a) {
            case 0:
                if (!J.class.isAssignableFrom(cls)) {
                    throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
                }
                try {
                    return (x0) J.getDefaultInstance(cls.asSubclass(J.class)).buildMessageInfo();
                } catch (Exception e10) {
                    throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // com.google.protobuf.InterfaceC2664k0
    public final boolean b(Class cls) {
        switch (this.f33372a) {
            case 0:
                return J.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}

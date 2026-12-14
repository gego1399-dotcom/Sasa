package com.google.protobuf;

import java.nio.charset.Charset;

/* renamed from: com.google.protobuf.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2654f0 {

    /* renamed from: b, reason: collision with root package name */
    public static final D f33452b = new D(1);

    /* renamed from: a, reason: collision with root package name */
    public final C2652e0 f33453a;

    public C2654f0() {
        InterfaceC2664k0 interfaceC2664k0;
        try {
            interfaceC2664k0 = (InterfaceC2664k0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            interfaceC2664k0 = f33452b;
        }
        InterfaceC2664k0[] interfaceC2664k0Arr = {D.f33371b, interfaceC2664k0};
        C2652e0 c2652e0 = new C2652e0();
        c2652e0.f33448a = interfaceC2664k0Arr;
        Charset charset = V.f33406a;
        this.f33453a = c2652e0;
    }
}

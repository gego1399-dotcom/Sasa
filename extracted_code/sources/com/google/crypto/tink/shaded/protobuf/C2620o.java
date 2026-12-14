package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;

/* renamed from: com.google.crypto.tink.shaded.protobuf.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2620o {

    /* renamed from: b, reason: collision with root package name */
    public static final C2628x f32961b = new C2628x(1);

    /* renamed from: a, reason: collision with root package name */
    public final Object f32962a;

    public C2620o(C2618m c2618m) {
        E.a(c2618m, "output");
        this.f32962a = c2618m;
        c2618m.f32957c = this;
    }

    public void a(int i10, AbstractC2615j abstractC2615j) {
        C2618m c2618m = (C2618m) this.f32962a;
        c2618m.o1(i10, 2);
        c2618m.p1(abstractC2615j.size());
        C2613h c2613h = (C2613h) abstractC2615j;
        c2618m.i1(c2613h.f32933d, c2613h.x(), c2613h.size());
    }

    public void b(int i10, Object obj, e0 e0Var) {
        C2618m c2618m = (C2618m) this.f32962a;
        c2618m.o1(i10, 3);
        e0Var.d((AbstractC2606a) obj, c2618m.f32957c);
        c2618m.o1(i10, 4);
    }

    public void c(int i10, Object obj, e0 e0Var) {
        C2618m c2618m = (C2618m) this.f32962a;
        AbstractC2606a abstractC2606a = (AbstractC2606a) obj;
        c2618m.o1(i10, 2);
        abstractC2606a.getClass();
        A a2 = (A) abstractC2606a;
        int i11 = a2.memoizedSerializedSize;
        if (i11 == -1) {
            i11 = e0Var.i(abstractC2606a);
            a2.memoizedSerializedSize = i11;
        }
        c2618m.p1(i11);
        e0Var.d(abstractC2606a, c2618m.f32957c);
    }

    public C2620o() {
        S s6;
        try {
            s6 = (S) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            s6 = f32961b;
        }
        S[] sArr = {C2628x.f32983b, s6};
        N n = new N();
        n.f32887a = sArr;
        Charset charset = E.f32869a;
        this.f32962a = n;
    }
}

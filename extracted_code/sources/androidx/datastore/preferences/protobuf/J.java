package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public final class J {

    /* renamed from: b, reason: collision with root package name */
    public static final C1287v f21217b = new C1287v(1);

    /* renamed from: a, reason: collision with root package name */
    public final Object f21218a;

    public J(C1279m c1279m) {
        B.a(c1279m, "output");
        this.f21218a = c1279m;
        c1279m.f21301c = this;
    }

    public void a(int i10, Object obj, a0 a0Var) {
        C1279m c1279m = (C1279m) this.f21218a;
        c1279m.x1(i10, 3);
        a0Var.e((AbstractC1267a) obj, c1279m.f21301c);
        c1279m.x1(i10, 4);
    }

    public J() {
        O o3;
        X x10 = X.f21243c;
        try {
            o3 = (O) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            o3 = f21217b;
        }
        O[] oArr = {C1287v.f21329b, o3};
        I i10 = new I();
        i10.f21216a = oArr;
        Charset charset = B.f21200a;
        this.f21218a = i10;
    }
}

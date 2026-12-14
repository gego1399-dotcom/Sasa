package I2;

import c3.AbstractC1557a;
import c3.C1579x;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k0 implements c0 {

    /* renamed from: a, reason: collision with root package name */
    public final C1579x f7262a;

    /* renamed from: d, reason: collision with root package name */
    public int f7265d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7266e;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f7264c = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final Object f7263b = new Object();

    public k0(AbstractC1557a abstractC1557a, boolean z5) {
        this.f7262a = new C1579x(abstractC1557a, z5);
    }

    @Override // I2.c0
    public final z2.Q a() {
        return this.f7262a.f23526o;
    }

    @Override // I2.c0
    public final Object getUid() {
        return this.f7263b;
    }
}

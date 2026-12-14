package p0;

import h0.s0;
import h0.t0;
import java.util.Set;

/* loaded from: classes3.dex */
public final class d implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public final Set f53783a;

    /* renamed from: b, reason: collision with root package name */
    public final j0.e f53784b = new j0.e(new t0[16]);

    public d(Set set) {
        this.f53783a = set;
    }

    @Override // h0.s0
    public final void a() {
        j0.e eVar = this.f53784b;
        Object[] objArr = eVar.f49735a;
        int i10 = eVar.f49737c;
        for (int i11 = 0; i11 < i10; i11++) {
            s0 s0Var = ((t0) objArr[i11]).f45957a;
            this.f53783a.remove(s0Var);
            s0Var.a();
        }
    }

    @Override // h0.s0
    public final void j() {
    }

    @Override // h0.s0
    public final void n() {
    }
}

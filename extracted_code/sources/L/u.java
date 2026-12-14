package L;

import h0.H0;
import h0.InterfaceC3475b0;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final Object f9500a;

    /* renamed from: b, reason: collision with root package name */
    public final v f9501b;

    /* renamed from: d, reason: collision with root package name */
    public int f9503d;

    /* renamed from: e, reason: collision with root package name */
    public u f9504e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9505f;

    /* renamed from: c, reason: collision with root package name */
    public int f9502c = -1;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC3475b0 f9506g = androidx.compose.runtime.d.j(null);

    public u(Object obj, v vVar) {
        this.f9500a = obj;
        this.f9501b = vVar;
    }

    public final u a() {
        if (this.f9505f) {
            H.b.c("Pin should not be called on an already disposed item ");
        }
        if (this.f9503d == 0) {
            this.f9501b.f9507a.add(this);
            u uVar = (u) ((H0) this.f9506g).getValue();
            if (uVar != null) {
                uVar.a();
            } else {
                uVar = null;
            }
            this.f9504e = uVar;
        }
        this.f9503d++;
        return this;
    }

    public final void b() {
        if (this.f9505f) {
            return;
        }
        if (this.f9503d <= 0) {
            H.b.c("Release should only be called once");
        }
        int i10 = this.f9503d - 1;
        this.f9503d = i10;
        if (i10 == 0) {
            this.f9501b.f9507a.remove(this);
            u uVar = this.f9504e;
            if (uVar != null) {
                uVar.b();
            }
            this.f9504e = null;
        }
    }
}

package I2;

import C2.InterfaceC0220m;
import C2.InterfaceC0221n;
import z2.C5386l;

/* renamed from: I2.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0504w implements InterfaceC0221n, InterfaceC0220m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f7371a;

    public /* synthetic */ C0504w(I i10) {
        this.f7371a = i10;
    }

    @Override // C2.InterfaceC0221n
    public void a(Object obj, C5386l c5386l) {
        ((z2.K) obj).onEvents(this.f7371a.f6987g, new z2.J(c5386l));
    }

    @Override // C2.InterfaceC0220m
    public void invoke(Object obj) {
        ((z2.K) obj).onAvailableCommandsChanged(this.f7371a.f6972T);
    }
}

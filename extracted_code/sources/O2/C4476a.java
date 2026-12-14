package o2;

import android.util.CloseGuard;

/* renamed from: o2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4476a implements InterfaceC4477b {

    /* renamed from: a, reason: collision with root package name */
    public final CloseGuard f53356a = new CloseGuard();

    @Override // o2.InterfaceC4477b
    public final void a() {
        this.f53356a.open("close");
    }

    @Override // o2.InterfaceC4477b
    public final void b() {
        this.f53356a.warnIfOpen();
    }

    @Override // o2.InterfaceC4477b
    public final void close() {
        this.f53356a.close();
    }
}

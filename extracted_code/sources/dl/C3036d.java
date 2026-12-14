package dl;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: dl.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3036d implements InterfaceC3052l {

    /* renamed from: a, reason: collision with root package name */
    public final C3034c[] f42984a;

    public C3036d(C3034c[] c3034cArr) {
        this.f42984a = c3034cArr;
    }

    @Override // dl.InterfaceC3052l
    public final void a(Throwable th2) {
        b();
    }

    public final void b() {
        for (C3034c c3034c : this.f42984a) {
            Y y6 = c3034c.f42981f;
            if (y6 == null) {
                Intrinsics.k("handle");
                throw null;
            }
            y6.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.f42984a + ']';
    }
}

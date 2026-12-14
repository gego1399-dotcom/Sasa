package ed;

import com.google.android.recaptcha.internal.I7;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class z extends y {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4874j f44063b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f44064c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3199b f44065d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(C3199b c3199b, C4874j c4874j, C4874j c4874j2, y yVar) {
        super(c4874j);
        this.f44063b = c4874j2;
        this.f44064c = yVar;
        this.f44065d = c3199b;
    }

    @Override // ed.y
    public final void b() {
        synchronized (this.f44065d.f44029f) {
            try {
                C3199b c3199b = this.f44065d;
                C4874j c4874j = this.f44063b;
                c3199b.f44028e.add(c4874j);
                c4874j.f55147a.c(new I7(c3199b, c4874j));
                if (this.f44065d.f44035l.getAndIncrement() > 0) {
                    this.f44065d.f44025b.b("Already connected to the service.", new Object[0]);
                }
                C3199b.b(this.f44065d, this.f44064c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

package Em;

import java.util.Objects;

/* loaded from: classes4.dex */
public final class F extends e0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f4334c;

    /* renamed from: d, reason: collision with root package name */
    public final String f4335d;

    /* renamed from: e, reason: collision with root package name */
    public final C0298c f4336e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f4337f;

    public F(int i10, String str, boolean z5) {
        this.f4334c = i10;
        switch (i10) {
            case 1:
                C0298c c0298c = C0298c.f4437b;
                Objects.requireNonNull(str, "name == null");
                this.f4335d = str;
                this.f4336e = c0298c;
                this.f4337f = z5;
                break;
            case 2:
                C0298c c0298c2 = C0298c.f4437b;
                Objects.requireNonNull(str, "name == null");
                this.f4335d = str;
                this.f4336e = c0298c2;
                this.f4337f = z5;
                break;
            default:
                C0298c c0298c3 = C0298c.f4437b;
                Objects.requireNonNull(str, "name == null");
                this.f4335d = str;
                this.f4336e = c0298c3;
                this.f4337f = z5;
                break;
        }
    }

    @Override // Em.e0
    public final void a(S s6, Object obj) {
        switch (this.f4334c) {
            case 0:
                if (obj != null) {
                    this.f4336e.getClass();
                    String obj2 = obj.toString();
                    if (obj2 != null) {
                        io.sentry.internal.debugmeta.b bVar = s6.f4374j;
                        String str = this.f4335d;
                        if (!this.f4337f) {
                            bVar.A(str, obj2);
                            break;
                        } else {
                            bVar.B(str, obj2);
                            break;
                        }
                    }
                }
                break;
            case 1:
                if (obj != null) {
                    this.f4336e.getClass();
                    String obj3 = obj.toString();
                    if (obj3 != null) {
                        s6.a(this.f4335d, obj3, this.f4337f);
                        break;
                    }
                }
                break;
            default:
                if (obj != null) {
                    this.f4336e.getClass();
                    String obj4 = obj.toString();
                    if (obj4 != null) {
                        s6.b(this.f4335d, obj4, this.f4337f);
                        break;
                    }
                }
                break;
        }
    }
}

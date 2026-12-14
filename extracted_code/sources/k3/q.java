package k3;

import C2.M;
import R3.C0782a;
import R3.C0784c;
import R3.C0785d;
import R3.D;
import android.net.Uri;
import hd.F;
import hd.J;
import hd.l0;
import java.util.Map;
import l3.C4131a;
import q3.C4639b;

/* loaded from: classes.dex */
public interface q {

    /* renamed from: a, reason: collision with root package name */
    public static final E3.p f50486a = new q() { // from class: E3.p

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f3873b = 8;

        @Override // k3.q
        public final k3.n[] e() {
            switch (this.f3873b) {
                case 0:
                    return new k3.n[]{new s(H3.k.f6149a0, 16)};
                case 1:
                    return new k3.n[]{new F3.e()};
                case 2:
                    return new k3.n[]{new C0782a()};
                case 3:
                    return new k3.n[]{new C0784c()};
                case 4:
                    return new k3.n[]{new C0785d(0)};
                case 5:
                    return new k3.n[]{new R3.A()};
                case 6:
                    M m = new M(0L);
                    F f6 = J.f46228b;
                    return new k3.n[]{new D(1, 1, H3.k.f6149a0, m, new O1.j(0, l0.f46302e))};
                case 7:
                    return new k3.n[]{new S3.d()};
                case 8:
                    return new k3.n[0];
                case 9:
                    return new k3.n[]{new C4131a()};
                case 10:
                    return new k3.n[]{new p3.b()};
                default:
                    return new k3.n[]{new C4639b()};
            }
        }
    };

    default void a(io.sentry.util.g gVar) {
    }

    default void b() {
    }

    default void c(boolean z5) {
    }

    default n[] d(Uri uri, Map map) {
        return e();
    }

    n[] e();
}

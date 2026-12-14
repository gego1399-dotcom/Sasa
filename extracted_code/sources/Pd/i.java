package pd;

import Ad.C0090l;
import Ad.C0092n;
import Ad.C0094p;
import Ad.X;
import Bd.n;
import Bd.t;
import O4.M;
import com.google.crypto.tink.shaded.protobuf.AbstractC2606a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.r;
import java.security.GeneralSecurityException;
import ji.y;

/* loaded from: classes3.dex */
public final class i extends M {
    public i() {
        super(C0090l.class, new g(n.class));
    }

    public static void j(C0090l c0090l) {
        t.c(c0090l.s());
        t.a(c0090l.q().size());
        C0094p r5 = c0090l.r();
        if (r5.o() < 12 || r5.o() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }

    @Override // O4.M
    public final String d() {
        return "type.googleapis.com/google.crypto.tink.AesCtrKey";
    }

    @Override // O4.M
    public final y f() {
        return new h(C0092n.class);
    }

    @Override // O4.M
    public final X g() {
        return X.SYMMETRIC;
    }

    @Override // O4.M
    public final AbstractC2606a h(AbstractC2615j abstractC2615j) {
        return C0090l.u(abstractC2615j, r.a());
    }

    @Override // O4.M
    public final /* bridge */ /* synthetic */ void i(AbstractC2606a abstractC2606a) {
        j((C0090l) abstractC2606a);
    }
}

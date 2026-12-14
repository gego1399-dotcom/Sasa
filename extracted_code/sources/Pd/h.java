package pd;

import Ad.C0089k;
import Ad.C0090l;
import Ad.C0092n;
import Ad.C0094p;
import Bd.s;
import Bd.t;
import com.google.crypto.tink.shaded.protobuf.AbstractC2606a;
import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.C2613h;
import com.google.crypto.tink.shaded.protobuf.r;
import java.security.GeneralSecurityException;
import ji.y;

/* loaded from: classes3.dex */
public final class h extends y {
    @Override // ji.y
    public final void A(AbstractC2606a abstractC2606a) {
        C0092n c0092n = (C0092n) abstractC2606a;
        t.a(c0092n.p());
        C0094p q5 = c0092n.q();
        if (q5.o() < 12 || q5.o() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }

    @Override // ji.y
    public final AbstractC2606a g(AbstractC2606a abstractC2606a) {
        C0092n c0092n = (C0092n) abstractC2606a;
        C0089k t9 = C0090l.t();
        C0094p q5 = c0092n.q();
        t9.c();
        C0090l.n((C0090l) t9.f32986b, q5);
        byte[] a2 = s.a(c0092n.p());
        C2613h r5 = AbstractC2615j.r(0, a2.length, a2);
        t9.c();
        C0090l.o((C0090l) t9.f32986b, r5);
        t9.c();
        C0090l.m((C0090l) t9.f32986b);
        return (C0090l) t9.a();
    }

    @Override // ji.y
    public final AbstractC2606a u(AbstractC2615j abstractC2615j) {
        return C0092n.s(abstractC2615j, r.a());
    }
}

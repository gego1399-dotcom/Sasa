package pd;

import Bd.o;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import nc.C4415t;
import od.AbstractC4497b;
import od.C4505j;
import od.InterfaceC4496a;
import vd.m;
import yd.C5340a;

/* renamed from: pd.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4581b implements InterfaceC4496a {

    /* renamed from: a, reason: collision with root package name */
    public final o f53957a;

    /* renamed from: b, reason: collision with root package name */
    public final C4415t f53958b;

    /* renamed from: c, reason: collision with root package name */
    public final C4415t f53959c;

    public C4581b(o oVar) {
        this.f53957a = oVar;
        boolean isEmpty = ((C5340a) oVar.f1975d).f58518a.isEmpty();
        C4415t c4415t = m.f56812a;
        if (isEmpty) {
            this.f53958b = c4415t;
            this.f53959c = c4415t;
            return;
        }
        vd.f a2 = vd.g.b().a();
        m.a(oVar);
        a2.getClass();
        this.f53958b = c4415t;
        this.f53959c = c4415t;
    }

    @Override // od.InterfaceC4496a
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        C4415t c4415t = this.f53958b;
        C4505j c4505j = (C4505j) this.f53957a.f1974c;
        try {
            byte[] bArr3 = c4505j.f53465b;
            byte[] n = Vb.c.n(bArr3 == null ? null : Arrays.copyOf(bArr3, bArr3.length), ((InterfaceC4496a) c4505j.f53464a).a(bArr, bArr2));
            int i10 = c4505j.f53468e;
            int length = bArr.length;
            c4415t.getClass();
            return n;
        } catch (GeneralSecurityException e10) {
            c4415t.getClass();
            throw e10;
        }
    }

    @Override // od.InterfaceC4496a
    public final byte[] b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        o oVar = this.f53957a;
        C4415t c4415t = this.f53959c;
        if (length > 5) {
            byte[] copyOf = Arrays.copyOf(bArr, 5);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
            Iterator it = oVar.H(copyOf).iterator();
            while (it.hasNext()) {
                try {
                    byte[] b7 = ((InterfaceC4496a) ((C4505j) it.next()).f53464a).b(copyOfRange, bArr2);
                    c4415t.getClass();
                    return b7;
                } catch (GeneralSecurityException e10) {
                    C4582c.f53960a.info("ciphertext prefix matches a key, but cannot decrypt: " + e10);
                }
            }
        }
        Iterator it2 = oVar.H(AbstractC4497b.f53454a).iterator();
        while (it2.hasNext()) {
            try {
                byte[] b8 = ((InterfaceC4496a) ((C4505j) it2.next()).f53464a).b(bArr, bArr2);
                c4415t.getClass();
                return b8;
            } catch (GeneralSecurityException unused) {
            }
        }
        c4415t.getClass();
        throw new GeneralSecurityException("decryption failed");
    }
}

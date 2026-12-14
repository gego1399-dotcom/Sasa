package wd;

import Ad.r0;
import Bd.o;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import nc.C4415t;
import od.AbstractC4497b;
import od.C4505j;
import od.InterfaceC4504i;
import vd.m;
import yd.C5340a;

/* renamed from: wd.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5105f implements InterfaceC4504i {

    /* renamed from: a, reason: collision with root package name */
    public final o f57026a;

    /* renamed from: b, reason: collision with root package name */
    public final C4415t f57027b;

    /* renamed from: c, reason: collision with root package name */
    public final C4415t f57028c;

    public C5105f(o oVar) {
        this.f57026a = oVar;
        boolean isEmpty = ((C5340a) oVar.f1975d).f58518a.isEmpty();
        C4415t c4415t = m.f56812a;
        if (isEmpty) {
            this.f57027b = c4415t;
            this.f57028c = c4415t;
            return;
        }
        vd.f a2 = vd.g.f56799b.a();
        m.a(oVar);
        a2.getClass();
        this.f57027b = c4415t;
        this.f57028c = c4415t;
    }

    @Override // od.InterfaceC4504i
    public final void a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        C4415t c4415t = this.f57028c;
        if (length <= 5) {
            c4415t.getClass();
            throw new GeneralSecurityException("tag too short");
        }
        byte[] copyOf = Arrays.copyOf(bArr, 5);
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 5, bArr.length);
        o oVar = this.f57026a;
        for (C4505j c4505j : oVar.H(copyOf)) {
            try {
                ((InterfaceC4504i) c4505j.f53464a).a(copyOfRange, c4505j.f53467d.equals(r0.LEGACY) ? Vb.c.n(bArr2, g.f57030b) : bArr2);
                c4415t.getClass();
                return;
            } catch (GeneralSecurityException e10) {
                g.f57029a.info("tag prefix matches a key, but cannot verify: " + e10);
            }
        }
        Iterator it = oVar.H(AbstractC4497b.f53454a).iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC4504i) ((C4505j) it.next()).f53464a).a(bArr, bArr2);
                c4415t.getClass();
                return;
            } catch (GeneralSecurityException unused) {
            }
        }
        c4415t.getClass();
        throw new GeneralSecurityException("invalid MAC");
    }

    @Override // od.InterfaceC4504i
    public final byte[] b(byte[] bArr) {
        C4415t c4415t = this.f57027b;
        C4505j c4505j = (C4505j) this.f57026a.f1974c;
        if (c4505j.f53467d.equals(r0.LEGACY)) {
            bArr = Vb.c.n(bArr, g.f57030b);
        }
        try {
            byte[] bArr2 = c4505j.f53465b;
            byte[] n = Vb.c.n(bArr2 == null ? null : Arrays.copyOf(bArr2, bArr2.length), ((InterfaceC4504i) c4505j.f53464a).b(bArr));
            int i10 = c4505j.f53468e;
            c4415t.getClass();
            return n;
        } catch (GeneralSecurityException e10) {
            c4415t.getClass();
            throw e10;
        }
    }
}

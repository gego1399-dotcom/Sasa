package dk;

import Qk.a0;
import ak.C1195n;
import ak.InterfaceC1170N;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1190i;
import ak.InterfaceC1191j;
import ak.InterfaceC1193l;
import ak.InterfaceC1201t;
import bk.InterfaceC1536h;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import zk.AbstractC5437h;
import zk.C5435f;

/* renamed from: dk.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C3013i extends AbstractC3023t implements InterfaceC1190i {

    /* renamed from: D, reason: collision with root package name */
    public final boolean f42838D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3013i(InterfaceC1186e interfaceC1186e, InterfaceC1190i interfaceC1190i, InterfaceC1536h interfaceC1536h, boolean z5, int i10, InterfaceC1170N interfaceC1170N) {
        super(i10, interfaceC1186e, interfaceC1190i, interfaceC1170N, interfaceC1536h, AbstractC5437h.f59222e);
        if (interfaceC1186e == null) {
            t2(0);
            throw null;
        }
        if (interfaceC1536h == null) {
            t2(1);
            throw null;
        }
        if (i10 == 0) {
            t2(2);
            throw null;
        }
        if (interfaceC1170N == null) {
            t2(3);
            throw null;
        }
        this.f42838D = z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void t2(int r8) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dk.C3013i.t2(int):void");
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return interfaceC1193l.A(this, obj);
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1184c
    public final InterfaceC1184c I1(InterfaceC1186e interfaceC1186e, int i10, C1195n c1195n) {
        return (C3013i) d3(interfaceC1186e, i10, c1195n);
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1184c
    public final void d2(Collection collection) {
        if (collection != null) {
            return;
        }
        t2(22);
        throw null;
    }

    @Override // ak.InterfaceC1190i
    public final boolean f1() {
        return this.f42838D;
    }

    @Override // ak.InterfaceC1190i
    public final InterfaceC1186e g1() {
        InterfaceC1186e j10 = j();
        if (j10 != null) {
            return j10;
        }
        t2(18);
        throw null;
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1184c, ak.InterfaceC1183b
    public final Collection k() {
        Set set = Collections.EMPTY_SET;
        if (set != null) {
            return set;
        }
        t2(21);
        throw null;
    }

    @Override // dk.AbstractC3023t
    /* renamed from: o3, reason: merged with bridge method [inline-methods] */
    public C3013i f3(int i10, InterfaceC1191j interfaceC1191j, InterfaceC1201t interfaceC1201t, InterfaceC1170N interfaceC1170N, InterfaceC1536h interfaceC1536h, C5435f c5435f) {
        if (interfaceC1191j == null) {
            t2(23);
            throw null;
        }
        if (i10 == 0) {
            t2(24);
            throw null;
        }
        if (interfaceC1536h == null) {
            t2(25);
            throw null;
        }
        if (i10 == 1 || i10 == 4) {
            return new C3013i((InterfaceC1186e) interfaceC1191j, this, interfaceC1536h, this.f42838D, 1, interfaceC1170N);
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + interfaceC1191j + "\nkind: " + Re.j.x(i10));
    }

    @Override // dk.AbstractC3018n, ak.InterfaceC1191j
    /* renamed from: p3, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1186e j() {
        InterfaceC1186e interfaceC1186e = (InterfaceC1186e) super.j();
        if (interfaceC1186e != null) {
            return interfaceC1186e;
        }
        t2(17);
        throw null;
    }

    @Override // dk.AbstractC3018n
    /* renamed from: q3, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C3013i c3() {
        C3013i c3013i = (C3013i) super.c3();
        if (c3013i != null) {
            return c3013i;
        }
        t2(19);
        throw null;
    }

    public final void r3(List list, C1195n c1195n) {
        if (list == null) {
            t2(13);
            throw null;
        }
        if (c1195n != null) {
            s3(list, c1195n, j().o());
        } else {
            t2(14);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s3(java.util.List r12, ak.C1195n r13, java.util.List r14) {
        /*
            r11 = this;
            r0 = 0
            if (r12 == 0) goto L60
            if (r13 == 0) goto L5a
            if (r14 == 0) goto L54
            ak.e r1 = r11.j()
            boolean r2 = r1.f()
            if (r2 == 0) goto L21
            ak.j r1 = r1.j()
            boolean r2 = r1 instanceof ak.InterfaceC1186e
            if (r2 == 0) goto L21
            ak.e r1 = (ak.InterfaceC1186e) r1
            dk.u r1 = r1.s2()
            r4 = r1
            goto L22
        L21:
            r4 = r0
        L22:
            ak.e r1 = r11.j()
            java.util.List r2 = r1.S0()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L3e
            java.util.List r1 = r1.S0()
            if (r1 == 0) goto L38
        L36:
            r5 = r1
            goto L43
        L38:
            r12 = 15
            t2(r12)
            throw r0
        L3e:
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            if (r1 == 0) goto L4e
            goto L36
        L43:
            r8 = 0
            r9 = 1
            r3 = 0
            r2 = r11
            r7 = r12
            r10 = r13
            r6 = r14
            r2.i3(r3, r4, r5, r6, r7, r8, r9, r10)
            return
        L4e:
            r12 = 16
            t2(r12)
            throw r0
        L54:
            r12 = 12
            t2(r12)
            throw r0
        L5a:
            r12 = 11
            t2(r12)
            throw r0
        L60:
            r12 = 10
            t2(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: dk.C3013i.s3(java.util.List, ak.n, java.util.List):void");
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1201t, ak.InterfaceC1172P
    /* renamed from: t3, reason: merged with bridge method [inline-methods] */
    public final C3013i c(a0 a0Var) {
        if (a0Var != null) {
            return (C3013i) super.c(a0Var);
        }
        t2(20);
        throw null;
    }
}

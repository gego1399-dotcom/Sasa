package Cm;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* loaded from: classes4.dex */
public abstract class a implements Am.b, Serializable {
    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(int r3, java.lang.String r4, java.lang.Object[] r5) {
        /*
            r2 = this;
            int r4 = r5.length
            if (r4 != 0) goto L4
            goto L10
        L4:
            int r4 = r5.length
            int r4 = r4 + (-1)
            r4 = r5[r4]
            boolean r0 = r4 instanceof java.lang.Throwable
            if (r0 == 0) goto L10
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            goto L11
        L10:
            r4 = 0
        L11:
            if (r4 == 0) goto L2d
            int r4 = r5.length
            if (r4 == 0) goto L25
            int r4 = r5.length
            int r4 = r4 + (-1)
            java.lang.Object[] r0 = new java.lang.Object[r4]
            if (r4 <= 0) goto L21
            r1 = 0
            java.lang.System.arraycopy(r5, r1, r0, r1, r4)
        L21:
            r2.u(r3, r0)
            return
        L25:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "non-sensical empty or null argument array"
            r3.<init>(r4)
            throw r3
        L2d:
            r2.u(r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Cm.a.a(int, java.lang.String, java.lang.Object[]):void");
    }

    @Override // Am.b
    public final void b(Object obj, String str) {
        u(1, new Object[]{obj});
    }

    @Override // Am.b
    public final void error(String str, Object... objArr) {
        a(1, str, objArr);
    }

    @Override // Am.b
    public final void g(Throwable th2) {
        u(4, null);
    }

    @Override // Am.b
    public final void h(Exception exc) {
        u(2, null);
    }

    @Override // Am.b
    public final void i(String str, Object... objArr) {
        a(5, str, objArr);
    }

    @Override // Am.b
    public final void j(String str, Exception exc) {
        u(1, null);
    }

    @Override // Am.b
    public final void l(String str) {
        u(4, null);
    }

    @Override // Am.b
    public final void m() {
        u(1, null);
    }

    @Override // Am.b
    public final void n(Object... objArr) {
        a(2, "No ObjectDescriptor found for objectTypeIndication {} and tag {} found: {}", objArr);
    }

    @Override // Am.b
    public final void o(Integer num) {
        u(5, new Object[]{num});
    }

    @Override // Am.b
    public final void p(String str) {
        u(3, null);
    }

    @Override // Am.b
    public final void q(String str) {
        u(2, null);
    }

    @Override // Am.b
    public final void r(String str) {
        u(5, null);
    }

    public Object readResolve() throws ObjectStreamException {
        return Am.d.c(((Bm.a) this).f2189a);
    }

    @Override // Am.b
    public final void t(Object obj, String str) {
        u(4, new Object[]{obj});
    }

    public abstract void u(int i10, Object[] objArr);
}

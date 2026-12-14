package Ak;

import A.s0;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Stack;
import mi.AbstractC4307q;

/* renamed from: Ak.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0108e implements Iterable {

    /* renamed from: a, reason: collision with root package name */
    public static final x f909a = new x(new byte[0]);

    public static AbstractC0108e f(Iterator it, int i10) {
        if (i10 == 1) {
            return (AbstractC0108e) it.next();
        }
        int i11 = i10 >>> 1;
        return f(it, i11).n(f(it, i10 - i11));
    }

    public static C0107d y() {
        return new C0107d();
    }

    public abstract int A(int i10, int i11, int i12);

    public abstract int B();

    public abstract String D();

    public final String E() {
        try {
            return D();
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    public abstract void F(OutputStream outputStream, int i10, int i11);

    public final AbstractC0108e n(AbstractC0108e abstractC0108e) {
        int size = size();
        int size2 = abstractC0108e.size();
        if (size + size2 >= 2147483647L) {
            StringBuilder sb2 = new StringBuilder(53);
            sb2.append("ByteString would be too long: ");
            sb2.append(size);
            sb2.append("+");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        int[] iArr = C.f850h;
        C c2 = this instanceof C ? (C) this : null;
        if (abstractC0108e.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return abstractC0108e;
        }
        int size3 = abstractC0108e.size() + size();
        if (size3 < 128) {
            int size4 = size();
            int size5 = abstractC0108e.size();
            byte[] bArr = new byte[size4 + size5];
            r(bArr, 0, 0, size4);
            abstractC0108e.r(bArr, 0, size4, size5);
            return new x(bArr);
        }
        if (c2 != null) {
            AbstractC0108e abstractC0108e2 = c2.f853d;
            if (abstractC0108e.size() + abstractC0108e2.size() < 128) {
                int size6 = abstractC0108e2.size();
                int size7 = abstractC0108e.size();
                byte[] bArr2 = new byte[size6 + size7];
                abstractC0108e2.r(bArr2, 0, 0, size6);
                abstractC0108e.r(bArr2, 0, size6, size7);
                return new C(c2.f852c, new x(bArr2));
            }
        }
        if (c2 != null) {
            AbstractC0108e abstractC0108e3 = c2.f853d;
            AbstractC0108e abstractC0108e4 = c2.f852c;
            if (abstractC0108e4.t() > abstractC0108e3.t() && c2.f855f > abstractC0108e.t()) {
                return new C(abstractC0108e4, new C(abstractC0108e3, abstractC0108e));
            }
        }
        if (size3 >= C.f850h[Math.max(t(), abstractC0108e.t()) + 1]) {
            return new C(this, abstractC0108e);
        }
        s0 s0Var = new s0(4);
        s0Var.B(this);
        s0Var.B(abstractC0108e);
        Stack stack = (Stack) s0Var.f200b;
        AbstractC0108e abstractC0108e5 = (AbstractC0108e) stack.pop();
        while (!stack.isEmpty()) {
            abstractC0108e5 = new C((AbstractC0108e) stack.pop(), abstractC0108e5);
        }
        return abstractC0108e5;
    }

    public final void r(byte[] bArr, int i10, int i11, int i12) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(AbstractC4307q.e(30, i10, "Source offset < 0: "));
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException(AbstractC4307q.e(30, i11, "Target offset < 0: "));
        }
        if (i12 < 0) {
            throw new IndexOutOfBoundsException(AbstractC4307q.e(23, i12, "Length < 0: "));
        }
        int i13 = i10 + i12;
        if (i13 > size()) {
            throw new IndexOutOfBoundsException(AbstractC4307q.e(34, i13, "Source end offset < 0: "));
        }
        int i14 = i11 + i12;
        if (i14 > bArr.length) {
            throw new IndexOutOfBoundsException(AbstractC4307q.e(34, i14, "Target end offset < 0: "));
        }
        if (i12 > 0) {
            s(bArr, i10, i11, i12);
        }
    }

    public abstract void s(byte[] bArr, int i10, int i11, int i12);

    public abstract int size();

    public abstract int t();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public abstract boolean w();

    public abstract boolean x();

    public abstract int z(int i10, int i11, int i12);
}

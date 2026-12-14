package fl;

import Rh.C;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class t extends i {
    public final EnumC3320a m;

    public t(int i10, EnumC3320a enumC3320a, Function1 function1) {
        super(i10, function1);
        this.m = enumC3320a;
        if (enumC3320a != EnumC3320a.f44789a) {
            if (i10 < 1) {
                throw new IllegalArgumentException(C.j(i10, "Buffered channel capacity must be at least 1, but ", " was specified").toString());
            }
        } else {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + kotlin.jvm.internal.w.f50902a.b(i.class).v() + " instead").toString());
        }
    }

    @Override // fl.i
    public final boolean A() {
        return this.m == EnumC3320a.f44790b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
    
        r14 = Hf.c.s(r15, r14, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object M(java.lang.Object r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fl.t.M(java.lang.Object, boolean):java.lang.Object");
    }

    @Override // fl.i, fl.z
    public final Object n(Object obj) {
        return M(obj, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
    
        r1 = Hf.c.s(r2, r1, null);
     */
    @Override // fl.i, fl.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r1, kotlin.coroutines.Continuation r2) {
        /*
            r0 = this;
            r2 = 1
            java.lang.Object r2 = r0.M(r1, r2)
            boolean r2 = r2 instanceof fl.n
            if (r2 == 0) goto L20
            kotlin.jvm.functions.Function1 r2 = r0.f44816b
            if (r2 == 0) goto L1b
            il.z r1 = Hf.c.t(r2, r1)
            if (r1 == 0) goto L1b
            java.lang.Throwable r2 = r0.p()
            kotlin.jvm.internal.k.i(r1, r2)
            throw r1
        L1b:
            java.lang.Throwable r1 = r0.p()
            throw r1
        L20:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: fl.t.t(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

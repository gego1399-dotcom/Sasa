package pm;

import Rj.InterfaceC0848d;
import gm.C3465a;
import ie.i;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import jm.EnumC3996a;
import kotlin.collections.m;
import kotlin.jvm.internal.Intrinsics;
import lm.C4179a;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final mm.a f54062a;

    /* renamed from: b, reason: collision with root package name */
    public final A8.a f54063b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f54064c;

    /* renamed from: d, reason: collision with root package name */
    public ThreadLocal f54065d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f54066e;

    public a(mm.a scopeQualifier, A8.a aVar) {
        Intrinsics.d(scopeQualifier, "scopeQualifier");
        this.f54062a = scopeQualifier;
        this.f54063b = aVar;
        new ArrayList();
        this.f54064c = new LinkedHashSet();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0030, code lost:
    
        if (r4 == null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(Rj.InterfaceC0848d r9, mm.a r10) {
        /*
            r8 = this;
            java.lang.String r0 = "clazz"
            kotlin.jvm.internal.Intrinsics.d(r9, r0)
            A8.a r0 = r8.f54063b
            java.lang.Object r0 = r0.f691c
            ie.i r0 = (ie.i) r0
            jm.a r1 = jm.EnumC3996a.f50273a
            r0.getClass()
            jm.a r2 = jm.EnumC3996a.f50277e
            int r1 = r2.compareTo(r1)
            r2 = 0
            if (r1 > 0) goto L97
            java.lang.String r1 = ""
            r3 = 39
            if (r10 == 0) goto L32
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = " with qualifier '"
            r4.<init>(r5)
            r4.append(r10)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            if (r4 != 0) goto L33
        L32:
            r4 = r1
        L33:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "|- '"
            r5.<init>(r6)
            java.lang.String r7 = qm.a.a(r9)
            r5.append(r7)
            r5.append(r3)
            r5.append(r4)
            r5.append(r1)
            java.lang.String r1 = "..."
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            r0.getClass()
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.d(r1, r0)
            long r3 = bl.j.a()
            java.lang.Object r10 = r8.c(r10, r9, r2)
            long r1 = bl.k.a(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r6)
            java.lang.String r9 = qm.a.a(r9)
            r3.append(r9)
            java.lang.String r9 = "' in "
            r3.append(r9)
            io.sentry.util.g r9 = bl.C1543a.f23213b
            bl.c r9 = bl.c.f23220c
            long r1 = bl.C1543a.h(r1, r9)
            double r1 = (double) r1
            r4 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r1 = r1 / r4
            r3.append(r1)
            java.lang.String r9 = " ms"
            r3.append(r9)
            java.lang.String r9 = r3.toString()
            kotlin.jvm.internal.Intrinsics.d(r9, r0)
            return r10
        L97:
            java.lang.Object r9 = r8.c(r10, r9, r2)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: pm.a.a(Rj.d, mm.a):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d4, code lost:
    
        if (r0 != null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00f5, code lost:
    
        if (r0 == null) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(A8.a r11) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pm.a.b(A8.a):java.lang.Object");
    }

    public final Object c(mm.a aVar, InterfaceC0848d interfaceC0848d, C4179a c4179a) {
        m mVar;
        if (this.f54066e) {
            throw new C3465a("Scope '_root_' is closed");
        }
        A8.a aVar2 = this.f54063b;
        A8.a aVar3 = new A8.a((i) aVar2.f691c, this, interfaceC0848d, aVar, c4179a);
        if (c4179a == null) {
            return b(aVar3);
        }
        i iVar = (i) aVar2.f691c;
        EnumC3996a enumC3996a = EnumC3996a.f50273a;
        iVar.getClass();
        if (EnumC3996a.f50277e.compareTo(enumC3996a) <= 0) {
            String msg = "| >> parameters " + c4179a;
            Intrinsics.d(msg, "msg");
        }
        ThreadLocal threadLocal = this.f54065d;
        if (threadLocal == null || (mVar = (m) threadLocal.get()) == null) {
            mVar = new m();
            ThreadLocal threadLocal2 = new ThreadLocal();
            this.f54065d = threadLocal2;
            threadLocal2.set(mVar);
        }
        mVar.addFirst(c4179a);
        try {
            return b(aVar3);
        } finally {
            iVar.l("| << parameters");
            if (!mVar.isEmpty()) {
                mVar.removeFirst();
            }
            if (mVar.isEmpty()) {
                ThreadLocal threadLocal3 = this.f54065d;
                if (threadLocal3 != null) {
                    threadLocal3.remove();
                }
                this.f54065d = null;
            }
        }
    }

    public final String toString() {
        return "['_root_']";
    }
}

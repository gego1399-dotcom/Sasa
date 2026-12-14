package Em;

import java.lang.reflect.InvocationHandler;

/* loaded from: classes.dex */
public final class W implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f4414a = new Object[0];

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class f4415b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Y f4416c;

    public W(Y y6, Class cls) {
        this.f4416c = y6;
        this.f4415b = cls;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0043, code lost:
    
        r1 = Em.AbstractC0315u.b(r10, r0, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0047, code lost:
    
        r10.f4422a.put(r9, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x006b, code lost:
    
        r9 = (Em.AbstractC0315u) r2;
     */
    @Override // java.lang.reflect.InvocationHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.reflect.Method r9, java.lang.Object[] r10) {
        /*
            r7 = this;
            java.lang.Class r0 = r7.f4415b
            java.lang.Class r1 = r9.getDeclaringClass()
            java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
            if (r1 != r2) goto Lf
            java.lang.Object r8 = r9.invoke(r7, r10)
            return r8
        Lf:
            if (r10 == 0) goto L13
        L11:
            r4 = r10
            goto L16
        L13:
            java.lang.Object[] r10 = r7.f4414a
            goto L11
        L16:
            Em.c r10 = Em.N.f4359b
            boolean r1 = r10.e(r9)
            if (r1 == 0) goto L23
            java.lang.Object r8 = r10.d(r0, r8, r9, r4)
            return r8
        L23:
            Em.Y r10 = r7.f4416c
        L25:
            java.util.concurrent.ConcurrentHashMap r1 = r10.f4422a
            java.lang.Object r1 = r1.get(r9)
            boolean r2 = r1 instanceof Em.AbstractC0315u
            if (r2 == 0) goto L33
            Em.u r1 = (Em.AbstractC0315u) r1
        L31:
            r9 = r1
            goto L6f
        L33:
            if (r1 != 0) goto L5d
            java.lang.Object r2 = new java.lang.Object
            r2.<init>()
            monitor-enter(r2)
            java.util.concurrent.ConcurrentHashMap r1 = r10.f4422a     // Catch: java.lang.Throwable -> L4e
            java.lang.Object r1 = r1.putIfAbsent(r9, r2)     // Catch: java.lang.Throwable -> L4e
            if (r1 != 0) goto L59
            Em.u r1 = Em.AbstractC0315u.b(r10, r0, r9)     // Catch: java.lang.Throwable -> L51
            java.util.concurrent.ConcurrentHashMap r10 = r10.f4422a     // Catch: java.lang.Throwable -> L4e
            r10.put(r9, r1)     // Catch: java.lang.Throwable -> L4e
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4e
            goto L31
        L4e:
            r0 = move-exception
            r8 = r0
            goto L5b
        L51:
            r0 = move-exception
            r8 = r0
            java.util.concurrent.ConcurrentHashMap r10 = r10.f4422a     // Catch: java.lang.Throwable -> L4e
            r10.remove(r9)     // Catch: java.lang.Throwable -> L4e
            throw r8     // Catch: java.lang.Throwable -> L4e
        L59:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4e
            goto L5d
        L5b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L4e
            throw r8
        L5d:
            monitor-enter(r1)
            java.util.concurrent.ConcurrentHashMap r2 = r10.f4422a     // Catch: java.lang.Throwable -> L68
            java.lang.Object r2 = r2.get(r9)     // Catch: java.lang.Throwable -> L68
            if (r2 != 0) goto L6b
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L68
            goto L25
        L68:
            r0 = move-exception
            r8 = r0
            goto L80
        L6b:
            r9 = r2
            Em.u r9 = (Em.AbstractC0315u) r9     // Catch: java.lang.Throwable -> L68
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L68
        L6f:
            Em.C r1 = new Em.C
            Em.U r2 = r9.f4463a
            Gl.d r5 = r9.f4464b
            Em.o r6 = r9.f4465c
            r3 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r8 = r9.a(r1, r4)
            return r8
        L80:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L68
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Em.W.invoke(java.lang.Object, java.lang.reflect.Method, java.lang.Object[]):java.lang.Object");
    }
}

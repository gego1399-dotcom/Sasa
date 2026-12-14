package dl;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: dl.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3026C extends Aj.a implements Aj.g {

    /* renamed from: a, reason: collision with root package name */
    public static final C3025B f42928a = new C3025B(Aj.f.f839a, new com.deliveryhero.adtechsdk.di.b(21));

    public AbstractC3026C() {
        super(Aj.f.f839a);
    }

    public boolean C(Aj.k kVar) {
        return !(this instanceof O0);
    }

    public AbstractC3026C R(int i10) {
        il.h.a(i10);
        return new il.i(this, i10);
    }

    @Override // Aj.a, Aj.k
    public final Aj.i get(Aj.j key) {
        Aj.i iVar;
        Intrinsics.d(key, "key");
        if (key instanceof C3025B) {
            C3025B c3025b = (C3025B) key;
            Aj.j key2 = getKey();
            Intrinsics.d(key2, "key");
            if ((key2 == c3025b || c3025b.f42926b == key2) && (iVar = (Aj.i) c3025b.f42925a.invoke(this)) != null) {
                return iVar;
            }
        } else if (Aj.f.f839a == key) {
            return this;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        if (((Aj.i) r3.f42925a.invoke(r2)) == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        return Aj.l.f841a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        if (Aj.f.f839a == r3) goto L15;
     */
    @Override // Aj.a, Aj.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Aj.k minusKey(Aj.j r3) {
        /*
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.d(r3, r0)
            boolean r1 = r3 instanceof dl.C3025B
            if (r1 == 0) goto L25
            dl.B r3 = (dl.C3025B) r3
            Aj.j r1 = r2.getKey()
            kotlin.jvm.internal.Intrinsics.d(r1, r0)
            if (r1 == r3) goto L1a
            Aj.j r0 = r3.f42926b
            if (r0 != r1) goto L19
            goto L1a
        L19:
            return r2
        L1a:
            kotlin.jvm.functions.Function1 r3 = r3.f42925a
            java.lang.Object r3 = r3.invoke(r2)
            Aj.i r3 = (Aj.i) r3
            if (r3 == 0) goto L2c
            goto L29
        L25:
            Aj.f r0 = Aj.f.f839a
            if (r0 != r3) goto L2c
        L29:
            Aj.l r3 = Aj.l.f841a
            return r3
        L2c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: dl.AbstractC3026C.minusKey(Aj.j):Aj.k");
    }

    public abstract void o(Aj.k kVar, Runnable runnable);

    public void q(Aj.k kVar, Runnable runnable) {
        il.h.g(this, kVar, runnable);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + J.p(this);
    }
}

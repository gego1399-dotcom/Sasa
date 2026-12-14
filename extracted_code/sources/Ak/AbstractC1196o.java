package ak;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import kotlin.collections.ArraysKt;

/* renamed from: ak.o, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1196o {

    /* renamed from: a, reason: collision with root package name */
    public static final C1195n f20038a;

    /* renamed from: b, reason: collision with root package name */
    public static final C1195n f20039b;

    /* renamed from: c, reason: collision with root package name */
    public static final C1195n f20040c;

    /* renamed from: d, reason: collision with root package name */
    public static final C1195n f20041d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1195n f20042e;

    /* renamed from: f, reason: collision with root package name */
    public static final C1195n f20043f;

    /* renamed from: g, reason: collision with root package name */
    public static final C1195n f20044g;

    /* renamed from: h, reason: collision with root package name */
    public static final C1195n f20045h;

    /* renamed from: i, reason: collision with root package name */
    public static final C1195n f20046i;

    /* renamed from: j, reason: collision with root package name */
    public static final C1195n f20047j;

    /* renamed from: k, reason: collision with root package name */
    public static final C1171O f20048k;

    /* renamed from: l, reason: collision with root package name */
    public static final C1171O f20049l;
    public static final C1171O m;
    public static final Wk.q n;

    /* renamed from: o, reason: collision with root package name */
    public static final HashMap f20050o;

    static {
        c0 c0Var = c0.f20025c;
        C1195n c1195n = new C1195n(c0Var, 0);
        f20038a = c1195n;
        d0 d0Var = d0.f20029c;
        C1195n c1195n2 = new C1195n(d0Var, 1);
        f20039b = c1195n2;
        e0 e0Var = e0.f20030c;
        C1195n c1195n3 = new C1195n(e0Var, 2);
        f20040c = c1195n3;
        C1181Z c1181z = C1181Z.f20022c;
        C1195n c1195n4 = new C1195n(c1181z, 3);
        f20041d = c1195n4;
        f0 f0Var = f0.f20031c;
        C1195n c1195n5 = new C1195n(f0Var, 4);
        f20042e = c1195n5;
        b0 b0Var = b0.f20024c;
        C1195n c1195n6 = new C1195n(b0Var, 5);
        f20043f = c1195n6;
        C1180Y c1180y = C1180Y.f20021c;
        C1195n c1195n7 = new C1195n(c1180y, 6);
        f20044g = c1195n7;
        a0 a0Var = a0.f20023c;
        C1195n c1195n8 = new C1195n(a0Var, 7);
        f20045h = c1195n8;
        g0 g0Var = g0.f20032c;
        C1195n c1195n9 = new C1195n(g0Var, 8);
        f20046i = c1195n9;
        Collections.unmodifiableSet(ArraysKt.o0(new C1195n[]{c1195n, c1195n2, c1195n4, c1195n6}));
        HashMap hashMap = new HashMap(6);
        hashMap.put(c1195n2, 0);
        hashMap.put(c1195n, 0);
        hashMap.put(c1195n4, 1);
        hashMap.put(c1195n3, 1);
        hashMap.put(c1195n5, 2);
        Collections.unmodifiableMap(hashMap);
        f20047j = c1195n5;
        f20048k = new C1171O(2);
        f20049l = new C1171O(3);
        m = new C1171O(4);
        try {
            Iterator it = Arrays.asList(new Wk.q[0]).iterator();
            n = it.hasNext() ? (Wk.q) it.next() : Wk.q.f18070a;
            HashMap hashMap2 = new HashMap();
            f20050o = hashMap2;
            hashMap2.put(c0Var, c1195n);
            hashMap2.put(d0Var, c1195n2);
            hashMap2.put(e0Var, c1195n3);
            hashMap2.put(c1181z, c1195n4);
            hashMap2.put(f0Var, c1195n5);
            hashMap2.put(b0Var, c1195n6);
            hashMap2.put(c1180y, c1195n7);
            hashMap2.put(a0Var, c1195n8);
            hashMap2.put(g0Var, c1195n9);
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void a(int r8) {
        /*
            r0 = 16
            if (r8 == r0) goto L7
            java.lang.String r1 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto L9
        L7:
            java.lang.String r1 = "@NotNull method %s.%s must not return null"
        L9:
            r2 = 3
            r3 = 2
            if (r8 == r0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r3
        L10:
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.lang.String r5 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities"
            r6 = 1
            r7 = 0
            if (r8 == r6) goto L3a
            if (r8 == r2) goto L3a
            r2 = 5
            if (r8 == r2) goto L3a
            r2 = 7
            if (r8 == r2) goto L3a
            switch(r8) {
                case 9: goto L3a;
                case 10: goto L35;
                case 11: goto L30;
                case 12: goto L35;
                case 13: goto L30;
                case 14: goto L2b;
                case 15: goto L2b;
                case 16: goto L28;
                default: goto L23;
            }
        L23:
            java.lang.String r2 = "what"
            r4[r7] = r2
            goto L3e
        L28:
            r4[r7] = r5
            goto L3e
        L2b:
            java.lang.String r2 = "visibility"
            r4[r7] = r2
            goto L3e
        L30:
            java.lang.String r2 = "second"
            r4[r7] = r2
            goto L3e
        L35:
            java.lang.String r2 = "first"
            r4[r7] = r2
            goto L3e
        L3a:
            java.lang.String r2 = "from"
            r4[r7] = r2
        L3e:
            java.lang.String r2 = "toDescriptorVisibility"
            if (r8 == r0) goto L45
            r4[r6] = r5
            goto L47
        L45:
            r4[r6] = r2
        L47:
            switch(r8) {
                case 2: goto L70;
                case 3: goto L70;
                case 4: goto L6b;
                case 5: goto L6b;
                case 6: goto L66;
                case 7: goto L66;
                case 8: goto L61;
                case 9: goto L61;
                case 10: goto L5c;
                case 11: goto L5c;
                case 12: goto L57;
                case 13: goto L57;
                case 14: goto L52;
                case 15: goto L4f;
                case 16: goto L74;
                default: goto L4a;
            }
        L4a:
            java.lang.String r2 = "isVisible"
            r4[r3] = r2
            goto L74
        L4f:
            r4[r3] = r2
            goto L74
        L52:
            java.lang.String r2 = "isPrivate"
            r4[r3] = r2
            goto L74
        L57:
            java.lang.String r2 = "compare"
            r4[r3] = r2
            goto L74
        L5c:
            java.lang.String r2 = "compareLocal"
            r4[r3] = r2
            goto L74
        L61:
            java.lang.String r2 = "findInvisibleMember"
            r4[r3] = r2
            goto L74
        L66:
            java.lang.String r2 = "inSameFile"
            r4[r3] = r2
            goto L74
        L6b:
            java.lang.String r2 = "isVisibleWithAnyReceiver"
            r4[r3] = r2
            goto L74
        L70:
            java.lang.String r2 = "isVisibleIgnoringReceiver"
            r4[r3] = r2
        L74:
            java.lang.String r1 = java.lang.String.format(r1, r4)
            if (r8 == r0) goto L80
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            r8.<init>(r1)
            goto L85
        L80:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>(r1)
        L85:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ak.AbstractC1196o.a(int):void");
    }

    public static Integer b(C1195n c1195n, C1195n c1195n2) {
        if (c1195n == null) {
            a(12);
            throw null;
        }
        i0 i0Var = c1195n.f20036a;
        if (c1195n2 == null) {
            a(13);
            throw null;
        }
        i0 i0Var2 = c1195n2.f20036a;
        Integer a2 = i0Var.a(i0Var2);
        if (a2 != null) {
            return a2;
        }
        Integer a10 = i0Var2.a(i0Var);
        if (a10 != null) {
            return Integer.valueOf(-a10.intValue());
        }
        return null;
    }

    public static InterfaceC1194m c(Kk.d dVar, InterfaceC1194m interfaceC1194m, InterfaceC1191j interfaceC1191j) {
        InterfaceC1194m c2;
        if (interfaceC1194m == null) {
            a(8);
            throw null;
        }
        if (interfaceC1191j == null) {
            a(9);
            throw null;
        }
        for (InterfaceC1194m interfaceC1194m2 = (InterfaceC1194m) interfaceC1194m.c3(); interfaceC1194m2 != null && interfaceC1194m2.getVisibility() != f20043f; interfaceC1194m2 = (InterfaceC1194m) Ck.f.i(interfaceC1194m2, InterfaceC1194m.class, true)) {
            if (!interfaceC1194m2.getVisibility().a(dVar, interfaceC1194m2, interfaceC1191j)) {
                return interfaceC1194m2;
            }
        }
        if (!(interfaceC1194m instanceof dk.N) || (c2 = c(dVar, ((dk.O) ((dk.N) interfaceC1194m)).f42807F, interfaceC1191j)) == null) {
            return null;
        }
        return c2;
    }

    public static boolean d(InterfaceC1194m interfaceC1194m, InterfaceC1191j interfaceC1191j) {
        if (interfaceC1191j == null) {
            a(7);
            throw null;
        }
        C1171O f6 = Ck.f.f(interfaceC1191j);
        if (f6 != C1171O.f20015b) {
            return f6.equals(Ck.f.f(interfaceC1194m));
        }
        return false;
    }

    public static boolean e(C1195n c1195n) {
        if (c1195n != null) {
            return c1195n == f20038a || c1195n == f20039b;
        }
        a(14);
        throw null;
    }

    public static C1195n f(i0 i0Var) {
        if (i0Var == null) {
            a(15);
            throw null;
        }
        C1195n c1195n = (C1195n) f20050o.get(i0Var);
        if (c1195n != null) {
            return c1195n;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + i0Var);
    }
}

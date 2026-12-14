package com.google.android.gms.internal.measurement;

import hd.AbstractC3588u;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class Z5 {

    /* renamed from: b, reason: collision with root package name */
    public static final Z5 f30117b;

    /* renamed from: a, reason: collision with root package name */
    public final hd.V f30118a;

    static {
        int i10 = hd.V.f46247f;
        f30117b = new Z5(hd.t0.f46347h);
    }

    public Z5(hd.V v10) {
        this.f30118a = v10;
    }

    public static Z5 a(Z5 z5, hd.q0 q0Var) {
        long j10;
        if (q0Var.isEmpty()) {
            return z5;
        }
        HashMap hashMap = new HashMap(q0Var);
        hd.V v10 = z5.f30118a;
        hd.T t9 = new hd.T(hd.j0.f46294a);
        cc.i it = v10.iterator();
        while (true) {
            hd.F f6 = (hd.F) it;
            if (!f6.hasNext()) {
                for (String str : hashMap.keySet()) {
                    Object obj = hashMap.get(str);
                    int length = str.length();
                    if (length <= 19 && length != 0) {
                        boolean z6 = false;
                        long charAt = str.charAt(0) - '0';
                        if (charAt >= 1 && charAt <= 9) {
                            int i10 = 1;
                            while (true) {
                                if (i10 < length) {
                                    int charAt2 = str.charAt(i10) - '0';
                                    if ((charAt2 > 9) || (charAt2 < 0 ? true : z6)) {
                                        break;
                                    }
                                    charAt = (charAt * 10) + charAt2;
                                    i10++;
                                    z6 = false;
                                } else if (charAt >= 0 && charAt <= 2305843009213693951L) {
                                    j10 = charAt;
                                }
                            }
                        }
                    }
                    j10 = 0;
                    String str2 = j10 == 0 ? str : null;
                    if (obj instanceof String) {
                        t9.b(new Y5(4, j10, 0L, obj, str2));
                    } else if (obj instanceof byte[]) {
                        t9.b(new Y5(5, j10, 0L, obj, str2));
                    } else if (obj instanceof Boolean) {
                        t9.b(new Y5(((Boolean) obj).booleanValue() ? 1 : 0, j10, 0L, null, str2));
                    } else if (obj instanceof Long) {
                        t9.b(new Y5(2, j10, ((Long) obj).longValue(), null, str2));
                    } else {
                        if (!(obj instanceof Double)) {
                            String valueOf = String.valueOf(obj);
                            throw new IllegalStateException(A.B.r(new StringBuilder(str.length() + 28 + valueOf.length()), "Cannot serialize override ", str, ": ", valueOf));
                        }
                        t9.b(new Y5(3, j10, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null, str2));
                    }
                }
                return new Z5(t9.i());
            }
            Y5 y52 = (Y5) f6.next();
            Object obj2 = y52.f30088b;
            long j11 = y52.f30087a;
            if (obj2 == null) {
                obj2 = Long.toString(j11);
            }
            Object remove = hashMap.remove(obj2);
            if (remove == null) {
                t9.b(y52);
            } else if (remove instanceof String) {
                t9.b(new Y5(4, y52.f30087a, 0L, remove, y52.f30088b));
            } else if (remove instanceof byte[]) {
                t9.b(new Y5(5, y52.f30087a, 0L, remove, y52.f30088b));
            } else if (remove instanceof Boolean) {
                t9.b(new Y5(((Boolean) remove).booleanValue() ? 1 : 0, y52.f30087a, 0L, null, y52.f30088b));
            } else if (remove instanceof Long) {
                t9.b(new Y5(2, y52.f30087a, ((Long) remove).longValue(), null, y52.f30088b));
            } else {
                if (!(remove instanceof Double)) {
                    String str3 = y52.f30088b;
                    if (str3 == null) {
                        str3 = Long.toString(j11);
                    }
                    String obj3 = remove.toString();
                    throw new IllegalStateException(A.B.r(new StringBuilder(Rh.C.f(46, str3) + obj3.length()), "Cannot serialize override for existing flag ", str3, ": ", obj3));
                }
                t9.b(new Y5(3, y52.f30087a, Double.doubleToRawLongBits(((Double) remove).doubleValue()), null, y52.f30088b));
            }
        }
    }

    public static Z5 b() {
        return f30117b;
    }

    public static Z5 d(Y y6) {
        long j10;
        String str;
        Y5 y52;
        int I10 = y6.I();
        if (I10 < 0) {
            throw new C2364z0("Negative number of flags");
        }
        int i10 = hd.V.f46247f;
        hd.T t9 = new hd.T(hd.j0.f46294a);
        long j11 = 0;
        for (int i11 = 0; i11 < I10; i11++) {
            long J10 = y6.J();
            int i12 = (int) J10;
            long j12 = J10 >>> 3;
            if (j12 == 0) {
                j10 = 0;
                str = y6.y();
            } else {
                long j13 = j12 + j11;
                if (j13 > 2305843009213693951L) {
                    throw new C2364z0("Flag name larger than max size");
                }
                j10 = j13;
                str = null;
            }
            int i13 = i12 & 7;
            if (i13 == 0 || i13 == 1) {
                y52 = new Y5(i13, j10, 0L, null, str);
            } else if (i13 == 2) {
                y52 = new Y5(i13, j10, y6.J(), null, str);
            } else if (i13 == 3) {
                y52 = new Y5(i13, j10, Double.doubleToRawLongBits(y6.q()), null, str);
            } else if (i13 == 4) {
                y52 = new Y5(i13, j10, 0L, y6.y(), str);
            } else {
                if (i13 != 5) {
                    throw new C2364z0(A.B.j(i13, "Unrecognized flag type ", new StringBuilder(String.valueOf(i13).length() + 23)));
                }
                y52 = new Y5(i13, j10, 0L, y6.B(), str);
            }
            long j14 = y52.f30087a;
            if (j14 != 0) {
                j11 = j14;
            }
            t9.b(y52);
        }
        return new Z5(t9.i());
    }

    public final void c(Ll.g gVar) {
        cc.i it = this.f30118a.iterator();
        while (true) {
            hd.F f6 = (hd.F) it;
            if (!f6.hasNext()) {
                return;
            }
            Y5 y52 = (Y5) f6.next();
            String str = y52.f30088b;
            if (str == null) {
                str = Long.toString(y52.f30087a);
            }
            gVar.g(str, y52.a());
        }
    }

    public final hd.V e() {
        return this.f30118a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Z5)) {
            return false;
        }
        return this.f30118a.equals(((Z5) obj).f30118a);
    }

    public final int f() {
        return this.f30118a.size();
    }

    public final int hashCode() {
        hd.V v10 = this.f30118a;
        v10.getClass();
        return AbstractC3588u.k(v10);
    }
}

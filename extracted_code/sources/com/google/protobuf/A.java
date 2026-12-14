package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* loaded from: classes3.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public final A0 f33349a = new A0(16);

    /* renamed from: b, reason: collision with root package name */
    public boolean f33350b;

    static {
        new A(0);
    }

    public A() {
    }

    public static int a(V0 v02, int i10, Object obj) {
        int size;
        int F02;
        int D02 = AbstractC2680t.D0(i10);
        if (v02 == V0.f33409d) {
            D02 *= 2;
        }
        int i11 = 4;
        switch (v02.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                Logger logger = AbstractC2680t.f33522d;
                i11 = 8;
                return i11 + D02;
            case 1:
                ((Float) obj).getClass();
                Logger logger2 = AbstractC2680t.f33522d;
                return i11 + D02;
            case 2:
                i11 = AbstractC2680t.H0(((Long) obj).longValue());
                return i11 + D02;
            case 3:
                i11 = AbstractC2680t.H0(((Long) obj).longValue());
                return i11 + D02;
            case 4:
                i11 = AbstractC2680t.o0(((Integer) obj).intValue());
                return i11 + D02;
            case 5:
                ((Long) obj).getClass();
                Logger logger3 = AbstractC2680t.f33522d;
                i11 = 8;
                return i11 + D02;
            case 6:
                ((Integer) obj).getClass();
                Logger logger4 = AbstractC2680t.f33522d;
                return i11 + D02;
            case 7:
                ((Boolean) obj).getClass();
                Logger logger5 = AbstractC2680t.f33522d;
                i11 = 1;
                return i11 + D02;
            case 8:
                if (!(obj instanceof AbstractC2663k)) {
                    i11 = AbstractC2680t.C0((String) obj);
                    return i11 + D02;
                }
                Logger logger6 = AbstractC2680t.f33522d;
                size = ((AbstractC2663k) obj).size();
                F02 = AbstractC2680t.F0(size);
                i11 = F02 + size;
                return i11 + D02;
            case 9:
                Logger logger7 = AbstractC2680t.f33522d;
                i11 = ((InterfaceC2668m0) obj).getSerializedSize();
                return i11 + D02;
            case 10:
                Logger logger8 = AbstractC2680t.f33522d;
                size = ((InterfaceC2668m0) obj).getSerializedSize();
                F02 = AbstractC2680t.F0(size);
                i11 = F02 + size;
                return i11 + D02;
            case 11:
                if (obj instanceof AbstractC2663k) {
                    Logger logger9 = AbstractC2680t.f33522d;
                    size = ((AbstractC2663k) obj).size();
                    F02 = AbstractC2680t.F0(size);
                } else {
                    Logger logger10 = AbstractC2680t.f33522d;
                    size = ((byte[]) obj).length;
                    F02 = AbstractC2680t.F0(size);
                }
                i11 = F02 + size;
                return i11 + D02;
            case 12:
                i11 = AbstractC2680t.F0(((Integer) obj).intValue());
                return i11 + D02;
            case 13:
                i11 = obj instanceof N ? AbstractC2680t.o0(((N) obj).getNumber()) : AbstractC2680t.o0(((Integer) obj).intValue());
                return i11 + D02;
            case 14:
                ((Integer) obj).getClass();
                Logger logger11 = AbstractC2680t.f33522d;
                return i11 + D02;
            case 15:
                ((Long) obj).getClass();
                Logger logger12 = AbstractC2680t.f33522d;
                i11 = 8;
                return i11 + D02;
            case 16:
                i11 = AbstractC2680t.y0(((Integer) obj).intValue());
                return i11 + D02;
            case 17:
                i11 = AbstractC2680t.A0(((Long) obj).longValue());
                return i11 + D02;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0016, code lost:
    
        if ((r4 instanceof com.google.protobuf.InterfaceC2668m0) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001f, code lost:
    
        if ((r4 instanceof com.google.protobuf.N) == false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        if ((r4 instanceof byte[]) == false) goto L4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d(com.google.protobuf.G r3, java.lang.Object r4) {
        /*
            com.google.protobuf.V0 r0 = r3.f33380b
            java.nio.charset.Charset r1 = com.google.protobuf.V.f33406a
            r4.getClass()
            com.google.protobuf.W0 r0 = r0.f33413a
            int r0 = r0.ordinal()
            r1 = 1
            r2 = 0
            switch(r0) {
                case 0: goto L3a;
                case 1: goto L37;
                case 2: goto L34;
                case 3: goto L31;
                case 4: goto L2e;
                case 5: goto L2b;
                case 6: goto L22;
                case 7: goto L19;
                case 8: goto L14;
                default: goto L12;
            }
        L12:
            r1 = r2
            goto L3c
        L14:
            boolean r0 = r4 instanceof com.google.protobuf.InterfaceC2668m0
            if (r0 != 0) goto L3c
            goto L12
        L19:
            boolean r0 = r4 instanceof java.lang.Integer
            if (r0 != 0) goto L3c
            boolean r0 = r4 instanceof com.google.protobuf.N
            if (r0 == 0) goto L12
            goto L3c
        L22:
            boolean r0 = r4 instanceof com.google.protobuf.AbstractC2663k
            if (r0 != 0) goto L3c
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L12
            goto L3c
        L2b:
            boolean r1 = r4 instanceof java.lang.String
            goto L3c
        L2e:
            boolean r1 = r4 instanceof java.lang.Boolean
            goto L3c
        L31:
            boolean r1 = r4 instanceof java.lang.Double
            goto L3c
        L34:
            boolean r1 = r4 instanceof java.lang.Float
            goto L3c
        L37:
            boolean r1 = r4 instanceof java.lang.Long
            goto L3c
        L3a:
            boolean r1 = r4 instanceof java.lang.Integer
        L3c:
            if (r1 == 0) goto L3f
            return
        L3f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r3.f33379a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.protobuf.V0 r3 = r3.f33380b
            com.google.protobuf.W0 r3 = r3.f33413a
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r4}
            java.lang.String r4 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.A.d(com.google.protobuf.G, java.lang.Object):void");
    }

    public static void e(AbstractC2680t abstractC2680t, V0 v02, int i10, Object obj) {
        if (v02 == V0.f33409d) {
            abstractC2680t.b1(i10, 3);
            ((InterfaceC2668m0) obj).writeTo(abstractC2680t);
            abstractC2680t.b1(i10, 4);
        }
        abstractC2680t.b1(i10, v02.f33414b);
        switch (v02.ordinal()) {
            case 0:
                abstractC2680t.U0(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                abstractC2680t.S0(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                abstractC2680t.f1(((Long) obj).longValue());
                break;
            case 3:
                abstractC2680t.f1(((Long) obj).longValue());
                break;
            case 4:
                abstractC2680t.W0(((Integer) obj).intValue());
                break;
            case 5:
                abstractC2680t.U0(((Long) obj).longValue());
                break;
            case 6:
                abstractC2680t.S0(((Integer) obj).intValue());
                break;
            case 7:
                abstractC2680t.M0(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof AbstractC2663k)) {
                    abstractC2680t.a1((String) obj);
                    break;
                } else {
                    abstractC2680t.Q0((AbstractC2663k) obj);
                    break;
                }
            case 9:
                ((InterfaceC2668m0) obj).writeTo(abstractC2680t);
                break;
            case 10:
                abstractC2680t.Y0((InterfaceC2668m0) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC2663k)) {
                    byte[] bArr = (byte[]) obj;
                    abstractC2680t.O0(bArr.length, bArr);
                    break;
                } else {
                    abstractC2680t.Q0((AbstractC2663k) obj);
                    break;
                }
            case 12:
                abstractC2680t.d1(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof N)) {
                    abstractC2680t.W0(((Integer) obj).intValue());
                    break;
                } else {
                    abstractC2680t.W0(((N) obj).getNumber());
                    break;
                }
            case 14:
                abstractC2680t.S0(((Integer) obj).intValue());
                break;
            case 15:
                abstractC2680t.U0(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                abstractC2680t.d1((intValue >> 31) ^ (intValue << 1));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                abstractC2680t.f1((longValue >> 63) ^ (longValue << 1));
                break;
        }
    }

    public final void b() {
        A0 a02;
        if (this.f33350b) {
            return;
        }
        int i10 = 0;
        while (true) {
            a02 = this.f33349a;
            if (i10 >= a02.f33353b.size()) {
                break;
            }
            Map.Entry c2 = a02.c(i10);
            if (c2.getValue() instanceof J) {
                ((J) c2.getValue()).makeImmutable();
            }
            i10++;
        }
        if (!a02.f33355d) {
            for (int i11 = 0; i11 < a02.f33353b.size(); i11++) {
                Map.Entry c4 = a02.c(i11);
                if (((G) c4.getKey()).f33381c) {
                    c4.setValue(Collections.unmodifiableList((List) c4.getValue()));
                }
            }
            for (Map.Entry entry : a02.d()) {
                if (((G) entry.getKey()).f33381c) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        if (!a02.f33355d) {
            a02.f33354c = a02.f33354c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(a02.f33354c);
            a02.f33357f = a02.f33357f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(a02.f33357f);
            a02.f33355d = true;
        }
        this.f33350b = true;
    }

    public final void c(G g8, Object obj) {
        if (!g8.f33381c) {
            d(g8, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                d(g8, it.next());
            }
            obj = arrayList;
        }
        this.f33349a.put(g8, obj);
    }

    public final Object clone() {
        A0 a02;
        A a2 = new A();
        int i10 = 0;
        while (true) {
            a02 = this.f33349a;
            if (i10 >= a02.f33353b.size()) {
                break;
            }
            Map.Entry c2 = a02.c(i10);
            a2.c((G) c2.getKey(), c2.getValue());
            i10++;
        }
        for (Map.Entry entry : a02.d()) {
            a2.c((G) entry.getKey(), entry.getValue());
        }
        return a2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof A) {
            return this.f33349a.equals(((A) obj).f33349a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f33349a.hashCode();
    }

    public A(int i10) {
        b();
        b();
    }
}

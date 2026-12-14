package Ak;

import com.adjust.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: Ak.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0114k {

    /* renamed from: c, reason: collision with root package name */
    public static final C0114k f928c = new C0114k(0);

    /* renamed from: a, reason: collision with root package name */
    public final D f929a = new D(16);

    /* renamed from: b, reason: collision with root package name */
    public boolean f930b;

    public C0114k() {
    }

    public static int c(T t9, Object obj) {
        switch (t9.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                return 8;
            case 1:
                ((Float) obj).getClass();
                return 4;
            case 2:
                return C0111h.i(((Long) obj).longValue());
            case 3:
                return C0111h.i(((Long) obj).longValue());
            case 4:
                return C0111h.e(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                return 8;
            case 6:
                ((Integer) obj).getClass();
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                return 1;
            case 8:
                try {
                    byte[] bytes = ((String) obj).getBytes(Constants.ENCODING);
                    return C0111h.h(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e10) {
                    throw new RuntimeException("UTF-8 not supported.", e10);
                }
            case 9:
                return ((AbstractC0105b) obj).a();
            case 10:
                return C0111h.g((AbstractC0105b) obj);
            case 11:
                if (obj instanceof AbstractC0108e) {
                    AbstractC0108e abstractC0108e = (AbstractC0108e) obj;
                    return abstractC0108e.size() + C0111h.h(abstractC0108e.size());
                }
                byte[] bArr = (byte[]) obj;
                return C0111h.h(bArr.length) + bArr.length;
            case 12:
                return C0111h.h(((Integer) obj).intValue());
            case 13:
                return obj instanceof r ? C0111h.e(((r) obj).getNumber()) : C0111h.e(((Integer) obj).intValue());
            case 14:
                ((Integer) obj).getClass();
                return 4;
            case 15:
                ((Long) obj).getClass();
                return 8;
            case 16:
                int intValue = ((Integer) obj).intValue();
                return C0111h.h((intValue >> 31) ^ (intValue << 1));
            case 17:
                long longValue = ((Long) obj).longValue();
                return C0111h.i((longValue >> 63) ^ (longValue << 1));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(C0118o c0118o, Object obj) {
        T t9 = c0118o.f936b;
        int i10 = c0118o.f935a;
        if (!c0118o.f937c) {
            int j10 = C0111h.j(i10);
            if (t9 == T.f884e) {
                j10 *= 2;
            }
            return c(t9, obj) + j10;
        }
        int i11 = 0;
        for (Object obj2 : (List) obj) {
            int j11 = C0111h.j(i10);
            if (t9 == T.f884e) {
                j11 *= 2;
            }
            i11 += c(t9, obj2) + j11;
        }
        return i11;
    }

    public static boolean e(Map.Entry entry) {
        C0118o c0118o = (C0118o) entry.getKey();
        if (c0118o.f936b.f888a != U.f898j) {
            return true;
        }
        if (!c0118o.f937c) {
            Object value = entry.getValue();
            if (value instanceof AbstractC0105b) {
                return ((AbstractC0105b) value).isInitialized();
            }
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
        Iterator it = ((List) entry.getValue()).iterator();
        while (it.hasNext()) {
            if (!((AbstractC0105b) it.next()).isInitialized()) {
                return false;
            }
        }
        return true;
    }

    public static Object h(C0109f c0109f, T t9) {
        switch (t9.ordinal()) {
            case 0:
                return Double.valueOf(Double.longBitsToDouble(c0109f.j()));
            case 1:
                return Float.valueOf(Float.intBitsToFloat(c0109f.i()));
            case 2:
                return Long.valueOf(c0109f.l());
            case 3:
                return Long.valueOf(c0109f.l());
            case 4:
                return Integer.valueOf(c0109f.k());
            case 5:
                return Long.valueOf(c0109f.j());
            case 6:
                return Integer.valueOf(c0109f.i());
            case 7:
                return Boolean.valueOf(c0109f.l() != 0);
            case 8:
                int k10 = c0109f.k();
                int i10 = c0109f.f911b;
                int i11 = c0109f.f913d;
                if (k10 > i10 - i11 || k10 <= 0) {
                    return k10 == 0 ? "" : new String(c0109f.h(k10), Constants.ENCODING);
                }
                String str = new String(c0109f.f910a, i11, k10, Constants.ENCODING);
                c0109f.f913d += k10;
                return str;
            case 9:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 10:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 11:
                return c0109f.e();
            case 12:
                return Integer.valueOf(c0109f.k());
            case 13:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            case 14:
                return Integer.valueOf(c0109f.i());
            case 15:
                return Long.valueOf(c0109f.j());
            case 16:
                int k11 = c0109f.k();
                return Integer.valueOf((-(k11 & 1)) ^ (k11 >>> 1));
            case 17:
                long l10 = c0109f.l();
                return Long.valueOf((-(l10 & 1)) ^ (l10 >>> 1));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
    
        if ((r3 instanceof byte[]) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if ((r3 instanceof Ak.r) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        r0 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void j(Ak.T r2, java.lang.Object r3) {
        /*
            r3.getClass()
            Ak.U r2 = r2.f888a
            int r2 = r2.ordinal()
            r0 = 1
            r1 = 0
            switch(r2) {
                case 0: goto L36;
                case 1: goto L33;
                case 2: goto L30;
                case 3: goto L2d;
                case 4: goto L2a;
                case 5: goto L27;
                case 6: goto L1e;
                case 7: goto L12;
                case 8: goto Lf;
                default: goto Le;
            }
        Le:
            goto L38
        Lf:
            boolean r1 = r3 instanceof Ak.AbstractC0105b
            goto L38
        L12:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L1c
            boolean r2 = r3 instanceof Ak.r
            if (r2 == 0) goto L1b
            goto L1c
        L1b:
            r0 = r1
        L1c:
            r1 = r0
            goto L38
        L1e:
            boolean r2 = r3 instanceof Ak.AbstractC0108e
            if (r2 != 0) goto L1c
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L1b
            goto L1c
        L27:
            boolean r1 = r3 instanceof java.lang.String
            goto L38
        L2a:
            boolean r1 = r3 instanceof java.lang.Boolean
            goto L38
        L2d:
            boolean r1 = r3 instanceof java.lang.Double
            goto L38
        L30:
            boolean r1 = r3 instanceof java.lang.Float
            goto L38
        L33:
            boolean r1 = r3 instanceof java.lang.Long
            goto L38
        L36:
            boolean r1 = r3 instanceof java.lang.Integer
        L38:
            if (r1 == 0) goto L3b
            return
        L3b:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: Ak.C0114k.j(Ak.T, java.lang.Object):void");
    }

    public static void k(C0111h c0111h, T t9, Object obj) {
        switch (t9.ordinal()) {
            case 0:
                double doubleValue = ((Double) obj).doubleValue();
                c0111h.getClass();
                c0111h.K(Double.doubleToRawLongBits(doubleValue));
                break;
            case 1:
                float floatValue = ((Float) obj).floatValue();
                c0111h.getClass();
                c0111h.J(Float.floatToRawIntBits(floatValue));
                break;
            case 2:
                c0111h.M(((Long) obj).longValue());
                break;
            case 3:
                c0111h.M(((Long) obj).longValue());
                break;
            case 4:
                c0111h.D(((Integer) obj).intValue());
                break;
            case 5:
                c0111h.K(((Long) obj).longValue());
                break;
            case 6:
                c0111h.J(((Integer) obj).intValue());
                break;
            case 7:
                c0111h.G(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 8:
                c0111h.getClass();
                byte[] bytes = ((String) obj).getBytes(Constants.ENCODING);
                c0111h.L(bytes.length);
                c0111h.I(bytes);
                break;
            case 9:
                c0111h.getClass();
                ((AbstractC0105b) obj).d(c0111h);
                break;
            case 10:
                c0111h.F((AbstractC0105b) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC0108e)) {
                    byte[] bArr = (byte[]) obj;
                    c0111h.getClass();
                    c0111h.L(bArr.length);
                    c0111h.I(bArr);
                    break;
                } else {
                    AbstractC0108e abstractC0108e = (AbstractC0108e) obj;
                    c0111h.getClass();
                    c0111h.L(abstractC0108e.size());
                    c0111h.H(abstractC0108e);
                    break;
                }
            case 12:
                c0111h.L(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof r)) {
                    c0111h.D(((Integer) obj).intValue());
                    break;
                } else {
                    c0111h.D(((r) obj).getNumber());
                    break;
                }
            case 14:
                c0111h.J(((Integer) obj).intValue());
                break;
            case 15:
                c0111h.K(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                c0111h.L((intValue >> 31) ^ (intValue << 1));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                c0111h.M((longValue >> 63) ^ (longValue << 1));
                break;
        }
    }

    public final void a(C0118o c0118o, Object obj) {
        List list;
        if (!c0118o.f937c) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        j(c0118o.f936b, obj);
        D d7 = this.f929a;
        Object obj2 = d7.get(c0118o);
        if (obj2 == null) {
            list = new ArrayList();
            d7.put(c0118o, list);
        } else {
            list = (List) obj2;
        }
        list.add(obj);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0114k clone() {
        D d7;
        C0114k c0114k = new C0114k();
        int i10 = 0;
        while (true) {
            d7 = this.f929a;
            if (i10 >= d7.f859b.size()) {
                break;
            }
            Map.Entry entry = (Map.Entry) d7.f859b.get(i10);
            c0114k.i((C0118o) entry.getKey(), entry.getValue());
            i10++;
        }
        for (Map.Entry entry2 : d7.c()) {
            c0114k.i((C0118o) entry2.getKey(), entry2.getValue());
        }
        return c0114k;
    }

    public final void f() {
        if (this.f930b) {
            return;
        }
        D d7 = this.f929a;
        if (!d7.f861d) {
            for (int i10 = 0; i10 < d7.f859b.size(); i10++) {
                Map.Entry entry = (Map.Entry) d7.f859b.get(i10);
                if (((C0118o) entry.getKey()).f937c) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
            for (Map.Entry entry2 : d7.c()) {
                if (((C0118o) entry2.getKey()).f937c) {
                    entry2.setValue(Collections.unmodifiableList((List) entry2.getValue()));
                }
            }
        }
        if (!d7.f861d) {
            d7.f860c = d7.f860c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(d7.f860c);
            d7.f861d = true;
        }
        this.f930b = true;
    }

    public final void g(Map.Entry entry) {
        C0118o c0118o = (C0118o) entry.getKey();
        Object value = entry.getValue();
        boolean z5 = c0118o.f937c;
        D d7 = this.f929a;
        if (z5) {
            Object obj = d7.get(c0118o);
            if (obj == null) {
                obj = new ArrayList();
            }
            for (Object obj2 : (List) value) {
                List list = (List) obj;
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj2 = bArr2;
                }
                list.add(obj2);
            }
            d7.put(c0118o, obj);
            return;
        }
        if (c0118o.f936b.f888a != U.f898j) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            d7.put(c0118o, value);
            return;
        }
        Object obj3 = d7.get(c0118o);
        if (obj3 != null) {
            d7.put(c0118o, ((AbstractC0105b) obj3).c().c((AbstractC0120q) ((AbstractC0105b) value)).a());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        d7.put(c0118o, value);
    }

    public final void i(C0118o c0118o, Object obj) {
        boolean z5 = c0118o.f937c;
        T t9 = c0118o.f936b;
        if (!z5) {
            j(t9, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                j(t9, it.next());
            }
            obj = arrayList;
        }
        this.f929a.put(c0118o, obj);
    }

    public C0114k(int i10) {
        f();
    }
}

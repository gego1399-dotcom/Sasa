package Ig;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class C extends y {

    /* renamed from: h, reason: collision with root package name */
    public static final Object f7947h = new Object();

    /* renamed from: g, reason: collision with root package name */
    public Object[] f7948g;

    @Override // Ig.y
    public final void D() {
        Map map = (Map) p(Map.class, x.f8061c);
        B b7 = new B(x.f8062d, map.entrySet().toArray(new Object[map.size()]), 0);
        Object[] objArr = this.f7948g;
        int i10 = this.f8070a;
        objArr[i10 - 1] = b7;
        this.f8071b[i10 - 1] = 3;
        if (b7.hasNext()) {
            m(b7.next());
        }
    }

    @Override // Ig.y
    public final void F() {
        x xVar = x.f8062d;
        B b7 = (B) p(B.class, xVar);
        if (b7.f7944a != xVar || b7.hasNext()) {
            throw l(b7, xVar);
        }
        this.f8072c[this.f8070a - 1] = null;
        o();
    }

    @Override // Ig.y
    public final void I0() {
        x xVar = x.f8060b;
        B b7 = (B) p(B.class, xVar);
        if (b7.f7944a != xVar || b7.hasNext()) {
            throw l(b7, xVar);
        }
        o();
    }

    @Override // Ig.y
    public final void N() {
        if (this.f8075f) {
            throw new C0533t("Cannot skip unexpected " + d() + " at " + a());
        }
        int i10 = this.f8070a;
        if (i10 > 1) {
            this.f8072c[i10 - 2] = "null";
        }
        Object obj = i10 != 0 ? this.f7948g[i10 - 1] : null;
        if (obj instanceof B) {
            throw new C0533t("Expected a value but was " + d() + " at path " + a());
        }
        if (obj instanceof Map.Entry) {
            Object[] objArr = this.f7948g;
            int i11 = i10 - 1;
            objArr[i11] = ((Map.Entry) objArr[i11]).getValue();
        } else {
            if (i10 > 0) {
                o();
                return;
            }
            throw new C0533t("Expected a value but was " + d() + " at path " + a());
        }
    }

    @Override // Ig.y
    public final void N0() {
        List list = (List) p(List.class, x.f8059a);
        B b7 = new B(x.f8060b, list.toArray(new Object[list.size()]), 0);
        Object[] objArr = this.f7948g;
        int i10 = this.f8070a;
        objArr[i10 - 1] = b7;
        this.f8071b[i10 - 1] = 1;
        this.f8073d[i10 - 1] = 0;
        if (b7.hasNext()) {
            m(b7.next());
        }
    }

    @Override // Ig.y
    public final String W0() {
        int i10 = this.f8070a;
        Object obj = i10 != 0 ? this.f7948g[i10 - 1] : null;
        if (obj instanceof String) {
            o();
            return (String) obj;
        }
        if (obj instanceof Number) {
            o();
            return obj.toString();
        }
        if (obj == f7947h) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw l(obj, x.f8064f);
    }

    @Override // Ig.y
    public final boolean b() {
        Boolean bool = (Boolean) p(Boolean.class, x.f8066h);
        o();
        return bool.booleanValue();
    }

    @Override // Ig.y
    public final void c() {
        p(Void.class, x.f8067i);
        o();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Arrays.fill(this.f7948g, 0, this.f8070a, (Object) null);
        this.f7948g[0] = f7947h;
        this.f8071b[0] = 8;
        this.f8070a = 1;
    }

    @Override // Ig.y
    public final x d() {
        int i10 = this.f8070a;
        if (i10 == 0) {
            return x.f8068j;
        }
        Object obj = this.f7948g[i10 - 1];
        if (obj instanceof B) {
            return ((B) obj).f7944a;
        }
        if (obj instanceof List) {
            return x.f8059a;
        }
        if (obj instanceof Map) {
            return x.f8061c;
        }
        if (obj instanceof Map.Entry) {
            return x.f8063e;
        }
        if (obj instanceof String) {
            return x.f8064f;
        }
        if (obj instanceof Boolean) {
            return x.f8066h;
        }
        if (obj instanceof Number) {
            return x.f8065g;
        }
        if (obj == null) {
            return x.f8067i;
        }
        if (obj == f7947h) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw l(obj, "a JSON value");
    }

    @Override // Ig.y
    public final y e() {
        C c2 = new C(this);
        c2.f7948g = (Object[]) this.f7948g.clone();
        for (int i10 = 0; i10 < c2.f8070a; i10++) {
            Object[] objArr = c2.f7948g;
            Object obj = objArr[i10];
            if (obj instanceof B) {
                B b7 = (B) obj;
                objArr[i10] = new B(b7.f7944a, b7.f7945b, b7.f7946c);
            }
        }
        return c2;
    }

    @Override // Ig.y
    public final void f() {
        if (hasNext()) {
            m(l0());
        }
    }

    @Override // Ig.y
    public final int h(w wVar) {
        x xVar = x.f8063e;
        Map.Entry entry = (Map.Entry) p(Map.Entry.class, xVar);
        Object key = entry.getKey();
        if (!(key instanceof String)) {
            throw l(key, xVar);
        }
        String str = (String) key;
        int length = wVar.f8057a.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (wVar.f8057a[i10].equals(str)) {
                this.f7948g[this.f8070a - 1] = entry.getValue();
                this.f8072c[this.f8070a - 2] = str;
                return i10;
            }
        }
        return -1;
    }

    @Override // Ig.y
    public final boolean hasNext() {
        int i10 = this.f8070a;
        if (i10 == 0) {
            return false;
        }
        Object obj = this.f7948g[i10 - 1];
        return !(obj instanceof Iterator) || ((Iterator) obj).hasNext();
    }

    @Override // Ig.y
    public final int i(w wVar) {
        int i10 = this.f8070a;
        Object obj = i10 != 0 ? this.f7948g[i10 - 1] : null;
        if (!(obj instanceof String)) {
            if (obj != f7947h) {
                return -1;
            }
            throw new IllegalStateException("JsonReader is closed");
        }
        String str = (String) obj;
        int length = wVar.f8057a.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (wVar.f8057a[i11].equals(str)) {
                o();
                return i11;
            }
        }
        return -1;
    }

    @Override // Ig.y
    public final void j() {
        if (!this.f8075f) {
            this.f7948g[this.f8070a - 1] = ((Map.Entry) p(Map.Entry.class, x.f8063e)).getValue();
            this.f8072c[this.f8070a - 2] = "null";
        } else {
            x d7 = d();
            l0();
            throw new C0533t("Cannot skip unexpected " + d7 + " at " + a());
        }
    }

    public final String l0() {
        x xVar = x.f8063e;
        Map.Entry entry = (Map.Entry) p(Map.Entry.class, xVar);
        Object key = entry.getKey();
        if (!(key instanceof String)) {
            throw l(key, xVar);
        }
        String str = (String) key;
        this.f7948g[this.f8070a - 1] = entry.getValue();
        this.f8072c[this.f8070a - 2] = str;
        return str;
    }

    public final void m(Object obj) {
        int i10 = this.f8070a;
        if (i10 == this.f7948g.length) {
            if (i10 == 256) {
                throw new C0533t("Nesting too deep at " + a());
            }
            int[] iArr = this.f8071b;
            this.f8071b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f8072c;
            this.f8072c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f8073d;
            this.f8073d = Arrays.copyOf(iArr2, iArr2.length * 2);
            Object[] objArr = this.f7948g;
            this.f7948g = Arrays.copyOf(objArr, objArr.length * 2);
        }
        Object[] objArr2 = this.f7948g;
        int i11 = this.f8070a;
        this.f8070a = i11 + 1;
        objArr2[i11] = obj;
    }

    @Override // Ig.y
    public final double nextDouble() {
        double parseDouble;
        x xVar = x.f8065g;
        Object p10 = p(Object.class, xVar);
        if (p10 instanceof Number) {
            parseDouble = ((Number) p10).doubleValue();
        } else {
            if (!(p10 instanceof String)) {
                throw l(p10, xVar);
            }
            try {
                parseDouble = Double.parseDouble((String) p10);
            } catch (NumberFormatException unused) {
                throw l(p10, xVar);
            }
        }
        if (this.f8074e || !(Double.isNaN(parseDouble) || Double.isInfinite(parseDouble))) {
            o();
            return parseDouble;
        }
        throw new u("JSON forbids NaN and infinities: " + parseDouble + " at path " + a());
    }

    @Override // Ig.y
    public final int nextInt() {
        int intValueExact;
        x xVar = x.f8065g;
        Object p10 = p(Object.class, xVar);
        if (p10 instanceof Number) {
            intValueExact = ((Number) p10).intValue();
        } else {
            if (!(p10 instanceof String)) {
                throw l(p10, xVar);
            }
            try {
                try {
                    intValueExact = Integer.parseInt((String) p10);
                } catch (NumberFormatException unused) {
                    throw l(p10, xVar);
                }
            } catch (NumberFormatException unused2) {
                intValueExact = new BigDecimal((String) p10).intValueExact();
            }
        }
        o();
        return intValueExact;
    }

    @Override // Ig.y
    public final long nextLong() {
        long longValueExact;
        x xVar = x.f8065g;
        Object p10 = p(Object.class, xVar);
        if (p10 instanceof Number) {
            longValueExact = ((Number) p10).longValue();
        } else {
            if (!(p10 instanceof String)) {
                throw l(p10, xVar);
            }
            try {
                try {
                    longValueExact = Long.parseLong((String) p10);
                } catch (NumberFormatException unused) {
                    throw l(p10, xVar);
                }
            } catch (NumberFormatException unused2) {
                longValueExact = new BigDecimal((String) p10).longValueExact();
            }
        }
        o();
        return longValueExact;
    }

    public final void o() {
        int i10 = this.f8070a;
        int i11 = i10 - 1;
        this.f8070a = i11;
        Object[] objArr = this.f7948g;
        objArr[i11] = null;
        this.f8071b[i11] = 0;
        if (i11 > 0) {
            int[] iArr = this.f8073d;
            int i12 = i10 - 2;
            iArr[i12] = iArr[i12] + 1;
            Object obj = objArr[i10 - 2];
            if (obj instanceof Iterator) {
                Iterator it = (Iterator) obj;
                if (it.hasNext()) {
                    m(it.next());
                }
            }
        }
    }

    public final Object p(Class cls, x xVar) {
        int i10 = this.f8070a;
        Object obj = i10 != 0 ? this.f7948g[i10 - 1] : null;
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        if (obj == null && xVar == x.f8067i) {
            return null;
        }
        if (obj == f7947h) {
            throw new IllegalStateException("JsonReader is closed");
        }
        throw l(obj, xVar);
    }
}

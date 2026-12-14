package hd;

import com.google.android.recaptcha.internal.C2406d5;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: hd.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3587t extends AbstractMap implements Serializable {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f46337j = new Object();

    /* renamed from: a, reason: collision with root package name */
    public transient Object f46338a;

    /* renamed from: b, reason: collision with root package name */
    public transient int[] f46339b;

    /* renamed from: c, reason: collision with root package name */
    public transient Object[] f46340c;

    /* renamed from: d, reason: collision with root package name */
    public transient Object[] f46341d;

    /* renamed from: e, reason: collision with root package name */
    public transient int f46342e;

    /* renamed from: f, reason: collision with root package name */
    public transient int f46343f;

    /* renamed from: g, reason: collision with root package name */
    public transient r f46344g;

    /* renamed from: h, reason: collision with root package name */
    public transient r f46345h;

    /* renamed from: i, reason: collision with root package name */
    public transient C2406d5 f46346i;

    public static C3587t a() {
        C3587t c3587t = new C3587t();
        c3587t.f(3);
        return c3587t;
    }

    public static C3587t b(int i10) {
        C3587t c3587t = new C3587t();
        c3587t.f(i10);
        return c3587t;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        int readInt = objectInputStream.readInt();
        if (readInt < 0) {
            throw new InvalidObjectException(j0.f.f(readInt, "Invalid size: "));
        }
        f(readInt);
        for (int i10 = 0; i10 < readInt; i10++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Map c2 = c();
        Iterator it = c2 != null ? c2.entrySet().iterator() : new C3585q(this, 1);
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    public final Map c() {
        Object obj = this.f46338a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (h()) {
            return;
        }
        this.f46342e += 32;
        Map c2 = c();
        if (c2 != null) {
            this.f46342e = Math.min(Math.max(size(), 3), 1073741823);
            c2.clear();
            this.f46338a = null;
            this.f46343f = 0;
            return;
        }
        Arrays.fill(k(), 0, this.f46343f, (Object) null);
        Arrays.fill(l(), 0, this.f46343f, (Object) null);
        Object obj = this.f46338a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(j(), 0, this.f46343f, 0);
        this.f46343f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map c2 = c();
        return c2 != null ? c2.containsKey(obj) : e(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map c2 = c();
        if (c2 != null) {
            return c2.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.f46343f; i10++) {
            if (Ol.l.w(obj, l()[i10])) {
                return true;
            }
        }
        return false;
    }

    public final int d() {
        return (1 << (this.f46342e & 31)) - 1;
    }

    public final int e(Object obj) {
        if (h()) {
            return -1;
        }
        int x02 = za.f.x0(obj);
        int d7 = d();
        Object obj2 = this.f46338a;
        Objects.requireNonNull(obj2);
        int r5 = AbstractC3588u.r(x02 & d7, obj2);
        if (r5 == 0) {
            return -1;
        }
        int i10 = ~d7;
        int i11 = x02 & i10;
        do {
            int i12 = r5 - 1;
            int i13 = j()[i12];
            if ((i13 & i10) == i11 && Ol.l.w(obj, k()[i12])) {
                return i12;
            }
            r5 = i13 & d7;
        } while (r5 != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        r rVar = this.f46345h;
        if (rVar != null) {
            return rVar;
        }
        r rVar2 = new r(this, 0);
        this.f46345h = rVar2;
        return rVar2;
    }

    public final void f(int i10) {
        P4.y.j("Expected size must be >= 0", i10 >= 0);
        this.f46342e = Math.min(Math.max(i10, 1), 1073741823);
    }

    public final void g(int i10, int i11) {
        Object obj = this.f46338a;
        Objects.requireNonNull(obj);
        int[] j10 = j();
        Object[] k10 = k();
        Object[] l10 = l();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            k10[i10] = null;
            l10[i10] = null;
            j10[i10] = 0;
            return;
        }
        Object obj2 = k10[i12];
        k10[i10] = obj2;
        l10[i10] = l10[i12];
        k10[i12] = null;
        l10[i12] = null;
        j10[i10] = j10[i12];
        j10[i12] = 0;
        int x02 = za.f.x0(obj2) & i11;
        int r5 = AbstractC3588u.r(x02, obj);
        if (r5 == size) {
            AbstractC3588u.s(x02, i10 + 1, obj);
            return;
        }
        while (true) {
            int i13 = r5 - 1;
            int i14 = j10[i13];
            int i15 = i14 & i11;
            if (i15 == size) {
                j10[i13] = AbstractC3588u.m(i14, i10 + 1, i11);
                return;
            }
            r5 = i15;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map c2 = c();
        if (c2 != null) {
            return c2.get(obj);
        }
        int e10 = e(obj);
        if (e10 == -1) {
            return null;
        }
        return l()[e10];
    }

    public final boolean h() {
        return this.f46338a == null;
    }

    public final Object i(Object obj) {
        if (!h()) {
            int d7 = d();
            Object obj2 = this.f46338a;
            Objects.requireNonNull(obj2);
            int o3 = AbstractC3588u.o(obj, null, d7, obj2, j(), k(), null);
            if (o3 != -1) {
                Object obj3 = l()[o3];
                g(o3, d7);
                this.f46343f--;
                this.f46342e += 32;
                return obj3;
            }
        }
        return f46337j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final int[] j() {
        int[] iArr = this.f46339b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] k() {
        Object[] objArr = this.f46340c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        r rVar = this.f46344g;
        if (rVar != null) {
            return rVar;
        }
        r rVar2 = new r(this, 1);
        this.f46344g = rVar2;
        return rVar2;
    }

    public final Object[] l() {
        Object[] objArr = this.f46341d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int m(int i10, int i11, int i12, int i13) {
        Object d7 = AbstractC3588u.d(i11);
        int i14 = i11 - 1;
        if (i13 != 0) {
            AbstractC3588u.s(i12 & i14, i13 + 1, d7);
        }
        Object obj = this.f46338a;
        Objects.requireNonNull(obj);
        int[] j10 = j();
        for (int i15 = 0; i15 <= i10; i15++) {
            int r5 = AbstractC3588u.r(i15, obj);
            while (r5 != 0) {
                int i16 = r5 - 1;
                int i17 = j10[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int r6 = AbstractC3588u.r(i19, d7);
                AbstractC3588u.s(i19, r5, d7);
                j10[i16] = AbstractC3588u.m(i18, r6, i14);
                r5 = i17 & i10;
            }
        }
        this.f46338a = d7;
        this.f46342e = AbstractC3588u.m(this.f46342e, 32 - Integer.numberOfLeadingZeros(i14), 31);
        return i14;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00eb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00fe -> B:43:0x00e4). Please report as a decompilation issue!!! */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object put(java.lang.Object r23, java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hd.C3587t.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map c2 = c();
        if (c2 != null) {
            return c2.remove(obj);
        }
        Object i10 = i(obj);
        if (i10 == f46337j) {
            return null;
        }
        return i10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map c2 = c();
        return c2 != null ? c2.size() : this.f46343f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C2406d5 c2406d5 = this.f46346i;
        if (c2406d5 != null) {
            return c2406d5;
        }
        C2406d5 c2406d52 = new C2406d5(2, this);
        this.f46346i = c2406d52;
        return c2406d52;
    }
}

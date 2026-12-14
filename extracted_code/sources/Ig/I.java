package Ig;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Set;

/* loaded from: classes4.dex */
public final class I extends AbstractMap implements Serializable {

    /* renamed from: i, reason: collision with root package name */
    public static final C1.g f7976i = new C1.g(4);

    /* renamed from: g, reason: collision with root package name */
    public G f7983g;

    /* renamed from: h, reason: collision with root package name */
    public G f7984h;

    /* renamed from: d, reason: collision with root package name */
    public int f7980d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f7981e = 0;

    /* renamed from: a, reason: collision with root package name */
    public final Comparator f7977a = f7976i;

    /* renamed from: c, reason: collision with root package name */
    public final H f7979c = new H();

    /* renamed from: b, reason: collision with root package name */
    public H[] f7978b = new H[16];

    /* renamed from: f, reason: collision with root package name */
    public int f7982f = 12;

    private Object writeReplace() throws ObjectStreamException {
        return new LinkedHashMap(this);
    }

    public final H a(Object obj, boolean z5) {
        int i10;
        H h6;
        boolean z6;
        H h10;
        H h11;
        H h12;
        H h13;
        H h14;
        H[] hArr = this.f7978b;
        int hashCode = obj.hashCode();
        int i11 = hashCode ^ ((hashCode >>> 20) ^ (hashCode >>> 12));
        int i12 = ((i11 >>> 7) ^ i11) ^ (i11 >>> 4);
        boolean z10 = true;
        int length = i12 & (hArr.length - 1);
        H h15 = hArr[length];
        C1.g gVar = f7976i;
        H h16 = null;
        Comparator comparator = this.f7977a;
        if (h15 != null) {
            Comparable comparable = comparator == gVar ? (Comparable) obj : null;
            while (true) {
                Object obj2 = h15.f7972f;
                i10 = comparable != null ? comparable.compareTo(obj2) : comparator.compare(obj, obj2);
                if (i10 == 0) {
                    return h15;
                }
                H h17 = i10 < 0 ? h15.f7968b : h15.f7969c;
                if (h17 == null) {
                    break;
                }
                h15 = h17;
            }
        } else {
            i10 = 0;
        }
        if (!z5) {
            return null;
        }
        H h18 = this.f7979c;
        if (h15 != null) {
            H h19 = h15;
            h6 = new H(h19, obj, i12, h18, h18.f7971e);
            if (i10 < 0) {
                h19.f7968b = h6;
            } else {
                h19.f7969c = h6;
            }
            b(h19, true);
        } else {
            if (comparator == gVar && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            h6 = new H(h15, obj, i12, h18, h18.f7971e);
            hArr[length] = h6;
        }
        int i13 = this.f7980d;
        this.f7980d = i13 + 1;
        if (i13 > this.f7982f) {
            H[] hArr2 = this.f7978b;
            int length2 = hArr2.length;
            int i14 = length2 * 2;
            H[] hArr3 = new H[i14];
            Ac.h hVar = new Ac.h(1);
            Ac.h hVar2 = new Ac.h(1);
            int i15 = 0;
            while (i15 < length2) {
                H h20 = hArr2[i15];
                if (h20 == null) {
                    z6 = z10;
                    h11 = h16;
                } else {
                    H h21 = h16;
                    for (H h22 = h20; h22 != null; h22 = h22.f7968b) {
                        h22.f7967a = h21;
                        h21 = h22;
                    }
                    int i16 = 0;
                    int i17 = 0;
                    while (true) {
                        if (h21 != null) {
                            z6 = z10;
                            H h23 = h21.f7967a;
                            h21.f7967a = h16;
                            H h24 = h21.f7969c;
                            while (true) {
                                H h25 = h24;
                                h10 = h23;
                                h23 = h25;
                                if (h23 == null) {
                                    break;
                                }
                                h23.f7967a = h10;
                                h24 = h23.f7968b;
                            }
                        } else {
                            H h26 = h21;
                            h21 = h16;
                            h10 = h26;
                            z6 = z10;
                        }
                        if (h21 == null) {
                            break;
                        }
                        if ((h21.f7973g & length2) == 0) {
                            i16++;
                        } else {
                            i17++;
                        }
                        h21 = h10;
                        z10 = z6;
                        h16 = null;
                    }
                    hVar.f746b = ((Integer.highestOneBit(i16) * 2) - 1) - i16;
                    hVar.f748d = 0;
                    hVar.f747c = 0;
                    h11 = null;
                    hVar.f749e = null;
                    hVar2.f746b = ((Integer.highestOneBit(i17) * 2) - 1) - i17;
                    hVar2.f748d = 0;
                    hVar2.f747c = 0;
                    hVar2.f749e = null;
                    H h27 = null;
                    while (h20 != null) {
                        h20.f7967a = h27;
                        H h28 = h20;
                        h20 = h20.f7968b;
                        h27 = h28;
                    }
                    while (true) {
                        if (h27 != null) {
                            H h29 = h27.f7967a;
                            h27.f7967a = null;
                            H h30 = h27.f7969c;
                            while (true) {
                                H h31 = h30;
                                h12 = h29;
                                h29 = h31;
                                if (h29 == null) {
                                    break;
                                }
                                h29.f7967a = h12;
                                h30 = h29.f7968b;
                            }
                        } else {
                            h12 = h27;
                            h27 = null;
                        }
                        if (h27 == null) {
                            break;
                        }
                        if ((h27.f7973g & length2) == 0) {
                            hVar.a(h27);
                        } else {
                            hVar2.a(h27);
                        }
                        h27 = h12;
                    }
                    if (i16 > 0) {
                        h13 = (H) hVar.f749e;
                        if (h13.f7967a != null) {
                            throw new IllegalStateException();
                        }
                    } else {
                        h13 = null;
                    }
                    hArr3[i15] = h13;
                    int i18 = i15 + length2;
                    if (i17 > 0) {
                        h14 = (H) hVar2.f749e;
                        if (h14.f7967a != null) {
                            throw new IllegalStateException();
                        }
                    } else {
                        h14 = null;
                    }
                    hArr3[i18] = h14;
                }
                i15++;
                h16 = h11;
                z10 = z6;
            }
            this.f7978b = hArr3;
            this.f7982f = (i14 / 4) + (i14 / 2);
        }
        this.f7981e++;
        return h6;
    }

    public final void b(H h6, boolean z5) {
        while (h6 != null) {
            H h10 = h6.f7968b;
            H h11 = h6.f7969c;
            int i10 = h10 != null ? h10.f7975i : 0;
            int i11 = h11 != null ? h11.f7975i : 0;
            int i12 = i10 - i11;
            if (i12 == -2) {
                H h12 = h11.f7968b;
                H h13 = h11.f7969c;
                int i13 = (h12 != null ? h12.f7975i : 0) - (h13 != null ? h13.f7975i : 0);
                if (i13 != -1 && (i13 != 0 || z5)) {
                    f(h11);
                }
                e(h6);
                if (z5) {
                    return;
                }
            } else if (i12 == 2) {
                H h14 = h10.f7968b;
                H h15 = h10.f7969c;
                int i14 = (h14 != null ? h14.f7975i : 0) - (h15 != null ? h15.f7975i : 0);
                if (i14 != 1 && (i14 != 0 || z5)) {
                    e(h10);
                }
                f(h6);
                if (z5) {
                    return;
                }
            } else if (i12 == 0) {
                h6.f7975i = i10 + 1;
                if (z5) {
                    return;
                }
            } else {
                h6.f7975i = Math.max(i10, i11) + 1;
                if (!z5) {
                    return;
                }
            }
            h6 = h6.f7967a;
        }
    }

    public final void c(H h6, boolean z5) {
        H h10;
        H h11;
        int i10;
        if (z5) {
            H h12 = h6.f7971e;
            h12.f7970d = h6.f7970d;
            h6.f7970d.f7971e = h12;
            h6.f7971e = null;
            h6.f7970d = null;
        }
        H h13 = h6.f7968b;
        H h14 = h6.f7969c;
        H h15 = h6.f7967a;
        int i11 = 0;
        if (h13 == null || h14 == null) {
            if (h13 != null) {
                d(h6, h13);
                h6.f7968b = null;
            } else if (h14 != null) {
                d(h6, h14);
                h6.f7969c = null;
            } else {
                d(h6, null);
            }
            b(h15, false);
            this.f7980d--;
            this.f7981e++;
            return;
        }
        if (h13.f7975i > h14.f7975i) {
            H h16 = h13.f7969c;
            while (true) {
                H h17 = h16;
                h11 = h13;
                h13 = h17;
                if (h13 == null) {
                    break;
                } else {
                    h16 = h13.f7969c;
                }
            }
        } else {
            H h18 = h14.f7968b;
            while (true) {
                h10 = h14;
                h14 = h18;
                if (h14 == null) {
                    break;
                } else {
                    h18 = h14.f7968b;
                }
            }
            h11 = h10;
        }
        c(h11, false);
        H h19 = h6.f7968b;
        if (h19 != null) {
            i10 = h19.f7975i;
            h11.f7968b = h19;
            h19.f7967a = h11;
            h6.f7968b = null;
        } else {
            i10 = 0;
        }
        H h20 = h6.f7969c;
        if (h20 != null) {
            i11 = h20.f7975i;
            h11.f7969c = h20;
            h20.f7967a = h11;
            h6.f7969c = null;
        }
        h11.f7975i = Math.max(i10, i11) + 1;
        d(h6, h11);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Arrays.fill(this.f7978b, (Object) null);
        this.f7980d = 0;
        this.f7981e++;
        H h6 = this.f7979c;
        H h10 = h6.f7970d;
        while (h10 != h6) {
            H h11 = h10.f7970d;
            h10.f7971e = null;
            h10.f7970d = null;
            h10 = h11;
        }
        h6.f7971e = h6;
        h6.f7970d = h6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        H h6 = null;
        if (obj != null) {
            try {
                h6 = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return h6 != null;
    }

    public final void d(H h6, H h10) {
        H h11 = h6.f7967a;
        h6.f7967a = null;
        if (h10 != null) {
            h10.f7967a = h11;
        }
        if (h11 == null) {
            int i10 = h6.f7973g;
            this.f7978b[i10 & (r0.length - 1)] = h10;
        } else if (h11.f7968b == h6) {
            h11.f7968b = h10;
        } else {
            h11.f7969c = h10;
        }
    }

    public final void e(H h6) {
        H h10 = h6.f7968b;
        H h11 = h6.f7969c;
        H h12 = h11.f7968b;
        H h13 = h11.f7969c;
        h6.f7969c = h12;
        if (h12 != null) {
            h12.f7967a = h6;
        }
        d(h6, h11);
        h11.f7968b = h6;
        h6.f7967a = h11;
        int max = Math.max(h10 != null ? h10.f7975i : 0, h12 != null ? h12.f7975i : 0) + 1;
        h6.f7975i = max;
        h11.f7975i = Math.max(max, h13 != null ? h13.f7975i : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        G g8 = this.f7983g;
        if (g8 != null) {
            return g8;
        }
        G g9 = new G(this, 0);
        this.f7983g = g9;
        return g9;
    }

    public final void f(H h6) {
        H h10 = h6.f7968b;
        H h11 = h6.f7969c;
        H h12 = h10.f7968b;
        H h13 = h10.f7969c;
        h6.f7968b = h13;
        if (h13 != null) {
            h13.f7967a = h6;
        }
        d(h6, h10);
        h10.f7969c = h6;
        h6.f7967a = h10;
        int max = Math.max(h11 != null ? h11.f7975i : 0, h13 != null ? h13.f7975i : 0) + 1;
        h6.f7975i = max;
        h10.f7975i = Math.max(max, h12 != null ? h12.f7975i : 0) + 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(java.lang.Object r3) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L9
            r1 = 0
            Ig.H r3 = r2.a(r3, r1)     // Catch: java.lang.ClassCastException -> L9
            goto La
        L9:
            r3 = r0
        La:
            if (r3 == 0) goto Lf
            java.lang.Object r3 = r3.f7974h
            return r3
        Lf:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Ig.I.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        G g8 = this.f7984h;
        if (g8 != null) {
            return g8;
        }
        G g9 = new G(this, 1);
        this.f7984h = g9;
        return g9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        H a2 = a(obj, true);
        Object obj3 = a2.f7974h;
        a2.f7974h = obj2;
        return obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object remove(java.lang.Object r3) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L9
            r1 = 0
            Ig.H r3 = r2.a(r3, r1)     // Catch: java.lang.ClassCastException -> L9
            goto La
        L9:
            r3 = r0
        La:
            if (r3 == 0) goto L10
            r1 = 1
            r2.c(r3, r1)
        L10:
            if (r3 == 0) goto L15
            java.lang.Object r3 = r3.f7974h
            return r3
        L15:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Ig.I.remove(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f7980d;
    }
}

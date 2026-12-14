package com.google.gson.internal.bind;

import A.B;
import Rh.C;
import com.google.gson.i;
import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.m;
import com.google.gson.n;
import com.google.gson.o;
import com.google.gson.q;
import com.google.gson.r;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import com.google.gson.y;
import g0.AbstractC3328c;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: A, reason: collision with root package name */
    public static final y f33263A;

    /* renamed from: B, reason: collision with root package name */
    public static final y f33264B;

    /* renamed from: a, reason: collision with root package name */
    public static final y f33265a = new TypeAdapters$31(Class.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$1
        @Override // com.google.gson.x
        public final Object b(Qe.a aVar) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.google.gson.x
        public final void c(Qe.b bVar, Object obj) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
        }
    }.a());

    /* renamed from: b, reason: collision with root package name */
    public static final y f33266b = new TypeAdapters$31(BitSet.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$2
        @Override // com.google.gson.x
        public final Object b(Qe.a aVar) {
            boolean z5;
            BitSet bitSet = new BitSet();
            aVar.N0();
            int l10 = aVar.l();
            int i10 = 0;
            while (l10 != 2) {
                int d7 = AbstractC3328c.d(l10);
                if (d7 == 5 || d7 == 6) {
                    int nextInt = aVar.nextInt();
                    if (nextInt == 0) {
                        z5 = false;
                    } else {
                        if (nextInt != 1) {
                            StringBuilder l11 = j0.f.l(nextInt, "Invalid bitset value ", ", expected 0 or 1; at path ");
                            l11.append(aVar.d(true));
                            throw new r(l11.toString());
                        }
                        z5 = true;
                    }
                } else {
                    if (d7 != 7) {
                        throw new r("Invalid bitset value type: " + B.E(l10) + "; at path " + aVar.d(false));
                    }
                    z5 = aVar.g();
                }
                if (z5) {
                    bitSet.set(i10);
                }
                i10++;
                l10 = aVar.l();
            }
            aVar.I0();
            return bitSet;
        }

        @Override // com.google.gson.x
        public final void c(Qe.b bVar, Object obj) {
            BitSet bitSet = (BitSet) obj;
            bVar.N0();
            int length = bitSet.length();
            for (int i10 = 0; i10 < length; i10++) {
                bVar.i(bitSet.get(i10) ? 1L : 0L);
            }
            bVar.I0();
        }
    }.a());

    /* renamed from: c, reason: collision with root package name */
    public static final x f33267c;

    /* renamed from: d, reason: collision with root package name */
    public static final y f33268d;

    /* renamed from: e, reason: collision with root package name */
    public static final y f33269e;

    /* renamed from: f, reason: collision with root package name */
    public static final y f33270f;

    /* renamed from: g, reason: collision with root package name */
    public static final y f33271g;

    /* renamed from: h, reason: collision with root package name */
    public static final y f33272h;

    /* renamed from: i, reason: collision with root package name */
    public static final y f33273i;

    /* renamed from: j, reason: collision with root package name */
    public static final y f33274j;

    /* renamed from: k, reason: collision with root package name */
    public static final x f33275k;

    /* renamed from: l, reason: collision with root package name */
    public static final y f33276l;
    public static final x m;
    public static final x n;

    /* renamed from: o, reason: collision with root package name */
    public static final x f33277o;

    /* renamed from: p, reason: collision with root package name */
    public static final y f33278p;

    /* renamed from: q, reason: collision with root package name */
    public static final y f33279q;

    /* renamed from: r, reason: collision with root package name */
    public static final y f33280r;

    /* renamed from: s, reason: collision with root package name */
    public static final y f33281s;

    /* renamed from: t, reason: collision with root package name */
    public static final y f33282t;
    public static final y u;

    /* renamed from: v, reason: collision with root package name */
    public static final y f33283v;

    /* renamed from: w, reason: collision with root package name */
    public static final y f33284w;

    /* renamed from: x, reason: collision with root package name */
    public static final y f33285x;

    /* renamed from: y, reason: collision with root package name */
    public static final y f33286y;

    /* renamed from: z, reason: collision with root package name */
    public static final x f33287z;

    static {
        x xVar = new x() { // from class: com.google.gson.internal.bind.TypeAdapters$3
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                int l10 = aVar.l();
                if (l10 != 9) {
                    return l10 == 6 ? Boolean.valueOf(Boolean.parseBoolean(aVar.W0())) : Boolean.valueOf(aVar.g());
                }
                aVar.i();
                return null;
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                bVar.j((Boolean) obj);
            }
        };
        f33267c = new x() { // from class: com.google.gson.internal.bind.TypeAdapters$4
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() != 9) {
                    return Boolean.valueOf(aVar.W0());
                }
                aVar.i();
                return null;
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                Boolean bool = (Boolean) obj;
                bVar.l(bool == null ? "null" : bool.toString());
            }
        };
        f33268d = new TypeAdapters$32(Boolean.TYPE, Boolean.class, xVar);
        f33269e = new TypeAdapters$32(Byte.TYPE, Byte.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$5
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() == 9) {
                    aVar.i();
                    return null;
                }
                try {
                    int nextInt = aVar.nextInt();
                    if (nextInt <= 255 && nextInt >= -128) {
                        return Byte.valueOf((byte) nextInt);
                    }
                    StringBuilder l10 = j0.f.l(nextInt, "Lossy conversion from ", " to byte; at path ");
                    l10.append(aVar.d(true));
                    throw new r(l10.toString());
                } catch (NumberFormatException e10) {
                    throw new r(e10);
                }
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                if (((Number) obj) == null) {
                    bVar.e();
                } else {
                    bVar.i(r4.byteValue());
                }
            }
        });
        f33270f = new TypeAdapters$32(Short.TYPE, Short.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$6
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() == 9) {
                    aVar.i();
                    return null;
                }
                try {
                    int nextInt = aVar.nextInt();
                    if (nextInt <= 65535 && nextInt >= -32768) {
                        return Short.valueOf((short) nextInt);
                    }
                    StringBuilder l10 = j0.f.l(nextInt, "Lossy conversion from ", " to short; at path ");
                    l10.append(aVar.d(true));
                    throw new r(l10.toString());
                } catch (NumberFormatException e10) {
                    throw new r(e10);
                }
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                if (((Number) obj) == null) {
                    bVar.e();
                } else {
                    bVar.i(r4.shortValue());
                }
            }
        });
        f33271g = new TypeAdapters$32(Integer.TYPE, Integer.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$7
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() == 9) {
                    aVar.i();
                    return null;
                }
                try {
                    return Integer.valueOf(aVar.nextInt());
                } catch (NumberFormatException e10) {
                    throw new r(e10);
                }
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                if (((Number) obj) == null) {
                    bVar.e();
                } else {
                    bVar.i(r4.intValue());
                }
            }
        });
        f33272h = new TypeAdapters$31(AtomicInteger.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$8
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                try {
                    return new AtomicInteger(aVar.nextInt());
                } catch (NumberFormatException e10) {
                    throw new r(e10);
                }
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                bVar.i(((AtomicInteger) obj).get());
            }
        }.a());
        f33273i = new TypeAdapters$31(AtomicBoolean.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$9
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                return new AtomicBoolean(aVar.g());
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                bVar.m(((AtomicBoolean) obj).get());
            }
        }.a());
        f33274j = new TypeAdapters$31(AtomicIntegerArray.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$10
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                ArrayList arrayList = new ArrayList();
                aVar.N0();
                while (aVar.hasNext()) {
                    try {
                        arrayList.add(Integer.valueOf(aVar.nextInt()));
                    } catch (NumberFormatException e10) {
                        throw new r(e10);
                    }
                }
                aVar.I0();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i10 = 0; i10 < size; i10++) {
                    atomicIntegerArray.set(i10, ((Integer) arrayList.get(i10)).intValue());
                }
                return atomicIntegerArray;
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                bVar.N0();
                int length = ((AtomicIntegerArray) obj).length();
                for (int i10 = 0; i10 < length; i10++) {
                    bVar.i(r6.get(i10));
                }
                bVar.I0();
            }
        }.a());
        f33275k = new x() { // from class: com.google.gson.internal.bind.TypeAdapters$11
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() == 9) {
                    aVar.i();
                    return null;
                }
                try {
                    return Long.valueOf(aVar.nextLong());
                } catch (NumberFormatException e10) {
                    throw new r(e10);
                }
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                Number number = (Number) obj;
                if (number == null) {
                    bVar.e();
                } else {
                    bVar.i(number.longValue());
                }
            }
        };
        new x() { // from class: com.google.gson.internal.bind.TypeAdapters$12
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() != 9) {
                    return Float.valueOf((float) aVar.nextDouble());
                }
                aVar.i();
                return null;
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                Number number = (Number) obj;
                if (number == null) {
                    bVar.e();
                    return;
                }
                if (!(number instanceof Float)) {
                    number = Float.valueOf(number.floatValue());
                }
                bVar.k(number);
            }
        };
        new x() { // from class: com.google.gson.internal.bind.TypeAdapters$13
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() != 9) {
                    return Double.valueOf(aVar.nextDouble());
                }
                aVar.i();
                return null;
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                Number number = (Number) obj;
                if (number == null) {
                    bVar.e();
                } else {
                    bVar.h(number.doubleValue());
                }
            }
        };
        f33276l = new TypeAdapters$32(Character.TYPE, Character.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$14
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() == 9) {
                    aVar.i();
                    return null;
                }
                String W02 = aVar.W0();
                if (W02.length() == 1) {
                    return Character.valueOf(W02.charAt(0));
                }
                StringBuilder v10 = C.v("Expecting character, got: ", W02, "; at ");
                v10.append(aVar.d(true));
                throw new r(v10.toString());
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                Character ch2 = (Character) obj;
                bVar.l(ch2 == null ? null : String.valueOf(ch2));
            }
        });
        x xVar2 = new x() { // from class: com.google.gson.internal.bind.TypeAdapters$15
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                int l10 = aVar.l();
                if (l10 != 9) {
                    return l10 == 8 ? Boolean.toString(aVar.g()) : aVar.W0();
                }
                aVar.i();
                return null;
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                bVar.l((String) obj);
            }
        };
        m = new x() { // from class: com.google.gson.internal.bind.TypeAdapters$16
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() == 9) {
                    aVar.i();
                    return null;
                }
                String W02 = aVar.W0();
                try {
                    return new BigDecimal(W02);
                } catch (NumberFormatException e10) {
                    StringBuilder v10 = C.v("Failed parsing '", W02, "' as BigDecimal; at path ");
                    v10.append(aVar.d(true));
                    throw new r(v10.toString(), e10);
                }
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                bVar.k((BigDecimal) obj);
            }
        };
        n = new x() { // from class: com.google.gson.internal.bind.TypeAdapters$17
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() == 9) {
                    aVar.i();
                    return null;
                }
                String W02 = aVar.W0();
                try {
                    return new BigInteger(W02);
                } catch (NumberFormatException e10) {
                    StringBuilder v10 = C.v("Failed parsing '", W02, "' as BigInteger; at path ");
                    v10.append(aVar.d(true));
                    throw new r(v10.toString(), e10);
                }
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                bVar.k((BigInteger) obj);
            }
        };
        f33277o = new x() { // from class: com.google.gson.internal.bind.TypeAdapters$18
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() != 9) {
                    return new com.google.gson.internal.f(aVar.W0());
                }
                aVar.i();
                return null;
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                bVar.k((com.google.gson.internal.f) obj);
            }
        };
        f33278p = new TypeAdapters$31(String.class, xVar2);
        f33279q = new TypeAdapters$31(StringBuilder.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$19
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() != 9) {
                    return new StringBuilder(aVar.W0());
                }
                aVar.i();
                return null;
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                StringBuilder sb2 = (StringBuilder) obj;
                bVar.l(sb2 == null ? null : sb2.toString());
            }
        });
        f33280r = new TypeAdapters$31(StringBuffer.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$20
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() != 9) {
                    return new StringBuffer(aVar.W0());
                }
                aVar.i();
                return null;
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                StringBuffer stringBuffer = (StringBuffer) obj;
                bVar.l(stringBuffer == null ? null : stringBuffer.toString());
            }
        });
        f33281s = new TypeAdapters$31(URL.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$21
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() == 9) {
                    aVar.i();
                    return null;
                }
                String W02 = aVar.W0();
                if ("null".equals(W02)) {
                    return null;
                }
                return new URL(W02);
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                URL url = (URL) obj;
                bVar.l(url == null ? null : url.toExternalForm());
            }
        });
        f33282t = new TypeAdapters$31(URI.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$22
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() == 9) {
                    aVar.i();
                    return null;
                }
                try {
                    String W02 = aVar.W0();
                    if ("null".equals(W02)) {
                        return null;
                    }
                    return new URI(W02);
                } catch (URISyntaxException e10) {
                    throw new m(e10);
                }
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                URI uri = (URI) obj;
                bVar.l(uri == null ? null : uri.toASCIIString());
            }
        });
        final x xVar3 = new x() { // from class: com.google.gson.internal.bind.TypeAdapters$23
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() != 9) {
                    return InetAddress.getByName(aVar.W0());
                }
                aVar.i();
                return null;
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                InetAddress inetAddress = (InetAddress) obj;
                bVar.l(inetAddress == null ? null : inetAddress.getHostAddress());
            }
        };
        final Class<InetAddress> cls = InetAddress.class;
        u = new y() { // from class: com.google.gson.internal.bind.TypeAdapters$34
            @Override // com.google.gson.y
            public final x create(i iVar, TypeToken typeToken) {
                final Class<?> rawType = typeToken.getRawType();
                if (cls.isAssignableFrom(rawType)) {
                    return new x() { // from class: com.google.gson.internal.bind.TypeAdapters$34.1
                        @Override // com.google.gson.x
                        public final Object b(Qe.a aVar) {
                            Object b7 = xVar3.b(aVar);
                            if (b7 != null) {
                                Class cls2 = rawType;
                                if (!cls2.isInstance(b7)) {
                                    throw new r("Expected a " + cls2.getName() + " but was " + b7.getClass().getName() + "; at path " + aVar.d(true));
                                }
                            }
                            return b7;
                        }

                        @Override // com.google.gson.x
                        public final void c(Qe.b bVar, Object obj) {
                            xVar3.c(bVar, obj);
                        }
                    };
                }
                return null;
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + xVar3 + "]";
            }
        };
        f33283v = new TypeAdapters$31(UUID.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$24
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() == 9) {
                    aVar.i();
                    return null;
                }
                String W02 = aVar.W0();
                try {
                    return UUID.fromString(W02);
                } catch (IllegalArgumentException e10) {
                    StringBuilder v10 = C.v("Failed parsing '", W02, "' as UUID; at path ");
                    v10.append(aVar.d(true));
                    throw new r(v10.toString(), e10);
                }
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                UUID uuid = (UUID) obj;
                bVar.l(uuid == null ? null : uuid.toString());
            }
        });
        f33284w = new TypeAdapters$31(Currency.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$25
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                String W02 = aVar.W0();
                try {
                    return Currency.getInstance(W02);
                } catch (IllegalArgumentException e10) {
                    StringBuilder v10 = C.v("Failed parsing '", W02, "' as Currency; at path ");
                    v10.append(aVar.d(true));
                    throw new r(v10.toString(), e10);
                }
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                bVar.l(((Currency) obj).getCurrencyCode());
            }
        }.a());
        final x xVar4 = new x() { // from class: com.google.gson.internal.bind.TypeAdapters$26
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() == 9) {
                    aVar.i();
                    return null;
                }
                aVar.D();
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                while (aVar.l() != 4) {
                    String l02 = aVar.l0();
                    int nextInt = aVar.nextInt();
                    if ("year".equals(l02)) {
                        i10 = nextInt;
                    } else if ("month".equals(l02)) {
                        i11 = nextInt;
                    } else if ("dayOfMonth".equals(l02)) {
                        i12 = nextInt;
                    } else if ("hourOfDay".equals(l02)) {
                        i13 = nextInt;
                    } else if ("minute".equals(l02)) {
                        i14 = nextInt;
                    } else if ("second".equals(l02)) {
                        i15 = nextInt;
                    }
                }
                aVar.F();
                return new GregorianCalendar(i10, i11, i12, i13, i14, i15);
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                if (((Calendar) obj) == null) {
                    bVar.e();
                    return;
                }
                bVar.D();
                bVar.c("year");
                bVar.i(r4.get(1));
                bVar.c("month");
                bVar.i(r4.get(2));
                bVar.c("dayOfMonth");
                bVar.i(r4.get(5));
                bVar.c("hourOfDay");
                bVar.i(r4.get(11));
                bVar.c("minute");
                bVar.i(r4.get(12));
                bVar.c("second");
                bVar.i(r4.get(13));
                bVar.F();
            }
        };
        f33285x = new y() { // from class: com.google.gson.internal.bind.TypeAdapters$33
            @Override // com.google.gson.y
            public final x create(i iVar, TypeToken typeToken) {
                Class rawType = typeToken.getRawType();
                if (rawType == Calendar.class || rawType == GregorianCalendar.class) {
                    return x.this;
                }
                return null;
            }

            public final String toString() {
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + x.this + "]";
            }
        };
        f33286y = new TypeAdapters$31(Locale.class, new x() { // from class: com.google.gson.internal.bind.TypeAdapters$27
            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                if (aVar.l() == 9) {
                    aVar.i();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(aVar.W0(), "_");
                String nextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String nextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String nextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                return (nextToken2 == null && nextToken3 == null) ? new Locale(nextToken) : nextToken3 == null ? new Locale(nextToken, nextToken2) : new Locale(nextToken, nextToken2, nextToken3);
            }

            @Override // com.google.gson.x
            public final void c(Qe.b bVar, Object obj) {
                Locale locale = (Locale) obj;
                bVar.l(locale == null ? null : locale.toString());
            }
        });
        final x xVar5 = new x() { // from class: com.google.gson.internal.bind.TypeAdapters$28
            public static l d(Qe.a aVar, int i10) {
                int d7 = AbstractC3328c.d(i10);
                if (d7 == 5) {
                    return new q(aVar.W0());
                }
                if (d7 == 6) {
                    return new q(new com.google.gson.internal.f(aVar.W0()));
                }
                if (d7 == 7) {
                    return new q(Boolean.valueOf(aVar.g()));
                }
                if (d7 != 8) {
                    throw new IllegalStateException("Unexpected token: ".concat(B.E(i10)));
                }
                aVar.i();
                return n.f33342a;
            }

            public static void e(Qe.b bVar, l lVar) {
                if (lVar == null || (lVar instanceof n)) {
                    bVar.e();
                    return;
                }
                boolean z5 = lVar instanceof q;
                if (z5) {
                    if (!z5) {
                        throw new IllegalStateException("Not a JSON Primitive: " + lVar);
                    }
                    q qVar = (q) lVar;
                    if (qVar.w()) {
                        bVar.k(qVar.n());
                        return;
                    } else if (qVar.s()) {
                        bVar.m(qVar.f());
                        return;
                    } else {
                        bVar.l(qVar.r());
                        return;
                    }
                }
                boolean z6 = lVar instanceof k;
                if (z6) {
                    bVar.N0();
                    if (!z6) {
                        throw new IllegalStateException("Not a JSON Array: " + lVar);
                    }
                    Iterator it = ((k) lVar).iterator();
                    while (it.hasNext()) {
                        e(bVar, (l) it.next());
                    }
                    bVar.I0();
                    return;
                }
                boolean z10 = lVar instanceof o;
                if (!z10) {
                    throw new IllegalArgumentException("Couldn't write " + lVar.getClass());
                }
                bVar.D();
                if (!z10) {
                    throw new IllegalStateException("Not a JSON Object: " + lVar);
                }
                for (Map.Entry entry : ((o) lVar).n()) {
                    bVar.c((String) entry.getKey());
                    e(bVar, (l) entry.getValue());
                }
                bVar.F();
            }

            @Override // com.google.gson.x
            public final Object b(Qe.a aVar) {
                l kVar;
                l kVar2;
                int l10 = aVar.l();
                int d7 = AbstractC3328c.d(l10);
                if (d7 == 0) {
                    aVar.N0();
                    kVar = new k();
                } else if (d7 != 2) {
                    kVar = null;
                } else {
                    aVar.D();
                    kVar = new o();
                }
                if (kVar == null) {
                    return d(aVar, l10);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (aVar.hasNext()) {
                        String l02 = kVar instanceof o ? aVar.l0() : null;
                        int l11 = aVar.l();
                        int d8 = AbstractC3328c.d(l11);
                        if (d8 == 0) {
                            aVar.N0();
                            kVar2 = new k();
                        } else if (d8 != 2) {
                            kVar2 = null;
                        } else {
                            aVar.D();
                            kVar2 = new o();
                        }
                        boolean z5 = kVar2 != null;
                        if (kVar2 == null) {
                            kVar2 = d(aVar, l11);
                        }
                        if (kVar instanceof k) {
                            ((k) kVar).f(kVar2);
                        } else {
                            ((o) kVar).f(l02, kVar2);
                        }
                        if (z5) {
                            arrayDeque.addLast(kVar);
                            kVar = kVar2;
                        }
                    } else {
                        if (kVar instanceof k) {
                            aVar.I0();
                        } else {
                            aVar.F();
                        }
                        if (arrayDeque.isEmpty()) {
                            return kVar;
                        }
                        kVar = (l) arrayDeque.removeLast();
                    }
                }
            }

            @Override // com.google.gson.x
            public final /* bridge */ /* synthetic */ void c(Qe.b bVar, Object obj) {
                e(bVar, (l) obj);
            }
        };
        f33287z = xVar5;
        final Class<l> cls2 = l.class;
        f33263A = new y() { // from class: com.google.gson.internal.bind.TypeAdapters$34
            @Override // com.google.gson.y
            public final x create(i iVar, TypeToken typeToken) {
                final Class rawType = typeToken.getRawType();
                if (cls2.isAssignableFrom(rawType)) {
                    return new x() { // from class: com.google.gson.internal.bind.TypeAdapters$34.1
                        @Override // com.google.gson.x
                        public final Object b(Qe.a aVar) {
                            Object b7 = xVar5.b(aVar);
                            if (b7 != null) {
                                Class cls22 = rawType;
                                if (!cls22.isInstance(b7)) {
                                    throw new r("Expected a " + cls22.getName() + " but was " + b7.getClass().getName() + "; at path " + aVar.d(true));
                                }
                            }
                            return b7;
                        }

                        @Override // com.google.gson.x
                        public final void c(Qe.b bVar, Object obj) {
                            xVar5.c(bVar, obj);
                        }
                    };
                }
                return null;
            }

            public final String toString() {
                return "Factory[typeHierarchy=" + cls2.getName() + ",adapter=" + xVar5 + "]";
            }
        };
        f33264B = new y() { // from class: com.google.gson.internal.bind.TypeAdapters$29
            @Override // com.google.gson.y
            public final x create(i iVar, TypeToken typeToken) {
                final Class rawType = typeToken.getRawType();
                if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
                    return null;
                }
                if (!rawType.isEnum()) {
                    rawType = rawType.getSuperclass();
                }
                return new x(rawType) { // from class: com.google.gson.internal.bind.TypeAdapters$EnumTypeAdapter

                    /* renamed from: a, reason: collision with root package name */
                    public final HashMap f33242a = new HashMap();

                    /* renamed from: b, reason: collision with root package name */
                    public final HashMap f33243b = new HashMap();

                    /* renamed from: c, reason: collision with root package name */
                    public final HashMap f33244c = new HashMap();

                    {
                        try {
                            for (Field field : (Field[]) AccessController.doPrivileged(new f(rawType))) {
                                Enum r42 = (Enum) field.get(null);
                                String name = r42.name();
                                String str = r42.toString();
                                Ne.c cVar = (Ne.c) field.getAnnotation(Ne.c.class);
                                if (cVar != null) {
                                    name = cVar.value();
                                    for (String str2 : cVar.alternate()) {
                                        this.f33242a.put(str2, r42);
                                    }
                                }
                                this.f33242a.put(name, r42);
                                this.f33243b.put(str, r42);
                                this.f33244c.put(r42, name);
                            }
                        } catch (IllegalAccessException e10) {
                            throw new AssertionError(e10);
                        }
                    }

                    @Override // com.google.gson.x
                    public final Object b(Qe.a aVar) {
                        if (aVar.l() == 9) {
                            aVar.i();
                            return null;
                        }
                        String W02 = aVar.W0();
                        Enum r02 = (Enum) this.f33242a.get(W02);
                        return r02 == null ? (Enum) this.f33243b.get(W02) : r02;
                    }

                    @Override // com.google.gson.x
                    public final void c(Qe.b bVar, Object obj) {
                        Enum r32 = (Enum) obj;
                        bVar.l(r32 == null ? null : (String) this.f33244c.get(r32));
                    }
                };
            }
        };
    }

    public static y a(Class cls, x xVar) {
        return new TypeAdapters$31(cls, xVar);
    }

    public static y b(Class cls, Class cls2, x xVar) {
        return new TypeAdapters$32(cls, cls2, xVar);
    }
}

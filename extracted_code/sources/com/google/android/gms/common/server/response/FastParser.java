package com.google.android.gms.common.server.response;

import A.B;
import Rh.C;
import android.util.Log;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/* loaded from: classes3.dex */
public class FastParser<T extends FastJsonResponse> {

    /* renamed from: g, reason: collision with root package name */
    public static final char[] f29184g = {'u', 'l', 'l'};

    /* renamed from: h, reason: collision with root package name */
    public static final char[] f29185h = {'r', 'u', 'e'};

    /* renamed from: i, reason: collision with root package name */
    public static final char[] f29186i = {'r', 'u', 'e', '\"'};

    /* renamed from: j, reason: collision with root package name */
    public static final char[] f29187j = {'a', 'l', 's', 'e'};

    /* renamed from: k, reason: collision with root package name */
    public static final char[] f29188k = {'a', 'l', 's', 'e', '\"'};

    /* renamed from: l, reason: collision with root package name */
    public static final char[] f29189l = {'\n'};
    public static final a m = new a();
    public static final b n = new b();

    /* renamed from: o, reason: collision with root package name */
    public static final c f29190o = new c();

    /* renamed from: p, reason: collision with root package name */
    public static final d f29191p = new d();

    /* renamed from: q, reason: collision with root package name */
    public static final e f29192q = new e();

    /* renamed from: r, reason: collision with root package name */
    public static final f f29193r = new f();

    /* renamed from: s, reason: collision with root package name */
    public static final g f29194s = new g();

    /* renamed from: t, reason: collision with root package name */
    public static final h f29195t = new h();

    /* renamed from: a, reason: collision with root package name */
    public final char[] f29196a = new char[1];

    /* renamed from: b, reason: collision with root package name */
    public final char[] f29197b = new char[32];

    /* renamed from: c, reason: collision with root package name */
    public final char[] f29198c = new char[1024];

    /* renamed from: d, reason: collision with root package name */
    public final StringBuilder f29199d = new StringBuilder(32);

    /* renamed from: e, reason: collision with root package name */
    public final StringBuilder f29200e = new StringBuilder(1024);

    /* renamed from: f, reason: collision with root package name */
    public final Stack f29201f = new Stack();

    public static class ParseException extends Exception {
        public ParseException(String str) {
            super(str);
        }

        public ParseException(String str, Throwable th2) {
            super(str, th2);
        }

        public ParseException(Throwable th2) {
            super(th2);
        }
    }

    public static final String a(BufferedReader bufferedReader, char[] cArr, StringBuilder sb2, char[] cArr2) {
        sb2.setLength(0);
        bufferedReader.mark(cArr.length);
        boolean z5 = false;
        boolean z6 = false;
        loop0: while (true) {
            int read = bufferedReader.read(cArr);
            if (read == -1) {
                throw new ParseException("Unexpected EOF while parsing string");
            }
            int i10 = 0;
            while (i10 < read) {
                char c2 = cArr[i10];
                if (!Character.isISOControl(c2) || (cArr2 != null && cArr2[0] == c2)) {
                    int i11 = i10 + 1;
                    if (c2 == '\"') {
                        if (!z5) {
                            sb2.append(cArr, 0, i10);
                            bufferedReader.reset();
                            bufferedReader.skip(i11);
                            return z6 ? JsonUtils.unescapeString(sb2.toString()) : sb2.toString();
                        }
                    } else if (c2 == '\\') {
                        z5 = !z5;
                        z6 = true;
                        i10 = i11;
                    }
                    z5 = false;
                    i10 = i11;
                }
            }
            sb2.append(cArr, 0, read);
            bufferedReader.mark(cArr.length);
        }
        throw new ParseException("Unexpected control character while reading string");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b(BufferedReader bufferedReader, FastJsonResponse fastJsonResponse) {
        HashMap hashMap;
        boolean z5 = true;
        Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = fastJsonResponse.getFieldMappings();
        String c2 = c(bufferedReader);
        if (c2 == null) {
            n(1);
            return false;
        }
        while (c2 != null) {
            FastJsonResponse.Field<?, ?> field = fieldMappings.get(c2);
            if (field == null) {
                c2 = d(bufferedReader);
            } else {
                String str = field.f29178f;
                Pb.a aVar = field.f29183k;
                boolean z6 = field.f29175c;
                Stack stack = this.f29201f;
                stack.push(4);
                int i10 = field.f29174b;
                char[] cArr = f29189l;
                StringBuilder sb2 = this.f29200e;
                char[] cArr2 = this.f29198c;
                StringBuilder sb3 = this.f29199d;
                Map<String, FastJsonResponse.Field<?, ?>> map = fieldMappings;
                char[] cArr3 = this.f29197b;
                char[] cArr4 = f29184g;
                switch (i10) {
                    case 0:
                        if (!z6) {
                            int g8 = g(bufferedReader);
                            if (aVar == null) {
                                fastJsonResponse.setIntegerInternal(field, str, g8);
                                break;
                            } else {
                                fastJsonResponse.e(field, Integer.valueOf(g8));
                                break;
                            }
                        } else {
                            ArrayList e10 = e(bufferedReader, m);
                            if (aVar == null) {
                                fastJsonResponse.h(field, e10);
                                break;
                            } else {
                                fastJsonResponse.e(field, e10);
                                break;
                            }
                        }
                    case 1:
                        if (!z6) {
                            int l10 = l(bufferedReader, cArr2);
                            BigInteger bigInteger = l10 == 0 ? null : new BigInteger(new String(cArr2, 0, l10));
                            if (aVar == null) {
                                fastJsonResponse.i(field, bigInteger);
                                break;
                            } else {
                                fastJsonResponse.e(field, bigInteger);
                                break;
                            }
                        } else {
                            ArrayList e11 = e(bufferedReader, f29194s);
                            if (aVar == null) {
                                fastJsonResponse.j(field, e11);
                                break;
                            } else {
                                fastJsonResponse.e(field, e11);
                                break;
                            }
                        }
                    case 2:
                        if (!z6) {
                            long h6 = h(bufferedReader);
                            if (aVar == null) {
                                fastJsonResponse.setLongInternal(field, str, h6);
                                break;
                            } else {
                                fastJsonResponse.e(field, Long.valueOf(h6));
                                break;
                            }
                        } else {
                            ArrayList e12 = e(bufferedReader, n);
                            if (aVar == null) {
                                fastJsonResponse.k(field, e12);
                                break;
                            } else {
                                fastJsonResponse.e(field, e12);
                                break;
                            }
                        }
                    case 3:
                        if (!z6) {
                            int l11 = l(bufferedReader, cArr2);
                            float parseFloat = l11 == 0 ? BitmapDescriptorFactory.HUE_RED : Float.parseFloat(new String(cArr2, 0, l11));
                            if (aVar == null) {
                                fastJsonResponse.l(field, parseFloat);
                                break;
                            } else {
                                fastJsonResponse.e(field, Float.valueOf(parseFloat));
                                break;
                            }
                        } else {
                            ArrayList e13 = e(bufferedReader, f29190o);
                            if (aVar == null) {
                                fastJsonResponse.m(field, e13);
                                break;
                            } else {
                                fastJsonResponse.e(field, e13);
                                break;
                            }
                        }
                    case 4:
                        if (!z6) {
                            int l12 = l(bufferedReader, cArr2);
                            double parseDouble = l12 == 0 ? 0.0d : Double.parseDouble(new String(cArr2, 0, l12));
                            if (aVar == null) {
                                fastJsonResponse.n(field, parseDouble);
                                break;
                            } else {
                                fastJsonResponse.e(field, Double.valueOf(parseDouble));
                                break;
                            }
                        } else {
                            ArrayList e14 = e(bufferedReader, f29191p);
                            if (aVar == null) {
                                fastJsonResponse.o(field, e14);
                                break;
                            } else {
                                fastJsonResponse.e(field, e14);
                                break;
                            }
                        }
                    case 5:
                        if (!z6) {
                            int l13 = l(bufferedReader, cArr2);
                            BigDecimal bigDecimal = l13 == 0 ? null : new BigDecimal(new String(cArr2, 0, l13));
                            if (aVar == null) {
                                fastJsonResponse.a(field, bigDecimal);
                                break;
                            } else {
                                fastJsonResponse.e(field, bigDecimal);
                                break;
                            }
                        } else {
                            ArrayList e15 = e(bufferedReader, f29195t);
                            if (aVar == null) {
                                fastJsonResponse.b(field, e15);
                                break;
                            } else {
                                fastJsonResponse.e(field, e15);
                                break;
                            }
                        }
                    case 6:
                        if (!z6) {
                            boolean i11 = i(bufferedReader, false);
                            if (aVar == null) {
                                fastJsonResponse.setBooleanInternal(field, str, i11);
                                break;
                            } else {
                                fastJsonResponse.e(field, Boolean.valueOf(i11));
                                break;
                            }
                        } else {
                            ArrayList e16 = e(bufferedReader, f29192q);
                            if (aVar == null) {
                                fastJsonResponse.c(field, e16);
                                break;
                            } else {
                                fastJsonResponse.e(field, e16);
                                break;
                            }
                        }
                    case 7:
                        if (!z6) {
                            String f6 = f(bufferedReader, cArr3, sb3, null);
                            if (aVar == null) {
                                fastJsonResponse.setStringInternal(field, str, f6);
                                break;
                            } else {
                                fastJsonResponse.e(field, f6);
                                break;
                            }
                        } else {
                            ArrayList e17 = e(bufferedReader, f29193r);
                            if (aVar == null) {
                                fastJsonResponse.setStringsInternal(field, str, e17);
                                break;
                            } else {
                                fastJsonResponse.e(field, e17);
                                break;
                            }
                        }
                    case 8:
                        byte[] decode = Base64Utils.decode(f(bufferedReader, cArr2, sb2, cArr));
                        if (aVar == null) {
                            fastJsonResponse.setDecodedBytesInternal(field, str, decode);
                            break;
                        } else {
                            fastJsonResponse.e(field, decode);
                            break;
                        }
                    case 9:
                        byte[] decodeUrlSafe = Base64Utils.decodeUrlSafe(f(bufferedReader, cArr2, sb2, cArr));
                        if (aVar == null) {
                            fastJsonResponse.setDecodedBytesInternal(field, str, decodeUrlSafe);
                            break;
                        } else {
                            fastJsonResponse.e(field, decodeUrlSafe);
                            break;
                        }
                    case 10:
                        char k10 = k(bufferedReader);
                        if (k10 == 'n') {
                            m(bufferedReader, cArr4);
                            hashMap = null;
                        } else {
                            if (k10 != '{') {
                                throw new ParseException("Expected start of a map object");
                            }
                            stack.push(1);
                            hashMap = new HashMap();
                            while (true) {
                                char k11 = k(bufferedReader);
                                if (k11 == 0) {
                                    throw new ParseException("Unexpected EOF");
                                }
                                if (k11 == '\"') {
                                    String a2 = a(bufferedReader, cArr3, sb3, null);
                                    if (k(bufferedReader) != ':') {
                                        throw new ParseException("No map value found for key ".concat(String.valueOf(a2)));
                                    }
                                    if (k(bufferedReader) != '\"') {
                                        throw new ParseException("Expected String value for key ".concat(String.valueOf(a2)));
                                    }
                                    hashMap.put(a2, a(bufferedReader, cArr3, sb3, null));
                                    char k12 = k(bufferedReader);
                                    if (k12 != ',') {
                                        if (k12 != '}') {
                                            throw new ParseException(C.s(new StringBuilder(String.valueOf(k12).length() + 47), "Unexpected character while parsing string map: ", k12));
                                        }
                                        n(1);
                                    }
                                } else if (k11 == '}') {
                                    n(1);
                                }
                            }
                        }
                        if (aVar == null) {
                            fastJsonResponse.setStringMapInternal(field, str, hashMap);
                            break;
                        } else {
                            fastJsonResponse.e(field, hashMap);
                            break;
                        }
                    case 11:
                        if (z6) {
                            char k13 = k(bufferedReader);
                            if (k13 == 'n') {
                                m(bufferedReader, cArr4);
                                fastJsonResponse.addConcreteTypeArrayInternal(field, str, null);
                                break;
                            } else {
                                stack.push(5);
                                if (k13 != '[') {
                                    throw new ParseException("Expected array start");
                                }
                                fastJsonResponse.addConcreteTypeArrayInternal(field, str, j(bufferedReader, field));
                                break;
                            }
                        } else {
                            char k14 = k(bufferedReader);
                            if (k14 == 'n') {
                                m(bufferedReader, cArr4);
                                fastJsonResponse.addConcreteTypeInternal(field, str, null);
                                break;
                            } else {
                                stack.push(1);
                                if (k14 != '{') {
                                    throw new ParseException("Expected start of object");
                                }
                                try {
                                    FastJsonResponse f10 = field.f();
                                    b(bufferedReader, f10);
                                    fastJsonResponse.addConcreteTypeInternal(field, str, f10);
                                    break;
                                } catch (IllegalAccessException e18) {
                                    throw new ParseException("Error instantiating inner object", e18);
                                } catch (InstantiationException e19) {
                                    throw new ParseException("Error instantiating inner object", e19);
                                }
                            }
                        }
                    default:
                        throw new ParseException(B.j(i10, "Invalid field type ", new StringBuilder(String.valueOf(i10).length() + 19)));
                }
                n(4);
                n(2);
                char k15 = k(bufferedReader);
                if (k15 == ',') {
                    c2 = c(bufferedReader);
                } else {
                    if (k15 != '}') {
                        throw new ParseException(C.s(new StringBuilder(String.valueOf(k15).length() + 54), "Expected end of object or field separator, but found: ", k15));
                    }
                    c2 = null;
                }
                fieldMappings = map;
                z5 = true;
            }
        }
        n(z5 ? 1 : 0);
        return z5;
    }

    public final String c(BufferedReader bufferedReader) {
        Stack stack = this.f29201f;
        stack.push(2);
        char k10 = k(bufferedReader);
        if (k10 == '\"') {
            stack.push(3);
            String a2 = a(bufferedReader, this.f29197b, this.f29199d, null);
            n(3);
            if (k(bufferedReader) == ':') {
                return a2;
            }
            throw new ParseException("Expected key/value separator");
        }
        if (k10 != ']') {
            if (k10 != '}') {
                throw new ParseException(C.s(new StringBuilder(String.valueOf(k10).length() + 18), "Unexpected token: ", k10));
            }
            n(2);
            return null;
        }
        n(2);
        n(1);
        n(5);
        return null;
    }

    public final String d(BufferedReader bufferedReader) {
        bufferedReader.mark(1024);
        char k10 = k(bufferedReader);
        int i10 = 1;
        if (k10 == '\"') {
            char[] cArr = this.f29196a;
            if (bufferedReader.read(cArr) == -1) {
                throw new ParseException("Unexpected EOF while parsing string");
            }
            char c2 = cArr[0];
            boolean z5 = false;
            do {
                if (c2 == '\"') {
                    if (z5) {
                        z5 = true;
                        c2 = '\"';
                    }
                }
                z5 = c2 == '\\' ? !z5 : false;
                if (bufferedReader.read(cArr) == -1) {
                    throw new ParseException("Unexpected EOF while parsing string");
                }
                c2 = cArr[0];
            } while (!Character.isISOControl(c2));
            throw new ParseException("Unexpected control character while reading string");
        }
        if (k10 == ',') {
            throw new ParseException("Missing value");
        }
        Stack stack = this.f29201f;
        if (k10 == '[') {
            stack.push(5);
            bufferedReader.mark(32);
            if (k(bufferedReader) == ']') {
                n(5);
            } else {
                bufferedReader.reset();
                boolean z6 = false;
                boolean z10 = false;
                while (i10 > 0) {
                    char k11 = k(bufferedReader);
                    if (k11 == 0) {
                        throw new ParseException("Unexpected EOF while parsing array");
                    }
                    if (Character.isISOControl(k11)) {
                        throw new ParseException("Unexpected control character while reading array");
                    }
                    if (k11 == '\"') {
                        if (!z10) {
                            z6 = !z6;
                        }
                        k11 = '\"';
                    }
                    if (k11 == '[') {
                        if (!z6) {
                            i10++;
                        }
                        k11 = '[';
                    }
                    if (k11 == ']' && !z6) {
                        i10--;
                    }
                    z10 = (k11 == '\\' && z6) ? !z10 : false;
                }
                n(5);
            }
        } else if (k10 != '{') {
            bufferedReader.reset();
            l(bufferedReader, this.f29198c);
        } else {
            stack.push(1);
            bufferedReader.mark(32);
            char k12 = k(bufferedReader);
            if (k12 == '}') {
                n(1);
            } else {
                if (k12 != '\"') {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(k12).length() + 17);
                    sb2.append("Unexpected token ");
                    sb2.append(k12);
                    throw new ParseException(sb2.toString());
                }
                bufferedReader.reset();
                c(bufferedReader);
                while (d(bufferedReader) != null) {
                }
                n(1);
            }
        }
        char k13 = k(bufferedReader);
        if (k13 == ',') {
            n(2);
            return c(bufferedReader);
        }
        if (k13 == '}') {
            n(2);
            return null;
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(k13).length() + 17);
        sb3.append("Unexpected token ");
        sb3.append(k13);
        throw new ParseException(sb3.toString());
    }

    public final ArrayList e(BufferedReader bufferedReader, i iVar) {
        char k10 = k(bufferedReader);
        if (k10 == 'n') {
            m(bufferedReader, f29184g);
            return null;
        }
        if (k10 != '[') {
            throw new ParseException("Expected start of array");
        }
        this.f29201f.push(5);
        ArrayList arrayList = new ArrayList();
        while (true) {
            bufferedReader.mark(1024);
            char k11 = k(bufferedReader);
            if (k11 == 0) {
                throw new ParseException("Unexpected EOF");
            }
            if (k11 != ',') {
                if (k11 == ']') {
                    n(5);
                    return arrayList;
                }
                bufferedReader.reset();
                arrayList.add(iVar.a(this, bufferedReader));
            }
        }
    }

    public final String f(BufferedReader bufferedReader, char[] cArr, StringBuilder sb2, char[] cArr2) {
        char k10 = k(bufferedReader);
        if (k10 == '\"') {
            return a(bufferedReader, cArr, sb2, cArr2);
        }
        if (k10 != 'n') {
            throw new ParseException("Expected string");
        }
        m(bufferedReader, f29184g);
        return null;
    }

    public final int g(BufferedReader bufferedReader) {
        int i10;
        int i11;
        char[] cArr = this.f29198c;
        int l10 = l(bufferedReader, cArr);
        if (l10 == 0) {
            return 0;
        }
        if (l10 <= 0) {
            throw new ParseException("No number to parse");
        }
        char c2 = cArr[0];
        int i12 = c2 == '-' ? LinearLayoutManager.INVALID_OFFSET : -2147483647;
        int i13 = c2 == '-' ? 1 : 0;
        if (i13 < l10) {
            i11 = i13 + 1;
            int digit = Character.digit(cArr[i13], 10);
            if (digit < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            i10 = -digit;
        } else {
            i10 = 0;
            i11 = i13;
        }
        while (i11 < l10) {
            int i14 = i11 + 1;
            int digit2 = Character.digit(cArr[i11], 10);
            if (digit2 < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            if (i10 < -214748364) {
                throw new ParseException("Number too large");
            }
            int i15 = i10 * 10;
            if (i15 < i12 + digit2) {
                throw new ParseException("Number too large");
            }
            i10 = i15 - digit2;
            i11 = i14;
        }
        if (i13 == 0) {
            return -i10;
        }
        if (i11 > 1) {
            return i10;
        }
        throw new ParseException("No digits to parse");
    }

    public final long h(BufferedReader bufferedReader) {
        long j10;
        int i10;
        char[] cArr = this.f29198c;
        int l10 = l(bufferedReader, cArr);
        if (l10 == 0) {
            return 0L;
        }
        if (l10 <= 0) {
            throw new ParseException("No number to parse");
        }
        char c2 = cArr[0];
        long j11 = c2 == '-' ? Long.MIN_VALUE : -9223372036854775807L;
        int i11 = c2 == '-' ? 1 : 0;
        int i12 = 10;
        if (i11 < l10) {
            i10 = i11 + 1;
            int digit = Character.digit(cArr[i11], 10);
            if (digit < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            j10 = -digit;
        } else {
            j10 = 0;
            i10 = i11;
        }
        while (i10 < l10) {
            int i13 = i10 + 1;
            int digit2 = Character.digit(cArr[i10], i12);
            if (digit2 < 0) {
                throw new ParseException("Unexpected non-digit character");
            }
            if (j10 < -922337203685477580L) {
                throw new ParseException("Number too large");
            }
            long j12 = j10 * 10;
            long j13 = j11;
            long j14 = digit2;
            if (j12 < j13 + j14) {
                throw new ParseException("Number too large");
            }
            j10 = j12 - j14;
            i10 = i13;
            j11 = j13;
            i12 = 10;
        }
        if (i11 == 0) {
            return -j10;
        }
        if (i10 > 1) {
            return j10;
        }
        throw new ParseException("No digits to parse");
    }

    public final boolean i(BufferedReader bufferedReader, boolean z5) {
        char k10 = k(bufferedReader);
        if (k10 == '\"') {
            if (z5) {
                throw new ParseException("No boolean value found in string");
            }
            return i(bufferedReader, true);
        }
        if (k10 == 'f') {
            m(bufferedReader, z5 ? f29188k : f29187j);
            return false;
        }
        if (k10 == 'n') {
            m(bufferedReader, f29184g);
            return false;
        }
        if (k10 != 't') {
            throw new ParseException(C.s(new StringBuilder(String.valueOf(k10).length() + 18), "Unexpected token: ", k10));
        }
        m(bufferedReader, z5 ? f29186i : f29185h);
        return true;
    }

    public final ArrayList j(BufferedReader bufferedReader, FastJsonResponse.Field field) {
        ArrayList arrayList = new ArrayList();
        char k10 = k(bufferedReader);
        if (k10 == ']') {
            n(5);
            return arrayList;
        }
        if (k10 == 'n') {
            m(bufferedReader, f29184g);
            n(5);
            return null;
        }
        if (k10 != '{') {
            StringBuilder sb2 = new StringBuilder(String.valueOf(k10).length() + 18);
            sb2.append("Unexpected token: ");
            sb2.append(k10);
            throw new ParseException(sb2.toString());
        }
        Stack stack = this.f29201f;
        stack.push(1);
        while (true) {
            try {
                FastJsonResponse f6 = field.f();
                if (!b(bufferedReader, f6)) {
                    return arrayList;
                }
                arrayList.add(f6);
                char k11 = k(bufferedReader);
                if (k11 != ',') {
                    if (k11 == ']') {
                        n(5);
                        return arrayList;
                    }
                    StringBuilder sb3 = new StringBuilder(String.valueOf(k11).length() + 18);
                    sb3.append("Unexpected token: ");
                    sb3.append(k11);
                    throw new ParseException(sb3.toString());
                }
                if (k(bufferedReader) != '{') {
                    throw new ParseException("Expected start of next object in array");
                }
                stack.push(1);
            } catch (IllegalAccessException e10) {
                throw new ParseException("Error instantiating inner object", e10);
            } catch (InstantiationException e11) {
                throw new ParseException("Error instantiating inner object", e11);
            }
        }
    }

    public final char k(BufferedReader bufferedReader) {
        char[] cArr = this.f29196a;
        if (bufferedReader.read(cArr) != -1) {
            while (Character.isWhitespace(cArr[0])) {
                if (bufferedReader.read(cArr) == -1) {
                }
            }
            return cArr[0];
        }
        return (char) 0;
    }

    public final int l(BufferedReader bufferedReader, char[] cArr) {
        int i10;
        char k10 = k(bufferedReader);
        if (k10 == 0) {
            throw new ParseException("Unexpected EOF");
        }
        if (k10 == ',') {
            throw new ParseException("Missing value");
        }
        if (k10 == 'n') {
            m(bufferedReader, f29184g);
            return 0;
        }
        bufferedReader.mark(1024);
        if (k10 == '\"') {
            i10 = 0;
            boolean z5 = false;
            while (i10 < 1024 && bufferedReader.read(cArr, i10, 1) != -1) {
                char c2 = cArr[i10];
                if (Character.isISOControl(c2)) {
                    throw new ParseException("Unexpected control character while reading string");
                }
                int i11 = i10 + 1;
                if (c2 == '\"') {
                    if (!z5) {
                        bufferedReader.reset();
                        bufferedReader.skip(i11);
                        return i10;
                    }
                } else if (c2 == '\\') {
                    z5 = !z5;
                    i10 = i11;
                }
                z5 = false;
                i10 = i11;
            }
        } else {
            cArr[0] = k10;
            i10 = 1;
            while (i10 < 1024 && bufferedReader.read(cArr, i10, 1) != -1) {
                char c4 = cArr[i10];
                if (c4 == '}' || c4 == ',' || Character.isWhitespace(c4) || cArr[i10] == ']') {
                    bufferedReader.reset();
                    bufferedReader.skip(i10 - 1);
                    cArr[i10] = 0;
                    return i10;
                }
                i10++;
            }
        }
        if (i10 == 1024) {
            throw new ParseException("Absurdly long value");
        }
        throw new ParseException("Unexpected EOF");
    }

    public final void m(BufferedReader bufferedReader, char[] cArr) {
        int i10 = 0;
        while (true) {
            int length = cArr.length;
            if (i10 >= length) {
                return;
            }
            char[] cArr2 = this.f29197b;
            int read = bufferedReader.read(cArr2, 0, length - i10);
            if (read == -1) {
                throw new ParseException("Unexpected EOF");
            }
            for (int i11 = 0; i11 < read; i11++) {
                if (cArr[i11 + i10] != cArr2[i11]) {
                    throw new ParseException("Unexpected character");
                }
            }
            i10 += read;
        }
    }

    public final void n(int i10) {
        Stack stack = this.f29201f;
        if (stack.isEmpty()) {
            throw new ParseException(C.t(new StringBuilder(String.valueOf(i10).length() + 35), "Expected state ", i10, " but had empty stack"));
        }
        int intValue = ((Integer) stack.pop()).intValue();
        if (intValue == i10) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 24 + String.valueOf(intValue).length());
        sb2.append("Expected state ");
        sb2.append(i10);
        sb2.append(" but had ");
        sb2.append(intValue);
        throw new ParseException(sb2.toString());
    }

    public void parse(InputStream inputStream, T t9) throws ParseException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream), 1024);
        try {
            try {
                Stack stack = this.f29201f;
                stack.push(0);
                char k10 = k(bufferedReader);
                if (k10 == 0) {
                    throw new ParseException("No data to parse");
                }
                if (k10 == '[') {
                    stack.push(5);
                    Map<String, FastJsonResponse.Field<?, ?>> fieldMappings = t9.getFieldMappings();
                    if (fieldMappings.size() != 1) {
                        throw new ParseException("Object array response class must have a single Field");
                    }
                    FastJsonResponse.Field<?, ?> value = fieldMappings.entrySet().iterator().next().getValue();
                    t9.addConcreteTypeArrayInternal(value, value.f29178f, j(bufferedReader, value));
                } else {
                    if (k10 != '{') {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(k10).length() + 18);
                        sb2.append("Unexpected token: ");
                        sb2.append(k10);
                        throw new ParseException(sb2.toString());
                    }
                    stack.push(1);
                    b(bufferedReader, t9);
                }
                n(0);
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                    Log.w("FastParser", "Failed to close reader while parsing.");
                }
            } catch (IOException e10) {
                throw new ParseException(e10);
            }
        } catch (Throwable th2) {
            try {
                bufferedReader.close();
            } catch (IOException unused2) {
                Log.w("FastParser", "Failed to close reader while parsing.");
            }
            throw th2;
        }
    }
}

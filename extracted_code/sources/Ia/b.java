package Ia;

import Ol.l;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.nio.charset.Charset;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes3.dex */
public final class b {
    public static final HashMap m = y.p(new Pair("embedding.weight", "embed.weight"), new Pair("dense1.weight", "fc1.weight"), new Pair("dense2.weight", "fc2.weight"), new Pair("dense3.weight", "fc3.weight"), new Pair("dense1.bias", "fc1.bias"), new Pair("dense2.bias", "fc2.bias"), new Pair("dense3.bias", "fc3.bias"));

    /* renamed from: a, reason: collision with root package name */
    public final a f7729a;

    /* renamed from: b, reason: collision with root package name */
    public final a f7730b;

    /* renamed from: c, reason: collision with root package name */
    public final a f7731c;

    /* renamed from: d, reason: collision with root package name */
    public final a f7732d;

    /* renamed from: e, reason: collision with root package name */
    public final a f7733e;

    /* renamed from: f, reason: collision with root package name */
    public final a f7734f;

    /* renamed from: g, reason: collision with root package name */
    public final a f7735g;

    /* renamed from: h, reason: collision with root package name */
    public final a f7736h;

    /* renamed from: i, reason: collision with root package name */
    public final a f7737i;

    /* renamed from: j, reason: collision with root package name */
    public final a f7738j;

    /* renamed from: k, reason: collision with root package name */
    public final a f7739k;

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f7740l;

    public b(HashMap hashMap) {
        Object obj = hashMap.get("embed.weight");
        if (obj == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7729a = (a) obj;
        Object obj2 = hashMap.get("convs.0.weight");
        if (obj2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7730b = l.g0((a) obj2);
        Object obj3 = hashMap.get("convs.1.weight");
        if (obj3 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7731c = l.g0((a) obj3);
        Object obj4 = hashMap.get("convs.2.weight");
        if (obj4 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7732d = l.g0((a) obj4);
        Object obj5 = hashMap.get("convs.0.bias");
        if (obj5 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7733e = (a) obj5;
        Object obj6 = hashMap.get("convs.1.bias");
        if (obj6 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7734f = (a) obj6;
        Object obj7 = hashMap.get("convs.2.bias");
        if (obj7 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7735g = (a) obj7;
        Object obj8 = hashMap.get("fc1.weight");
        if (obj8 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7736h = l.f0((a) obj8);
        Object obj9 = hashMap.get("fc2.weight");
        if (obj9 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7737i = l.f0((a) obj9);
        Object obj10 = hashMap.get("fc1.bias");
        if (obj10 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7738j = (a) obj10;
        Object obj11 = hashMap.get("fc2.bias");
        if (obj11 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f7739k = (a) obj11;
        this.f7740l = new HashMap();
        for (String str : ArraysKt.o0(new String[]{c.f7741a.a(), c.f7742b.a()})) {
            String j10 = Intrinsics.j(".weight", str);
            String j11 = Intrinsics.j(".bias", str);
            a aVar = (a) hashMap.get(j10);
            a aVar2 = (a) hashMap.get(j11);
            if (aVar != null) {
                this.f7740l.put(j10, l.f0(aVar));
            }
            if (aVar2 != null) {
                this.f7740l.put(j11, aVar2);
            }
        }
    }

    public final a a(a aVar, String[] strArr, String str) {
        int i10;
        a w6 = this.f7729a;
        Intrinsics.d(w6, "w");
        int length = strArr.length;
        int i11 = 1;
        int i12 = w6.f7726a[1];
        int i13 = 128;
        a aVar2 = new a(new int[]{length, 128, i12});
        float[] fArr = aVar2.f7728c;
        float[] fArr2 = w6.f7728c;
        if (length > 0) {
            int i14 = 0;
            while (true) {
                int i15 = i14 + 1;
                String texts = strArr[i14];
                Intrinsics.d(texts, "texts");
                int[] iArr = new int[i13];
                int length2 = texts.length() - i11;
                i10 = i11;
                int i16 = 0;
                int i17 = 0;
                while (i16 <= length2) {
                    int i18 = Intrinsics.e(texts.charAt(i17 == 0 ? i16 : length2), 32) <= 0 ? i10 : 0;
                    if (i17 == 0) {
                        if (i18 == 0) {
                            i17 = i10;
                        } else {
                            i16++;
                        }
                    } else {
                        if (i18 == 0) {
                            break;
                        }
                        length2--;
                    }
                }
                Object[] array = new Regex("\\s+").f(0, texts.subSequence(i16, length2 + 1).toString()).toArray(new String[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String join = TextUtils.join(" ", (String[]) array);
                Intrinsics.c(join, "join(\" \", strArray)");
                Charset forName = Charset.forName(Constants.ENCODING);
                Intrinsics.c(forName, "forName(\"UTF-8\")");
                byte[] bytes = join.getBytes(forName);
                Intrinsics.c(bytes, "(this as java.lang.String).getBytes(charset)");
                int i19 = 0;
                while (true) {
                    int i20 = i19 + 1;
                    if (i19 < bytes.length) {
                        iArr[i19] = bytes[i19] & 255;
                    } else {
                        iArr[i19] = 0;
                    }
                    if (i20 >= 128) {
                        break;
                    }
                    i19 = i20;
                }
                int i21 = 0;
                while (true) {
                    int i22 = i21 + 1;
                    System.arraycopy(fArr2, iArr[i21] * i12, fArr, (i21 * i12) + (i12 * 128 * i14), i12);
                    if (i22 >= 128) {
                        break;
                    }
                    i21 = i22;
                }
                if (i15 >= length) {
                    break;
                }
                i14 = i15;
                i13 = 128;
                i11 = i10;
            }
        } else {
            i10 = 1;
        }
        a s6 = l.s(aVar2, this.f7730b);
        l.l(s6, this.f7733e);
        l.X(s6);
        a s10 = l.s(s6, this.f7731c);
        l.l(s10, this.f7734f);
        l.X(s10);
        a T7 = l.T(s10, 2);
        a s11 = l.s(T7, this.f7732d);
        l.l(s11, this.f7735g);
        l.X(s11);
        a T10 = l.T(s6, s6.f7726a[i10]);
        a T11 = l.T(T7, T7.f7726a[i10]);
        a T12 = l.T(s11, s11.f7726a[i10]);
        l.A(T10);
        l.A(T11);
        l.A(T12);
        a[] aVarArr = {T10, T11, T12, aVar};
        int i23 = aVarArr[0].f7726a[0];
        int i24 = 0;
        int i25 = 0;
        while (true) {
            int i26 = i25 + 1;
            i24 += aVarArr[i25].f7726a[i10];
            if (i26 > 3) {
                break;
            }
            i25 = i26;
        }
        a aVar3 = new a(new int[]{i23, i24});
        float[] fArr3 = aVar3.f7728c;
        if (i23 > 0) {
            int i27 = 0;
            while (true) {
                int i28 = i27 + 1;
                int i29 = i27 * i24;
                int i30 = 0;
                while (true) {
                    int i31 = i30 + 1;
                    a aVar4 = aVarArr[i30];
                    float[] fArr4 = aVar4.f7728c;
                    int i32 = aVar4.f7726a[i10];
                    System.arraycopy(fArr4, i27 * i32, fArr3, i29, i32);
                    i29 += i32;
                    if (i31 > 3) {
                        break;
                    }
                    i30 = i31;
                }
                if (i28 >= i23) {
                    break;
                }
                i27 = i28;
            }
        }
        a v10 = l.v(aVar3, this.f7736h, this.f7738j);
        l.X(v10);
        a v11 = l.v(v10, this.f7737i, this.f7739k);
        l.X(v11);
        String j10 = Intrinsics.j(".weight", str);
        HashMap hashMap = this.f7740l;
        a aVar5 = (a) hashMap.get(j10);
        a aVar6 = (a) hashMap.get(Intrinsics.j(".bias", str));
        if (aVar5 == null || aVar6 == null) {
            return null;
        }
        a v12 = l.v(v11, aVar5, aVar6);
        int[] iArr2 = v12.f7726a;
        int i33 = iArr2[0];
        int i34 = iArr2[i10];
        float[] fArr5 = v12.f7728c;
        if (i33 > 0) {
            int i35 = 0;
            while (true) {
                int i36 = i35 + 1;
                int i37 = i35 * i34;
                int i38 = i37 + i34;
                float f6 = Float.MIN_VALUE;
                if (i37 < i38) {
                    int i39 = i37;
                    while (true) {
                        int i40 = i39 + 1;
                        float f10 = fArr5[i39];
                        if (f10 > f6) {
                            f6 = f10;
                        }
                        if (i40 >= i38) {
                            break;
                        }
                        i39 = i40;
                    }
                }
                float f11 = BitmapDescriptorFactory.HUE_RED;
                if (i37 < i38) {
                    int i41 = i37;
                    while (true) {
                        int i42 = i41 + 1;
                        float exp = (float) Math.exp(fArr5[i41] - f6);
                        fArr5[i41] = exp;
                        f11 += exp;
                        if (i42 >= i38) {
                            break;
                        }
                        i41 = i42;
                    }
                }
                if (i37 < i38) {
                    while (true) {
                        int i43 = i37 + 1;
                        fArr5[i37] = fArr5[i37] / f11;
                        if (i43 >= i38) {
                            break;
                        }
                        i37 = i43;
                    }
                }
                if (i36 >= i33) {
                    break;
                }
                i35 = i36;
            }
        }
        return v12;
    }
}

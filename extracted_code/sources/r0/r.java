package r0;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import ug.C4946s;
import wf.AbstractC5109a;

/* loaded from: classes3.dex */
public abstract class r {
    public static String a(Context context, String str, String str2, String str3) {
        int identifier;
        try {
            String str4 = str2 + AbstractC5109a.b(MessageDigest.getInstance("SHA-256").digest(str3.getBytes("utf-8")));
            if (!TextUtils.isEmpty(str4) && (identifier = context.getResources().getIdentifier(str4, "string", str)) != 0) {
                try {
                    return context.getResources().getString(identifier);
                } catch (Resources.NotFoundException unused) {
                }
            }
            return null;
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e10) {
            Log.e("ResourcesUtils", "getResources exception:" + e10.getMessage());
            return null;
        }
    }

    public static boolean b(short[] sArr, short[] sArr2) {
        if (sArr == null) {
            sArr = null;
        }
        if (sArr2 == null) {
            sArr2 = null;
        }
        return Arrays.equals(sArr, sArr2);
    }

    public static boolean c(int[] iArr, int[] iArr2) {
        if (iArr == null) {
            iArr = null;
        }
        if (iArr2 == null) {
            iArr2 = null;
        }
        return Arrays.equals(iArr, iArr2);
    }

    public static boolean d(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            bArr = null;
        }
        if (bArr2 == null) {
            bArr2 = null;
        }
        return Arrays.equals(bArr, bArr2);
    }

    public static boolean e(long[] jArr, long[] jArr2) {
        if (jArr == null) {
            jArr = null;
        }
        if (jArr2 == null) {
            jArr2 = null;
        }
        return Arrays.equals(jArr, jArr2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0143, code lost:
    
        if (f(r1.getValue(), r4.getValue()) == false) goto L125;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean f(java.lang.Object r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.r.f(java.lang.Object, java.lang.Object):boolean");
    }

    public static int g(Object obj) {
        int i10 = 0;
        if (obj == null) {
            return 0;
        }
        if (obj instanceof byte[]) {
            return Arrays.hashCode((byte[]) obj);
        }
        if (obj instanceof int[]) {
            return Arrays.hashCode((int[]) obj);
        }
        if (obj instanceof long[]) {
            return Arrays.hashCode((long[]) obj);
        }
        int i11 = 1;
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length = dArr.length;
            while (i10 < length) {
                double d7 = dArr[i10];
                int i12 = i11 * 31;
                if (d7 == 0.0d) {
                    d7 = 0.0d;
                }
                long doubleToLongBits = Double.doubleToLongBits(d7);
                i11 = i12 + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
                i10++;
            }
            return i11;
        }
        boolean z5 = obj instanceof float[];
        float f6 = BitmapDescriptorFactory.HUE_RED;
        if (z5) {
            float[] fArr = (float[]) obj;
            int length2 = fArr.length;
            while (i10 < length2) {
                float f10 = fArr[i10];
                int i13 = i11 * 31;
                if (f10 == BitmapDescriptorFactory.HUE_RED) {
                    f10 = 0.0f;
                }
                i11 = i13 + Float.floatToIntBits(f10);
                i10++;
            }
            return i11;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int length3 = objArr.length;
            while (i10 < length3) {
                i11 = (i11 * 31) + g(objArr[i10]);
                i10++;
            }
            return i11;
        }
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                i11 = (i11 * 31) + g(it.next());
            }
            return i11;
        }
        if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                i10 += g(entry.getValue()) ^ (g(entry.getKey()) * 31);
            }
            return i10;
        }
        if (obj instanceof Double) {
            double doubleValue = ((Number) obj).doubleValue();
            long doubleToLongBits2 = Double.doubleToLongBits(doubleValue != 0.0d ? doubleValue : 0.0d);
            return (int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32));
        }
        if (!(obj instanceof Float)) {
            return obj.hashCode();
        }
        float floatValue = ((Number) obj).floatValue();
        if (floatValue != BitmapDescriptorFactory.HUE_RED) {
            f6 = floatValue;
        }
        return Float.floatToIntBits(f6);
    }

    public static boolean h(double d7, double d8) {
        if ((d7 == 0.0d ? 0.0d : d7) == (d8 != 0.0d ? d8 : 0.0d)) {
            return true;
        }
        return Double.isNaN(d7) && Double.isNaN(d8);
    }

    public static boolean i(float f6, float f10) {
        float f11 = BitmapDescriptorFactory.HUE_RED;
        float f12 = f6 == BitmapDescriptorFactory.HUE_RED ? 0.0f : f6;
        if (f10 != BitmapDescriptorFactory.HUE_RED) {
            f11 = f10;
        }
        if (f12 == f11) {
            return true;
        }
        return Float.isNaN(f6) && Float.isNaN(f10);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlinx.serialization.KSerializer j(nc.C4417u r5, Rj.y r6, boolean r7) {
        /*
            Rj.d r0 = wl.AbstractC5155i0.h(r6)
            boolean r1 = r6.a()
            java.util.List r6 = r6.e()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = kotlin.collections.CollectionsKt.C(r6)
            r2.<init>(r3)
            java.util.Iterator r6 = r6.iterator()
        L1b:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L4c
            java.lang.Object r3 = r6.next()
            Rj.B r3 = (Rj.B) r3
            java.lang.String r4 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r3, r4)
            Rj.y r3 = r3.f14557b
            if (r3 == 0) goto L34
            r2.add(r3)
            goto L1b
        L34:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Star projections in type arguments are not allowed, but had "
            r5.<init>(r6)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L4c:
            boolean r6 = r2.isEmpty()
            r3 = 0
            if (r6 == 0) goto L72
            boolean r6 = wl.AbstractC5155i0.g(r0)
            if (r6 == 0) goto L5c
            nc.C4417u.c(r5, r0)
        L5c:
            wl.u0 r6 = sl.j.f54961a
            if (r1 != 0) goto L6b
            wl.u0 r6 = sl.j.f54961a
            kotlinx.serialization.KSerializer r6 = r6.b(r0)
            if (r6 == 0) goto L69
            goto L8f
        L69:
            r6 = r3
            goto L8f
        L6b:
            wl.u0 r6 = sl.j.f54962b
            kotlinx.serialization.KSerializer r6 = r6.b(r0)
            goto L8f
        L72:
            r5.getClass()
            wl.u0 r6 = sl.j.f54961a
            if (r1 != 0) goto L80
            wl.h0 r6 = sl.j.f54963c
            java.lang.Object r6 = r6.a(r0, r2)
            goto L86
        L80:
            wl.h0 r6 = sl.j.f54964d
            java.lang.Object r6 = r6.a(r0, r2)
        L86:
            boolean r4 = kotlin.Result.m72isFailureimpl(r6)
            if (r4 == 0) goto L8d
            r6 = r3
        L8d:
            kotlinx.serialization.KSerializer r6 = (kotlinx.serialization.KSerializer) r6
        L8f:
            if (r6 == 0) goto L92
            return r6
        L92:
            boolean r6 = r2.isEmpty()
            if (r6 == 0) goto Lb0
            kotlinx.serialization.KSerializer r6 = r0.m.j(r0)
            if (r6 != 0) goto Lcf
            nc.C4417u.c(r5, r0)
            boolean r5 = wl.AbstractC5155i0.g(r0)
            if (r5 == 0) goto Lae
            sl.d r5 = new sl.d
            r5.<init>(r0)
        Lac:
            r6 = r5
            goto Lcf
        Lae:
            r6 = r3
            goto Lcf
        Lb0:
            java.util.ArrayList r5 = r0.m.l(r5, r2, r7)
            if (r5 != 0) goto Lb7
            goto Ld9
        Lb7:
            Fi.J r6 = new Fi.J
            r7 = 7
            r6.<init>(r7, r2)
            kotlinx.serialization.KSerializer r6 = r0.m.h(r0, r5, r6)
            if (r6 != 0) goto Lcf
            boolean r5 = wl.AbstractC5155i0.g(r0)
            if (r5 == 0) goto Lae
            sl.d r5 = new sl.d
            r5.<init>(r0)
            goto Lac
        Lcf:
            if (r6 == 0) goto Ld9
            if (r1 == 0) goto Ld8
            kotlinx.serialization.KSerializer r5 = za.f.Z(r6)
            return r5
        Ld8:
            return r6
        Ld9:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.r.j(nc.u, Rj.y, boolean):kotlinx.serialization.KSerializer");
    }

    public static final void k() {
        throw new UnsupportedOperationException();
    }

    public static List l(Throwable th2) {
        if (th2 instanceof C4946s) {
            C4946s c4946s = (C4946s) th2;
            return CollectionsKt.listOf(c4946s.f55754a, c4946s.f55755b, c4946s.f55756c);
        }
        return CollectionsKt.listOf(th2.getClass().getSimpleName(), th2.toString(), "Cause: " + th2.getCause() + ", Stacktrace: " + Log.getStackTraceString(th2));
    }
}

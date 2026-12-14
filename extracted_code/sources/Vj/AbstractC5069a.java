package vj;

import j0.f;
import java.util.Date;
import java.util.HashMap;

/* renamed from: vj.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC5069a {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f56872a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f56873b;

    /* renamed from: c, reason: collision with root package name */
    public static int f56874c;

    /* renamed from: d, reason: collision with root package name */
    public static String f56875d;

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f56876e;

    static {
        char[] charArray = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_".toCharArray();
        f56872a = charArray;
        int length = charArray.length;
        f56873b = length;
        f56874c = 0;
        f56876e = new HashMap(length);
        for (int i10 = 0; i10 < f56873b; i10++) {
            f56876e.put(Character.valueOf(f56872a[i10]), Integer.valueOf(i10));
        }
    }

    public static String a(long j10) {
        StringBuilder sb2 = new StringBuilder();
        do {
            int i10 = f56873b;
            sb2.insert(0, f56872a[(int) (j10 % i10)]);
            j10 /= i10;
        } while (j10 > 0);
        return sb2.toString();
    }

    public static String b() {
        String a2 = a(new Date().getTime());
        if (!a2.equals(f56875d)) {
            f56874c = 0;
            f56875d = a2;
            return a2;
        }
        StringBuilder o3 = f.o(a2, ".");
        int i10 = f56874c;
        f56874c = i10 + 1;
        o3.append(a(i10));
        return o3.toString();
    }
}

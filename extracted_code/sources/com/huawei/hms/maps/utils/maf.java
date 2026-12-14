package com.huawei.hms.maps.utils;

import android.text.TextUtils;
import android.util.Log;
import j0.f;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class maf {

    /* renamed from: a, reason: collision with root package name */
    private static final Pattern f34771a = Pattern.compile("[0-9]*[a-z|A-Z]*[一-龥]*");

    public static class maa extends Throwable {

        /* renamed from: a, reason: collision with root package name */
        private String f34772a;

        /* renamed from: b, reason: collision with root package name */
        private Throwable f34773b;

        /* renamed from: c, reason: collision with root package name */
        private Throwable f34774c;

        public maa(Throwable th2) {
            this.f34774c = th2;
        }

        public void a(String str) {
            this.f34772a = str;
        }

        @Override // java.lang.Throwable
        public synchronized Throwable getCause() {
            Throwable th2;
            th2 = this.f34773b;
            if (th2 == this) {
                th2 = null;
            }
            return th2;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.f34772a;
        }

        @Override // java.lang.Throwable
        public String toString() {
            Throwable th2 = this.f34774c;
            if (th2 == null) {
                return "";
            }
            String name = th2.getClass().getName();
            if (this.f34772a == null) {
                return name;
            }
            String concat = name.concat(": ");
            if (this.f34772a.startsWith(concat)) {
                return this.f34772a;
            }
            StringBuilder m = f.m(concat);
            m.append(this.f34772a);
            return m.toString();
        }

        public void a(Throwable th2) {
            this.f34773b = th2;
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int length = str.length();
        int i10 = 1;
        if (1 == length) {
            return String.valueOf('*');
        }
        StringBuilder sb2 = new StringBuilder(length);
        for (int i11 = 0; i11 < length; i11++) {
            char charAt = str.charAt(i11);
            if (f34771a.matcher(String.valueOf(charAt)).matches()) {
                if (i10 % 2 == 0) {
                    charAt = '*';
                }
                i10++;
            }
            sb2.append(charAt);
        }
        return sb2.toString();
    }

    private static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i10 = 0; i10 < charArray.length; i10++) {
            if (i10 % 2 == 0) {
                charArray[i10] = '*';
            }
        }
        return new String(charArray);
    }

    public static void c(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.w(str, b(str2, str3));
    }

    public static void d(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.e(str, b(str2, str3));
    }

    private static String a(String str, boolean z5) {
        StringBuilder sb2 = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            if (z5) {
                str = a(str);
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    private static String b(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(512);
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb2.append(a(str2));
        }
        return sb2.toString();
    }

    public static void c(String str, String str2, String str3, Throwable th2) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.w(str, b(str2, str3), a(th2));
    }

    public static void d(String str, String str2, String str3, Throwable th2) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        Log.e(str, b(str2, str3), a(th2));
    }

    public static Throwable a(Throwable th2) {
        if (th2 == null) {
            return null;
        }
        maa maaVar = new maa(th2);
        maaVar.setStackTrace(th2.getStackTrace());
        maaVar.a(b(th2.getMessage()));
        Throwable cause = th2.getCause();
        maa maaVar2 = maaVar;
        while (cause != null) {
            maa maaVar3 = new maa(cause);
            maaVar3.setStackTrace(cause.getStackTrace());
            maaVar3.a(b(cause.getMessage()));
            maaVar2.a(maaVar3);
            cause = cause.getCause();
            maaVar2 = maaVar3;
        }
        return maaVar;
    }

    public static void b(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        b(str2, str3);
    }

    public static void c(String str, String str2, Throwable th2, boolean z5) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.w(str, a(str2, z5), a(th2));
    }

    public static void d(String str, String str2, Throwable th2, boolean z5) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        Log.e(str, a(str2, z5), a(th2));
    }

    public static void a(String str, String str2) {
        TextUtils.isEmpty(str2);
    }

    public static void b(String str, String str2, String str3, Throwable th2) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        b(str2, str3);
        a(th2);
    }

    public static void c(String str, String str2, boolean z5) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(str, a(str2, z5));
    }

    public static void d(String str, String str2, boolean z5) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Log.e(str, a(str2, z5));
    }

    public static void a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        b(str2, str3);
    }

    public static void b(String str, String str2, Throwable th2, boolean z5) {
        if (TextUtils.isEmpty(str2) && th2 == null) {
            return;
        }
        a(str2, z5);
        a(th2);
    }

    public static void a(String str, String str2, String str3, Throwable th2) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        b(str2, str3);
        a(th2);
    }

    public static void b(String str, String str2, boolean z5) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        a(str2, z5);
    }

    public static void a(String str, String str2, Throwable th2, boolean z5) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        a(str2, z5);
        a(th2);
    }

    public static void a(String str, String str2, boolean z5) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        a(str2, z5);
    }
}

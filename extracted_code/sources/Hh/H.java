package Hh;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import androidx.room.C1420z;
import io.sentry.ILogger;
import io.sentry.O;
import io.sentry.P;
import io.sentry.SentryLevel;
import java.io.File;
import java.io.Serializable;
import java.net.InetAddress;
import java.net.URI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import s4.C4774b;
import t4.C4850a;
import yl.AbstractC5358d;
import yl.C5360f;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6530a;

    /* renamed from: b, reason: collision with root package name */
    public int f6531b;

    /* renamed from: c, reason: collision with root package name */
    public Object f6532c;

    public static void a(String str) {
        if (str.equalsIgnoreCase(":memory:")) {
            return;
        }
        int length = str.length() - 1;
        int i10 = 0;
        boolean z5 = false;
        while (i10 <= length) {
            boolean z6 = Intrinsics.e(str.charAt(!z5 ? i10 : length), 32) <= 0;
            if (z5) {
                if (!z6) {
                    break;
                } else {
                    length--;
                }
            } else if (z6) {
                i10++;
            } else {
                z5 = true;
            }
        }
        if (str.subSequence(i10, length + 1).toString().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception e10) {
            Log.w("SupportSQLite", "delete failed: ", e10);
        }
    }

    public void b(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = (char[]) this.f6532c;
        if (cArr.length <= i12) {
            int i13 = i10 * 2;
            if (i12 < i13) {
                i12 = i13;
            }
            char[] copyOf = Arrays.copyOf(cArr, i12);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f6532c = copyOf;
        }
    }

    public void c(C4774b c4774b, int i10, int i11) {
        ((C1420z) this.f6532c).d(new C4850a(c4774b), i10, i11);
    }

    public void d() {
        C5360f c5360f = C5360f.f58608c;
        char[] array = (char[]) this.f6532c;
        c5360f.getClass();
        Intrinsics.d(array, "array");
        synchronized (c5360f) {
            try {
                int i10 = c5360f.f1952a;
                if (array.length + i10 < AbstractC5358d.f58606a) {
                    c5360f.f1952a = i10 + array.length;
                    ((kotlin.collections.m) c5360f.f1953b).addLast(array);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void e(Rh.J j10, ILogger iLogger, Object obj) {
        if (obj == null) {
            j10.h0();
            return;
        }
        if (obj instanceof Character) {
            j10.u(Character.toString(((Character) obj).charValue()));
            return;
        }
        if (obj instanceof String) {
            j10.u((String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            j10.i(((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Number) {
            j10.C((Number) obj);
            return;
        }
        if (obj instanceof Date) {
            try {
                j10.u(Vb.c.F(((Date) obj).getTime()));
                return;
            } catch (Exception e10) {
                iLogger.j(SentryLevel.ERROR, "Error when serializing Date", e10);
                j10.h0();
                return;
            }
        }
        if (obj instanceof TimeZone) {
            try {
                j10.u(((TimeZone) obj).getID());
                return;
            } catch (Exception e11) {
                iLogger.j(SentryLevel.ERROR, "Error when serializing TimeZone", e11);
                j10.h0();
                return;
            }
        }
        if (obj instanceof P) {
            ((P) obj).serialize(j10, iLogger);
            return;
        }
        if (obj instanceof Collection) {
            f(j10, iLogger, (Collection) obj);
            return;
        }
        int i10 = 0;
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            ArrayList arrayList = new ArrayList(zArr.length);
            int length = zArr.length;
            while (i10 < length) {
                arrayList.add(Boolean.valueOf(zArr[i10]));
                i10++;
            }
            f(j10, iLogger, arrayList);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            ArrayList arrayList2 = new ArrayList(bArr.length);
            int length2 = bArr.length;
            while (i10 < length2) {
                arrayList2.add(Byte.valueOf(bArr[i10]));
                i10++;
            }
            f(j10, iLogger, arrayList2);
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            ArrayList arrayList3 = new ArrayList(sArr.length);
            int length3 = sArr.length;
            while (i10 < length3) {
                arrayList3.add(Short.valueOf(sArr[i10]));
                i10++;
            }
            f(j10, iLogger, arrayList3);
            return;
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            ArrayList arrayList4 = new ArrayList(cArr.length);
            int length4 = cArr.length;
            while (i10 < length4) {
                arrayList4.add(Character.valueOf(cArr[i10]));
                i10++;
            }
            f(j10, iLogger, arrayList4);
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            ArrayList arrayList5 = new ArrayList(iArr.length);
            int length5 = iArr.length;
            while (i10 < length5) {
                arrayList5.add(Integer.valueOf(iArr[i10]));
                i10++;
            }
            f(j10, iLogger, arrayList5);
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            ArrayList arrayList6 = new ArrayList(jArr.length);
            int length6 = jArr.length;
            while (i10 < length6) {
                arrayList6.add(Long.valueOf(jArr[i10]));
                i10++;
            }
            f(j10, iLogger, arrayList6);
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            ArrayList arrayList7 = new ArrayList(fArr.length);
            int length7 = fArr.length;
            while (i10 < length7) {
                arrayList7.add(Float.valueOf(fArr[i10]));
                i10++;
            }
            f(j10, iLogger, arrayList7);
            return;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            ArrayList arrayList8 = new ArrayList(dArr.length);
            int length8 = dArr.length;
            while (i10 < length8) {
                arrayList8.add(Double.valueOf(dArr[i10]));
                i10++;
            }
            f(j10, iLogger, arrayList8);
            return;
        }
        if (obj.getClass().isArray()) {
            f(j10, iLogger, Arrays.asList((Object[]) obj));
            return;
        }
        if (obj instanceof Map) {
            g(j10, iLogger, (Map) obj);
            return;
        }
        if (obj instanceof Locale) {
            j10.u(obj.toString());
            return;
        }
        if (obj instanceof AtomicIntegerArray) {
            f(j10, iLogger, io.sentry.util.e.a((AtomicIntegerArray) obj));
            return;
        }
        if (obj instanceof AtomicBoolean) {
            j10.i(((AtomicBoolean) obj).get());
            return;
        }
        if (obj instanceof URI) {
            j10.u(obj.toString());
            return;
        }
        if (obj instanceof InetAddress) {
            j10.u(obj.toString());
            return;
        }
        if (obj instanceof UUID) {
            j10.u(obj.toString());
            return;
        }
        if (obj instanceof Currency) {
            j10.u(obj.toString());
            return;
        }
        if (obj instanceof Calendar) {
            g(j10, iLogger, io.sentry.util.e.b((Calendar) obj));
            return;
        }
        if (obj.getClass().isEnum()) {
            j10.u(obj.toString());
            return;
        }
        try {
            if (((O) this.f6532c) == null) {
                this.f6532c = new O(this.f6531b, 0);
            }
            e(j10, iLogger, ((O) this.f6532c).c(iLogger, obj));
        } catch (Exception e12) {
            iLogger.j(SentryLevel.ERROR, "Failed serializing unknown object.", e12);
            j10.u("[OBJECT]");
        }
    }

    public void f(Rh.J j10, ILogger iLogger, Collection collection) {
        io.sentry.vendor.gson.stream.c cVar = (io.sentry.vendor.gson.stream.c) j10.f14492b;
        cVar.g();
        cVar.a();
        int i10 = cVar.f49671c;
        int[] iArr = cVar.f49670b;
        if (i10 == iArr.length) {
            cVar.f49670b = Arrays.copyOf(iArr, i10 * 2);
        }
        int[] iArr2 = cVar.f49670b;
        int i11 = cVar.f49671c;
        cVar.f49671c = i11 + 1;
        iArr2[i11] = 1;
        cVar.f49669a.write(91);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            e(j10, iLogger, it.next());
        }
        cVar.b(']', 1, 2);
    }

    public void g(Rh.J j10, ILogger iLogger, Map map) {
        j10.D();
        for (Object obj : map.keySet()) {
            if (obj instanceof String) {
                j10.q((String) obj);
                e(j10, iLogger, map.get(obj));
            }
        }
        j10.F();
    }

    public void h(String text) {
        Intrinsics.d(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        b(this.f6531b, length);
        text.getChars(0, text.length(), (char[]) this.f6532c, this.f6531b);
        this.f6531b += length;
    }

    public String toString() {
        switch (this.f6530a) {
            case 5:
                return new String((char[]) this.f6532c, 0, this.f6531b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ H(int i10, int i11) {
        this.f6530a = i11;
        this.f6531b = i10;
    }

    public /* synthetic */ H(int i10, Serializable serializable, int i11) {
        this.f6530a = i11;
        this.f6531b = i10;
        this.f6532c = serializable;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public H(C1420z c1420z, int i10) {
        this(i10, 3);
        this.f6530a = 3;
        this.f6532c = c1420z;
    }

    public H(boolean z5, boolean z6, boolean z10) {
        this.f6530a = 1;
        this.f6531b = (z5 || z6 || z10) ? 1 : 0;
    }
}

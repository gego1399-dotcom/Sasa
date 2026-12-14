package nc;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
public final class S extends AbstractC4407o0 {

    /* renamed from: d, reason: collision with root package name */
    public char f52425d;

    /* renamed from: e, reason: collision with root package name */
    public long f52426e;

    /* renamed from: f, reason: collision with root package name */
    public String f52427f;

    /* renamed from: g, reason: collision with root package name */
    public final Kl.b f52428g;

    /* renamed from: h, reason: collision with root package name */
    public final Kl.b f52429h;

    /* renamed from: i, reason: collision with root package name */
    public final Kl.b f52430i;

    /* renamed from: j, reason: collision with root package name */
    public final Kl.b f52431j;

    /* renamed from: k, reason: collision with root package name */
    public final Kl.b f52432k;

    /* renamed from: l, reason: collision with root package name */
    public final Kl.b f52433l;
    public final Kl.b m;
    public final Kl.b n;

    /* renamed from: o, reason: collision with root package name */
    public final Kl.b f52434o;

    public S(C4390i0 c4390i0) {
        super(c4390i0);
        this.f52425d = (char) 0;
        this.f52426e = -1L;
        this.f52428g = new Kl.b(this, 6, false, false);
        this.f52429h = new Kl.b(this, 6, true, false);
        this.f52430i = new Kl.b(this, 6, false, true);
        this.f52431j = new Kl.b(this, 5, false, false);
        this.f52432k = new Kl.b(this, 5, true, false);
        this.f52433l = new Kl.b(this, 5, false, true);
        this.m = new Kl.b(this, 4, false, false);
        this.n = new Kl.b(this, 3, false, false);
        this.f52434o = new Kl.b(this, 2, false, false);
    }

    public static Q J(String str) {
        if (str == null) {
            return null;
        }
        return new Q(str);
    }

    public static String M(boolean z5, String str, Object obj, Object obj2, Object obj3) {
        String N4 = N(obj, z5);
        String N10 = N(obj2, z5);
        String N11 = N(obj3, z5);
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(N4)) {
            sb2.append(str2);
            sb2.append(N4);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(N10)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(N10);
        }
        if (!TextUtils.isEmpty(N11)) {
            sb2.append(str3);
            sb2.append(N11);
        }
        return sb2.toString();
    }

    public static String N(Object obj, boolean z5) {
        int lastIndexOf;
        String className;
        int lastIndexOf2;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z5) {
                return obj.toString();
            }
            Long l10 = (Long) obj;
            if (Math.abs(l10.longValue()) < 100) {
                return obj.toString();
            }
            char charAt = obj.toString().charAt(0);
            String valueOf = String.valueOf(Math.abs(l10.longValue()));
            long round = Math.round(Math.pow(10.0d, valueOf.length() - 1));
            long round2 = Math.round(Math.pow(10.0d, valueOf.length()) - 1.0d);
            int length = String.valueOf(round).length();
            String str = charAt == '-' ? "-" : "";
            StringBuilder sb2 = new StringBuilder(str.length() + str.length() + length + 3 + String.valueOf(round2).length());
            A.B.y(sb2, str, round, "...");
            sb2.append(str);
            sb2.append(round2);
            return sb2.toString();
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            return obj instanceof Q ? ((Q) obj).a() : z5 ? "-" : obj.toString();
        }
        Throwable th2 = (Throwable) obj;
        StringBuilder sb3 = new StringBuilder(z5 ? th2.getClass().getName() : th2.toString());
        String canonicalName = C4390i0.class.getCanonicalName();
        String substring = (TextUtils.isEmpty(canonicalName) || (lastIndexOf = canonicalName.lastIndexOf(46)) == -1) ? "" : canonicalName.substring(0, lastIndexOf);
        StackTraceElement[] stackTrace = th2.getStackTrace();
        int length2 = stackTrace.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length2) {
                break;
            }
            StackTraceElement stackTraceElement = stackTrace[i10];
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                if (((TextUtils.isEmpty(className) || (lastIndexOf2 = className.lastIndexOf(46)) == -1) ? "" : className.substring(0, lastIndexOf2)).equals(substring)) {
                    sb3.append(": ");
                    sb3.append(stackTraceElement);
                    break;
                }
            }
            i10++;
        }
        return sb3.toString();
    }

    @Override // nc.AbstractC4407o0
    public final boolean C() {
        return false;
    }

    public final Kl.b F() {
        return this.f52428g;
    }

    public final Kl.b G() {
        return this.f52431j;
    }

    public final Kl.b H() {
        return this.n;
    }

    public final Kl.b I() {
        return this.f52434o;
    }

    public final void K(int i10, boolean z5, boolean z6, String str, Object obj, Object obj2, Object obj3) {
        if (!z5 && Log.isLoggable(L(), i10)) {
            Log.println(i10, L(), M(false, str, obj, obj2, obj3));
        }
        if (z6 || i10 < 5) {
            return;
        }
        Preconditions.checkNotNull(str);
        C4384g0 c4384g0 = ((C4390i0) this.f50144b).f52674h;
        if (c4384g0 == null) {
            Log.println(6, L(), "Scheduler not set. Not logging error/warn");
        } else {
            if (!c4384g0.f52767c) {
                Log.println(6, L(), "Scheduler not initialized. Not logging error/warn");
                return;
            }
            if (i10 >= 9) {
                i10 = 8;
            }
            c4384g0.K(new P(this, i10, str, obj, obj2, obj3));
        }
    }

    public final String L() {
        String str;
        synchronized (this) {
            try {
                if (this.f52427f == null) {
                    ((C4390i0) ((C4390i0) this.f50144b).f52671e.f50144b).getClass();
                    this.f52427f = "FA";
                }
                Preconditions.checkNotNull(this.f52427f);
                str = this.f52427f;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}

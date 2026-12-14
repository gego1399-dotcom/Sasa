package V3;

import android.os.Bundle;

/* loaded from: classes3.dex */
public abstract class W {

    /* renamed from: b, reason: collision with root package name */
    public static final S f16625b;

    /* renamed from: c, reason: collision with root package name */
    public static final Q f16626c;

    /* renamed from: d, reason: collision with root package name */
    public static final Q f16627d;

    /* renamed from: e, reason: collision with root package name */
    public static final S f16628e;

    /* renamed from: f, reason: collision with root package name */
    public static final Q f16629f;

    /* renamed from: g, reason: collision with root package name */
    public static final Q f16630g;

    /* renamed from: h, reason: collision with root package name */
    public static final S f16631h;

    /* renamed from: i, reason: collision with root package name */
    public static final Q f16632i;

    /* renamed from: j, reason: collision with root package name */
    public static final Q f16633j;

    /* renamed from: k, reason: collision with root package name */
    public static final S f16634k;

    /* renamed from: l, reason: collision with root package name */
    public static final Q f16635l;
    public static final Q m;
    public static final S n;

    /* renamed from: o, reason: collision with root package name */
    public static final Q f16636o;

    /* renamed from: p, reason: collision with root package name */
    public static final Q f16637p;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f16638a;

    static {
        boolean z5 = false;
        f16625b = new S(z5, 2);
        boolean z6 = true;
        f16626c = new Q(z6, 4);
        f16627d = new Q(z6, 5);
        f16628e = new S(z5, 3);
        f16629f = new Q(z6, 6);
        f16630g = new Q(z6, 7);
        f16631h = new S(z5, 1);
        f16632i = new Q(z6, 2);
        f16633j = new Q(z6, 3);
        int i10 = 0;
        f16634k = new S(z5, i10);
        f16635l = new Q(z6, i10);
        m = new Q(z6, 1);
        n = new S(z6, 4);
        f16636o = new Q(z6, 8);
        f16637p = new Q(z6, 9);
    }

    public W(boolean z5) {
        this.f16638a = z5;
    }

    public abstract Object a(Bundle bundle, String str);

    public abstract String b();

    public Object c(Object obj, String str) {
        return d(str);
    }

    public abstract Object d(String str);

    public abstract void e(String str, Bundle bundle, Object obj);

    public String f(Object obj) {
        return String.valueOf(obj);
    }

    public final String toString() {
        return b();
    }
}

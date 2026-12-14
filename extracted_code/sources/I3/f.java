package I3;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: A, reason: collision with root package name */
    public static final boolean[] f7423A;

    /* renamed from: B, reason: collision with root package name */
    public static final int[] f7424B;

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f7425C;

    /* renamed from: D, reason: collision with root package name */
    public static final int[] f7426D;

    /* renamed from: E, reason: collision with root package name */
    public static final int[] f7427E;

    /* renamed from: v, reason: collision with root package name */
    public static final int f7428v = c(2, 2, 2, 0);

    /* renamed from: w, reason: collision with root package name */
    public static final int f7429w;

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f7430x;

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f7431y;

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f7432z;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7433a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final SpannableStringBuilder f7434b = new SpannableStringBuilder();

    /* renamed from: c, reason: collision with root package name */
    public boolean f7435c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7436d;

    /* renamed from: e, reason: collision with root package name */
    public int f7437e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f7438f;

    /* renamed from: g, reason: collision with root package name */
    public int f7439g;

    /* renamed from: h, reason: collision with root package name */
    public int f7440h;

    /* renamed from: i, reason: collision with root package name */
    public int f7441i;

    /* renamed from: j, reason: collision with root package name */
    public int f7442j;

    /* renamed from: k, reason: collision with root package name */
    public int f7443k;

    /* renamed from: l, reason: collision with root package name */
    public int f7444l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f7445o;

    /* renamed from: p, reason: collision with root package name */
    public int f7446p;

    /* renamed from: q, reason: collision with root package name */
    public int f7447q;

    /* renamed from: r, reason: collision with root package name */
    public int f7448r;

    /* renamed from: s, reason: collision with root package name */
    public int f7449s;

    /* renamed from: t, reason: collision with root package name */
    public int f7450t;
    public int u;

    static {
        int c2 = c(0, 0, 0, 0);
        f7429w = c2;
        int c4 = c(0, 0, 0, 3);
        f7430x = new int[]{0, 0, 0, 0, 0, 2, 0};
        f7431y = new int[]{0, 0, 0, 0, 0, 0, 2};
        f7432z = new int[]{3, 3, 3, 3, 3, 3, 1};
        f7423A = new boolean[]{false, false, false, true, true, true, false};
        f7424B = new int[]{c2, c4, c2, c2, c4, c2, c2};
        f7425C = new int[]{0, 1, 2, 3, 4, 3, 4};
        f7426D = new int[]{0, 0, 0, 0, 0, 3, 3};
        f7427E = new int[]{c2, c2, c2, c2, c2, c4, c4};
    }

    public f() {
        d();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int c(int r4, int r5, int r6, int r7) {
        /*
            r0 = 4
            P4.y.n(r4, r0)
            P4.y.n(r5, r0)
            P4.y.n(r6, r0)
            P4.y.n(r7, r0)
            r0 = 0
            r1 = 1
            r2 = 255(0xff, float:3.57E-43)
            if (r7 == 0) goto L1b
            if (r7 == r1) goto L1b
            r3 = 2
            if (r7 == r3) goto L1f
            r3 = 3
            if (r7 == r3) goto L1d
        L1b:
            r7 = r2
            goto L21
        L1d:
            r7 = r0
            goto L21
        L1f:
            r7 = 127(0x7f, float:1.78E-43)
        L21:
            if (r4 <= r1) goto L25
            r4 = r2
            goto L26
        L25:
            r4 = r0
        L26:
            if (r5 <= r1) goto L2a
            r5 = r2
            goto L2b
        L2a:
            r5 = r0
        L2b:
            if (r6 <= r1) goto L2e
            r0 = r2
        L2e:
            int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: I3.f.c(int, int, int, int):int");
    }

    public final void a(char c2) {
        SpannableStringBuilder spannableStringBuilder = this.f7434b;
        if (c2 != '\n') {
            spannableStringBuilder.append(c2);
            return;
        }
        SpannableString b7 = b();
        ArrayList arrayList = this.f7433a;
        arrayList.add(b7);
        spannableStringBuilder.clear();
        if (this.f7445o != -1) {
            this.f7445o = 0;
        }
        if (this.f7446p != -1) {
            this.f7446p = 0;
        }
        if (this.f7447q != -1) {
            this.f7447q = 0;
        }
        if (this.f7449s != -1) {
            this.f7449s = 0;
        }
        while (true) {
            if (arrayList.size() < this.f7442j && arrayList.size() < 15) {
                this.u = arrayList.size();
                return;
            }
            arrayList.remove(0);
        }
    }

    public final SpannableString b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f7434b);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            if (this.f7445o != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f7445o, length, 33);
            }
            if (this.f7446p != -1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f7446p, length, 33);
            }
            if (this.f7447q != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f7448r), this.f7447q, length, 33);
            }
            if (this.f7449s != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f7450t), this.f7449s, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final void d() {
        this.f7433a.clear();
        this.f7434b.clear();
        this.f7445o = -1;
        this.f7446p = -1;
        this.f7447q = -1;
        this.f7449s = -1;
        this.u = 0;
        this.f7435c = false;
        this.f7436d = false;
        this.f7437e = 4;
        this.f7438f = false;
        this.f7439g = 0;
        this.f7440h = 0;
        this.f7441i = 0;
        this.f7442j = 15;
        this.f7443k = 0;
        this.f7444l = 0;
        this.m = 0;
        int i10 = f7429w;
        this.n = i10;
        this.f7448r = f7428v;
        this.f7450t = i10;
    }

    public final void e(boolean z5, boolean z6) {
        int i10 = this.f7445o;
        SpannableStringBuilder spannableStringBuilder = this.f7434b;
        if (i10 != -1) {
            if (!z5) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f7445o, spannableStringBuilder.length(), 33);
                this.f7445o = -1;
            }
        } else if (z5) {
            this.f7445o = spannableStringBuilder.length();
        }
        if (this.f7446p == -1) {
            if (z6) {
                this.f7446p = spannableStringBuilder.length();
            }
        } else {
            if (z6) {
                return;
            }
            spannableStringBuilder.setSpan(new UnderlineSpan(), this.f7446p, spannableStringBuilder.length(), 33);
            this.f7446p = -1;
        }
    }

    public final void f(int i10, int i11) {
        int i12 = this.f7447q;
        SpannableStringBuilder spannableStringBuilder = this.f7434b;
        if (i12 != -1 && this.f7448r != i10) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f7448r), this.f7447q, spannableStringBuilder.length(), 33);
        }
        if (i10 != f7428v) {
            this.f7447q = spannableStringBuilder.length();
            this.f7448r = i10;
        }
        if (this.f7449s != -1 && this.f7450t != i11) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f7450t), this.f7449s, spannableStringBuilder.length(), 33);
        }
        if (i11 != f7429w) {
            this.f7449s = spannableStringBuilder.length();
            this.f7450t = i11;
        }
    }
}

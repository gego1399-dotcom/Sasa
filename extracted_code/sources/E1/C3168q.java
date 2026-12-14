package e1;

import Ak.C0111h;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: e1.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3168q {

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f43887a;

    /* renamed from: b, reason: collision with root package name */
    public final TextUtils.TruncateAt f43888b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f43889c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f43890d;

    /* renamed from: e, reason: collision with root package name */
    public C0111h f43891e;

    /* renamed from: f, reason: collision with root package name */
    public final Layout f43892f;

    /* renamed from: g, reason: collision with root package name */
    public final int f43893g;

    /* renamed from: h, reason: collision with root package name */
    public final int f43894h;

    /* renamed from: i, reason: collision with root package name */
    public final int f43895i;

    /* renamed from: j, reason: collision with root package name */
    public final float f43896j;

    /* renamed from: k, reason: collision with root package name */
    public final float f43897k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f43898l;
    public final Paint.FontMetricsInt m;
    public final int n;

    /* renamed from: o, reason: collision with root package name */
    public final g1.h[] f43899o;

    /* renamed from: p, reason: collision with root package name */
    public final Rect f43900p = new Rect();

    /* renamed from: q, reason: collision with root package name */
    public Km.f f43901q;

    /* JADX WARN: Removed duplicated region for block: B:103:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x023c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C3168q(java.lang.CharSequence r22, float r23, android.text.TextPaint r24, int r25, android.text.TextUtils.TruncateAt r26, int r27, boolean r28, int r29, int r30, int r31, int r32, int r33, int r34, e1.C3162k r35) {
        /*
            Method dump skipped, instructions count: 759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e1.C3168q.<init>(java.lang.CharSequence, float, android.text.TextPaint, int, android.text.TextUtils$TruncateAt, int, boolean, int, int, int, int, int, int, e1.k):void");
    }

    public final int a() {
        boolean z5 = this.f43890d;
        Layout layout = this.f43892f;
        return (z5 ? layout.getLineBottom(this.f43893g - 1) : layout.getHeight()) + this.f43894h + this.f43895i + this.n;
    }

    public final float b(int i10) {
        return i10 == this.f43893g + (-1) ? this.f43896j + this.f43897k : BitmapDescriptorFactory.HUE_RED;
    }

    public final Km.f c() {
        Km.f fVar = this.f43901q;
        if (fVar != null) {
            Intrinsics.checkNotNull(fVar);
            return fVar;
        }
        Km.f fVar2 = new Km.f(this.f43892f);
        this.f43901q = fVar2;
        return fVar2;
    }

    public final float d(int i10) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f43894h + ((i10 != this.f43893g + (-1) || (fontMetricsInt = this.m) == null) ? this.f43892f.getLineBaseline(i10) : g(i10) - fontMetricsInt.ascent);
    }

    public final float e(int i10) {
        Paint.FontMetricsInt fontMetricsInt;
        int i11 = this.f43893g;
        int i12 = i11 - 1;
        Layout layout = this.f43892f;
        if (i10 != i12 || (fontMetricsInt = this.m) == null) {
            return this.f43894h + layout.getLineBottom(i10) + (i10 == i11 + (-1) ? this.f43895i : 0);
        }
        return layout.getLineBottom(i10 - 1) + fontMetricsInt.bottom;
    }

    public final int f(int i10) {
        C3167p c3167p = AbstractC3169r.f43902a;
        Layout layout = this.f43892f;
        return (layout.getEllipsisCount(i10) <= 0 || this.f43888b != TextUtils.TruncateAt.END) ? layout.getLineEnd(i10) : layout.getText().length();
    }

    public final float g(int i10) {
        return this.f43892f.getLineTop(i10) + (i10 == 0 ? 0 : this.f43894h);
    }

    public final float h(int i10, boolean z5) {
        return b(this.f43892f.getLineForOffset(i10)) + c().A(i10, true, z5);
    }

    public final float i(int i10, boolean z5) {
        return b(this.f43892f.getLineForOffset(i10)) + c().A(i10, false, z5);
    }

    public final C0111h j() {
        C0111h c0111h = this.f43891e;
        if (c0111h != null) {
            return c0111h;
        }
        Layout layout = this.f43892f;
        C0111h c0111h2 = new C0111h(layout.getText(), layout.getText().length(), this.f43887a.getTextLocale());
        this.f43891e = c0111h2;
        return c0111h2;
    }
}

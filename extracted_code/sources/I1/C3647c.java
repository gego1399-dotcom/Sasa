package i1;

import A0.M;
import D4.AbstractC0258f;
import a.AbstractC1046a;
import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.room.I;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d1.J;
import d1.L;
import dc.C2914i0;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import o1.EnumC4473j;
import z0.C5365c;

/* renamed from: i1.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3647c {

    /* renamed from: a, reason: collision with root package name */
    public final AndroidComposeView f46588a;

    /* renamed from: b, reason: collision with root package name */
    public final C2914i0 f46589b;

    /* renamed from: d, reason: collision with root package name */
    public boolean f46591d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f46592e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f46593f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f46594g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f46595h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f46596i;

    /* renamed from: j, reason: collision with root package name */
    public w f46597j;

    /* renamed from: k, reason: collision with root package name */
    public J f46598k;

    /* renamed from: l, reason: collision with root package name */
    public q f46599l;
    public C5365c n;

    /* renamed from: o, reason: collision with root package name */
    public C5365c f46600o;

    /* renamed from: c, reason: collision with root package name */
    public final Object f46590c = new Object();
    public Function1 m = C3646b.f46582e;

    /* renamed from: p, reason: collision with root package name */
    public final CursorAnchorInfo.Builder f46601p = new CursorAnchorInfo.Builder();

    /* renamed from: q, reason: collision with root package name */
    public final float[] f46602q = A0.F.a();

    /* renamed from: r, reason: collision with root package name */
    public final Matrix f46603r = new Matrix();

    public C3647c(AndroidComposeView androidComposeView, C2914i0 c2914i0) {
        this.f46588a = androidComposeView;
        this.f46589b = c2914i0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.Lazy] */
    public final void a() {
        Lazy lazy;
        boolean z5;
        boolean z6;
        int i10;
        int i11;
        float f6;
        float f10;
        float f11;
        C2914i0 c2914i0 = this.f46589b;
        ?? r22 = c2914i0.f42130b;
        InputMethodManager inputMethodManager = (InputMethodManager) r22.getValue();
        View view = (View) c2914i0.f42131c;
        if (inputMethodManager.isActive(view)) {
            Function1 function1 = this.m;
            float[] fArr = this.f46602q;
            function1.invoke(new A0.F(fArr));
            this.f46588a.p(fArr);
            Matrix matrix = this.f46603r;
            M.s(matrix, fArr);
            w wVar = this.f46597j;
            Intrinsics.checkNotNull(wVar);
            q qVar = this.f46599l;
            Intrinsics.checkNotNull(qVar);
            J j10 = this.f46598k;
            Intrinsics.checkNotNull(j10);
            C5365c c5365c = this.n;
            Intrinsics.checkNotNull(c5365c);
            C5365c c5365c2 = this.f46600o;
            Intrinsics.checkNotNull(c5365c2);
            boolean z10 = this.f46593f;
            boolean z11 = this.f46594g;
            boolean z12 = this.f46595h;
            boolean z13 = this.f46596i;
            CursorAnchorInfo.Builder builder = this.f46601p;
            builder.reset();
            builder.setMatrix(matrix);
            long j11 = wVar.f46638b;
            L l10 = wVar.f46639c;
            int f12 = L.f(j11);
            builder.setSelectionRange(f12, L.e(wVar.f46638b));
            if (!z10 || f12 < 0) {
                lazy = r22;
            } else {
                int r5 = qVar.r(f12);
                C5365c c2 = j10.c(r5);
                lazy = r22;
                float T7 = I.T(c2.f58660a, BitmapDescriptorFactory.HUE_RED, (int) (j10.f41637c >> 32));
                boolean o3 = AbstractC1046a.o(c5365c, T7, c2.f58661b);
                boolean o10 = AbstractC1046a.o(c5365c, T7, c2.f58663d);
                boolean z14 = j10.a(r5) == EnumC4473j.f53336b;
                int i12 = (o3 || o10) ? 1 : 0;
                if (!o3 || !o10) {
                    i12 |= 2;
                }
                if (z14) {
                    i12 |= 4;
                }
                float f13 = c2.f58661b;
                float f14 = c2.f58663d;
                builder.setInsertionMarkerLocation(T7, f13, f14, f14, i12);
            }
            if (z11) {
                int f15 = l10 != null ? L.f(l10.f41647a) : -1;
                int e10 = l10 != null ? L.e(l10.f41647a) : -1;
                if (f15 >= 0 && f15 < e10) {
                    builder.setComposingText(f15, wVar.f46637a.f41673b.subSequence(f15, e10));
                    int r6 = qVar.r(f15);
                    int r7 = qVar.r(e10);
                    float[] fArr2 = new float[(r7 - r6) * 4];
                    z5 = z12;
                    z6 = z13;
                    j10.f41636b.a(d1.D.b(r6, r7), fArr2);
                    int i13 = f15;
                    while (i13 < e10) {
                        int r10 = qVar.r(i13);
                        int i14 = (r10 - r6) * 4;
                        float f16 = fArr2[i14];
                        float f17 = fArr2[i14 + 1];
                        float f18 = fArr2[i14 + 2];
                        float f19 = fArr2[i14 + 3];
                        int i15 = e10;
                        int i16 = (c5365c.f58660a < f18 ? 1 : 0) & (f16 < c5365c.f58662c ? 1 : 0) & (c5365c.f58661b < f19 ? 1 : 0) & (f17 < c5365c.f58663d ? 1 : 0);
                        if (!AbstractC1046a.o(c5365c, f16, f17) || !AbstractC1046a.o(c5365c, f18, f19)) {
                            i16 |= 2;
                        }
                        int i17 = i16;
                        if (j10.a(r10) == EnumC4473j.f53336b) {
                            i11 = i17 | 4;
                            f6 = f19;
                            f11 = f17;
                            f10 = f18;
                        } else {
                            i11 = i17;
                            f6 = f19;
                            f10 = f18;
                            f11 = f17;
                        }
                        builder.addCharacterBounds(i13, f16, f11, f10, f6, i11);
                        i13++;
                        e10 = i15;
                    }
                    i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 33 && z5) {
                        AbstractC0258f.n(builder, c5365c2);
                    }
                    if (i10 >= 34 && z6) {
                        Qf.b.d(builder, j10, c5365c);
                    }
                    ((InputMethodManager) lazy.getValue()).updateCursorAnchorInfo(view, builder.build());
                    this.f46592e = false;
                }
            }
            z5 = z12;
            z6 = z13;
            i10 = Build.VERSION.SDK_INT;
            if (i10 >= 33) {
                AbstractC0258f.n(builder, c5365c2);
            }
            if (i10 >= 34) {
                Qf.b.d(builder, j10, c5365c);
            }
            ((InputMethodManager) lazy.getValue()).updateCursorAnchorInfo(view, builder.build());
            this.f46592e = false;
        }
    }
}

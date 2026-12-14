package O3;

import C2.AbstractC0209b;
import C2.InterfaceC0214g;
import C2.P;
import C2.y;
import H3.b;
import H3.l;
import H3.m;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import hd.F;
import hd.J;
import hd.l0;
import j0.f;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* loaded from: classes3.dex */
public final class a implements m {

    /* renamed from: a, reason: collision with root package name */
    public final y f11053a = new y();

    /* renamed from: b, reason: collision with root package name */
    public final boolean f11054b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11055c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11056d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11057e;

    /* renamed from: f, reason: collision with root package name */
    public final float f11058f;

    /* renamed from: g, reason: collision with root package name */
    public final int f11059g;

    public a(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f11055c = 0;
            this.f11056d = -1;
            this.f11057e = "sans-serif";
            this.f11054b = false;
            this.f11058f = 0.85f;
            this.f11059g = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f11055c = bArr[24];
        this.f11056d = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.f11057e = "Serif".equals(new String(bArr, 43, bArr.length - 43, StandardCharsets.UTF_8)) ? "serif" : "sans-serif";
        int i10 = bArr[25] * 20;
        this.f11059g = i10;
        boolean z5 = (bArr[0] & 32) != 0;
        this.f11054b = z5;
        if (z5) {
            this.f11058f = P.i(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i10, BitmapDescriptorFactory.HUE_RED, 0.95f);
        } else {
            this.f11058f = 0.85f;
        }
    }

    public static void a(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i10 >>> 8) | ((i10 & 255) << 24)), i12, i13, i14 | 33);
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i10, int i11, int i12, int i13, int i14) {
        if (i10 != i11) {
            int i15 = i14 | 33;
            boolean z5 = (i10 & 1) != 0;
            boolean z6 = (i10 & 2) != 0;
            if (z5) {
                if (z6) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i12, i13, i15);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i12, i13, i15);
                }
            } else if (z6) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i12, i13, i15);
            }
            boolean z10 = (i10 & 4) != 0;
            if (z10) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i12, i13, i15);
            }
            if (z10 || z5 || z6) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i12, i13, i15);
        }
    }

    @Override // H3.m
    public final int H() {
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // H3.m
    public final void h(byte[] bArr, int i10, int i11, l lVar, InterfaceC0214g interfaceC0214g) {
        String x10;
        int i12;
        int i13;
        y yVar = this.f11053a;
        yVar.K(i10 + i11, bArr);
        yVar.M(i10);
        int i14 = 1;
        int i15 = 0;
        int i16 = 2;
        P4.y.k(yVar.a() >= 2);
        int G5 = yVar.G();
        if (G5 == 0) {
            x10 = "";
        } else {
            int i17 = yVar.f2400b;
            Charset I10 = yVar.I();
            int i18 = G5 - (yVar.f2400b - i17);
            if (I10 == null) {
                I10 = StandardCharsets.UTF_8;
            }
            x10 = yVar.x(i18, I10);
        }
        if (x10.isEmpty()) {
            F f6 = J.f46228b;
            interfaceC0214g.accept(new b(l0.f46302e, -9223372036854775807L, -9223372036854775807L));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(x10);
        b(spannableStringBuilder, this.f11055c, 0, 0, spannableStringBuilder.length(), 16711680);
        a(spannableStringBuilder, this.f11056d, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.f11057e;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float f10 = this.f11058f;
        while (yVar.a() >= 8) {
            int i19 = yVar.f2400b;
            int m = yVar.m();
            int m6 = yVar.m();
            if (m6 == 1937013100) {
                P4.y.k(yVar.a() >= i16 ? i14 : i15);
                int G10 = yVar.G();
                int i20 = i15;
                while (i20 < G10) {
                    P4.y.k(yVar.a() >= 12 ? i14 : i15);
                    int G11 = yVar.G();
                    int G12 = yVar.G();
                    yVar.N(i16);
                    int i21 = i20;
                    int z5 = yVar.z();
                    yVar.N(i14);
                    int m8 = yVar.m();
                    if (G12 > spannableStringBuilder.length()) {
                        StringBuilder l10 = f.l(G12, "Truncating styl end (", ") to cueText.length() (");
                        l10.append(spannableStringBuilder.length());
                        l10.append(").");
                        AbstractC0209b.g("Tx3gParser", l10.toString());
                        G12 = spannableStringBuilder.length();
                    }
                    if (G11 >= G12) {
                        AbstractC0209b.g("Tx3gParser", f.e(G11, G12, "Ignoring styl with start (", ") >= end (", ")."));
                        i13 = i21;
                    } else {
                        i13 = i21;
                        int i22 = G12;
                        b(spannableStringBuilder, z5, this.f11055c, G11, i22, 0);
                        a(spannableStringBuilder, m8, this.f11056d, G11, i22, 0);
                    }
                    i20 = i13 + 1;
                    i14 = 1;
                    i15 = 0;
                    i16 = 2;
                }
                i12 = i16;
            } else if (m6 == 1952608120 && this.f11054b) {
                i12 = 2;
                P4.y.k(yVar.a() >= 2);
                f10 = P.i(yVar.G() / this.f11059g, BitmapDescriptorFactory.HUE_RED, 0.95f);
            } else {
                i12 = 2;
            }
            yVar.M(i19 + m);
            i16 = i12;
            i14 = 1;
            i15 = 0;
        }
        interfaceC0214g.accept(new b(J.H(new B2.b(spannableStringBuilder, null, null, null, f10, 0, 0, -3.4028235E38f, LinearLayoutManager.INVALID_OFFSET, LinearLayoutManager.INVALID_OFFSET, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, LinearLayoutManager.INVALID_OFFSET, BitmapDescriptorFactory.HUE_RED, 0)), -9223372036854775807L, -9223372036854775807L));
    }
}

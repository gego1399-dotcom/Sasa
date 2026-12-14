package I3;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7388a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f7389b;

    /* renamed from: c, reason: collision with root package name */
    public final StringBuilder f7390c;

    /* renamed from: d, reason: collision with root package name */
    public int f7391d;

    /* renamed from: e, reason: collision with root package name */
    public int f7392e;

    /* renamed from: f, reason: collision with root package name */
    public int f7393f;

    /* renamed from: g, reason: collision with root package name */
    public int f7394g;

    /* renamed from: h, reason: collision with root package name */
    public int f7395h;

    public b(int i10, int i11) {
        ArrayList arrayList = new ArrayList();
        this.f7388a = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f7389b = arrayList2;
        StringBuilder sb2 = new StringBuilder();
        this.f7390c = sb2;
        this.f7394g = i10;
        arrayList.clear();
        arrayList2.clear();
        sb2.setLength(0);
        this.f7391d = 15;
        this.f7392e = 0;
        this.f7393f = 0;
        this.f7395h = i11;
    }

    public final void a(char c2) {
        StringBuilder sb2 = this.f7390c;
        if (sb2.length() < 32) {
            sb2.append(c2);
        }
    }

    public final void b() {
        StringBuilder sb2 = this.f7390c;
        int length = sb2.length();
        if (length > 0) {
            sb2.delete(length - 1, length);
            ArrayList arrayList = this.f7388a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) arrayList.get(size);
                int i10 = aVar.f7387c;
                if (i10 != length) {
                    return;
                }
                aVar.f7387c = i10 - 1;
            }
        }
    }

    public final B2.b c(int i10) {
        float f6;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i11 = 0;
        while (true) {
            ArrayList arrayList = this.f7389b;
            if (i11 >= arrayList.size()) {
                break;
            }
            spannableStringBuilder.append((CharSequence) arrayList.get(i11));
            spannableStringBuilder.append('\n');
            i11++;
        }
        spannableStringBuilder.append((CharSequence) d());
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int i12 = this.f7392e + this.f7393f;
        int length = (32 - i12) - spannableStringBuilder.length();
        int i13 = i12 - length;
        int i14 = i10 != Integer.MIN_VALUE ? i10 : (this.f7394g != 2 || (Math.abs(i13) >= 3 && length >= 0)) ? (this.f7394g != 2 || i13 <= 0) ? 0 : 2 : 1;
        if (i14 != 1) {
            if (i14 == 2) {
                i12 = 32 - length;
            }
            f6 = ((i12 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f6 = 0.5f;
        }
        float f10 = f6;
        int i15 = this.f7391d;
        if (i15 > 7) {
            i15 -= 17;
        } else if (this.f7394g == 1) {
            i15 -= this.f7395h - 1;
        }
        return new B2.b(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, null, null, i15, 1, LinearLayoutManager.INVALID_OFFSET, f10, i14, LinearLayoutManager.INVALID_OFFSET, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, LinearLayoutManager.INVALID_OFFSET, BitmapDescriptorFactory.HUE_RED, 0);
    }

    public final SpannableString d() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f7390c);
        int length = spannableStringBuilder.length();
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = 0;
        int i15 = 0;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList = this.f7388a;
            if (i14 >= arrayList.size()) {
                break;
            }
            a aVar = (a) arrayList.get(i14);
            boolean z6 = aVar.f7386b;
            int i16 = aVar.f7385a;
            if (i16 != 8) {
                boolean z10 = i16 == 7;
                if (i16 != 7) {
                    i13 = c.f7397B[i16];
                }
                z5 = z10;
            }
            int i17 = aVar.f7387c;
            i14++;
            if (i17 != (i14 < arrayList.size() ? ((a) arrayList.get(i14)).f7387c : length)) {
                if (i10 != -1 && !z6) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), i10, i17, 33);
                    i10 = -1;
                } else if (i10 == -1 && z6) {
                    i10 = i17;
                }
                if (i11 != -1 && !z5) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), i11, i17, 33);
                    i11 = -1;
                } else if (i11 == -1 && z5) {
                    i11 = i17;
                }
                if (i13 != i12) {
                    if (i12 != -1) {
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i15, i17, 33);
                    }
                    i12 = i13;
                    i15 = i17;
                }
            }
        }
        if (i10 != -1 && i10 != length) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i10, length, 33);
        }
        if (i11 != -1 && i11 != length) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i11, length, 33);
        }
        if (i15 != length && i12 != -1) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i12), i15, length, 33);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final boolean e() {
        return this.f7388a.isEmpty() && this.f7389b.isEmpty() && this.f7390c.length() == 0;
    }
}

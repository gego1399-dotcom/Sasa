package Z9;

import A.B;
import W9.o;
import com.checkout.components.interfaces.uicustomisation.font.FontFamily;
import com.checkout.components.interfaces.uicustomisation.font.FontStyle;
import com.checkout.components.interfaces.uicustomisation.font.FontWeight;
import ea.AbstractC3190a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f19222a;

    /* renamed from: b, reason: collision with root package name */
    public final FontFamily f19223b;

    /* renamed from: c, reason: collision with root package name */
    public final FontStyle f19224c;

    /* renamed from: d, reason: collision with root package name */
    public final FontWeight f19225d;

    /* renamed from: e, reason: collision with root package name */
    public final long f19226e;

    /* renamed from: f, reason: collision with root package name */
    public final o f19227f;

    /* renamed from: g, reason: collision with root package name */
    public final int f19228g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f19229h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f19230i;

    public h(int i10, FontFamily fontFamily, FontStyle fontStyle, FontWeight fontWeight, long j10, o oVar, Integer num, Integer num2, int i11) {
        this((i11 & 1) != 0 ? 14 : i10, (i11 & 2) != 0 ? AbstractC3190a.f44009a : fontFamily, (i11 & 4) != 0 ? FontStyle.Normal : fontStyle, (i11 & 8) != 0 ? FontWeight.Normal : fontWeight, (i11 & 16) != 0 ? 4278190080L : j10, (i11 & 32) != 0 ? o.f17844a : oVar, Integer.MAX_VALUE, (i11 & 256) != 0 ? null : num, (i11 & 512) != 0 ? null : num2);
    }

    public static h a(h hVar, o oVar) {
        int i10 = hVar.f19222a;
        FontFamily fontFamily = hVar.f19223b;
        FontStyle fontStyle = hVar.f19224c;
        FontWeight fontWeight = hVar.f19225d;
        long j10 = hVar.f19226e;
        int i11 = hVar.f19228g;
        hVar.getClass();
        Integer num = hVar.f19229h;
        Integer num2 = hVar.f19230i;
        hVar.getClass();
        Intrinsics.d(fontFamily, "fontFamily");
        Intrinsics.d(fontStyle, "fontStyle");
        Intrinsics.d(fontWeight, "fontWeight");
        return new h(i10, fontFamily, fontStyle, fontWeight, j10, oVar, i11, num, num2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f19222a == hVar.f19222a && Intrinsics.areEqual(this.f19223b, hVar.f19223b) && this.f19224c == hVar.f19224c && this.f19225d == hVar.f19225d && this.f19226e == hVar.f19226e && this.f19227f == hVar.f19227f && this.f19228g == hVar.f19228g && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f19229h, hVar.f19229h) && Intrinsics.areEqual(this.f19230i, hVar.f19230i);
    }

    public final int hashCode() {
        int e10 = B.e(this.f19228g, (this.f19227f.hashCode() + B.f((this.f19225d.hashCode() + ((this.f19224c.hashCode() + ((this.f19223b.hashCode() + (Integer.hashCode(this.f19222a) * 31)) * 31)) * 31)) * 31, 31, this.f19226e)) * 31, 961);
        Integer num = this.f19229h;
        int hashCode = (e10 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f19230i;
        return hashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "TextStyle(size=" + this.f19222a + ", fontFamily=" + this.f19223b + ", fontStyle=" + this.f19224c + ", fontWeight=" + this.f19225d + ", color=" + this.f19226e + ", textAlign=" + this.f19227f + ", maxLines=" + this.f19228g + ", maxLength=null, lineHeight=" + this.f19229h + ", letterSpacing=" + this.f19230i + ")";
    }

    public h(int i10, FontFamily fontFamily, FontStyle fontStyle, FontWeight fontWeight, long j10, o textAlign, int i11, Integer num, Integer num2) {
        Intrinsics.d(fontFamily, "fontFamily");
        Intrinsics.d(fontStyle, "fontStyle");
        Intrinsics.d(fontWeight, "fontWeight");
        Intrinsics.d(textAlign, "textAlign");
        this.f19222a = i10;
        this.f19223b = fontFamily;
        this.f19224c = fontStyle;
        this.f19225d = fontWeight;
        this.f19226e = j10;
        this.f19227f = textAlign;
        this.f19228g = i11;
        this.f19229h = num;
        this.f19230i = num2;
    }
}

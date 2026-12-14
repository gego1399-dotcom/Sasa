package Z9;

import W9.o;
import com.checkout.components.interfaces.uicustomisation.font.FontFamily;
import com.checkout.components.interfaces.uicustomisation.font.FontStyle;
import com.checkout.components.interfaces.uicustomisation.font.FontWeight;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: e, reason: collision with root package name */
    public static final int f19217e = FontFamily.$stable;

    /* renamed from: a, reason: collision with root package name */
    public final String f19218a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f19219b;

    /* renamed from: c, reason: collision with root package name */
    public final h f19220c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f19221d;

    public g(String text, Integer num, h textStyle, boolean z5) {
        Intrinsics.d(text, "text");
        Intrinsics.d(textStyle, "textStyle");
        this.f19218a = text;
        this.f19219b = num;
        this.f19220c = textStyle;
        this.f19221d = z5;
    }

    public static g a(g gVar, String str, h textStyle, int i10) {
        Integer num = gVar.f19219b;
        if ((i10 & 4) != 0) {
            textStyle = gVar.f19220c;
        }
        boolean z5 = gVar.f19221d;
        gVar.getClass();
        Intrinsics.d(textStyle, "textStyle");
        return new g(str, num, textStyle, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.areEqual(this.f19218a, gVar.f19218a) && Intrinsics.areEqual(this.f19219b, gVar.f19219b) && Intrinsics.areEqual(this.f19220c, gVar.f19220c) && this.f19221d == gVar.f19221d;
    }

    public final int hashCode() {
        int hashCode = this.f19218a.hashCode() * 31;
        Integer num = this.f19219b;
        return Boolean.hashCode(this.f19221d) + ((this.f19220c.hashCode() + ((hashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "TextLabelStyle(text=" + this.f19218a + ", textId=" + this.f19219b + ", textStyle=" + this.f19220c + ", isLabelPreparingForInputField=" + this.f19221d + ")";
    }

    public /* synthetic */ g(String str, Integer num, h hVar, int i10) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? new h(0, (FontFamily) null, (FontStyle) null, (FontWeight) null, 0L, (o) null, (Integer) null, (Integer) null, 1023) : hVar, false);
    }
}

package Z9;

import A.B;
import P.Y;
import Rh.C;
import com.checkout.components.interfaces.uicustomisation.BorderRadius;
import com.checkout.components.interfaces.uicustomisation.font.FontFamily;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes3.dex */
public final class f {
    public static final int n;

    /* renamed from: a, reason: collision with root package name */
    public final h f19205a;

    /* renamed from: b, reason: collision with root package name */
    public final String f19206b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f19207c;

    /* renamed from: d, reason: collision with root package name */
    public final h f19208d;

    /* renamed from: e, reason: collision with root package name */
    public final String f19209e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f19210f;

    /* renamed from: g, reason: collision with root package name */
    public final h f19211g;

    /* renamed from: h, reason: collision with root package name */
    public final e f19212h;

    /* renamed from: i, reason: collision with root package name */
    public final c f19213i;

    /* renamed from: j, reason: collision with root package name */
    public final c f19214j;

    /* renamed from: k, reason: collision with root package name */
    public final Y f19215k;

    /* renamed from: l, reason: collision with root package name */
    public final long f19216l;
    public final boolean m;

    static {
        int i10 = BorderRadius.$stable;
        int i11 = FontFamily.$stable;
        n = i10 | i11 | i11 | i11;
    }

    public f(h textStyle, String placeholderText, Integer num, h placeholderStyle, String labelText, Integer num2, h labelTextStyle, e borderStyle, c cVar, c cVar2, Y keyboardOptions, long j10, boolean z5) {
        Intrinsics.d(textStyle, "textStyle");
        Intrinsics.d(placeholderText, "placeholderText");
        Intrinsics.d(placeholderStyle, "placeholderStyle");
        Intrinsics.d(labelText, "labelText");
        Intrinsics.d(labelTextStyle, "labelTextStyle");
        Intrinsics.d(borderStyle, "borderStyle");
        Intrinsics.d(keyboardOptions, "keyboardOptions");
        this.f19205a = textStyle;
        this.f19206b = placeholderText;
        this.f19207c = num;
        this.f19208d = placeholderStyle;
        this.f19209e = labelText;
        this.f19210f = num2;
        this.f19211g = labelTextStyle;
        this.f19212h = borderStyle;
        this.f19213i = cVar;
        this.f19214j = cVar2;
        this.f19215k = keyboardOptions;
        this.f19216l = j10;
        this.m = z5;
    }

    public static f a(f fVar, e eVar, c cVar, c cVar2, int i10) {
        h textStyle = fVar.f19205a;
        String placeholderText = fVar.f19206b;
        Integer num = fVar.f19207c;
        h placeholderStyle = fVar.f19208d;
        String labelText = fVar.f19209e;
        Integer num2 = fVar.f19210f;
        h labelTextStyle = fVar.f19211g;
        e borderStyle = (i10 & 128) != 0 ? fVar.f19212h : eVar;
        c cVar3 = (i10 & 256) != 0 ? fVar.f19213i : cVar;
        fVar.getClass();
        Y keyboardOptions = fVar.f19215k;
        long j10 = fVar.f19216l;
        boolean z5 = (i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0 ? fVar.m : false;
        fVar.getClass();
        Intrinsics.d(textStyle, "textStyle");
        Intrinsics.d(placeholderText, "placeholderText");
        Intrinsics.d(placeholderStyle, "placeholderStyle");
        Intrinsics.d(labelText, "labelText");
        Intrinsics.d(labelTextStyle, "labelTextStyle");
        Intrinsics.d(borderStyle, "borderStyle");
        Intrinsics.d(keyboardOptions, "keyboardOptions");
        return new f(textStyle, placeholderText, num, placeholderStyle, labelText, num2, labelTextStyle, borderStyle, cVar3, cVar2, keyboardOptions, j10, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f19205a, fVar.f19205a) && Intrinsics.areEqual(this.f19206b, fVar.f19206b) && Intrinsics.areEqual(this.f19207c, fVar.f19207c) && Intrinsics.areEqual(this.f19208d, fVar.f19208d) && Intrinsics.areEqual(this.f19209e, fVar.f19209e) && Intrinsics.areEqual(this.f19210f, fVar.f19210f) && Intrinsics.areEqual(this.f19211g, fVar.f19211g) && Intrinsics.areEqual(this.f19212h, fVar.f19212h) && Intrinsics.areEqual(this.f19213i, fVar.f19213i) && Intrinsics.areEqual(this.f19214j, fVar.f19214j) && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(this.f19215k, fVar.f19215k) && this.f19216l == fVar.f19216l && this.m == fVar.m;
    }

    public final int hashCode() {
        int e10 = C.e(this.f19205a.hashCode() * 31, 31, this.f19206b);
        Integer num = this.f19207c;
        int e11 = C.e((this.f19208d.hashCode() + ((e10 + (num == null ? 0 : num.hashCode())) * 31)) * 31, 31, this.f19209e);
        Integer num2 = this.f19210f;
        int hashCode = (this.f19212h.hashCode() + ((this.f19211g.hashCode() + ((e11 + (num2 == null ? 0 : num2.hashCode())) * 31)) * 31)) * 31;
        c cVar = this.f19213i;
        int hashCode2 = (hashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        c cVar2 = this.f19214j;
        return Boolean.hashCode(this.m) + B.f((this.f19215k.hashCode() + ((hashCode2 + (cVar2 != null ? cVar2.hashCode() : 0)) * 961)) * 31, 31, this.f19216l);
    }

    public final String toString() {
        return "InputFieldStyle(textStyle=" + this.f19205a + ", placeholderText=" + this.f19206b + ", placeholderTextId=" + this.f19207c + ", placeholderStyle=" + this.f19208d + ", labelText=" + this.f19209e + ", labelTextId=" + this.f19210f + ", labelTextStyle=" + this.f19211g + ", borderStyle=" + this.f19212h + ", leadingIconStyle=" + this.f19213i + ", trailingIconStyle=" + this.f19214j + ", cursorStyle=null, keyboardOptions=" + this.f19215k + ", containerColor=" + this.f19216l + ", enabled=" + this.m + ")";
    }
}

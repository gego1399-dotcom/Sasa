package androidx.compose.foundation.text.modifiers;

import A.B;
import A0.InterfaceC0077v;
import Re.j;
import S0.AbstractC0863d0;
import Z.h;
import d1.C2836g;
import d1.M;
import h1.InterfaceC3529h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4836q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/text/modifiers/TextAnnotatedStringElement;", "LS0/d0;", "LZ/h;", "LA0/v;", "color", "LA0/v;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TextAnnotatedStringElement extends AbstractC0863d0 {

    /* renamed from: a, reason: collision with root package name */
    public final C2836g f20814a;

    /* renamed from: b, reason: collision with root package name */
    public final M f20815b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC3529h f20816c;
    private final InterfaceC0077v color;

    /* renamed from: d, reason: collision with root package name */
    public final Function1 f20817d;

    /* renamed from: e, reason: collision with root package name */
    public final int f20818e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f20819f;

    /* renamed from: g, reason: collision with root package name */
    public final int f20820g;

    /* renamed from: h, reason: collision with root package name */
    public final int f20821h;

    /* renamed from: i, reason: collision with root package name */
    public final List f20822i;

    /* renamed from: j, reason: collision with root package name */
    public final Function1 f20823j;

    /* renamed from: k, reason: collision with root package name */
    public final Function1 f20824k;

    public TextAnnotatedStringElement(C2836g c2836g, M m, InterfaceC3529h interfaceC3529h, Function1 function1, int i10, boolean z5, int i11, int i12, List list, Function1 function12, InterfaceC0077v interfaceC0077v, Function1 function13) {
        this.f20814a = c2836g;
        this.f20815b = m;
        this.f20816c = interfaceC3529h;
        this.f20817d = function1;
        this.f20818e = i10;
        this.f20819f = z5;
        this.f20820g = i11;
        this.f20821h = i12;
        this.f20822i = list;
        this.f20823j = function12;
        this.color = interfaceC0077v;
        this.f20824k = function13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        return Intrinsics.areEqual(this.color, textAnnotatedStringElement.color) && Intrinsics.areEqual(this.f20814a, textAnnotatedStringElement.f20814a) && Intrinsics.areEqual(this.f20815b, textAnnotatedStringElement.f20815b) && Intrinsics.areEqual(this.f20822i, textAnnotatedStringElement.f20822i) && Intrinsics.areEqual(this.f20816c, textAnnotatedStringElement.f20816c) && this.f20817d == textAnnotatedStringElement.f20817d && this.f20824k == textAnnotatedStringElement.f20824k && this.f20818e == textAnnotatedStringElement.f20818e && this.f20819f == textAnnotatedStringElement.f20819f && this.f20820g == textAnnotatedStringElement.f20820g && this.f20821h == textAnnotatedStringElement.f20821h && this.f20823j == textAnnotatedStringElement.f20823j && Intrinsics.areEqual(null, null);
    }

    @Override // S0.AbstractC0863d0
    public final AbstractC4836q h() {
        InterfaceC0077v interfaceC0077v = this.color;
        h hVar = new h();
        hVar.f19020o = this.f20814a;
        hVar.f19021p = this.f20815b;
        hVar.f19022q = this.f20816c;
        hVar.f19023r = this.f20817d;
        hVar.f19024s = this.f20818e;
        hVar.f19025t = this.f20819f;
        hVar.u = this.f20820g;
        hVar.f19026v = this.f20821h;
        hVar.f19027w = this.f20822i;
        hVar.f19028x = this.f20823j;
        hVar.f19029y = interfaceC0077v;
        hVar.f19030z = this.f20824k;
        return hVar;
    }

    public final int hashCode() {
        int hashCode = (this.f20816c.hashCode() + j.l(this.f20814a.hashCode() * 31, 31, this.f20815b)) * 31;
        Function1 function1 = this.f20817d;
        int h6 = (((B.h(B.e(this.f20818e, (hashCode + (function1 != null ? function1.hashCode() : 0)) * 31, 31), 31, this.f20819f) + this.f20820g) * 31) + this.f20821h) * 31;
        List list = this.f20822i;
        int hashCode2 = (h6 + (list != null ? list.hashCode() : 0)) * 31;
        Function1 function12 = this.f20823j;
        int hashCode3 = (hashCode2 + (function12 != null ? function12.hashCode() : 0)) * 961;
        InterfaceC0077v interfaceC0077v = this.color;
        int hashCode4 = (hashCode3 + (interfaceC0077v != null ? interfaceC0077v.hashCode() : 0)) * 31;
        Function1 function13 = this.f20824k;
        return hashCode4 + (function13 != null ? function13.hashCode() : 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0020, code lost:
    
        if (r3.f41649a.b(r2.f41649a) != false) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00af  */
    @Override // S0.AbstractC0863d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(t0.AbstractC4836q r18) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement.i(t0.q):void");
    }
}

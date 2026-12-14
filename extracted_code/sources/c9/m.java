package c9;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final d f23645a;

    /* renamed from: b, reason: collision with root package name */
    public final d f23646b;

    /* renamed from: c, reason: collision with root package name */
    public final d f23647c;

    /* renamed from: d, reason: collision with root package name */
    public final d f23648d;

    /* renamed from: e, reason: collision with root package name */
    public final d f23649e;

    /* renamed from: f, reason: collision with root package name */
    public final d f23650f;

    public m(d heading, d subheading, d footnote, d button, d input, d label) {
        Intrinsics.d(heading, "heading");
        Intrinsics.d(subheading, "subheading");
        Intrinsics.d(footnote, "footnote");
        Intrinsics.d(button, "button");
        Intrinsics.d(input, "input");
        Intrinsics.d(label, "label");
        this.f23645a = heading;
        this.f23646b = subheading;
        this.f23647c = footnote;
        this.f23648d = button;
        this.f23649e = input;
        this.f23650f = label;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.f23645a, mVar.f23645a) && Intrinsics.areEqual(this.f23646b, mVar.f23646b) && Intrinsics.areEqual(this.f23647c, mVar.f23647c) && Intrinsics.areEqual(this.f23648d, mVar.f23648d) && Intrinsics.areEqual(this.f23649e, mVar.f23649e) && Intrinsics.areEqual(this.f23650f, mVar.f23650f);
    }

    public final int hashCode() {
        return this.f23650f.hashCode() + ((this.f23649e.hashCode() + ((this.f23648d.hashCode() + ((this.f23647c.hashCode() + ((this.f23646b.hashCode() + (this.f23645a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Fonts(heading=" + this.f23645a + ", subheading=" + this.f23646b + ", footnote=" + this.f23647c + ", button=" + this.f23648d + ", input=" + this.f23649e + ", label=" + this.f23650f + ")";
    }
}

package p8;

import O.f;
import Re.j;
import d1.M;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final M f53865a;

    /* renamed from: b, reason: collision with root package name */
    public final M f53866b;

    /* renamed from: c, reason: collision with root package name */
    public final M f53867c;

    /* renamed from: d, reason: collision with root package name */
    public final f f53868d;

    /* renamed from: e, reason: collision with root package name */
    public final C4566b f53869e;

    public c(M m, M m6, M m8, f fVar, C4566b c4566b) {
        this.f53865a = m;
        this.f53866b = m6;
        this.f53867c = m8;
        this.f53868d = fVar;
        this.f53869e = c4566b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f53865a, cVar.f53865a) && Intrinsics.areEqual(this.f53866b, cVar.f53866b) && Intrinsics.areEqual(this.f53867c, cVar.f53867c) && Intrinsics.areEqual(this.f53868d, cVar.f53868d) && Intrinsics.areEqual(this.f53869e, cVar.f53869e);
    }

    public final int hashCode() {
        return this.f53869e.hashCode() + ((this.f53868d.hashCode() + j.l(j.l(this.f53865a.hashCode() * 31, 31, this.f53866b), 31, this.f53867c)) * 31);
    }

    public final String toString() {
        return "ComposeStyle(subHeadingTextStyle=" + this.f53865a + ", labelTextStyle=" + this.f53866b + ", footNoteTextStyle=" + this.f53867c + ", roundedCornerShape=" + this.f53868d + ", componentColors=" + this.f53869e + ")";
    }
}

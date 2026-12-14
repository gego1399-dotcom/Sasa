package a0;

import android.view.textclassifier.TextClassification;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: a0.J, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1056J {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f19441a;

    /* renamed from: b, reason: collision with root package name */
    public final long f19442b;

    /* renamed from: c, reason: collision with root package name */
    public final TextClassification f19443c;

    public C1056J(CharSequence charSequence, long j10, TextClassification textClassification) {
        this.f19441a = charSequence;
        this.f19442b = j10;
        this.f19443c = textClassification;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1056J)) {
            return false;
        }
        C1056J c1056j = (C1056J) obj;
        return Intrinsics.areEqual(this.f19441a, c1056j.f19441a) && d1.L.b(this.f19442b, c1056j.f19442b) && Intrinsics.areEqual(this.f19443c, c1056j.f19443c);
    }

    public final int hashCode() {
        int hashCode = this.f19441a.hashCode() * 31;
        int i10 = d1.L.f41646c;
        return this.f19443c.hashCode() + A.B.f(hashCode, 31, this.f19442b);
    }

    public final String toString() {
        return "TextClassificationResult(text=" + ((Object) this.f19441a) + ", selection=" + ((Object) d1.L.h(this.f19442b)) + ", textClassification=" + this.f19443c + ')';
    }
}

package d1;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;
import o1.C4467d;
import o1.C4468e;
import o1.C4472i;
import o1.C4474k;

/* loaded from: classes3.dex */
public final class s implements InterfaceC2831b {

    /* renamed from: a, reason: collision with root package name */
    public final int f41709a;

    /* renamed from: b, reason: collision with root package name */
    public final int f41710b;

    /* renamed from: c, reason: collision with root package name */
    public final long f41711c;

    /* renamed from: d, reason: collision with root package name */
    public final o1.q f41712d;

    /* renamed from: e, reason: collision with root package name */
    public final u f41713e;

    /* renamed from: f, reason: collision with root package name */
    public final C4472i f41714f;

    /* renamed from: g, reason: collision with root package name */
    public final int f41715g;

    /* renamed from: h, reason: collision with root package name */
    public final int f41716h;

    /* renamed from: i, reason: collision with root package name */
    public final o1.s f41717i;

    public s(int i10, int i11, long j10, o1.q qVar, u uVar, C4472i c4472i, int i12, int i13, o1.s sVar) {
        this.f41709a = i10;
        this.f41710b = i11;
        this.f41711c = j10;
        this.f41712d = qVar;
        this.f41713e = uVar;
        this.f41714f = c4472i;
        this.f41715g = i12;
        this.f41716h = i13;
        this.f41717i = sVar;
        if (q1.v.a(j10, q1.v.f54264c) || q1.v.c(j10) >= BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        j1.a.b("lineHeight can't be negative (" + q1.v.c(j10) + ')');
    }

    public final s a(s sVar) {
        return sVar == null ? this : t.a(this, sVar.f41709a, sVar.f41710b, sVar.f41711c, sVar.f41712d, sVar.f41713e, sVar.f41714f, sVar.f41715g, sVar.f41716h, sVar.f41717i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f41709a == sVar.f41709a && this.f41710b == sVar.f41710b && q1.v.a(this.f41711c, sVar.f41711c) && Intrinsics.areEqual(this.f41712d, sVar.f41712d) && Intrinsics.areEqual(this.f41713e, sVar.f41713e) && Intrinsics.areEqual(this.f41714f, sVar.f41714f) && this.f41715g == sVar.f41715g && this.f41716h == sVar.f41716h && Intrinsics.areEqual(this.f41717i, sVar.f41717i);
    }

    public final int hashCode() {
        int e10 = A.B.e(this.f41710b, Integer.hashCode(this.f41709a) * 31, 31);
        q1.x[] xVarArr = q1.v.f54263b;
        int f6 = A.B.f(e10, 31, this.f41711c);
        o1.q qVar = this.f41712d;
        int hashCode = (f6 + (qVar != null ? qVar.hashCode() : 0)) * 31;
        u uVar = this.f41713e;
        int hashCode2 = (hashCode + (uVar != null ? uVar.hashCode() : 0)) * 31;
        C4472i c4472i = this.f41714f;
        int e11 = A.B.e(this.f41716h, A.B.e(this.f41715g, (hashCode2 + (c4472i != null ? c4472i.hashCode() : 0)) * 31, 31), 31);
        o1.s sVar = this.f41717i;
        return e11 + (sVar != null ? sVar.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) C4474k.a(this.f41709a)) + ", textDirection=" + ((Object) o1.m.a(this.f41710b)) + ", lineHeight=" + ((Object) q1.v.d(this.f41711c)) + ", textIndent=" + this.f41712d + ", platformStyle=" + this.f41713e + ", lineHeightStyle=" + this.f41714f + ", lineBreak=" + ((Object) C4468e.a(this.f41715g)) + ", hyphens=" + ((Object) C4467d.a(this.f41716h)) + ", textMotion=" + this.f41717i + ')';
    }

    public s(int i10) {
        this(i10, 1, q1.v.f54264c, null, null, null, 0, LinearLayoutManager.INVALID_OFFSET, null);
    }
}

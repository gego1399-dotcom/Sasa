package ug;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ug.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4928b {

    /* renamed from: a, reason: collision with root package name */
    public final Boolean f55613a;

    /* renamed from: b, reason: collision with root package name */
    public final EnumC4933e f55614b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f55615c;

    /* renamed from: d, reason: collision with root package name */
    public final List f55616d;

    /* renamed from: e, reason: collision with root package name */
    public final EnumC4932d f55617e;

    /* renamed from: f, reason: collision with root package name */
    public final EnumC4934f f55618f;

    /* renamed from: g, reason: collision with root package name */
    public final Boolean f55619g;

    public C4928b(Boolean bool, EnumC4933e enumC4933e, Long l10, List list, EnumC4932d enumC4932d, EnumC4934f enumC4934f, Boolean bool2) {
        this.f55613a = bool;
        this.f55614b = enumC4933e;
        this.f55615c = l10;
        this.f55616d = list;
        this.f55617e = enumC4932d;
        this.f55618f = enumC4934f;
        this.f55619g = bool2;
    }

    public final List a() {
        return this.f55616d;
    }

    public final Boolean b() {
        return this.f55619g;
    }

    public final EnumC4932d c() {
        return this.f55617e;
    }

    public final EnumC4934f d() {
        return this.f55618f;
    }

    public final Long e() {
        return this.f55615c;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C4928b.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C4928b c4928b = (C4928b) obj;
        return r0.r.f(this.f55613a, c4928b.f55613a) && r0.r.f(this.f55614b, c4928b.f55614b) && r0.r.f(this.f55615c, c4928b.f55615c) && r0.r.f(this.f55616d, c4928b.f55616d) && r0.r.f(this.f55617e, c4928b.f55617e) && r0.r.f(this.f55618f, c4928b.f55618f) && r0.r.f(this.f55619g, c4928b.f55619g);
    }

    public final EnumC4933e f() {
        return this.f55614b;
    }

    public final List g() {
        return CollectionsKt.listOf(this.f55613a, this.f55614b, this.f55615c, this.f55616d, this.f55617e, this.f55618f, this.f55619g);
    }

    public final int hashCode() {
        return r0.r.g(this.f55619g) + ((r0.r.g(this.f55618f) + ((r0.r.g(this.f55617e) + ((r0.r.g(this.f55616d) + ((r0.r.g(this.f55615c) + ((r0.r.g(this.f55614b) + ((r0.r.g(this.f55613a) + (C4928b.class.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AndroidOptions(requestLocationPermission=" + this.f55613a + ", scanMode=" + this.f55614b + ", reportDelayMillis=" + this.f55615c + ", callbackType=" + this.f55616d + ", matchMode=" + this.f55617e + ", numOfMatches=" + this.f55618f + ", legacy=" + this.f55619g + ')';
    }
}

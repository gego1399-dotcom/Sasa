package yk;

import kotlin.jvm.internal.Intrinsics;
import r2.AbstractC4687a;

/* loaded from: classes4.dex */
public final class d extends AbstractC4687a {

    /* renamed from: b, reason: collision with root package name */
    public final String f58551b;

    /* renamed from: c, reason: collision with root package name */
    public final String f58552c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String name, String desc) {
        super(4);
        Intrinsics.d(name, "name");
        Intrinsics.d(desc, "desc");
        this.f58551b = name;
        this.f58552c = desc;
    }

    @Override // r2.AbstractC4687a
    public final String a() {
        return this.f58551b + ':' + this.f58552c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.areEqual(this.f58551b, dVar.f58551b) && Intrinsics.areEqual(this.f58552c, dVar.f58552c);
    }

    public final String h() {
        return this.f58551b;
    }

    public final int hashCode() {
        return this.f58552c.hashCode() + (this.f58551b.hashCode() * 31);
    }
}

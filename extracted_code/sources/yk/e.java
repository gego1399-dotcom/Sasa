package yk;

import kotlin.jvm.internal.Intrinsics;
import r2.AbstractC4687a;

/* loaded from: classes4.dex */
public final class e extends AbstractC4687a {

    /* renamed from: b, reason: collision with root package name */
    public final String f58553b;

    /* renamed from: c, reason: collision with root package name */
    public final String f58554c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String name, String desc) {
        super(4);
        Intrinsics.d(name, "name");
        Intrinsics.d(desc, "desc");
        this.f58553b = name;
        this.f58554c = desc;
    }

    @Override // r2.AbstractC4687a
    public final String a() {
        return this.f58553b + this.f58554c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.f58553b, eVar.f58553b) && Intrinsics.areEqual(this.f58554c, eVar.f58554c);
    }

    public final int hashCode() {
        return this.f58554c.hashCode() + (this.f58553b.hashCode() * 31);
    }
}

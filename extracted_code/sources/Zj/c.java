package Zj;

import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final C5431b f19333a;

    /* renamed from: b, reason: collision with root package name */
    public final C5431b f19334b;

    /* renamed from: c, reason: collision with root package name */
    public final C5431b f19335c;

    public c(C5431b c5431b, C5431b c5431b2, C5431b c5431b3) {
        this.f19333a = c5431b;
        this.f19334b = c5431b2;
        this.f19335c = c5431b3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f19333a, cVar.f19333a) && Intrinsics.areEqual(this.f19334b, cVar.f19334b) && Intrinsics.areEqual(this.f19335c, cVar.f19335c);
    }

    public final int hashCode() {
        return this.f19335c.hashCode() + ((this.f19334b.hashCode() + (this.f19333a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PlatformMutabilityMapping(javaClass=" + this.f19333a + ", kotlinReadOnly=" + this.f19334b + ", kotlinMutable=" + this.f19335c + ')';
    }
}

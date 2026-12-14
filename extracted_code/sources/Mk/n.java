package Mk;

import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;

/* loaded from: classes4.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final Object f10395a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10396b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f10397c;

    /* renamed from: d, reason: collision with root package name */
    public final yk.f f10398d;

    /* renamed from: e, reason: collision with root package name */
    public final String f10399e;

    /* renamed from: f, reason: collision with root package name */
    public final C5431b f10400f;

    public n(Object obj, Object obj2, yk.f fVar, yk.f fVar2, String filePath, C5431b c5431b) {
        Intrinsics.d(filePath, "filePath");
        this.f10395a = obj;
        this.f10396b = obj2;
        this.f10397c = fVar;
        this.f10398d = fVar2;
        this.f10399e = filePath;
        this.f10400f = c5431b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.areEqual(this.f10395a, nVar.f10395a) && Intrinsics.areEqual(this.f10396b, nVar.f10396b) && Intrinsics.areEqual(this.f10397c, nVar.f10397c) && Intrinsics.areEqual(this.f10398d, nVar.f10398d) && Intrinsics.areEqual(this.f10399e, nVar.f10399e) && Intrinsics.areEqual(this.f10400f, nVar.f10400f);
    }

    public final int hashCode() {
        int hashCode = this.f10395a.hashCode() * 31;
        Object obj = this.f10396b;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.f10397c;
        return this.f10400f.hashCode() + Rh.C.e((this.f10398d.hashCode() + ((hashCode2 + (obj2 != null ? obj2.hashCode() : 0)) * 31)) * 31, 31, this.f10399e);
    }

    public final String toString() {
        return "IncompatibleVersionErrorData(actualVersion=" + this.f10395a + ", compilerVersion=" + this.f10396b + ", languageVersion=" + this.f10397c + ", expectedVersion=" + this.f10398d + ", filePath=" + this.f10399e + ", classId=" + this.f10400f + ')';
    }
}

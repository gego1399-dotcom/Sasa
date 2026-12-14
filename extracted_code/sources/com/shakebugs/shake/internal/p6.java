package com.shakebugs.shake.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class p6 {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f40971a;

    /* renamed from: b, reason: collision with root package name */
    private String f40972b;

    public p6(boolean z5, String id2) {
        Intrinsics.d(id2, "id");
        this.f40971a = z5;
        this.f40972b = id2;
    }

    public final String a() {
        return this.f40972b;
    }

    public final boolean b() {
        return this.f40971a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p6)) {
            return false;
        }
        p6 p6Var = (p6) obj;
        return this.f40971a == p6Var.f40971a && Intrinsics.areEqual(this.f40972b, p6Var.f40972b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    public int hashCode() {
        boolean z5 = this.f40971a;
        ?? r02 = z5;
        if (z5) {
            r02 = 1;
        }
        return this.f40972b.hashCode() + (r02 * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ReportUploadResult(successful=");
        sb2.append(this.f40971a);
        sb2.append(", id=");
        return Rh.C.s(sb2, this.f40972b, ')');
    }
}

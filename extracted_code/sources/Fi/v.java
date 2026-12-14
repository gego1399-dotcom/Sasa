package Fi;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class v {

    /* renamed from: b, reason: collision with root package name */
    public static final v f5243b;

    /* renamed from: c, reason: collision with root package name */
    public static final v f5244c;

    /* renamed from: d, reason: collision with root package name */
    public static final v f5245d;

    /* renamed from: e, reason: collision with root package name */
    public static final v f5246e;

    /* renamed from: f, reason: collision with root package name */
    public static final List f5247f;

    /* renamed from: a, reason: collision with root package name */
    public final String f5248a;

    static {
        v vVar = new v("GET");
        f5243b = vVar;
        v vVar2 = new v("POST");
        f5244c = vVar2;
        v vVar3 = new v("PUT");
        v vVar4 = new v("PATCH");
        v vVar5 = new v("DELETE");
        v vVar6 = new v("HEAD");
        f5245d = vVar6;
        v vVar7 = new v("OPTIONS");
        f5246e = vVar7;
        f5247f = CollectionsKt.listOf(vVar, vVar2, vVar3, vVar4, vVar5, vVar6, vVar7);
    }

    public v(String str) {
        this.f5248a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && Intrinsics.areEqual(this.f5248a, ((v) obj).f5248a);
    }

    public final int hashCode() {
        return this.f5248a.hashCode();
    }

    public final String toString() {
        return this.f5248a;
    }
}

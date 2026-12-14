package am;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f20162a;

    public w(LinkedHashMap linkedHashMap) {
        this.f20162a = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && Intrinsics.areEqual(this.f20162a, ((w) obj).f20162a);
    }

    public final int hashCode() {
        return this.f20162a.hashCode();
    }

    public final String toString() {
        return "Plurals(items=" + this.f20162a + ")";
    }
}

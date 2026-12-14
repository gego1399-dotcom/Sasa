package p0;

import androidx.room.I;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: p0.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4558c {

    /* renamed from: a, reason: collision with root package name */
    public int f53782a = 0;

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntRef(element = ");
        sb2.append(this.f53782a);
        sb2.append(")@");
        int hashCode = hashCode();
        I.P(16);
        String num = Integer.toString(hashCode, 16);
        Intrinsics.c(num, "toString(...)");
        sb2.append(num);
        return sb2.toString();
    }
}

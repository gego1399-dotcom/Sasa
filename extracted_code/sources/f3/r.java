package f3;

import C2.AbstractC0209b;
import z2.S;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final S f44525a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f44526b;

    public r(S s6, int... iArr) {
        if (iArr.length == 0) {
            AbstractC0209b.d("ETSDefinition", "Empty tracks are not allowed", new IllegalArgumentException());
        }
        this.f44525a = s6;
        this.f44526b = iArr;
    }
}

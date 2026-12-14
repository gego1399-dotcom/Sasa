package hd;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g0 implements gd.s, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final int f46287a;

    public g0() {
        Vb.c.i(2, "expectedValuesPerKey");
        this.f46287a = 2;
    }

    @Override // gd.s
    public final Object get() {
        return new ArrayList(this.f46287a);
    }
}

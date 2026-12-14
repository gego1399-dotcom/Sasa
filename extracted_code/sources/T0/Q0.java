package T0;

import a1.C1109i;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class Q0 implements S0.v0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f15305a;

    /* renamed from: b, reason: collision with root package name */
    public final List f15306b;

    /* renamed from: c, reason: collision with root package name */
    public Float f15307c = null;

    /* renamed from: d, reason: collision with root package name */
    public Float f15308d = null;

    /* renamed from: e, reason: collision with root package name */
    public C1109i f15309e = null;

    /* renamed from: f, reason: collision with root package name */
    public C1109i f15310f = null;

    public Q0(int i10, ArrayList arrayList) {
        this.f15305a = i10;
        this.f15306b = arrayList;
    }

    @Override // S0.v0
    public final boolean P() {
        return this.f15306b.contains(this);
    }
}

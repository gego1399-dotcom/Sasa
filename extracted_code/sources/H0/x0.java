package h0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class x0 implements Iterable, Lj.a {

    /* renamed from: b, reason: collision with root package name */
    public int f45980b;

    /* renamed from: d, reason: collision with root package name */
    public int f45982d;

    /* renamed from: e, reason: collision with root package name */
    public int f45983e;

    /* renamed from: g, reason: collision with root package name */
    public boolean f45985g;

    /* renamed from: h, reason: collision with root package name */
    public int f45986h;

    /* renamed from: j, reason: collision with root package name */
    public HashMap f45988j;

    /* renamed from: k, reason: collision with root package name */
    public y.z f45989k;

    /* renamed from: a, reason: collision with root package name */
    public int[] f45979a = new int[0];

    /* renamed from: c, reason: collision with root package name */
    public Object[] f45981c = new Object[0];

    /* renamed from: f, reason: collision with root package name */
    public final Object f45984f = new Object();

    /* renamed from: i, reason: collision with root package name */
    public ArrayList f45987i = new ArrayList();

    public final int f(C3472a c3472a) {
        if (this.f45985g) {
            AbstractC3508t.c("Use active SlotWriter to determine anchor location instead");
        }
        if (!c3472a.a()) {
            AbstractC3491j0.a("Anchor refers to a group that was removed");
        }
        return c3472a.f45780a;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new M(this, 0, this.f45980b);
    }

    public final void n() {
        this.f45988j = new HashMap();
    }

    public final w0 r() {
        if (this.f45985g) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f45983e++;
        return new w0(this);
    }

    public final A0 s() {
        if (this.f45985g) {
            AbstractC3508t.c("Cannot start a writer when another writer is pending");
        }
        if (this.f45983e > 0) {
            AbstractC3508t.c("Cannot start a writer when a reader is pending");
        }
        this.f45985g = true;
        this.f45986h++;
        return new A0(this);
    }

    public final boolean t(C3472a c3472a) {
        int e10;
        return c3472a.a() && (e10 = z0.e(this.f45987i, c3472a.f45780a, this.f45980b)) >= 0 && Intrinsics.areEqual(this.f45987i.get(e10), c3472a);
    }

    public final N w(int i10) {
        int i11;
        ArrayList arrayList;
        int e10;
        HashMap hashMap = this.f45988j;
        if (hashMap != null) {
            if (this.f45985g) {
                AbstractC3508t.c("use active SlotWriter to crate an anchor for location instead");
            }
            C3472a c3472a = (i10 < 0 || i10 >= (i11 = this.f45980b) || (e10 = z0.e((arrayList = this.f45987i), i10, i11)) < 0) ? null : (C3472a) arrayList.get(e10);
            if (c3472a != null) {
                return (N) hashMap.get(c3472a);
            }
        }
        return null;
    }
}

package j5;

import A.B;
import android.graphics.Bitmap;
import dl.AbstractC3026C;
import dl.W;
import g0.AbstractC3328c;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.jvm.internal.Intrinsics;
import m5.C4210a;

/* renamed from: j5.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3922b {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC3026C f49836a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC3026C f49837b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC3026C f49838c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC3026C f49839d;

    /* renamed from: e, reason: collision with root package name */
    public final C4210a f49840e;

    /* renamed from: f, reason: collision with root package name */
    public final int f49841f;

    /* renamed from: g, reason: collision with root package name */
    public final Bitmap.Config f49842g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f49843h;

    /* renamed from: i, reason: collision with root package name */
    public final int f49844i;

    /* renamed from: j, reason: collision with root package name */
    public final int f49845j;

    /* renamed from: k, reason: collision with root package name */
    public final int f49846k;

    public C3922b() {
        C4061e c4061e = W.f42970a;
        el.c cVar = il.o.f47249a.f44245e;
        ExecutorC4060d executorC4060d = ExecutorC4060d.f50774b;
        Bitmap.Config config = n5.f.f52154b;
        this.f49836a = cVar;
        this.f49837b = executorC4060d;
        this.f49838c = executorC4060d;
        this.f49839d = executorC4060d;
        this.f49840e = C4210a.f51643a;
        this.f49841f = 3;
        this.f49842g = config;
        this.f49843h = true;
        this.f49844i = 1;
        this.f49845j = 1;
        this.f49846k = 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3922b)) {
            return false;
        }
        C3922b c3922b = (C3922b) obj;
        return Intrinsics.areEqual(this.f49836a, c3922b.f49836a) && Intrinsics.areEqual(this.f49837b, c3922b.f49837b) && Intrinsics.areEqual(this.f49838c, c3922b.f49838c) && Intrinsics.areEqual(this.f49839d, c3922b.f49839d) && Intrinsics.areEqual(this.f49840e, c3922b.f49840e) && this.f49841f == c3922b.f49841f && this.f49842g == c3922b.f49842g && this.f49843h == c3922b.f49843h && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(null, null) && Intrinsics.areEqual(null, null) && this.f49844i == c3922b.f49844i && this.f49845j == c3922b.f49845j && this.f49846k == c3922b.f49846k;
    }

    public final int hashCode() {
        int hashCode = (this.f49839d.hashCode() + ((this.f49838c.hashCode() + ((this.f49837b.hashCode() + (this.f49836a.hashCode() * 31)) * 31)) * 31)) * 31;
        this.f49840e.getClass();
        return AbstractC3328c.d(this.f49846k) + ((AbstractC3328c.d(this.f49845j) + ((AbstractC3328c.d(this.f49844i) + B.h(B.h((this.f49842g.hashCode() + ((AbstractC3328c.d(this.f49841f) + ((C4210a.class.hashCode() + hashCode) * 31)) * 31)) * 31, 31, this.f49843h), 923521, false)) * 31)) * 31);
    }
}

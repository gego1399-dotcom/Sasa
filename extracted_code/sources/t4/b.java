package T4;

import Aj.l;
import D.C0229b;
import O4.C0638e;
import fl.EnumC3320a;
import gl.C3441c;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final U4.e f15649a;

    public b(U4.e tracker) {
        Intrinsics.d(tracker, "tracker");
        this.f15649a = tracker;
    }

    @Override // T4.d
    public final C3441c b(C0638e constraints) {
        Intrinsics.d(constraints, "constraints");
        return new C3441c(new C0229b(this, (Continuation) null, 13), l.f841a, -2, EnumC3320a.f44789a);
    }

    public abstract int c();

    public abstract boolean d(Object obj);
}

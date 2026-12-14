package r0;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import l0.AbstractC4122c;
import l0.C4125f;

/* loaded from: classes3.dex */
public abstract class q {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f54470a = new Object();

    public static final void a(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException("index (" + i10 + ") is out of bound of [0, " + i11 + ')');
        }
    }

    public static final boolean b(u uVar, int i10, AbstractC4122c abstractC4122c, boolean z5) {
        boolean z6;
        synchronized (f54470a) {
            try {
                int i11 = uVar.f54494d;
                if (i11 == i10) {
                    uVar.f54493c = abstractC4122c;
                    z6 = true;
                    if (z5) {
                        uVar.f54495e++;
                    }
                    uVar.f54494d = i11 + 1;
                } else {
                    z6 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z6;
    }

    public static final u c(SnapshotStateList snapshotStateList) {
        u uVar = snapshotStateList.f20868a;
        Intrinsics.b(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>");
        return (u) n.t(uVar, snapshotStateList);
    }

    public static final int d(SnapshotStateList snapshotStateList) {
        u uVar = snapshotStateList.f20868a;
        Intrinsics.b(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
        return ((u) n.i(uVar)).f54495e;
    }

    public static final boolean e(SnapshotStateList snapshotStateList, Function1 function1) {
        int i10;
        AbstractC4122c abstractC4122c;
        Object invoke;
        AbstractC4681f k10;
        boolean b7;
        do {
            synchronized (f54470a) {
                u uVar = snapshotStateList.f20868a;
                Intrinsics.b(uVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                u uVar2 = (u) n.i(uVar);
                i10 = uVar2.f54494d;
                abstractC4122c = uVar2.f54493c;
                Unit unit = Unit.INSTANCE;
            }
            Intrinsics.checkNotNull(abstractC4122c);
            C4125f t9 = abstractC4122c.t();
            invoke = function1.invoke(t9);
            AbstractC4122c r5 = t9.r();
            if (Intrinsics.areEqual(r5, abstractC4122c)) {
                break;
            }
            u uVar3 = snapshotStateList.f20868a;
            Intrinsics.b(uVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f54460c) {
                k10 = n.k();
                b7 = b((u) n.w(uVar3, snapshotStateList, k10), i10, r5, true);
            }
            n.n(k10, snapshotStateList);
        } while (!b7);
        return ((Boolean) invoke).booleanValue();
    }
}

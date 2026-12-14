package q1;

import com.google.common.util.concurrent.ListenableFuture;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dl.C3056n;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.KotlinNullPointerException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.G;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import nk.C4449i;
import oj.RunnableC4532c;
import ug.C4926a;

/* renamed from: q1.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4635g {
    public static C4634f a() {
        return new C4634f(1.0f, 1.0f);
    }

    public static final Object b(ListenableFuture listenableFuture, Continuation continuation) {
        try {
            if (listenableFuture.isDone()) {
                return v1.h.f(listenableFuture);
            }
            C3056n c3056n = new C3056n(1, Bj.g.intercepted(continuation));
            listenableFuture.z(new RunnableC4532c(listenableFuture, c3056n), v1.n.f56606a);
            c3056n.u(new C4449i(6, listenableFuture));
            Object r5 = c3056n.r();
            if (r5 == Bj.h.getCOROUTINE_SUSPENDED()) {
                A2.k.Q(continuation);
            }
            return r5;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause != null) {
                throw cause;
            }
            KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException();
            Intrinsics.i(kotlinNullPointerException, Intrinsics.class.getName());
            throw kotlinNullPointerException;
        }
    }

    public static C4926a c(List list) {
        return new C4926a((Boolean) list.get(0));
    }

    public static final Object d(Set set, Enum r22, Enum r32, Enum r42, boolean z5) {
        if (!z5) {
            if (r42 != null) {
                set = CollectionsKt.K0(G.r(set, r42));
            }
            return CollectionsKt.s0(set);
        }
        Enum r12 = set.contains(r22) ? r22 : set.contains(r32) ? r32 : null;
        if (Intrinsics.areEqual(r12, r22) && Intrinsics.areEqual(r42, r32)) {
            return null;
        }
        return r42 == null ? r12 : r42;
    }

    public static final String e(float f6) {
        if (Float.isNaN(f6)) {
            return "NaN";
        }
        if (Float.isInfinite(f6)) {
            return f6 < BitmapDescriptorFactory.HUE_RED ? "-Infinity" : "Infinity";
        }
        int max = Math.max(1, 0);
        float pow = (float) Math.pow(10.0f, max);
        float f10 = f6 * pow;
        int i10 = (int) f10;
        if (f10 - i10 >= 0.5f) {
            i10++;
        }
        float f11 = i10 / pow;
        return max > 0 ? String.valueOf(f11) : String.valueOf((int) f11);
    }
}

package j8;

import Ig.InterfaceC0531q;
import Ig.M;
import Ig.r;
import com.checkout.components.core.network.model.request.Risk;
import com.checkout.components.core.network.model.request.SessionMetaData;
import java.lang.reflect.Type;
import java.util.Set;
import k8.C4024a;
import kotlin.collections.ArraysKt;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b implements InterfaceC0531q {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f49949a = ArraysKt.o0(new String[]{"type", "session_metadata", "risk"});

    @Override // Ig.InterfaceC0531q
    public final r a(Type type, Set annotations, M m) {
        Intrinsics.d(type, "type");
        Intrinsics.d(annotations, "annotations");
        if (!Intrinsics.areEqual(type, C4024a.class)) {
            return null;
        }
        return new C3929a(m.b(Object.class, u.f50854a, null), m.a(SessionMetaData.class), m.a(Risk.class));
    }
}

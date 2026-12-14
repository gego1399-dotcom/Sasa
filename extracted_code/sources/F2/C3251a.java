package f2;

import Rh.C;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: f2.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3251a extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C3251a f44406c = new C3251a(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        Intrinsics.d(entry, "entry");
        Object value = entry.getValue();
        return C.u(new StringBuilder("  "), ((C3255e) entry.getKey()).f44413a, " = ", value instanceof byte[] ? ArraysKt.R((byte[]) value, ", ", 0, null, 56) : String.valueOf(entry.getValue()));
    }
}

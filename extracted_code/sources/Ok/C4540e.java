package ok;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: ok.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4540e extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C4540e f53601c = new C4540e(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String it = (String) obj;
        Intrinsics.d(it, "it");
        return "(raw) ".concat(it);
    }
}

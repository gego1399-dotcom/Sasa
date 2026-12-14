package Wk;

import ak.InterfaceC1201t;
import dk.S;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class s extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final s f18073c = new s(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1201t $receiver = (InterfaceC1201t) obj;
        Intrinsics.d($receiver, "$this$$receiver");
        List valueParameters = $receiver.o0();
        Intrinsics.c(valueParameters, "valueParameters");
        S s6 = (S) CollectionsKt.W(valueParameters);
        boolean z5 = false;
        if (s6 != null && !Gk.e.a(s6) && s6.f42815j == null) {
            z5 = true;
        }
        List list = v.f18076c;
        if (z5) {
            return null;
        }
        return "last parameter should not have a default value or be a vararg";
    }
}

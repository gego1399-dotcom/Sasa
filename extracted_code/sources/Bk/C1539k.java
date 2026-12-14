package bk;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: bk.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1539k extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C1539k f23185c = new C1539k(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1536h it = (InterfaceC1536h) obj;
        Intrinsics.d(it, "it");
        return CollectionsKt.A(it);
    }
}

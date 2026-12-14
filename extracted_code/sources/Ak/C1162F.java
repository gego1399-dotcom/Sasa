package ak;

import bk.InterfaceC1536h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import zk.C5432c;

/* renamed from: ak.F, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1162F extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f20006c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C5432c f20007d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1162F(C5432c c5432c, int i10) {
        super(1);
        this.f20006c = i10;
        this.f20007d = c5432c;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f20006c) {
            case 0:
                C5432c it = (C5432c) obj;
                Intrinsics.d(it, "it");
                return Boolean.valueOf(!it.d() && Intrinsics.areEqual(it.e(), this.f20007d));
            default:
                InterfaceC1536h it2 = (InterfaceC1536h) obj;
                Intrinsics.d(it2, "it");
                return it2.E0(this.f20007d);
        }
    }
}

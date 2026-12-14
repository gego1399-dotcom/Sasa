package V3;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: V3.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0987q extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16696c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC0990u f16697d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0987q(AbstractC0990u abstractC0990u, int i10) {
        super(1);
        this.f16696c = i10;
        this.f16697d = abstractC0990u;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f16696c) {
            case 0:
                E destination = (E) obj;
                Intrinsics.d(destination, "destination");
                return Boolean.valueOf(!this.f16697d.m.containsKey(Integer.valueOf(destination.f16579f)));
            default:
                E destination2 = (E) obj;
                Intrinsics.d(destination2, "destination");
                return Boolean.valueOf(!this.f16697d.m.containsKey(Integer.valueOf(destination2.f16579f)));
        }
    }
}

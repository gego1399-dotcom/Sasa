package V3;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class D extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16571c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ A f16572d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(A a2, int i10) {
        super(1);
        this.f16571c = i10;
        this.f16572d = a2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f16571c) {
            case 0:
                String key = (String) obj;
                Intrinsics.d(key, "key");
                return Boolean.valueOf(!this.f16572d.c().contains(key));
            default:
                String key2 = (String) obj;
                Intrinsics.d(key2, "key");
                return Boolean.valueOf(!this.f16572d.c().contains(key2));
        }
    }
}

package kotlin.text;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final /* synthetic */ class g implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50942a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f50943b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f50942a = i10;
        this.f50943b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f50942a) {
            case 0:
                return ((h) this.f50943b).n(((Integer) obj).intValue());
            default:
                String str = (String) this.f50943b;
                String it = (String) obj;
                Intrinsics.d(it, "it");
                return StringsKt.G1(it) ? it.length() < str.length() ? str : it : j0.f.h(str, it);
        }
    }
}

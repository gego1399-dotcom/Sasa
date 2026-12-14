package V3;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class J extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f16598c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(Ref.ObjectRef objectRef) {
        super(1);
        this.f16598c = objectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String key = (String) obj;
        Intrinsics.d(key, "key");
        Object obj2 = this.f16598c.f50892a;
        boolean z5 = true;
        if (obj2 != null && ((Bundle) obj2).containsKey(key)) {
            z5 = false;
        }
        return Boolean.valueOf(z5);
    }
}

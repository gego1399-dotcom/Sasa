package com.incognia.internal;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class F6 extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CF f35429b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F6(CF cf2) {
        super(1);
        this.f35429b = cf2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        this.f35429b.getClass();
        if (!StringsKt.w1(str, (String) wGk.tO.getValue(), false)) {
            return null;
        }
        List Q12 = StringsKt.Q1(str, new String[]{":"}, 0, 6);
        if (Q12.size() == 3) {
            return StringsKt.N1((String) Q12.get(2), "/");
        }
        return null;
    }
}

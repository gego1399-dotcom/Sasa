package com.incognia.internal;

import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class aus extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f36917b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aus(String str) {
        super(0);
        this.f36917b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BPv bPv = BPv.f35205b;
        String str = this.f36917b;
        synchronized (bPv) {
            try {
                kT kTVar = QHn.f36286b;
                String str2 = BPv.f35204W;
                P6 p62 = (P6) kTVar.b(avG.f36918b, str2);
                if (p62 == null) {
                    p62 = new P6();
                }
                LinkedHashMap A9 = kotlin.collections.y.A(p62.f36182b);
                Long l10 = (Long) A9.get(str);
                A9.put(str, Long.valueOf((l10 != null ? l10.longValue() : 0L) + 1));
                kTVar.b(str2, new P6(A9), vA.f38329b);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return Unit.INSTANCE;
    }
}

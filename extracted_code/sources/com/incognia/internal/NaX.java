package com.incognia.internal;

import android.util.Log;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class NaX extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f36029b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NaX(String str) {
        super(0);
        this.f36029b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AtomicBoolean atomicBoolean = eSs.f37155b;
        atomicBoolean.get();
        if (this.f36029b.length() != 0) {
            rfS.b(this.f36029b, "businessUnitId");
            String str = this.f36029b;
            if (!ArraysKt.s(rfS.f38031b, str) && atomicBoolean.get()) {
                Log.w("Incognia", "Unexpected business unit id received: " + str + ". Please make sure this value has been properly aligned with Incognia's team.");
            }
            zC b7 = X8.b();
            String str2 = this.f36029b;
            Map map = (Map) b7.PqK.sVU.get();
            if (map == null || !map.containsKey(str2)) {
                b7.b(yAc.f38667W, new Fbn(b7, str2));
            } else {
                b7.PqK.b(str2);
            }
        } else if (atomicBoolean.get()) {
            Log.w("Incognia", "Invalid businessUnitId received: businessUnitId won't be reported.");
        }
        return Unit.INSTANCE;
    }
}

package com.incognia.internal;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class z9 extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38715b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9(String str) {
        super(0);
        this.f38715b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AtomicBoolean atomicBoolean = eSs.f37155b;
        atomicBoolean.get();
        if (this.f38715b.length() != 0) {
            rfS.b(this.f38715b, "accountId");
            zC b7 = X8.b();
            String str = this.f38715b;
            if (!Intrinsics.areEqual((String) b7.f38721W.f36367f9.get(), str)) {
                b7.b(dlT.f37120W, new HKV(b7, str));
            }
        } else if (atomicBoolean.get()) {
            Log.w("Incognia", "Invalid account id received: account won't be set. \nTo clear the account id, please call clearAccountId()");
        }
        return Unit.INSTANCE;
    }
}

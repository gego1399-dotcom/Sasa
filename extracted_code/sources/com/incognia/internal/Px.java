package com.incognia.internal;

import android.os.health.SystemHealthManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class Px extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Wk f36250b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Px(Wk wk2) {
        super(0);
        this.f36250b = wk2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return (SystemHealthManager) this.f36250b.f36663b.getSystemService("systemhealth");
    }
}

package com.google.android.recaptcha.internal;

import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: com.google.android.recaptcha.internal.w2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2573w2 implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D0.a f32712a;

    public /* synthetic */ C2573w2(D0.a aVar) {
        this.f32712a = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(Object obj, Object obj2) {
        D0.a aVar = this.f32712a;
        dl.J.x((dl.G) aVar.f3052c, null, null, new Li.b(aVar, (String) obj, MotionEvent.obtain((MotionEvent) obj2), null, 3), 3);
        return Unit.INSTANCE;
    }
}

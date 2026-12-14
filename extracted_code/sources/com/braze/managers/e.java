package com.braze.managers;

import android.content.Context;
import android.view.View;
import com.braze.Braze;
import dl.G;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class e extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f24643a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f24644b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f24645c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(View view, String str, d dVar, Continuation continuation) {
        super(2, continuation);
        this.f24643a = view;
        this.f24644b = str;
        this.f24645c = dVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f24643a, this.f24644b, this.f24645c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        Braze.Companion companion = Braze.INSTANCE;
        Context context = this.f24643a.getContext();
        Intrinsics.c(context, "getContext(...)");
        companion.getInstance(context).logBannerImpression(this.f24644b);
        ReentrantLock reentrantLock = j.f24680k;
        d dVar = this.f24645c;
        reentrantLock.lock();
        try {
            dVar.f24636c = true;
            return Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }
}

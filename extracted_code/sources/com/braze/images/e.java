package com.braze.images;

import Bj.h;
import Cj.i;
import android.graphics.Bitmap;
import android.widget.ImageView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class e extends i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f24562a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f24563b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ImageView imageView, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f24562a = imageView;
        this.f24563b = bitmap;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f24562a, this.f24563b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new e(this.f24562a, this.f24563b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        this.f24562a.setImageBitmap(this.f24563b);
        return Unit.INSTANCE;
    }
}

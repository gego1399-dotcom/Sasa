package com.shakebugs.shake.internal;

import com.google.android.gms.tasks.OnFailureListener;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class M implements z6, OnFailureListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Aj.m f40146a;

    @Override // com.shakebugs.shake.internal.z6
    public void a(String str) {
        this.f40146a.resumeWith(Result.m66constructorimpl(str));
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exception) {
        Intrinsics.d(exception, "exception");
        Result.Companion companion = Result.INSTANCE;
        this.f40146a.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(exception)));
    }
}

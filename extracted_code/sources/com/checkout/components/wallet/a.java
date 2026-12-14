package com.checkout.components.wallet;

import Aj.m;
import com.google.android.gms.tasks.Task;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import tc.InterfaceC4870f;

/* loaded from: classes3.dex */
public final class a implements InterfaceC4870f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f26462a;

    public a(m mVar) {
        this.f26462a = mVar;
    }

    @Override // tc.InterfaceC4870f
    public final void onComplete(Task task) {
        Intrinsics.d(task, "task");
        m mVar = this.f26462a;
        Result.Companion companion = Result.INSTANCE;
        mVar.resumeWith(Result.m66constructorimpl(task.j()));
    }
}

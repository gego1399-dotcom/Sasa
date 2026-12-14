package n5;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1349x;
import dl.C3056n;
import kotlin.Result;
import kotlin.Unit;

/* loaded from: classes3.dex */
public final class c implements DefaultLifecycleObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3056n f52150a;

    public c(C3056n c3056n) {
        this.f52150a = c3056n;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(InterfaceC1349x interfaceC1349x) {
        Result.Companion companion = Result.INSTANCE;
        this.f52150a.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
    }
}

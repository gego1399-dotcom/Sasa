package io.sentry.android.replay;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class D extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48721c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f48722d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D(View view, int i10) {
        super(1);
        this.f48721c = i10;
        this.f48722d = view;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f48721c) {
            case 0:
                WeakReference it = (WeakReference) obj;
                Intrinsics.d(it, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it.get(), this.f48722d));
            default:
                WeakReference it2 = (WeakReference) obj;
                Intrinsics.d(it2, "it");
                return Boolean.valueOf(Intrinsics.areEqual(it2.get(), this.f48722d));
        }
    }
}

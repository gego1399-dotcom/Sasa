package r9;

import android.os.Bundle;
import v.AbstractC5009a;

/* renamed from: r9.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4710h extends AbstractC5009a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4711i f54543a;

    public C4710h(C4711i c4711i) {
        this.f54543a = c4711i;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.i] */
    @Override // v.AbstractC5009a
    public final void onNavigationEvent(int i10, Bundle bundle) {
        ?? r22 = this.f54543a.f54549f;
        if (r22 != 0) {
            r22.invoke(Integer.valueOf(i10));
        }
    }
}

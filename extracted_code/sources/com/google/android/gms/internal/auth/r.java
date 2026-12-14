package com.google.android.gms.internal.auth;

import android.database.ContentObserver;
import android.os.Handler;

/* loaded from: classes3.dex */
public final class r extends ContentObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29436a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(Handler handler, int i10) {
        super(handler);
        this.f29436a = i10;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z5) {
        switch (this.f29436a) {
            case 0:
                AbstractC2081s.f29440d.set(true);
                break;
            default:
                B.f29341i.incrementAndGet();
                break;
        }
    }
}

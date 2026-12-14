package com.google.firebase.messaging;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import java.util.concurrent.Executor;
import xe.C5199c;
import xe.C5200d;

/* loaded from: classes.dex */
public final /* synthetic */ class p implements Id.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33138a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Id.t f33139b;

    public /* synthetic */ p(Id.t tVar, int i10) {
        this.f33138a = i10;
        this.f33139b = tVar;
    }

    @Override // Id.e
    public final Object g(Id.v vVar) {
        FirebaseMessaging lambda$getComponents$0;
        switch (this.f33138a) {
            case 0:
                lambda$getComponents$0 = FirebaseMessagingRegistrar.lambda$getComponents$0(this.f33139b, vVar);
                return lambda$getComponents$0;
            default:
                return new C5199c((Context) vVar.a(Context.class), ((FirebaseApp) vVar.a(FirebaseApp.class)).getPersistenceKey(), vVar.e(Id.t.a(C5200d.class)), vVar.f(Fe.b.class), (Executor) vVar.c(this.f33139b));
        }
    }
}

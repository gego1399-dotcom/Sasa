package com.google.firebase.messaging;

import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;

/* renamed from: com.google.firebase.messaging.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2640j implements FirebaseInstanceIdInternal.NewTokenListener, OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33125a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f33126b;

    public /* synthetic */ C2640j(FirebaseMessaging firebaseMessaging, int i10) {
        this.f33125a = i10;
        this.f33126b = firebaseMessaging;
    }

    @Override // com.google.firebase.iid.internal.FirebaseInstanceIdInternal.NewTokenListener
    public void onNewToken(String str) {
        this.f33126b.lambda$new$1(str);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        switch (this.f33125a) {
            case 1:
                this.f33126b.lambda$new$3((E) obj);
                break;
            default:
                this.f33126b.lambda$handleProxiedNotificationData$5((CloudMessage) obj);
                break;
        }
    }
}

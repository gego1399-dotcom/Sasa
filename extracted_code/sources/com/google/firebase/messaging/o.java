package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.google.firebase.FirebaseApp;
import we.C5106a;
import we.InterfaceC5107b;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final we.d f33133a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f33134b;

    /* renamed from: c, reason: collision with root package name */
    public n f33135c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f33136d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f33137e;

    public o(FirebaseMessaging firebaseMessaging, we.d dVar) {
        this.f33137e = firebaseMessaging;
        this.f33133a = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.google.firebase.messaging.n, we.b] */
    public final synchronized void a() {
        try {
            if (this.f33134b) {
                return;
            }
            Boolean c2 = c();
            this.f33136d = c2;
            if (c2 == null) {
                ?? r02 = new InterfaceC5107b() { // from class: com.google.firebase.messaging.n
                    @Override // we.InterfaceC5107b
                    public final void a(C5106a c5106a) {
                        o oVar = o.this;
                        if (oVar.b()) {
                            oVar.f33137e.startSyncIfNecessary();
                        }
                    }
                };
                this.f33135c = r02;
                Id.m mVar = (Id.m) this.f33133a;
                mVar.b(mVar.f7904c, r02);
            }
            this.f33134b = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized boolean b() {
        Boolean bool;
        try {
            a();
            bool = this.f33136d;
        } catch (Throwable th2) {
            throw th2;
        }
        return bool != null ? bool.booleanValue() : this.f33137e.firebaseApp.isDataCollectionDefaultEnabled();
    }

    public final Boolean c() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        FirebaseApp firebaseApp = this.f33137e.firebaseApp;
        firebaseApp.a();
        Context context = firebaseApp.f32990a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        if (sharedPreferences.contains("auto_init")) {
            return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }
}

package Zd;

import be.s;
import com.google.firebase.FirebaseApp;

/* loaded from: classes3.dex */
public final class c implements FirebaseApp.BackgroundStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f19299a;

    public c(s sVar) {
        this.f19299a = sVar;
    }

    @Override // com.google.firebase.FirebaseApp.BackgroundStateChangeListener
    public final void onBackgroundStateChanged(boolean z5) {
        s sVar = this.f19299a;
        if (z5) {
            sVar.c("app_in_background");
        } else {
            sVar.h("app_in_background");
        }
    }
}

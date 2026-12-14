package He;

import android.content.Context;
import com.google.firebase.FirebaseApp;
import kotlin.jvm.internal.Intrinsics;
import ye.InterfaceC5344b;

/* renamed from: He.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0432m implements Je.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6481a;

    /* renamed from: b, reason: collision with root package name */
    public final Je.c f6482b;

    public /* synthetic */ C0432m(Je.c cVar, int i10) {
        this.f6481a = i10;
        this.f6482b = cVar;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        int i10 = this.f6481a;
        Je.c cVar = this.f6482b;
        switch (i10) {
            case 0:
                return new C0431l((InterfaceC5344b) cVar.f8487b);
            case 1:
                FirebaseApp firebaseApp = (FirebaseApp) cVar.f8487b;
                Intrinsics.d(firebaseApp, "firebaseApp");
                Q q5 = Q.f6351a;
                return Q.a(firebaseApp);
            default:
                return new Ke.a((Context) cVar.f8487b);
        }
    }
}

package Dd;

import Id.v;
import android.content.Context;
import com.google.firebase.FirebaseApp;
import we.InterfaceC5108c;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements InterfaceC5344b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3534a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3535b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3536c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f3534a = i10;
        this.f3535b = obj;
        this.f3536c = obj2;
    }

    @Override // ye.InterfaceC5344b
    public final Object get() {
        int i10 = this.f3534a;
        Object obj = this.f3535b;
        Object obj2 = this.f3536c;
        switch (i10) {
            case 0:
                FirebaseApp firebaseApp = (FirebaseApp) obj;
                Object obj3 = FirebaseApp.f32988k;
                return new De.a((Context) obj2, firebaseApp.getPersistenceKey(), (InterfaceC5108c) firebaseApp.f32993d.a(InterfaceC5108c.class));
            case 1:
                Id.b bVar = (Id.b) obj2;
                return bVar.f7881f.g(new v(bVar, (Id.g) obj));
            default:
                return new xe.g((Context) obj2, (String) obj);
        }
    }

    public /* synthetic */ c(Context context, String str) {
        this.f3534a = 2;
        this.f3536c = context;
        this.f3535b = str;
    }
}

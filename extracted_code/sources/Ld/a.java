package Ld;

import Rd.C0823r0;
import android.util.Log;
import ye.InterfaceC5343a;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements InterfaceC5343a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f9822a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f9823b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0823r0 f9824c;

    public /* synthetic */ a(String str, long j10, C0823r0 c0823r0) {
        this.f9822a = str;
        this.f9823b = j10;
        this.f9824c = c0823r0;
    }

    @Override // ye.InterfaceC5343a
    public final void b(InterfaceC5344b interfaceC5344b) {
        c cVar = (c) interfaceC5344b.get();
        cVar.getClass();
        Log.isLoggable("FirebaseCrashlytics", 2);
        cVar.f9826a.a(new a(this.f9822a, this.f9823b, this.f9824c));
    }
}

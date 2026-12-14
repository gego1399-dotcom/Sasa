package Eb;

import android.os.Bundle;
import android.util.Log;
import tc.C4874j;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f4193a;

    /* renamed from: b, reason: collision with root package name */
    public final C4874j f4194b = new C4874j();

    /* renamed from: c, reason: collision with root package name */
    public final int f4195c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f4196d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4197e;

    public l(int i10, int i11, Bundle bundle, int i12) {
        this.f4197e = i12;
        this.f4193a = i10;
        this.f4195c = i11;
        this.f4196d = bundle;
    }

    public final boolean a() {
        switch (this.f4197e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    public final void b(m mVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            toString();
            mVar.toString();
        }
        this.f4194b.a(mVar);
    }

    public final String toString() {
        return "Request { what=" + this.f4195c + " id=" + this.f4193a + " oneWay=" + a() + "}";
    }
}

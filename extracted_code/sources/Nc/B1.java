package nc;

import R1.RunnableC0756f0;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes3.dex */
public final class B1 implements J1, U {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E1 f52251a;

    public /* synthetic */ B1(E1 e12) {
        this.f52251a = e12;
    }

    @Override // nc.J1
    public void a(String str, String str2, Bundle bundle) {
        boolean isEmpty = TextUtils.isEmpty(str);
        E1 e12 = this.f52251a;
        if (!isEmpty) {
            e12.c().K(new RunnableC0756f0(this, str, str2, bundle, 15, false));
            return;
        }
        C4390i0 c4390i0 = e12.m;
        if (c4390i0 != null) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.c(str2, "AppId not known when logging event");
        }
    }

    @Override // nc.U
    public /* synthetic */ void b(String str, int i10, Throwable th2, byte[] bArr, Map map) {
        this.f52251a.B(str, i10, th2, bArr, map);
    }
}

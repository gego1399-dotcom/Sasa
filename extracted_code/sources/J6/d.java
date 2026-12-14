package J6;

import C6.i;
import I6.p;
import I6.q;
import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* loaded from: classes3.dex */
public final class d implements q {

    /* renamed from: a, reason: collision with root package name */
    public final Context f8270a;

    /* renamed from: b, reason: collision with root package name */
    public final q f8271b;

    /* renamed from: c, reason: collision with root package name */
    public final q f8272c;

    /* renamed from: d, reason: collision with root package name */
    public final Class f8273d;

    public d(Context context, q qVar, q qVar2, Class cls) {
        this.f8270a = context.getApplicationContext();
        this.f8271b = qVar;
        this.f8272c = qVar2;
        this.f8273d = cls;
    }

    @Override // I6.q
    public final p a(Object obj, int i10, int i11, i iVar) {
        Uri uri = (Uri) obj;
        return new p(new X6.b(uri), new c(this.f8270a, this.f8271b, this.f8272c, uri, i10, i11, iVar, this.f8273d));
    }

    @Override // I6.q
    public final boolean b(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && Qb.a.v((Uri) obj);
    }
}

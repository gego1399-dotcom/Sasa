package rg;

import Sh.g;
import Sh.h;
import Sh.i;
import android.os.Handler;
import android.os.Looper;
import kg.EnumC4045e;
import q9.j;

/* renamed from: rg.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4721b implements i {

    /* renamed from: a, reason: collision with root package name */
    public h f54614a;

    /* renamed from: b, reason: collision with root package name */
    public EnumC4045e f54615b = EnumC4045e.f50702d;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f54616c = new Handler(Looper.getMainLooper());

    public final void a(EnumC4045e enumC4045e) {
        if (this.f54615b != enumC4045e) {
            this.f54615b = enumC4045e;
            this.f54616c.post(new j(4, this, enumC4045e));
        }
    }

    @Override // Sh.i
    public final void onCancel(Object obj) {
        this.f54614a = null;
    }

    @Override // Sh.i
    public final void onListen(Object obj, g gVar) {
        this.f54614a = (h) gVar;
    }
}

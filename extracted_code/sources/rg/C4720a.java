package rg;

import Sh.g;
import Sh.h;
import Sh.i;
import android.os.Handler;
import android.os.Looper;

/* renamed from: rg.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4720a implements i {

    /* renamed from: a, reason: collision with root package name */
    public h f54612a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f54613b = new Handler(Looper.getMainLooper());

    @Override // Sh.i
    public final void onCancel(Object obj) {
        this.f54612a = null;
    }

    @Override // Sh.i
    public final void onListen(Object obj, g gVar) {
        this.f54612a = (h) gVar;
    }
}

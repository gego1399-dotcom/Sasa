package com.google.android.gms.internal.measurement;

import java.util.logging.Level;

/* loaded from: classes.dex */
public final /* synthetic */ class I5 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Level f29742a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f29743b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29744c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object[] f29745d;

    public /* synthetic */ I5(Level level, Throwable th2, String str, Object[] objArr) {
        this.f29742a = level;
        this.f29743b = th2;
        this.f29744c = str;
        this.f29745d = objArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        E0 e02 = H5.f29725a;
        AbstractC2146d1 abstractC2146d1 = (AbstractC2146d1) e02.f29642a;
        Level level = this.f29742a;
        boolean c2 = abstractC2146d1.c(level);
        String str = (String) abstractC2146d1.f30181a;
        ((C2194i) AbstractC2144d.f30180a).getClass();
        C2244n.f30327b.a(str, level, c2);
        ((C8) ((C8) (!c2 ? E0.f29641c : new D8(e02, level)).a(this.f29743b)).F()).b(this.f29744c, this.f29745d);
    }
}

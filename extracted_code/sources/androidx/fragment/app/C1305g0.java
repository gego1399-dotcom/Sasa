package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.EnumC1343q;

/* renamed from: androidx.fragment.app.g0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1305g0 implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.r f21502a;

    /* renamed from: b, reason: collision with root package name */
    public final p0 f21503b;

    /* renamed from: c, reason: collision with root package name */
    public final C1297c0 f21504c;

    public C1305g0(androidx.lifecycle.r rVar, p0 p0Var, C1297c0 c1297c0) {
        this.f21502a = rVar;
        this.f21503b = p0Var;
        this.f21504c = c1297c0;
    }

    public final boolean a() {
        return this.f21502a.b().compareTo(EnumC1343q.f21743d) >= 0;
    }

    public final void b() {
        this.f21502a.c(this.f21504c);
    }

    @Override // androidx.fragment.app.p0
    public final void g(Bundle bundle, String str) {
        this.f21503b.g(bundle, str);
    }
}

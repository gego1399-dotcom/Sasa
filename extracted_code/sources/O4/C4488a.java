package o4;

import android.os.Bundle;
import androidx.lifecycle.EnumC1343q;
import e.C3084e;
import i4.q;
import java.util.LinkedHashMap;
import m4.f;
import nc.C4417u;

/* renamed from: o4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4488a {

    /* renamed from: a, reason: collision with root package name */
    public final f f53392a;

    /* renamed from: b, reason: collision with root package name */
    public final q f53393b;

    /* renamed from: e, reason: collision with root package name */
    public boolean f53396e;

    /* renamed from: f, reason: collision with root package name */
    public Bundle f53397f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f53398g;

    /* renamed from: c, reason: collision with root package name */
    public final C4417u f53394c = new C4417u(8);

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f53395d = new LinkedHashMap();

    /* renamed from: h, reason: collision with root package name */
    public boolean f53399h = true;

    public C4488a(f fVar, q qVar) {
        this.f53392a = fVar;
        this.f53393b = qVar;
    }

    public final void a() {
        f fVar = this.f53392a;
        if (fVar.getLifecycle().b() != EnumC1343q.f21741b) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        if (this.f53396e) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        this.f53393b.invoke();
        fVar.getLifecycle().a(new C3084e(2, this));
        this.f53396e = true;
    }
}

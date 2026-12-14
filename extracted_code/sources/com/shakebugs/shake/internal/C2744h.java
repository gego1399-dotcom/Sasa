package com.shakebugs.shake.internal;

import B.C0133e0;
import android.app.Application;
import androidx.lifecycle.AbstractC1327a;
import com.shakebugs.shake.internal.wa;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2744h extends AbstractC1327a {

    /* renamed from: a, reason: collision with root package name */
    private final int f40570a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f40571b;

    /* renamed from: c, reason: collision with root package name */
    private final wa f40572c;

    /* renamed from: d, reason: collision with root package name */
    private final u2 f40573d;

    /* renamed from: e, reason: collision with root package name */
    private final androidx.lifecycle.J f40574e;

    /* renamed from: f, reason: collision with root package name */
    private final q8 f40575f;

    /* renamed from: g, reason: collision with root package name */
    private final q8 f40576g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2744h(Application application, int i10, ArrayList data, wa waVar, u2 u2Var) {
        super(application);
        Intrinsics.d(application, "application");
        Intrinsics.d(data, "data");
        this.f40570a = i10;
        this.f40571b = data;
        this.f40572c = waVar;
        this.f40573d = u2Var;
        this.f40574e = new androidx.lifecycle.J();
        this.f40575f = new q8();
        this.f40576g = new q8();
        e();
        a();
    }

    private final void e() {
        dl.J.x(androidx.lifecycle.g0.e(this), null, null, new C0133e0(this, null, 20), 3);
    }

    public final q8 b() {
        return this.f40575f;
    }

    public final androidx.lifecycle.J c() {
        return this.f40574e;
    }

    public final q8 d() {
        return this.f40576g;
    }

    public final void f() {
        Application application = getApplication();
        Intrinsics.c(application, "getApplication<Application>()");
        File file = new File(getApplication().getCacheDir(), AbstractC2800v1.a(application) + '_' + AbstractC2800v1.b(AbstractC2800v1.a(application, this.f40570a, null, 2, null)) + '_' + C2762l1.a() + ".log");
        String absolutePath = file.getAbsolutePath();
        Intrinsics.c(absolutePath, "file.absolutePath");
        wa.a aVar = new wa.a(absolutePath, this.f40571b);
        wa waVar = this.f40572c;
        if (waVar != null) {
            waVar.a(aVar);
        }
        if (file.exists()) {
            this.f40575f.setValue(file);
        }
    }

    private final void a() {
        j8 j8Var = new j8();
        String string = getApplication().getString(this.f40570a);
        Intrinsics.c(string, "getApplication<Application>().getString(titleRes)");
        j8Var.a().add(new v2(null, string, 0, null, 13, null));
        Iterator it = this.f40571b.iterator();
        while (it.hasNext()) {
            C2782q1 c2782q1 = (C2782q1) it.next();
            j8Var.a().add(new e3(null, Integer.valueOf(c2782q1.b()), null, c2782q1.a(), false, null, null, 131073, null, false, null, null, null, 0, null, 32613, null));
            j8Var.a().add(new pa(null, false, 0, 7, null));
        }
        this.f40574e.setValue(j8Var);
    }
}

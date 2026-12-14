package com.shakebugs.shake.internal;

import com.google.gson.internal.Excluder;
import com.shakebugs.shake.internal.helpers.NullableAdapterFactory;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class l4 {

    /* renamed from: a, reason: collision with root package name */
    public static final l4 f40798a = new l4();

    /* renamed from: b, reason: collision with root package name */
    private static Ul.b f40799b;

    /* renamed from: c, reason: collision with root package name */
    private static Fm.a f40800c;

    /* renamed from: d, reason: collision with root package name */
    private static Gl.A f40801d;

    /* renamed from: e, reason: collision with root package name */
    private static Em.Y f40802e;

    /* renamed from: f, reason: collision with root package name */
    private static v7 f40803f;

    static {
        Ul.b bVar = new Ul.b(new e4());
        f40799b = bVar;
        bVar.f16413c = 1;
        com.google.gson.j jVar = new com.google.gson.j();
        Excluder clone = jVar.f33327a.clone();
        clone.f33184a = true;
        jVar.f33327a = clone;
        jVar.f33331e.add(new NullableAdapterFactory());
        jVar.f33338l = true;
        f40800c = new Fm.a(jVar.a());
        Gl.z zVar = new Gl.z();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        zVar.b(60L, timeUnit);
        zVar.d(60L, timeUnit);
        zVar.e(60L, timeUnit);
        zVar.a(new c8());
        zVar.a(new x9());
        f40801d = new Gl.A(zVar);
        Em.X x10 = new Em.X(0);
        x10.e("https://api.shakebugs.com/");
        x10.a(f40800c);
        Gl.A a2 = f40801d;
        Objects.requireNonNull(a2, "client == null");
        x10.f4418b = a2;
        Em.Y f6 = x10.f();
        f40802e = f6;
        Object b7 = f6.b(v7.class);
        Intrinsics.c(b7, "retrofit.create(ShakeApi::class.java)");
        f40803f = (v7) b7;
    }

    private l4() {
    }

    public static final v7 a() {
        return f40803f;
    }
}

package Uj;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Uj.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0956m extends Hf.c {

    /* renamed from: c, reason: collision with root package name */
    public final Method f16344c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f16345d;

    public C0956m(Method getterMethod, Method method) {
        Intrinsics.d(getterMethod, "getterMethod");
        this.f16344c = getterMethod;
        this.f16345d = method;
    }

    @Override // Hf.c
    public final String o() {
        return Mj.a.l(this.f16344c);
    }
}

package com.google.android.recaptcha.internal;

import fd.C3303e;
import fd.EnumC3302d;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.android.recaptcha.internal.y3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2592y3 extends Exception {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f32823f;

    /* renamed from: a, reason: collision with root package name */
    public final C2583x3 f32824a;

    /* renamed from: b, reason: collision with root package name */
    public final C2583x3 f32825b;

    /* renamed from: c, reason: collision with root package name */
    public final String f32826c;

    /* renamed from: d, reason: collision with root package name */
    public final Exception f32827d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f32828e;

    static {
        String str = null;
        int i10 = 12;
        Pair pair = new Pair(EnumC2466k2.JS_NETWORK_ERROR, new C2592y3(C2583x3.f32729C0, C2583x3.f32765e, str, i10));
        C2583x3 c2583x3 = C2583x3.f32727B0;
        f32823f = kotlin.collections.y.q(pair, new Pair(EnumC2466k2.JS_INTERNAL_ERROR, new C2592y3(c2583x3, C2583x3.f32763d, str, i10)), new Pair(EnumC2466k2.JS_INVALID_SITE_KEY, new C2592y3(C2583x3.f32731D0, C2583x3.f32767f, str, i10)), new Pair(EnumC2466k2.JS_INVALID_SITE_KEY_TYPE, new C2592y3(C2583x3.f32733E0, C2583x3.f32769g, str, i10)), new Pair(EnumC2466k2.JS_THIRD_PARTY_APP_PACKAGE_NAME_NOT_ALLOWED, new C2592y3(C2583x3.f32735F0, C2583x3.f32771h, str, i10)), new Pair(EnumC2466k2.JS_INVALID_ACTION, new C2592y3(C2583x3.f32737G0, C2583x3.f32773i, str, i10)), new Pair(EnumC2466k2.JS_PROGRAM_ERROR, new C2592y3(c2583x3, C2583x3.f32777k, str, i10)));
    }

    public C2592y3(C2583x3 c2583x3, C2583x3 c2583x32, String str, Exception exc) {
        this.f32824a = c2583x3;
        this.f32825b = c2583x32;
        this.f32826c = str;
        this.f32827d = exc;
        C2583x3 c2583x33 = C2583x3.f32729C0;
        EnumC3302d enumC3302d = EnumC3302d.f44663c;
        this.f32828e = kotlin.collections.y.q(new Pair(c2583x33, new C3303e(enumC3302d)), new Pair(C2583x3.f32739H0, new C3303e(enumC3302d)), new Pair(C2583x3.f32741I0, new C3303e(enumC3302d)), new Pair(C2583x3.f32731D0, new C3303e(EnumC3302d.f44664d)), new Pair(C2583x3.f32733E0, new C3303e(EnumC3302d.f44665e)), new Pair(C2583x3.f32735F0, new C3303e(EnumC3302d.f44666f)), new Pair(C2583x3.f32737G0, new C3303e(EnumC3302d.f44667g)), new Pair(C2583x3.f32727B0, new C3303e(EnumC3302d.f44670j)), new Pair(C2583x3.f32743J0, new C3303e(EnumC3302d.f44668h)));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, java.util.Map] */
    public final C3303e a() {
        C2583x3 c2583x3 = C2583x3.n;
        C2583x3 c2583x32 = this.f32825b;
        if (Intrinsics.areEqual(c2583x32, c2583x3)) {
            return new C3303e(EnumC3302d.f44668h);
        }
        if (Intrinsics.areEqual(c2583x32, C2583x3.f32804z)) {
            return new C3303e(EnumC3302d.f44669i);
        }
        C3303e c3303e = (C3303e) this.f32828e.get(this.f32824a);
        return c3303e == null ? new C3303e(EnumC3302d.f44670j) : c3303e;
    }

    @Override // java.lang.Throwable
    public final /* synthetic */ Throwable getCause() {
        return this.f32827d;
    }

    public /* synthetic */ C2592y3(C2583x3 c2583x3, C2583x3 c2583x32, String str, int i10) {
        this(c2583x3, c2583x32, (i10 & 4) != 0 ? null : str, (Exception) null);
    }
}

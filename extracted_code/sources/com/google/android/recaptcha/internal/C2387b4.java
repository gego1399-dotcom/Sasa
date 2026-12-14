package com.google.android.recaptcha.internal;

import D.C0231d;
import fd.C3301c;
import kotlin.coroutines.Continuation;

/* renamed from: com.google.android.recaptcha.internal.b4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2387b4 implements InterfaceC2405d4 {

    /* renamed from: a, reason: collision with root package name */
    public C2396c4 f32191a = C2396c4.f32220a;

    /* renamed from: b, reason: collision with root package name */
    public C2554u1 f32192b;

    /* renamed from: c, reason: collision with root package name */
    public final B9.q f32193c;

    public C2387b4(B9.q qVar) {
        this.f32193c = qVar;
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2405d4
    public final C2557u4 a(long j10, T3 t32) {
        return new C2557u4(new C0231d(this, j10, null));
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2405d4
    public final C2557u4 b(String str, C3301c c3301c, long j10) {
        return new C2557u4(new A2(this, str, c3301c, j10, (Continuation) null, 8));
    }
}

package com.shakebugs.shake.internal;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.q1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2782q1 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final int f40993a;

    /* renamed from: b, reason: collision with root package name */
    private final String f40994b;

    public C2782q1(int i10, String text) {
        Intrinsics.d(text, "text");
        this.f40993a = i10;
        this.f40994b = text;
    }

    public final String a() {
        return this.f40994b;
    }

    public final int b() {
        return this.f40993a;
    }
}

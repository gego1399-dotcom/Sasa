package com.google.android.recaptcha.internal;

import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import org.chromium.net.CronetEngine;

/* loaded from: classes3.dex */
public final class G4 {

    /* renamed from: a, reason: collision with root package name */
    public final C2446i0 f31681a;

    /* renamed from: b, reason: collision with root package name */
    public final CronetEngine f31682b;

    /* renamed from: c, reason: collision with root package name */
    public final ExecutorService f31683c;

    public G4(C2446i0 c2446i0, CronetEngine cronetEngine, ExecutorService executorService) {
        this.f31681a = c2446i0;
        this.f31682b = cronetEngine;
        this.f31683c = executorService;
    }

    public final Object a(String str, byte[] bArr, Cj.c cVar) {
        return b(str, "POST", bArr, kotlin.collections.z.m(new Pair("Content-Type", "application/x-protobuffer")), cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r9, java.lang.String r10, byte[] r11, java.util.Map r12, Cj.c r13) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.G4.b(java.lang.String, java.lang.String, byte[], java.util.Map, Cj.c):java.lang.Object");
    }
}

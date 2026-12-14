package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class F3 implements ThreadFactory {

    /* renamed from: a, reason: collision with root package name */
    public final String f31655a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f31656b;

    /* renamed from: c, reason: collision with root package name */
    public final ThreadFactory f31657c = Executors.defaultThreadFactory();

    public F3(String str, Integer num) {
        this.f31655a = str;
        this.f31656b = num;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f31657c.newThread(runnable);
        Intrinsics.checkNotNull(newThread);
        Integer num = this.f31656b;
        if (num != null) {
            newThread.setPriority(num.intValue());
        }
        String name = newThread.getName();
        String valueOf = String.valueOf(name);
        String str = this.f31655a;
        StringBuilder sb2 = new StringBuilder(str.length() + 1 + valueOf.length());
        sb2.append(str);
        sb2.append("_");
        sb2.append(name);
        newThread.setName(sb2.toString());
        return newThread;
    }
}

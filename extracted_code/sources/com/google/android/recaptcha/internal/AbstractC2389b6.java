package com.google.android.recaptcha.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* renamed from: com.google.android.recaptcha.internal.b6, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2389b6 {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f32199a = Logger.getLogger(AbstractC2389b6.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f32200b = new AtomicBoolean(false);

    public static boolean a() {
        return f32200b.get();
    }
}

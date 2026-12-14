package com.incognia.internal;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public abstract class O69 {

    /* renamed from: W, reason: collision with root package name */
    public static final Cu f36076W;

    /* renamed from: b, reason: collision with root package name */
    public static final String f36077b;

    /* renamed from: f9, reason: collision with root package name */
    public static final AtomicLong f36078f9;

    static {
        String str = (String) wGk.f38503e.getValue();
        f36077b = str;
        f36076W = new Cu();
        Long sVU = QHn.f36287f9.sVU(str);
        f36078f9 = new AtomicLong(sVU != null ? sVU.longValue() : 0L);
    }
}

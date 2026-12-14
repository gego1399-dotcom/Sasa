package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.measurement.u5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2319u5 {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f30446a = new ConcurrentHashMap();

    public static void a() {
        Iterator it = f30446a.values().iterator();
        if (it.hasNext()) {
            throw Rh.C.h(it);
        }
    }
}

package com.incognia.internal;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class X8 {

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicReference f36687b = new AtomicReference();

    public static eu W() {
        eu euVar = (eu) f36687b.get();
        if (euVar != null) {
            return euVar;
        }
        throw new NullPointerException("No Dependency Container found");
    }

    public static zC b() {
        return ((Q6I) W()).f36254E;
    }
}

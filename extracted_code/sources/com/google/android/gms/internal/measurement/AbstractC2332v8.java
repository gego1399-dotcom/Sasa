package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import md.InterfaceC4249z;

/* renamed from: com.google.android.gms.internal.measurement.v8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2332v8 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f30472a = 0;

    static {
        Math.abs(new Random().nextInt());
        new HashMap();
    }

    public static final M2 a(InterfaceC4249z asyncCallable) {
        Intrinsics.d(asyncCallable, "asyncCallable");
        return new M2(5, AbstractC2173f8.a(), asyncCallable);
    }
}

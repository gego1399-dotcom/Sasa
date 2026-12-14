package com.incognia.internal;

import bg.a;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class TCP {

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f36439W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f36440b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lambda f36441f9;
    public int sVU;

    /* renamed from: J, reason: collision with root package name */
    public final AtomicBoolean f36438J = new AtomicBoolean(false);
    public final AtomicBoolean PqK = new AtomicBoolean(false);
    public final d7p gmP = new a(11, this);

    /* JADX WARN: Multi-variable type inference failed */
    public TCP(pl2 pl2Var, ArrayList arrayList, Function2 function2) {
        this.f36440b = pl2Var;
        this.f36439W = arrayList;
        this.f36441f9 = (Lambda) function2;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    public static final void b(TCP tcp) {
        if (tcp.f36438J.get()) {
            return;
        }
        int i10 = tcp.sVU + 1;
        tcp.sVU = i10;
        boolean z5 = i10 >= tcp.f36439W.size();
        tcp.f36441f9.invoke(Integer.valueOf(tcp.sVU), Boolean.valueOf(z5));
        if (z5) {
            tcp.PqK.compareAndSet(false, true);
            return;
        }
        d7p d7pVar = tcp.gmP;
        if (d7pVar != null) {
            tcp.f36440b.b(((Number) tcp.f36439W.get(tcp.sVU)).longValue(), d7pVar);
        }
    }
}

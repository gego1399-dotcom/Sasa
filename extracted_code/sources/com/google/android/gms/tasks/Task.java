package com.google.android.gms.tasks;

import java.util.concurrent.Executor;
import tc.C4881q;
import tc.InterfaceC4867c;
import tc.InterfaceC4869e;
import tc.InterfaceC4870f;
import tc.InterfaceC4873i;

/* loaded from: classes.dex */
public abstract class Task {
    public abstract C4881q a(Executor executor, InterfaceC4869e interfaceC4869e);

    public abstract C4881q b(Executor executor, InterfaceC4870f interfaceC4870f);

    public abstract C4881q c(InterfaceC4870f interfaceC4870f);

    public abstract C4881q d(OnFailureListener onFailureListener);

    public abstract C4881q e(Executor executor, OnFailureListener onFailureListener);

    public abstract C4881q f(Executor executor, OnSuccessListener onSuccessListener);

    public abstract C4881q g(Executor executor, InterfaceC4867c interfaceC4867c);

    public abstract C4881q h(Executor executor, InterfaceC4867c interfaceC4867c);

    public abstract Exception i();

    public abstract Object j();

    public abstract Object k(Class cls);

    public abstract boolean l();

    public abstract boolean m();

    public abstract C4881q n(Executor executor, InterfaceC4873i interfaceC4873i);

    public abstract C4881q o(InterfaceC4873i interfaceC4873i);
}

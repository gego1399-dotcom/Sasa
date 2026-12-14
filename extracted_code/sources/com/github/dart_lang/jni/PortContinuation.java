package com.github.dart_lang.jni;

import Aj.k;
import dl.W;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public class PortContinuation<T> implements Continuation<T> {
    private final long port;

    static {
        System.loadLibrary("dartjni");
    }

    public PortContinuation(long j10) {
        this.port = j10;
    }

    private native void _resumeWith(long j10, Object obj);

    @Override // kotlin.coroutines.Continuation
    public k getContext() {
        C4061e c4061e = W.f42970a;
        return ExecutorC4060d.f50774b;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        _resumeWith(this.port, obj);
    }
}

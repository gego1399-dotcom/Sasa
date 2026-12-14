package com.braze.lrucache;

import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class a implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f24585a;

    public a(f fVar) {
        this.f24585a = fVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        synchronized (this.f24585a) {
            try {
                f fVar = this.f24585a;
                if (fVar.f24603i == null) {
                    return null;
                }
                while (fVar.f24602h > fVar.f24600f) {
                    fVar.d((String) ((Map.Entry) fVar.f24604j.entrySet().iterator().next()).getKey());
                }
                if (this.f24585a.a()) {
                    this.f24585a.d();
                    this.f24585a.f24605k = 0;
                }
                return null;
            } finally {
            }
        }
    }
}

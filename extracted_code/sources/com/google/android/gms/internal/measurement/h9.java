package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class h9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30237a;

    private final void b(P8 p82, Iterator it, c9 c9Var) {
    }

    public final void a(P8 p82, Iterator it, c9 c9Var) {
        switch (this.f30237a) {
            case 0:
                return;
            default:
                if (!p82.f29932c) {
                    throw new IllegalStateException("non repeating key");
                }
                if (!p82.f29933d || ((F) F.f29651b.get()).f29652a <= 20) {
                    p82.a(it, c9Var);
                    return;
                }
                while (it.hasNext()) {
                    c9Var.a(it.next(), p82.f29930a);
                }
                return;
        }
    }
}

package com.bumptech.glide;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes3.dex */
public final class o implements R6.a {

    /* renamed from: a, reason: collision with root package name */
    public final R6.p f25556a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f25557b;

    public o(p pVar, R6.p pVar2) {
        this.f25557b = pVar;
        this.f25556a = pVar2;
    }

    @Override // R6.a
    public final void a(boolean z5) {
        if (z5) {
            synchronized (this.f25557b) {
                R6.p pVar = this.f25556a;
                Iterator it = Y6.m.e((Set) pVar.f13781c).iterator();
                while (it.hasNext()) {
                    U6.c cVar = (U6.c) it.next();
                    if (!cVar.b() && !cVar.f()) {
                        cVar.clear();
                        if (pVar.f13780b) {
                            ((HashSet) pVar.f13782d).add(cVar);
                        } else {
                            cVar.j();
                        }
                    }
                }
            }
        }
    }
}

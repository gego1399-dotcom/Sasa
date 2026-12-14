package Ig;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.Set;

/* renamed from: Ig.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0515a extends r {
    public final /* synthetic */ AbstractC0518d n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ r f8018o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ AbstractC0518d f8019p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Set f8020q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Type f8021r;

    public C0515a(AbstractC0518d abstractC0518d, r rVar, M m, AbstractC0518d abstractC0518d2, Set set, Type type) {
        this.n = abstractC0518d;
        this.f8018o = rVar;
        this.f8019p = abstractC0518d2;
        this.f8020q = set;
        this.f8021r = type;
    }

    @Override // Ig.r
    public final Object fromJson(y yVar) {
        AbstractC0518d abstractC0518d = this.f8019p;
        if (abstractC0518d == null) {
            return this.f8018o.fromJson(yVar);
        }
        if (!abstractC0518d.f8034g && yVar.d() == x.f8067i) {
            yVar.c();
            return null;
        }
        try {
            return abstractC0518d.b(yVar);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            throw new C0533t(cause + " at " + yVar.a(), cause);
        }
    }

    @Override // Ig.r
    public final void toJson(E e10, Object obj) {
        AbstractC0518d abstractC0518d = this.n;
        if (abstractC0518d == null) {
            this.f8018o.toJson(e10, obj);
            return;
        }
        if (!abstractC0518d.f8034g && obj == null) {
            e10.h();
            return;
        }
        try {
            abstractC0518d.d(e10, obj);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            throw new C0533t(cause + " at " + e10.f(), cause);
        }
    }

    public final String toString() {
        return "JsonAdapter" + this.f8020q + "(" + this.f8021r + ")";
    }
}

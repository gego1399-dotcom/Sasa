package com.google.gson.internal;

import Rh.C;
import com.google.gson.reflect.TypeToken;
import com.google.gson.x;
import com.google.gson.y;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class Excluder implements y, Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public static final Excluder f33183d = new Excluder();

    /* renamed from: a, reason: collision with root package name */
    public boolean f33184a;

    /* renamed from: b, reason: collision with root package name */
    public final List f33185b;

    /* renamed from: c, reason: collision with root package name */
    public final List f33186c;

    public Excluder() {
        List list = Collections.EMPTY_LIST;
        this.f33185b = list;
        this.f33186c = list;
    }

    public static boolean c(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || (cls.getModifiers() & 8) != 0) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new AssertionError(e10);
        }
    }

    public final void b(boolean z5) {
        Iterator it = (z5 ? this.f33185b : this.f33186c).iterator();
        if (it.hasNext()) {
            throw C.h(it);
        }
    }

    @Override // com.google.gson.y
    public final x create(final com.google.gson.i iVar, final TypeToken typeToken) {
        final boolean z5;
        final boolean z6;
        boolean c2 = c(typeToken.getRawType());
        if (c2) {
            z5 = true;
        } else {
            b(true);
            z5 = false;
        }
        if (c2) {
            z6 = true;
        } else {
            b(false);
            z6 = false;
        }
        if (z5 || z6) {
            return new x() { // from class: com.google.gson.internal.Excluder.1

                /* renamed from: a, reason: collision with root package name */
                public x f33187a;

                @Override // com.google.gson.x
                public final Object b(Qe.a aVar) {
                    if (z6) {
                        aVar.N();
                        return null;
                    }
                    x xVar = this.f33187a;
                    if (xVar == null) {
                        xVar = iVar.f(Excluder.this, typeToken);
                        this.f33187a = xVar;
                    }
                    return xVar.b(aVar);
                }

                @Override // com.google.gson.x
                public final void c(Qe.b bVar, Object obj) {
                    if (z5) {
                        bVar.e();
                        return;
                    }
                    x xVar = this.f33187a;
                    if (xVar == null) {
                        xVar = iVar.f(Excluder.this, typeToken);
                        this.f33187a = xVar;
                    }
                    xVar.c(bVar, obj);
                }
            };
        }
        return null;
    }
}

package gk;

import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.collections.CollectionsKt;
import qk.InterfaceC4671d;

/* renamed from: gk.C, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3403C extends AbstractC3405E implements InterfaceC4671d {

    /* renamed from: a, reason: collision with root package name */
    public final Class f45479a;

    /* renamed from: b, reason: collision with root package name */
    public final Collection f45480b = CollectionsKt.emptyList();

    public C3403C(Class cls) {
        this.f45479a = cls;
    }

    @Override // gk.AbstractC3405E
    public final Type b() {
        return this.f45479a;
    }

    @Override // qk.InterfaceC4669b
    public final Collection getAnnotations() {
        return this.f45480b;
    }
}

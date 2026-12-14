package gk;

import com.google.android.gms.internal.auth.AbstractC2093y;
import java.lang.annotation.Annotation;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4669b;
import zk.C5432c;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class G extends v implements InterfaceC4669b {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC3405E f45483a;

    /* renamed from: b, reason: collision with root package name */
    public final Annotation[] f45484b;

    /* renamed from: c, reason: collision with root package name */
    public final String f45485c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f45486d;

    public G(AbstractC3405E abstractC3405E, Annotation[] reflectAnnotations, String str, boolean z5) {
        Intrinsics.d(reflectAnnotations, "reflectAnnotations");
        this.f45483a = abstractC3405E;
        this.f45484b = reflectAnnotations;
        this.f45485c = str;
        this.f45486d = z5;
    }

    @Override // qk.InterfaceC4669b
    public final C3411f a(C5432c fqName) {
        Intrinsics.d(fqName, "fqName");
        return AbstractC2093y.u(this.f45484b, fqName);
    }

    @Override // qk.InterfaceC4669b
    public final Collection getAnnotations() {
        return AbstractC2093y.y(this.f45484b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(G.class.getName());
        sb2.append(": ");
        sb2.append(this.f45486d ? "vararg " : "");
        String str = this.f45485c;
        sb2.append(str != null ? C5435f.d(str) : null);
        sb2.append(": ");
        sb2.append(this.f45483a);
        return sb2.toString();
    }
}

package ul;

import P4.y;
import Rj.InterfaceC0848d;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: ul.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5008b implements SerialDescriptor {

    /* renamed from: a, reason: collision with root package name */
    public final h f56449a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0848d f56450b;

    /* renamed from: c, reason: collision with root package name */
    public final String f56451c;

    public C5008b(h hVar, InterfaceC0848d kClass) {
        Intrinsics.d(kClass, "kClass");
        this.f56449a = hVar;
        this.f56450b = kClass;
        this.f56451c = hVar.f56459a + '<' + kClass.v() + '>';
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean b() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String name) {
        Intrinsics.d(name, "name");
        return this.f56449a.c(name);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int d() {
        return this.f56449a.f56461c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String e(int i10) {
        return this.f56449a.f56464f[i10];
    }

    public final boolean equals(Object obj) {
        C5008b c5008b = obj instanceof C5008b ? (C5008b) obj : null;
        return c5008b != null && Intrinsics.areEqual(this.f56449a, c5008b.f56449a) && Intrinsics.areEqual(c5008b.f56450b, this.f56450b);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List f(int i10) {
        return this.f56449a.f56466h[i10];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor g(int i10) {
        return this.f56449a.f56465g[i10];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        return this.f56449a.f56462d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String h() {
        return this.f56451c;
    }

    public final int hashCode() {
        return this.f56451c.hashCode() + (this.f56450b.hashCode() * 31);
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean i(int i10) {
        return this.f56449a.f56467i[i10];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean isInline() {
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final y l() {
        return this.f56449a.f56460b;
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.f56450b + ", original: " + this.f56449a + ')';
    }
}

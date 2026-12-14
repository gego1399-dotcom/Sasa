package Mk;

import ak.InterfaceC1170N;
import kotlin.jvm.internal.Intrinsics;
import uk.C4991j;
import wk.AbstractC5122a;
import wk.InterfaceC5126e;

/* renamed from: Mk.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0604d {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC5126e f10362a;

    /* renamed from: b, reason: collision with root package name */
    public final C4991j f10363b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC5122a f10364c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1170N f10365d;

    public C0604d(InterfaceC5126e nameResolver, C4991j classProto, AbstractC5122a abstractC5122a, InterfaceC1170N sourceElement) {
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(classProto, "classProto");
        Intrinsics.d(sourceElement, "sourceElement");
        this.f10362a = nameResolver;
        this.f10363b = classProto;
        this.f10364c = abstractC5122a;
        this.f10365d = sourceElement;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0604d)) {
            return false;
        }
        C0604d c0604d = (C0604d) obj;
        return Intrinsics.areEqual(this.f10362a, c0604d.f10362a) && Intrinsics.areEqual(this.f10363b, c0604d.f10363b) && Intrinsics.areEqual(this.f10364c, c0604d.f10364c) && Intrinsics.areEqual(this.f10365d, c0604d.f10365d);
    }

    public final int hashCode() {
        return this.f10365d.hashCode() + ((this.f10364c.hashCode() + ((this.f10363b.hashCode() + (this.f10362a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClassData(nameResolver=" + this.f10362a + ", classProto=" + this.f10363b + ", metadataVersion=" + this.f10364c + ", sourceElement=" + this.f10365d + ')';
    }
}

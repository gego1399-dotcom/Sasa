package wl;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: wl.I, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5136I extends AbstractC5171u {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f57151b;

    /* renamed from: c, reason: collision with root package name */
    public final S f57152c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5136I(KSerializer eSerializer, int i10) {
        super(eSerializer);
        this.f57151b = i10;
        switch (i10) {
            case 1:
                Intrinsics.d(eSerializer, "eSerializer");
                super(eSerializer);
                SerialDescriptor elementDesc = eSerializer.getDescriptor();
                Intrinsics.d(elementDesc, "elementDesc");
                this.f57152c = new C5142c(elementDesc, 2);
                break;
            default:
                Intrinsics.d(eSerializer, "eSerializer");
                SerialDescriptor elementDesc2 = eSerializer.getDescriptor();
                Intrinsics.d(elementDesc2, "elementDesc");
                this.f57152c = new C5142c(elementDesc2, 1);
                break;
        }
    }

    @Override // wl.AbstractC5138a
    public final Object a() {
        switch (this.f57151b) {
            case 0:
                return new HashSet();
            default:
                return new LinkedHashSet();
        }
    }

    @Override // wl.AbstractC5138a
    public final int b(Object obj) {
        switch (this.f57151b) {
            case 0:
                HashSet hashSet = (HashSet) obj;
                Intrinsics.d(hashSet, "<this>");
                return hashSet.size();
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                Intrinsics.d(linkedHashSet, "<this>");
                return linkedHashSet.size();
        }
    }

    @Override // wl.AbstractC5138a
    public final Object g(Object obj) {
        switch (this.f57151b) {
            case 0:
                Intrinsics.d(null, "<this>");
                return new HashSet((Collection) null);
            default:
                Intrinsics.d(null, "<this>");
                return new LinkedHashSet((Collection) null);
        }
    }

    @Override // sl.i, sl.InterfaceC4815a
    public final SerialDescriptor getDescriptor() {
        switch (this.f57151b) {
        }
        return (C5142c) this.f57152c;
    }

    @Override // wl.AbstractC5138a
    public final Object h(Object obj) {
        switch (this.f57151b) {
            case 0:
                HashSet hashSet = (HashSet) obj;
                Intrinsics.d(hashSet, "<this>");
                return hashSet;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                Intrinsics.d(linkedHashSet, "<this>");
                return linkedHashSet;
        }
    }

    @Override // wl.AbstractC5170t
    public final void i(int i10, Object obj, Object obj2) {
        switch (this.f57151b) {
            case 0:
                HashSet hashSet = (HashSet) obj;
                Intrinsics.d(hashSet, "<this>");
                hashSet.add(obj2);
                break;
            default:
                LinkedHashSet linkedHashSet = (LinkedHashSet) obj;
                Intrinsics.d(linkedHashSet, "<this>");
                linkedHashSet.add(obj2);
                break;
        }
    }
}

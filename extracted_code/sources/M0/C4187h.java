package m0;

import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: m0.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4187h extends kotlin.collections.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51583a;

    /* renamed from: b, reason: collision with root package name */
    public final C4181b f51584b;

    public /* synthetic */ C4187h(C4181b c4181b, int i10) {
        this.f51583a = i10;
        this.f51584b = c4181b;
    }

    @Override // kotlin.collections.AbstractC4071a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        switch (this.f51583a) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                if (!(entry instanceof Map.Entry)) {
                    return false;
                }
                Object key = entry.getKey();
                C4181b c4181b = this.f51584b;
                Object obj2 = c4181b.get(key);
                return obj2 != null ? Intrinsics.areEqual(obj2, entry.getValue()) : entry.getValue() == null && c4181b.containsKey(entry.getKey());
            default:
                return this.f51584b.containsKey(obj);
        }
    }

    @Override // kotlin.collections.AbstractC4071a
    public final int f() {
        switch (this.f51583a) {
            case 0:
                C4181b c4181b = this.f51584b;
                c4181b.getClass();
                return c4181b.f51571b;
            default:
                C4181b c4181b2 = this.f51584b;
                c4181b2.getClass();
                return c4181b2.f51571b;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f51583a) {
            case 0:
                C4189j c4189j = this.f51584b.f51570a;
                AbstractC4190k[] abstractC4190kArr = new AbstractC4190k[8];
                for (int i10 = 0; i10 < 8; i10++) {
                    abstractC4190kArr[i10] = new C4191l(0);
                }
                return new C4188i(c4189j, abstractC4190kArr);
            default:
                C4189j c4189j2 = this.f51584b.f51570a;
                AbstractC4190k[] abstractC4190kArr2 = new AbstractC4190k[8];
                for (int i11 = 0; i11 < 8; i11++) {
                    abstractC4190kArr2[i11] = new C4191l(1);
                }
                return new C4188i(c4189j2, abstractC4190kArr2);
        }
    }
}

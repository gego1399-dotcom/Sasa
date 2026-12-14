package kotlin.text;

import al.w;
import androidx.room.I;
import java.util.Iterator;
import java.util.regex.Matcher;
import kotlin.collections.AbstractC4071a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import m0.AbstractC4190k;
import m0.C4181b;
import m0.C4188i;
import m0.C4189j;
import m0.C4191l;

/* loaded from: classes4.dex */
public final class h extends AbstractC4071a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50944a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f50945b;

    public /* synthetic */ h(int i10, Object obj) {
        this.f50944a = i10;
        this.f50945b = obj;
    }

    @Override // kotlin.collections.AbstractC4071a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        switch (this.f50944a) {
            case 0:
                if (obj == null ? true : obj instanceof f) {
                    return super.contains((f) obj);
                }
                return false;
            default:
                return ((C4181b) this.f50945b).containsValue(obj);
        }
    }

    @Override // kotlin.collections.AbstractC4071a
    public final int f() {
        switch (this.f50944a) {
            case 0:
                return ((i) this.f50945b).f50946a.groupCount() + 1;
            default:
                C4181b c4181b = (C4181b) this.f50945b;
                c4181b.getClass();
                return c4181b.f51571b;
        }
    }

    @Override // kotlin.collections.AbstractC4071a, java.util.Collection
    public boolean isEmpty() {
        switch (this.f50944a) {
            case 0:
                return false;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f50944a) {
            case 0:
                return new w(al.m.n2(CollectionsKt.A(CollectionsKt.N(this)), new g(0, this)));
            default:
                C4189j c4189j = ((C4181b) this.f50945b).f51570a;
                AbstractC4190k[] abstractC4190kArr = new AbstractC4190k[8];
                for (int i10 = 0; i10 < 8; i10++) {
                    abstractC4190kArr[i10] = new C4191l(2);
                }
                return new C4188i(c4189j, abstractC4190kArr);
        }
    }

    public f n(int i10) {
        Matcher matcher = ((i) this.f50945b).f50946a;
        Qj.g U12 = I.U1(matcher.start(i10), matcher.end(i10));
        if (U12.f12957a < 0) {
            return null;
        }
        String group = matcher.group(i10);
        Intrinsics.c(group, "group(...)");
        return new f(U12, group);
    }
}

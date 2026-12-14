package l;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: l.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4102i implements m4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51111a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f51112b;

    public C4102i(m4.d dVar) {
        this.f51111a = 1;
        this.f51112b = new LinkedHashSet();
        dVar.c("androidx.savedstate.Restarter", this);
    }

    @Override // m4.c
    public final Bundle a() {
        switch (this.f51111a) {
            case 0:
                Bundle bundle = new Bundle();
                ((AbstractActivityC4104k) this.f51112b).getDelegate().getClass();
                return bundle;
            default:
                Bundle f6 = A2.k.f((Pair[]) Arrays.copyOf(new Pair[0], 0));
                List value = CollectionsKt.G0((LinkedHashSet) this.f51112b);
                Intrinsics.d(value, "value");
                List list = value;
                f6.putStringArrayList("classes_to_restore", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                return f6;
        }
    }

    public void b(String str) {
        ((LinkedHashSet) this.f51112b).add(str);
    }

    public C4102i(AbstractActivityC4104k abstractActivityC4104k) {
        this.f51111a = 0;
        this.f51112b = abstractActivityC4104k;
    }
}

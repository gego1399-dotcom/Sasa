package nk;

import Qk.AbstractC0744z;
import gk.C3401A;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public abstract class H extends AbstractC4436A {
    @Override // nk.AbstractC4436A
    public void n(ArrayList arrayList, C5435f name) {
        Intrinsics.d(name, "name");
    }

    @Override // nk.AbstractC4436A
    public final dk.u p() {
        return null;
    }

    @Override // nk.AbstractC4436A
    public final w s(C3401A method, ArrayList arrayList, AbstractC0744z abstractC0744z, List valueParameters) {
        Intrinsics.d(method, "method");
        Intrinsics.d(valueParameters, "valueParameters");
        return new w(abstractC0744z, valueParameters, arrayList, CollectionsKt.emptyList());
    }
}

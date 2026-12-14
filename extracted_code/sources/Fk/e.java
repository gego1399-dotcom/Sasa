package fk;

import Mk.l;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import gk.v;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4670c;

/* loaded from: classes4.dex */
public final class e implements l {

    /* renamed from: b, reason: collision with root package name */
    public static final e f44783b = new e();

    /* renamed from: c, reason: collision with root package name */
    public static final e f44784c = new e();

    @Override // Mk.l
    public void a(InterfaceC1186e interfaceC1186e, ArrayList arrayList) {
        throw new IllegalStateException("Incomplete hierarchy for class " + interfaceC1186e.getName() + ", unresolved classes " + arrayList);
    }

    @Override // Mk.l
    public void b(InterfaceC1184c descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }

    public g c(InterfaceC4670c javaElement) {
        Intrinsics.d(javaElement, "javaElement");
        return new g((v) javaElement);
    }
}

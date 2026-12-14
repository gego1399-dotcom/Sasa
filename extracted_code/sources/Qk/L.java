package Qk;

import ak.InterfaceC1173Q;
import ak.InterfaceC1188g;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class L extends S {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12992c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f12993d;

    public /* synthetic */ L(int i10, Object obj) {
        this.f12992c = i10;
        this.f12993d = obj;
    }

    @Override // Qk.X
    public boolean a() {
        switch (this.f12992c) {
            case 1:
                return false;
            default:
                return super.a();
        }
    }

    @Override // Qk.X
    public boolean e() {
        switch (this.f12992c) {
            case 1:
                return ((Map) this.f12993d).isEmpty();
            default:
                return super.e();
        }
    }

    @Override // Qk.S
    public final U g(Q key) {
        switch (this.f12992c) {
            case 0:
                Intrinsics.d(key, "key");
                if (!((ArrayList) this.f12993d).contains(key)) {
                    return null;
                }
                InterfaceC1188g j10 = key.j();
                Intrinsics.b(j10, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
                return c0.k((InterfaceC1173Q) j10);
            default:
                Intrinsics.d(key, "key");
                return (U) ((Map) this.f12993d).get(key);
        }
    }
}

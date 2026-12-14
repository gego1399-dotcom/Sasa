package V3;

import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import kotlin.jvm.internal.Intrinsics;
import w2.C5083d;

/* renamed from: V3.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0991v implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16735a;

    @Override // androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        switch (this.f16735a) {
            case 0:
                Intrinsics.d(modelClass, "modelClass");
                return new C0992w();
            default:
                return new C5083d();
        }
    }
}

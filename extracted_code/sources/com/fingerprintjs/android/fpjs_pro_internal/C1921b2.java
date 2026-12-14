package com.fingerprintjs.android.fpjs_pro_internal;

import com.fingerprintjs.android.fpjs_pro_internal.C1981n2;
import com.fingerprintjs.android.fpjs_pro_internal.Y1;
import com.google.android.gms.tasks.OnSuccessListener;
import kotlin.jvm.functions.Function1;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.b2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1921b2 implements OnSuccessListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27941a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f27942b;

    public /* synthetic */ C1921b2(int i10, Function1 function1) {
        this.f27941a = i10;
        this.f27942b = function1;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        switch (this.f27941a) {
            case 0:
                int i10 = C1926c2.f27979f + 17;
                C1926c2.f27978e = i10 % 128;
                int i11 = i10 % 2;
                this.f27942b.invoke(obj);
                if (i11 != 0) {
                    throw null;
                }
                return;
            case 1:
                int i12 = C1981n2.a.f28316d;
                C1981n2.a.f28317e = ((i12 & 53) + (i12 | 53)) % 128;
                this.f27942b.invoke(obj);
                int i13 = C1981n2.a.f28317e;
                C1981n2.a.f28316d = ((i13 ^ 119) + ((i13 & 119) << 1)) % 128;
                return;
            default:
                Y1.b(new Object[]{(Y1.a) this.f27942b, obj}, -527042818, C1965k1.D8871(), C1965k1.D8871(), C1965k1.D8871(), C1965k1.D8871(), 527042819);
                return;
        }
    }
}

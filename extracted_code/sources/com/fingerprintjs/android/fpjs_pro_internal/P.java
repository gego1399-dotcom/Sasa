package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.Process;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/hardware/SensorManager;", "b", "()Landroid/hardware/SensorManager;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class P extends Lambda implements Function0<SensorManager> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27316d;

    /* renamed from: e, reason: collision with root package name */
    public static int f27317e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f27318c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(Context context) {
        super(0);
        this.f27318c = context;
    }

    public static int component9() {
        int i10 = f27316d;
        int i11 = i10 % 9678267;
        f27316d = i10 + 1;
        if (i11 != 0) {
            return f27317e;
        }
        int myUid = Process.myUid();
        f27317e = myUid;
        return myUid;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final SensorManager invoke() {
        int identityHashCode = System.identityHashCode(this);
        int i10 = 1871413993 - (~(-(-((((-405776480) ^ identityHashCode) | ((-405776480) & identityHashCode)) * (-859)))));
        int i11 = ~identityHashCode;
        int i12 = (((~((identityHashCode & 1518333567) | (1518333567 ^ identityHashCode))) | (~(((-405776480) & i11) | (i11 ^ (-405776480))))) * 859) + i10;
        int i13 = ((~((1114719784 & i11) | (1114719784 ^ i11))) | 403613783) * 859;
        int i14 = (i12 & i13) + (i12 | i13);
        int b7 = C1995r1.b();
        int i15 = ~b7;
        int i16 = (510799295 & i15) | (i15 ^ 510799295);
        int i17 = -(-((~((1549943296 & i16) | (i16 ^ 1549943296))) * 52));
        int i18 = (~((~b7) | (-1549943297))) | 1073758720;
        int i19 = ~i16;
        int i20 = (((261655795 ^ i17) + ((i17 & 261655795) << 1)) - (~(((i18 & i19) | (i18 ^ i19)) * (-52)))) - 1;
        int i21 = ~((-510799296) | i15);
        int i22 = (((i21 & 34614719) | (i21 ^ 34614719)) * 52) + i20;
        Context context = this.f27318c;
        if (i14 <= i22) {
            return (SensorManager) context.getSystemService("sensor");
        }
        throw null;
    }
}

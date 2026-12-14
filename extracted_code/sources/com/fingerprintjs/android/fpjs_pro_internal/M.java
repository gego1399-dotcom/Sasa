package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import android.hardware.input.InputManager;
import android.os.Process;
import com.fingerprintjs.android.fpjs_pro_internal.getRightG17489;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroid/hardware/input/InputManager;", "b", "()Landroid/hardware/input/InputManager;"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class M extends Lambda implements Function0<InputManager> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27253d;

    /* renamed from: e, reason: collision with root package name */
    public static int f27254e;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f27255c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(Context context) {
        super(0);
        this.f27255c = context;
    }

    public static int D8871() {
        int i10 = f27253d;
        int i11 = i10 % 5687299;
        f27253d = i10 + 1;
        if (i11 != 0) {
            return f27254e;
        }
        int myTid = Process.myTid();
        f27254e = myTid;
        return myTid;
    }

    @Override // kotlin.jvm.functions.Function0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InputManager invoke() {
        int i10;
        int identityHashCode = System.identityHashCode(this);
        int i11 = ~identityHashCode;
        int i12 = -(-(((~((i11 & (-195727415)) | ((-195727415) ^ i11))) | 2103357183) * 519));
        int i13 = ((-1219880254) ^ i12) + ((i12 & (-1219880254)) << 1);
        int i14 = (~identityHashCode) | (-195727415);
        int i15 = ((~((i14 & 2103357183) | (i14 ^ 2103357183))) | (~((2147401471 & identityHashCode) | (2147401471 ^ identityHashCode)))) * (-519);
        int i16 = (i13 & i15) + (i15 | i13);
        int i17 = ~(identityHashCode | 2103357183);
        int i18 = -(-(((i17 & 195727414) | (195727414 ^ i17)) * 519));
        int i19 = (i16 & i18) + (i18 | i16);
        int i20 = getRightG17489.c.f28169d;
        int i21 = i20 % 5279285;
        getRightG17489.c.f28169d = i20 + 1;
        if (i21 != 0) {
            i10 = getRightG17489.c.f28170e;
        } else {
            i10 = (int) Runtime.getRuntime().totalMemory();
            getRightG17489.c.f28170e = i10;
        }
        int i22 = ~i10;
        int i23 = ~((i22 & (-1502232853)) | ((-1502232853) ^ i22));
        int i24 = ~(((-799978839) ^ i10) | ((-799978839) & i10));
        int i25 = ~(((-1502232853) & i10) | ((-1502232853) ^ i10));
        int i26 = ~i10;
        int i27 = ~((i26 & (-799978839)) | (i26 ^ (-799978839)));
        int i28 = (((((i23 & i24) | (i23 ^ i24)) * 333) - 1430060069) - (~(-(-(((i27 & i25) | (i25 ^ i27)) * 333))))) - 1;
        InputManager inputManager = (InputManager) this.f27255c.getSystemService("input");
        if (i19 > i28) {
            int i29 = 73 / 0;
        }
        return inputManager;
    }
}

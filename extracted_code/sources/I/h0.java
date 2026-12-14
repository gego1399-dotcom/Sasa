package I;

import B.C0164u0;
import F.EnumC0338i0;
import P.w0;
import P.y0;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import ba.C1511d;
import i1.C3641D;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import p0.C4558c;
import ug.EnumC4941m;
import ug.v0;
import vi.C5066c;
import y.C5247E;

/* loaded from: classes3.dex */
public final /* synthetic */ class h0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6818a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6819b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6820c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6822e;

    public /* synthetic */ h0(Object obj, Object obj2, int i10, Object obj3, int i11) {
        this.f6818a = i11;
        this.f6820c = obj;
        this.f6821d = obj2;
        this.f6819b = i10;
        this.f6822e = obj3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10 = this.f6818a;
        boolean z5 = false;
        int i11 = this.f6819b;
        Object obj2 = this.f6822e;
        Object obj3 = this.f6821d;
        Object obj4 = this.f6820c;
        switch (i10) {
            case 0:
                Q0.b0[] b0VarArr = (Q0.b0[]) obj4;
                i0 i0Var = (i0) obj3;
                int[] iArr = (int[]) obj2;
                Q0.a0 a0Var = (Q0.a0) obj;
                int length = b0VarArr.length;
                int i12 = 0;
                int i13 = 0;
                while (i12 < length) {
                    Q0.b0 b0Var = b0VarArr[i12];
                    int i14 = i13 + 1;
                    Intrinsics.checkNotNull(b0Var);
                    Object j10 = b0Var.j();
                    f0 f0Var = j10 instanceof f0 ? (f0) j10 : null;
                    C0478v c0478v = f0Var != null ? f0Var.f6812c : null;
                    Q0.a0.f(a0Var, b0Var, iArr[i13], c0478v != null ? c0478v.b(i11 - b0Var.f12598b, q1.t.f54259a) : i0Var.f6824b.a(0, i11 - b0Var.f12598b));
                    i12++;
                    i13 = i14;
                }
                return Unit.INSTANCE;
            case 1:
                P.Q q5 = (P.Q) obj4;
                Q0.O o3 = (Q0.O) obj3;
                Q0.b0 b0Var2 = (Q0.b0) obj2;
                Q0.a0 a0Var2 = (Q0.a0) obj;
                int i15 = q5.f11688b;
                w0 w0Var = q5.f11687a;
                C3641D c3641d = q5.f11689c;
                y0 y0Var = (y0) q5.f11690d.invoke();
                w0Var.b(EnumC0338i0.f4685b, P.W.l(a0Var2, i15, c3641d, y0Var != null ? y0Var.f11994a : null, o3.getLayoutDirection() == q1.t.f54260b, b0Var2.f12597a), i11, b0Var2.f12597a);
                Q0.a0.i(a0Var2, b0Var2, Math.round(-w0Var.a()), 0);
                return Unit.INSTANCE;
            case 2:
                List list = (List) obj4;
                K.h LazyColumn = (K.h) obj;
                Intrinsics.d(LazyColumn, "$this$LazyColumn");
                LazyColumn.f8679a.b(list.size(), new C5066c(new Ck.k(4, new C0164u0(2, (Function1) obj3), list), new I7.d(2, list), new C4557b(true, 802480018, new C1511d(list, (C4557b) obj2, i11))));
                return Unit.INSTANCE;
            case 3:
                C4558c c4558c = (C4558c) obj3;
                C5247E c5247e = (C5247E) obj2;
                if (obj == ((h0.F) obj4)) {
                    throw new IllegalStateException("A derived state calculation cannot read itself");
                }
                if (obj instanceof r0.v) {
                    int i16 = c4558c.f53782a - i11;
                    int d7 = c5247e.d(obj);
                    c5247e.h(Math.min(i16, d7 >= 0 ? c5247e.f57849c[d7] : Integer.MAX_VALUE), obj);
                }
                return Unit.INSTANCE;
            case 4:
                BluetoothGatt bluetoothGatt = (BluetoothGatt) obj4;
                BluetoothGattCharacteristic bluetoothGattCharacteristic = (BluetoothGattCharacteristic) obj3;
                byte[] bArr = (byte[]) obj2;
                ug.H it = (ug.H) obj;
                int i17 = v0.f55782F;
                Intrinsics.d(it, "it");
                ai.i iVar = it.f55544d;
                if (Intrinsics.areEqual(it.f55541a, bluetoothGatt.getDevice().getAddress()) && Intrinsics.areEqual(it.f55542b, bluetoothGattCharacteristic.getUuid().toString()) && Intrinsics.areEqual(it.f55543c, bluetoothGattCharacteristic.getService().getUuid().toString())) {
                    if (i11 == 0) {
                        iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(bArr)));
                    } else {
                        EnumC4941m enumC4941m = ug.T.f55596a;
                        ug.T.c("READ_FAILED <- " + bluetoothGatt.getDevice().getAddress() + ' ' + bluetoothGattCharacteristic.getUuid() + " status=" + i11);
                        Result.Companion companion = Result.INSTANCE;
                        iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(ug.S.a(ug.S.c(i11), "Failed to read", String.valueOf(i11))))));
                    }
                    z5 = true;
                }
                return Boolean.valueOf(z5);
            default:
                String str = (String) obj3;
                String str2 = (String) obj2;
                ug.J it2 = (ug.J) obj;
                int i18 = v0.f55782F;
                Intrinsics.d(it2, "it");
                ai.i iVar2 = it2.f55550d;
                if (Intrinsics.areEqual(it2.f55547a, (String) obj4) && Intrinsics.areEqual(it2.f55548b, str) && Intrinsics.areEqual(it2.f55549c, str2)) {
                    if (i11 != 0) {
                        Result.Companion companion2 = Result.INSTANCE;
                        iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(ug.S.a(ug.S.c(i11), "Failed to update subscription state", String.valueOf(i11))))));
                    } else {
                        Result.Companion companion3 = Result.INSTANCE;
                        iVar2.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
                    }
                    z5 = true;
                }
                return Boolean.valueOf(z5);
        }
    }

    public /* synthetic */ h0(Object obj, Object obj2, Object obj3, int i10, int i11) {
        this.f6818a = i11;
        this.f6820c = obj;
        this.f6821d = obj2;
        this.f6822e = obj3;
        this.f6819b = i10;
    }
}

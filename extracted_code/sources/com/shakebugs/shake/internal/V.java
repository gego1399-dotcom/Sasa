package com.shakebugs.shake.internal;

import B.InterfaceC0148m;
import android.net.Uri;
import android.view.View;
import androidx.compose.material.ripple.RippleNode;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import b9.C1483C;
import com.checkout.components.card.operations.network.model.CardMetaDataRequest;
import com.checkout.components.insight.data.dto.Events;
import com.checkout.components.interfaces.data.PrimitiveSharedFlowRepository;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import com.checkout.components.rememberme.CheckoutRememberMe;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import d4.C2862a;
import de.C2959j;
import f.C3227c;
import f9.C3285e;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import h0.C3495l0;
import h0.InterfaceC3475b0;
import hl.C3609A;
import i4.C3680E;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import u8.C4910c;
import y7.C5324a;

/* loaded from: classes4.dex */
public final class V extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f40241j;

    /* renamed from: k, reason: collision with root package name */
    public int f40242k;

    /* renamed from: l, reason: collision with root package name */
    public Object f40243l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ V(Object obj, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f40241j = i10;
        this.f40243l = obj;
        this.m = obj2;
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [Cj.i, kotlin.jvm.functions.Function1] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f40241j) {
            case 0:
                return new V((g8) this.f40243l, (String) this.m, continuation, 0);
            case 1:
                return new V((i3) this.m, continuation, 1);
            case 2:
                V v10 = new V((RippleNode) this.m, continuation, 2);
                v10.f40243l = obj;
                return v10;
            case 3:
                return new V((D0.a) this.f40243l, (InterfaceC0148m) this.m, continuation, 3);
            case 4:
                return new V((C2862a) this.f40243l, (Uri) this.m, continuation, 4);
            case 5:
                return new V((G.j) this.f40243l, (SnapshotStateList) this.m, continuation, 5);
            case 6:
                V v11 = new V((Function0) this.m, continuation, 6);
                v11.f40243l = obj;
                return v11;
            case 7:
                return new V((C3227c) this.m, continuation, 7);
            case 8:
                return new V((C3285e) this.f40243l, (C1483C) this.m, continuation, 8);
            case 9:
                V v12 = new V((View) this.m, continuation, 9);
                v12.f40243l = obj;
                return v12;
            case 10:
                V v13 = new V((hl.C) this.m, continuation, 10);
                v13.f40243l = obj;
                return v13;
            case 11:
                V v14 = new V((hl.f) this.m, continuation, 11);
                v14.f40243l = obj;
                return v14;
            case 12:
                return new V((InterfaceC3447i) this.f40243l, (C3609A) this.m, continuation, 12);
            case 13:
                V v15 = new V((InterfaceC3448j) this.m, continuation, 13);
                v15.f40243l = obj;
                return v15;
            case 14:
                return new V((Function2) this.f40243l, (C3680E) this.m, continuation, 14);
            case 15:
                return new V((Function1) this.f40243l, (k9.j) this.m, continuation);
            case 16:
                return new V((e0.t1) this.f40243l, (InterfaceC3475b0) this.m, continuation, 16);
            case 17:
                return new V((M7.d) this.f40243l, (A7.a) this.m, continuation, 17);
            case 18:
                V v16 = new V((m7.i) this.m, continuation, 18);
                v16.f40243l = obj;
                return v16;
            case 19:
                return new V((C5324a) this.f40243l, (CardMetaDataRequest) this.m, continuation, 19);
            case 20:
                return new V((ri.d) this.f40243l, (Bi.d) this.m, continuation, 20);
            case 21:
                V v17 = new V((Ii.e) this.m, continuation, 21);
                v17.f40243l = obj;
                return v17;
            case 22:
                V v18 = new V((u1.r) this.m, continuation, 22);
                v18.f40243l = obj;
                return v18;
            case 23:
                return new V((C4910c) this.f40243l, (Events) this.m, continuation, 23);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                V v19 = new V((C2959j) this.m, continuation, 24);
                v19.f40243l = obj;
                return v19;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return new V((R9.b) this.f40243l, (F9.i) this.m, continuation, 25);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                V v20 = new V((CheckoutRememberMe) this.m, continuation, 26);
                v20.f40243l = obj;
                return v20;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return new V((R9.q) this.f40243l, (SavedCardRowItem) this.m, continuation, 27);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return new V((PrimitiveSharedFlowRepository) this.f40243l, (P9.l) this.m, continuation, 28);
            default:
                return new V((e0.t1) this.f40243l, (S9.f) this.m, continuation, 29);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [Cj.i, kotlin.jvm.functions.Function1] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f40241j) {
            case 0:
                return ((V) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((V) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((V) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((V) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((V) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((V) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((V) create((M0.A) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((V) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((V) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 9:
                return ((V) create((C3495l0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 10:
                return ((V) create((InterfaceC3448j) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 11:
                return ((V) create((InterfaceC3448j) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 12:
                return ((V) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 13:
                return ((V) create(obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 14:
                return ((V) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 15:
                return new V((Function1) this.f40243l, (k9.j) this.m, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
            case 16:
                return new V((e0.t1) this.f40243l, (InterfaceC3475b0) this.m, (Continuation) obj2, 16).invokeSuspend(Unit.INSTANCE);
            case 17:
                return new V((M7.d) this.f40243l, (A7.a) this.m, (Continuation) obj2, 17).invokeSuspend(Unit.INSTANCE);
            case 18:
                V v10 = new V((m7.i) this.m, (Continuation) obj2, 18);
                v10.f40243l = (String) obj;
                return v10.invokeSuspend(Unit.INSTANCE);
            case 19:
                return new V((C5324a) this.f40243l, (CardMetaDataRequest) this.m, (Continuation) obj2, 19).invokeSuspend(Unit.INSTANCE);
            case 20:
                return ((V) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 21:
                return ((V) create((io.ktor.utils.io.W) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 22:
                return ((V) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 23:
                return new V((C4910c) this.f40243l, (Events) this.m, (Continuation) obj2, 23).invokeSuspend(Unit.INSTANCE);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                V v11 = new V((C2959j) this.m, (Continuation) obj2, 24);
                v11.f40243l = (dl.G) obj;
                return v11.invokeSuspend(Unit.INSTANCE);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return new V((R9.b) this.f40243l, (F9.i) this.m, (Continuation) obj2, 25).invokeSuspend(Unit.INSTANCE);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                V v12 = new V((CheckoutRememberMe) this.m, (Continuation) obj2, 26);
                v12.f40243l = (String) obj;
                return v12.invokeSuspend(Unit.INSTANCE);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return new V((R9.q) this.f40243l, (SavedCardRowItem) this.m, (Continuation) obj2, 27).invokeSuspend(Unit.INSTANCE);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return new V((PrimitiveSharedFlowRepository) this.f40243l, (P9.l) this.m, (Continuation) obj2, 28).invokeSuspend(Unit.INSTANCE);
            default:
                return new V((e0.t1) this.f40243l, (S9.f) this.m, (Continuation) obj2, 29).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:434:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019e  */
    /* JADX WARN: Type inference failed for: r12v87, types: [Cj.i, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:117:0x0223 -> B:108:0x0226). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x0191 -> B:72:0x0194). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 2040
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.V.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ V(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f40241j = i10;
        this.m = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public V(Function1 function1, k9.j jVar, Continuation continuation) {
        super(2, continuation);
        this.f40241j = 15;
        this.f40243l = (Cj.i) function1;
        this.m = jVar;
    }
}

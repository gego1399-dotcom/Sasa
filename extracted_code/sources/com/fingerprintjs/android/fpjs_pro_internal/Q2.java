package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.Process;
import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)V"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class Q2 extends Lambda implements Function1<SafeWithTimeoutProContext, Unit> {

    /* renamed from: f, reason: collision with root package name */
    public static int f27761f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static int f27762g = 0;

    /* renamed from: h, reason: collision with root package name */
    public static int f27763h = 0;

    /* renamed from: i, reason: collision with root package name */
    public static int f27764i = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pC2922 f27765c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f27767e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q2(pC2922 pc2922, int i10, ArrayList arrayList) {
        super(1);
        this.f27765c = pc2922;
        this.f27766d = i10;
        this.f27767e = arrayList;
    }

    public static int component9() {
        int i10 = f27761f;
        int i11 = i10 % 9178658;
        f27761f = i10 + 1;
        if (i11 != 0) {
            return f27762g;
        }
        int myTid = Process.myTid();
        f27762g = myTid;
        return myTid;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00bb A[Catch: all -> 0x00e2, TryCatch #0 {all -> 0x00e2, blocks: (B:14:0x00ae, B:16:0x00bb, B:17:0x00e4), top: B:13:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext r18) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.Q2.a(com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext):void");
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = f27763h;
        f27764i = ((i10 ^ 75) + ((i10 & 75) << 1)) % 128;
        a(safeWithTimeoutProContext);
        Unit unit = Unit.INSTANCE;
        int i11 = f27764i + 71;
        f27763h = i11 % 128;
        if (i11 % 2 == 0) {
            return unit;
        }
        throw null;
    }
}
